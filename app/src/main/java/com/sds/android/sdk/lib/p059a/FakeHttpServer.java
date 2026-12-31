package com.sds.android.sdk.lib.p059a;

import static org.nanohttpd.protocols.http.response.Response.newFixedLengthResponse;

import android.content.Context;
import android.text.TextUtils;

import com.sds.android.sdk.lib.fakebuild.FakeFindSongModuleResult;
import com.sds.android.sdk.lib.fakebuild.FakeMusicRanksResult;
import com.sds.android.sdk.lib.fakebuild.FakeOnlineMusicCategoryResult;
import com.sds.android.sdk.lib.fakebuild.LocalAuthService;
import com.sds.android.sdk.lib.fakebuild.OnlineMusicBridge;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;

import org.nanohttpd.protocols.http.IHTTPSession;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class FakeHttpServer extends NanoHTTPD {
    private static final String TAG = "FakeHttpServer";
    private static final String MIME_JSON = "application/json; charset=utf-8";

    public FakeHttpServer() {
        super(18098);
    }

    @Override
    public Response handle(IHTTPSession session) {
        String uri = session.getUri();
        if (uri == null) {
            uri = "";
        }
        android.util.Log.i(TAG, "REQ: " + uri + " ?" + session.getQueryParameterString());
        if ("/stream".equals(uri)) {
            return handleAudioStream(session);
        }
        if (uri.startsWith("/ttus/media/")) {
            String fileName = uri.substring("/ttus/media/".length());
            File mediaFile = LocalAuthService.getInstance().getLocalMediaFile(fileName);
            if (mediaFile != null && mediaFile.exists()) {
                try {
                    return newFixedLengthResponse(Status.OK, "image/jpeg", new FileInputStream(mediaFile), mediaFile.length());
                } catch (Exception ignored) {
                }
            }
            return newFixedLengthResponse(Status.NOT_FOUND, "text/plain", "not found");
        }

        String result;
        if (uri.startsWith("/ttus/user")) {
            result = LocalAuthService.getInstance().handleUserRequest(session);
        } else if ("/third/login/qq".equals(uri)) {
            result = LocalAuthService.getInstance().handleThirdPartyLogin(session, "qq");
        } else if ("/third/login/sina".equals(uri)) {
            result = LocalAuthService.getInstance().handleThirdPartyLogin(session, "sina");
        } else if ("/ttpod".equals(uri)) {
            int id = parseIntParam(session, "id", 281);
            if (id == 281) {
                result = JSONUtils.toJson(new FakeMusicRanksResult().build());
            } else {
                String kw = FakeMusicRanksResult.getKeywordForRankId(id);
                result = OnlineMusicBridge.buildOnlineMediaItemsJson(kw, parseIntParam(session, "page", 1), parseIntParam(session, "size", 25));
            }
        } else if ("/rank/songs".equals(uri)) {
            int id = parseIntParam(session, "id", 1001);
            String kw = FakeMusicRanksResult.getKeywordForRankId(id);
            result = OnlineMusicBridge.buildOnlineMediaItemsJson(kw, parseIntParam(session, "page", 1), parseIntParam(session, "size", 25));
        } else if ("/recomm/recomm_modules".equals(uri)) {
            result = JSONUtils.toJson(new FakeFindSongModuleResult().build());
        } else if ("/module/category".equals(uri)) {
            result = JSONUtils.toJson(new FakeOnlineMusicCategoryResult().build());
        } else if ("/category/sub_category".equals(uri)) {
            long id = parseLongParam(session, "id", 1L);
            result = FakeOnlineMusicCategoryResult.buildSubCategoryJson(id);
        } else if ("/channellist".equals(uri)) {
            result = FakeFindSongModuleResult.buildChannelListJson();
        } else if ("/channelsong".equals(uri) || "/radiosong".equals(uri)) {
            long tagId = parseLongParam(session, "tagid", 1L);
            String kw = FakeFindSongModuleResult.getKeywordForId(tagId);
            if (TextUtils.isEmpty(kw)) {
                long catId = tagId >= 3000 ? ((tagId - 3000) / 10) : tagId;
                if (catId <= 0) {
                    catId = tagId >= 3000 ? (tagId - 3000) : 1L;
                }
                kw = FakeOnlineMusicCategoryResult.getKeywordForCategoryId(catId);
            }
            result = OnlineMusicBridge.buildOnlineMediaItemsJson(kw, parseIntParam(session, "page", 1), parseIntParam(session, "size", 25));
        } else if ("/v2/songs/search".equals(uri) || "/s/song_with_out".equals(uri) || "/v2/songs/singersearch".equals(uri)) {
            String q = getParam(session, "q", "周杰伦");
            result = OnlineMusicBridge.buildOnlineMediaItemsJson(q, parseIntParam(session, "page", 1), parseIntParam(session, "size", 25));
        } else if ("/v2/songs/download".equals(uri) || "/songs/downwhite".equals(uri)
                || "/songs/downone".equals(uri) || "/songs/downone_by_ip".equals(uri)) {
            String songIds = getParam(session, "song_id", "");
            result = OnlineMusicBridge.buildSongsByIdsJson(songIds);
        } else if ("/recomm/module_detail".equals(uri)) {
            result = "{\"code\":1,\"message\":\"ok\",\"data\":{\"desc\":\"精选在线音乐合集\"}}";
        } else {
            result = "{\"code\":1,\"message\":\"ok\"}";
        }
        return newFixedLengthResponse(Status.OK, MIME_JSON, result);
    }

    private Response handleAudioStream(IHTTPSession session) {
        long songId = parseLongParam(session, "id", -1L);
        OnlineMusicBridge.TrackInfo track = OnlineMusicBridge.getTrackById(songId);
        if (track == null || TextUtils.isEmpty(track.previewUrl)) {
            return newFixedLengthResponse(Status.NOT_FOUND, "text/plain", "track not found");
        }
        File cachedFile = getOrDownloadPreviewFile(songId, track.previewUrl);
        if (cachedFile == null || !cachedFile.exists() || cachedFile.length() == 0) {
            return newFixedLengthResponse(Status.INTERNAL_ERROR, "text/plain", "stream fetch failed");
        }
        try {
            long fileLen = cachedFile.length();
            String rangeHeader = session.getHeaders() != null ? session.getHeaders().get("range") : null;
            if (!TextUtils.isEmpty(rangeHeader) && rangeHeader.startsWith("bytes=")) {
                String rangeSpec = rangeHeader.substring("bytes=".length()).trim();
                int dash = rangeSpec.indexOf('-');
                long start = 0;
                long end = fileLen - 1;
                if (dash > 0) {
                    start = Long.parseLong(rangeSpec.substring(0, dash).trim());
                }
                if (dash >= 0 && dash + 1 < rangeSpec.length()) {
                    String endStr = rangeSpec.substring(dash + 1).trim();
                    if (!endStr.isEmpty()) {
                        end = Long.parseLong(endStr);
                    }
                }
                if (end >= fileLen) {
                    end = fileLen - 1;
                }
                if (start > end || start >= fileLen) {
                    return newFixedLengthResponse(Status.RANGE_NOT_SATISFIABLE, "text/plain", "");
                }
                long contentLen = (end - start) + 1;
                FileInputStream fis = new FileInputStream(cachedFile);
                long skipped = fis.skip(start);
                while (skipped < start) {
                    long s = fis.skip(start - skipped);
                    if (s <= 0) break;
                    skipped += s;
                }
                Response res = newFixedLengthResponse(Status.PARTIAL_CONTENT, "audio/mp4", fis, contentLen);
                res.addHeader("Accept-Ranges", "bytes");
                res.addHeader("Content-Range", "bytes " + start + "-" + end + "/" + fileLen);
                return res;
            }
            Response res = newFixedLengthResponse(Status.OK, "audio/mp4", new FileInputStream(cachedFile), fileLen);
            res.addHeader("Accept-Ranges", "bytes");
            return res;
        } catch (Exception e) {
            LogUtils.error(TAG, "handleAudioStream error: " + e.getMessage());
            return newFixedLengthResponse(Status.INTERNAL_ERROR, "text/plain", "stream error");
        }
    }

    private File getOrDownloadPreviewFile(long songId, String remoteUrl) {
        Context app = BaseApplication.getApplication();
        if (app == null) {
            return null;
        }
        File dir = new File(app.getCacheDir(), "audio_preview");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File target = new File(dir, songId + ".m4a");
        if (target.exists() && target.length() > 1024) {
            return target;
        }
        File tmp = new File(dir, songId + ".tmp");
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(remoteUrl).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(6000);
            conn.setReadTimeout(10000);
            conn.setInstanceFollowRedirects(true);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36");
            int code = conn.getResponseCode();
            if (code >= 200 && code < 300) {
                try (InputStream is = conn.getInputStream();
                     FileOutputStream fos = new FileOutputStream(tmp)) {
                    byte[] buf = new byte[16384];
                    int n;
                    while ((n = is.read(buf)) > 0) {
                        fos.write(buf, 0, n);
                    }
                    fos.flush();
                }
                if (tmp.exists() && tmp.length() > 1024) {
                    if (target.exists()) {
                        target.delete();
                    }
                    tmp.renameTo(target);
                    return target;
                }
            }
        } catch (Exception e) {
            LogUtils.error(TAG, "Failed to download preview audio: " + remoteUrl + " -> " + e.getMessage());
            if (tmp.exists()) {
                tmp.delete();
            }
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
        return null;
    }

    private static String getParam(IHTTPSession session, String key, String defaultVal) {
        Map<String, List<String>> params = session.getParameters();
        if (params != null && params.containsKey(key)) {
            List<String> vals = params.get(key);
            if (vals != null && !vals.isEmpty() && vals.get(0) != null) {
                return vals.get(0);
            }
        }
        return defaultVal;
    }

    private static int parseIntParam(IHTTPSession session, String key, int defaultVal) {
        try {
            return Integer.parseInt(getParam(session, key, String.valueOf(defaultVal)));
        } catch (Exception e) {
            return defaultVal;
        }
    }

    private static long parseLongParam(IHTTPSession session, String key, long defaultVal) {
        try {
            return Long.parseLong(getParam(session, key, String.valueOf(defaultVal)));
        } catch (Exception e) {
            return defaultVal;
        }
    }
}
