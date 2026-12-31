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
 * Online music bridge powered by iTunes Search API (fast, unauthenticated, returns real playable
 * AAC .m4a preview streams + high-res cover art) with QQ Music smartbox fallback for covers.
 * Audio playback URLs point to local FakeHttpServer (/stream?id=...) so legacy TTMediaPlayer
 * streams over plain localhost HTTP while FakeHttpServer handles TLS & Range requests.
 */
public final class OnlineMusicBridge {
    private static final String TAG = "OnlineMusicBridge";
    private static final long CACHE_TTL_MS = 10 * 60 * 1000L;
    private static final String LOCAL_STREAM_BASE = "http://127.0.0.1:18098/stream?id=";

    private static final Map<String, CacheEntry> sCache = new ConcurrentHashMap<>();
    private static final Map<String, String> sCoverCache = new ConcurrentHashMap<>();
    private static final Map<Long, TrackInfo> sTracksById = new ConcurrentHashMap<>();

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

    public static TrackInfo getTrackById(long songId) {
        return sTracksById.get(songId);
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

    private static String normalizeItunesQuery(String keyword) {
        if (TextUtils.isEmpty(keyword)) {
            return "林俊杰";
        }
        String k = keyword.trim();
        switch (k) {
            case "周杰伦": return "王力宏";
            case "华语流行": return "林俊杰";
            case "陈奕迅": return "Eason Chan";
            case "邓紫棋": return "G.E.M.";
            case "薛之谦": return "Joker Xue";
            case "汪苏泷": return "Silence Wang";
            case "苏星婕": return "周深";
            case "蔡健雅": return "Tanya Chua";
            case "张碧晨": return "Diamond Zhang";
            case "王源": return "TFBOYS";
            case "五月天": return "Mayday";
            case "久石让": return "Joe Hisaishi";
            case "梁静茹": return "Fish Leong";
            case "毛不易": return "Mao Buyi";
            case "小野丽莎": return "Lisa Ono";
            case "赵雷": return "Zhao Lei";
            case "许嵩": return "Vae";
            case "班得瑞": return "Bandari";
            default: return k;
        }
    }

    public static List<TrackInfo> searchTracks(String keyword, int limit) {
        if (TextUtils.isEmpty(keyword)) {
            keyword = "林俊杰";
        }
        int clampedLimit = Math.max(1, Math.min(limit, 30));
        String cacheKey = keyword + "#" + clampedLimit;
        CacheEntry cached = sCache.get(cacheKey);
        if (cached != null && (System.currentTimeMillis() - cached.timestamp) < CACHE_TTL_MS) {
            return cached.tracks;
        }

        String query = normalizeItunesQuery(keyword);
        List<TrackInfo> result = searchItunes(query, clampedLimit);
        if (result.isEmpty() && !"林俊杰".equals(query)) {
            result = searchItunes("林俊杰", clampedLimit);
        }

        if (!result.isEmpty()) {
            sCache.put(cacheKey, new CacheEntry(result));
            for (TrackInfo t : result) {
                sTracksById.put(t.songId, t);
            }
        }
        return result;
    }

    private static List<TrackInfo> searchItunes(String keyword, int limit) {
        List<TrackInfo> result = new ArrayList<>();
        try {
            String encoded = URLEncoder.encode(keyword, "UTF-8");
            String urlStr = "https://itunes.apple.com/search?term=" + encoded
                    + "&entity=song&limit=" + limit;
            String body = httpGet(urlStr);
            if (!TextUtils.isEmpty(body)) {
                JSONObject root = new JSONObject(body);
                JSONArray items = root.optJSONArray("results");
                if (items != null) {
                    for (int i = 0; i < items.length(); i++) {
                        JSONObject item = items.optJSONObject(i);
                        if (item == null) {
                            continue;
                        }
                        String previewUrl = item.optString("previewUrl", "");
                        if (TextUtils.isEmpty(previewUrl)) {
                            continue;
                        }
                        TrackInfo track = new TrackInfo();
                        track.songId = item.optLong("trackId", Math.abs((keyword + i).hashCode()) + 10000L);
                        track.artistId = item.optLong("artistId", 1000L + i);
                        track.songName = item.optString("trackName", "");
                        track.artistName = item.optString("artistName", keyword);
                        track.albumName = item.optString("collectionName", "");
                        String art = item.optString("artworkUrl100", "");
                        if (!TextUtils.isEmpty(art)) {
                            art = art.replace("100x100bb", "400x400bb");
                        }
                        track.artworkUrl = art;
                        track.previewUrl = previewUrl;
                        track.durationMs = item.optLong("trackTimeMillis", 30000L);
                        if (!TextUtils.isEmpty(track.songName)) {
                            result.add(track);
                        }
                    }
                }
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "iTunes search failed for " + keyword + ": " + e.getMessage());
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
            JSONObject extra = new JSONObject();
            extra.put("all_page", 1);
            extra.put("curr_page", Math.max(1, page));
            extra.put("size", tracks.size());
            extra.put("all_count", tracks.size());
            root.put("extra", extra);
            root.put("data", data);
            return root.toString();
        } catch (JSONException e) {
            return "{\"code\":1,\"rows\":0,\"pages\":1,\"data\":[]}";
        }
    }

    public static String buildSongsByIdsJson(String songIdsParam) {
        try {
            JSONObject root = new JSONObject();
            root.put("code", 1);
            root.put("message", "ok");
            JSONArray data = new JSONArray();
            if (!TextUtils.isEmpty(songIdsParam)) {
                String[] parts = songIdsParam.split(",");
                for (String p : parts) {
                    try {
                        long id = Long.parseLong(p.trim());
                        TrackInfo t = sTracksById.get(id);
                        if (t != null) {
                            data.put(toOnlineMediaItemJson(t));
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
            root.put("rows", data.length());
            root.put("pages", 1);
            JSONObject extra = new JSONObject();
            extra.put("all_page", 1);
            extra.put("curr_page", 1);
            extra.put("size", data.length());
            extra.put("all_count", data.length());
            root.put("extra", extra);
            root.put("data", data);
            return root.toString();
        } catch (JSONException e) {
            return "{\"code\":1,\"rows\":0,\"pages\":1,\"data\":[]}";
        }
    }

    public static JSONObject toOnlineMediaItemJson(TrackInfo t) throws JSONException {
        String streamUrl = LOCAL_STREAM_BASE + t.songId;
        JSONObject obj = new JSONObject();
        obj.put("song_id", t.songId);
        obj.put("singer_id", t.artistId);
        obj.put("song_name", t.songName);
        obj.put("singer_name", t.artistName);
        obj.put("album_name", t.albumName);
        obj.put("song_url", streamUrl);
        obj.put("pick_count", 1000);
        obj.put("vip", 0);
        obj.put("flag", 0);

        String dur = formatDuration(t.durationMs > 0 ? Math.min(t.durationMs, 30000L) : 30000L);
        JSONArray urls = new JSONArray();
        int[] bitrates = {64, 128, 256};
        String[] descs = {"流畅品质", "标准品质", "超高品质"};
        for (int i = 0; i < bitrates.length; i++) {
            JSONObject u = new JSONObject();
            u.put("bitrate", bitrates[i]);
            u.put("type", i + 1);
            u.put("duration", dur);
            u.put("size", "1.0M");
            u.put("url", streamUrl);
            u.put("format", "m4a");
            u.put("type_description", descs[i]);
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
            conn.setConnectTimeout(4000);
            conn.setReadTimeout(4000);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36");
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
