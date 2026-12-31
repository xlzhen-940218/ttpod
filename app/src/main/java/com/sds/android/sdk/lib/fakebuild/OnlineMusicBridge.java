package com.sds.android.sdk.lib.fakebuild;

import android.text.TextUtils;

import com.sds.android.sdk.lib.fakeentity.QQMusicSearchBean;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Online music bridge querying NetEase Cloud Music search API & QQ Music smartbox API
 * (both fast and directly reachable in China, with 5-min in-memory cache and 2.5s timeout).
 */
public final class OnlineMusicBridge {
    private static final String TAG = "OnlineMusicBridge";
    private static final long CACHE_TTL_MS = 5 * 60 * 1000L;

    private static final Map<String, CacheEntry> sCache = new ConcurrentHashMap<>();
    private static final Map<String, String> sCoverCache = new ConcurrentHashMap<>();

    private static final class CacheEntry {
        final List<TrackInfo> tracks;
        final long timestamp;

        CacheEntry(List<TrackInfo> tracks) {
            this.tracks = tracks;
            this.timestamp = System.currentTimeMillis();
        }
    }

    public static final class TrackInfo {
        public long songId;
        public long artistId;
        public String songName;
        public String artistName;
        public String albumName;
        public String artworkUrl;
        public String previewUrl;
        public long durationMs;
    }

    private OnlineMusicBridge() {
    }

    public static String fetchCoverUrl(String keyword) {
        if (TextUtils.isEmpty(keyword)) {
            return "";
        }
        String cached = sCoverCache.get(keyword);
        if (cached != null) {
            return cached;
        }
        String pic = "";
        try {
            String encoded = URLEncoder.encode(keyword, "UTF-8");
            String body = httpGet("https://c.y.qq.com/splcloud/fcgi-bin/smartbox_new.fcg?key=" + encoded);
            if (!TextUtils.isEmpty(body)) {
                QQMusicSearchBean bean = JSONUtils.fromJson(body, QQMusicSearchBean.class);
                if (bean != null && bean.getData() != null) {
                    if (bean.getData().getAlbum() != null
                            && bean.getData().getAlbum().getItemlist() != null
                            && !bean.getData().getAlbum().getItemlist().isEmpty()) {
                        pic = bean.getData().getAlbum().getItemlist().get(0).getPic();
                    } else if (bean.getData().getSinger() != null
                            && bean.getData().getSinger().getItemlist() != null
                            && !bean.getData().getSinger().getItemlist().isEmpty()) {
                        pic = bean.getData().getSinger().getItemlist().get(0).getPic();
                    }
                }
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "fetchCoverUrl failed for " + keyword + ": " + e.getMessage());
        }
        if (pic == null) {
            pic = "";
        }
        sCoverCache.put(keyword, pic);
        return pic;
    }

    public static List<TrackInfo> searchTracks(String keyword, int limit) {
        if (TextUtils.isEmpty(keyword)) {
            keyword = "周杰伦";
        }
        String cacheKey = keyword + "#" + limit;
        CacheEntry cached = sCache.get(cacheKey);
        if (cached != null && (System.currentTimeMillis() - cached.timestamp) < CACHE_TTL_MS) {
            return cached.tracks;
        }

        List<TrackInfo> result = new ArrayList<>();
        String fallbackCover = fetchCoverUrl(keyword);
        try {
            String encoded = URLEncoder.encode(keyword, "UTF-8");
            String urlStr = "https://music.163.com/api/search/get/web?s=" + encoded
                    + "&type=1&offset=0&limit=" + Math.max(1, Math.min(limit, 30));
            String body = httpGet(urlStr);
            if (!TextUtils.isEmpty(body)) {
                JSONObject root = new JSONObject(body);
                JSONObject resObj = root.optJSONObject("result");
                JSONArray songs = resObj != null ? resObj.optJSONArray("songs") : null;
                if (songs != null) {
                    for (int i = 0; i < songs.length(); i++) {
                        JSONObject item = songs.optJSONObject(i);
                        if (item == null) {
                            continue;
                        }
                        TrackInfo track = new TrackInfo();
                        track.songId = item.optLong("id", Math.abs((keyword + i).hashCode()));
                        track.songName = item.optString("name", "");
                        track.durationMs = item.optLong("duration", 210000L);

                        JSONArray artists = item.optJSONArray("artists");
                        if (artists != null && artists.length() > 0) {
                            JSONObject a0 = artists.optJSONObject(0);
                            if (a0 != null) {
                                track.artistName = a0.optString("name", keyword);
                                track.artistId = a0.optLong("id", 1000L + i);
                            }
                        } else {
                            track.artistName = keyword;
                            track.artistId = 1000L + i;
                        }

                        JSONObject album = item.optJSONObject("album");
                        if (album != null) {
                            track.albumName = album.optString("name", "");
                            String albPic = album.optString("picUrl", "");
                            if (TextUtils.isEmpty(albPic)) {
                                JSONObject albArtist = album.optJSONObject("artist");
                                if (albArtist != null) {
                                    albPic = albArtist.optString("img1v1Url", "");
                                }
                            }
                            track.artworkUrl = !TextUtils.isEmpty(albPic) ? albPic : fallbackCover;
                        } else {
                            track.albumName = "";
                            track.artworkUrl = fallbackCover;
                        }

                        track.previewUrl = "https://music.163.com/song/media/outer/url?id=" + track.songId + ".mp3";
                        if (!TextUtils.isEmpty(track.songName)) {
                            result.add(track);
                        }
                    }
                }
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "NetEase search failed for " + keyword + ": " + e.getMessage());
        }

        if (!result.isEmpty()) {
            sCache.put(cacheKey, new CacheEntry(result));
        }
        return result;
    }

    public static String buildOnlineMediaItemsJson(String keyword, int page, int size) {
        int limit = Math.max(10, Math.min(size <= 0 ? 20 : size, 30));
        List<TrackInfo> tracks = searchTracks(keyword, limit);
        try {
            JSONObject root = new JSONObject();
            root.put("code", 1);
            root.put("message", "ok");
            root.put("rows", tracks.size());
            root.put("pages", 1);
            JSONArray data = new JSONArray();
            for (TrackInfo t : tracks) {
                data.put(toOnlineMediaItemJson(t));
            }
            root.put("data", data);
            return root.toString();
        } catch (JSONException e) {
            return "{\"code\":1,\"rows\":0,\"pages\":1,\"data\":[]}";
        }
    }

    public static JSONObject toOnlineMediaItemJson(TrackInfo t) throws JSONException {
        JSONObject obj = new JSONObject();
        obj.put("song_id", t.songId);
        obj.put("singer_id", t.artistId);
        obj.put("song_name", t.songName);
        obj.put("singer_name", t.artistName);
        obj.put("album_name", t.albumName);
        obj.put("song_url", t.previewUrl != null ? t.previewUrl : "");
        obj.put("pick_count", 1000);
        obj.put("vip", 0);
        obj.put("flag", 0);

        JSONArray urls = new JSONArray();
        if (!TextUtils.isEmpty(t.previewUrl)) {
            JSONObject u = new JSONObject();
            u.put("bitrate", 128);
            u.put("type", 2);
            u.put("duration", formatDuration(t.durationMs > 0 ? t.durationMs : 210000L));
            u.put("size", "3.5M");
            u.put("url", t.previewUrl);
            u.put("format", "mp3");
            u.put("type_description", "标准品质");
            urls.put(u);
        }
        obj.put("audition_list", urls);
        obj.put("url_list", urls);
        obj.put("mv_list", new JSONArray());
        obj.put("ll_list", new JSONArray());
        obj.put("out_list", new JSONArray());
        return obj;
    }

    private static String formatDuration(long ms) {
        long totalSec = Math.max(1L, ms / 1000L);
        long min = totalSec / 60L;
        long sec = totalSec % 60L;
        return String.format(Locale.US, "%02d:%02d", min, sec);
    }

    public static String httpGet(String urlStr) {
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(2500);
            conn.setReadTimeout(2500);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36");
            conn.setRequestProperty("Referer", "https://music.163.com/");
            int code = conn.getResponseCode();
            if (code >= 200 && code < 300) {
                try (InputStream is = conn.getInputStream();
                     ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                    byte[] buf = new byte[8192];
                    int n;
                    while ((n = is.read(buf)) > 0) {
                        baos.write(buf, 0, n);
                    }
                    return new String(baos.toByteArray(), StandardCharsets.UTF_8);
                }
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "httpGet failed: " + urlStr + " -> " + e.getMessage());
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
        return null;
    }
}
