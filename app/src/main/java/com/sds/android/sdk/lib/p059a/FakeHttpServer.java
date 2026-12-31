package com.sds.android.sdk.lib.p059a;

import static org.nanohttpd.protocols.http.response.Response.newFixedLengthResponse;

import com.sds.android.sdk.lib.fakebuild.FakeFindSongModuleResult;
import com.sds.android.sdk.lib.fakebuild.FakeMusicRanksResult;
import com.sds.android.sdk.lib.fakebuild.FakeOnlineMusicCategoryResult;
import com.sds.android.sdk.lib.fakebuild.LocalAuthService;
import com.sds.android.sdk.lib.fakebuild.OnlineMusicBridge;
import com.sds.android.sdk.lib.util.JSONUtils;

import org.nanohttpd.protocols.http.IHTTPSession;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

import java.util.List;
import java.util.Map;

public class FakeHttpServer extends NanoHTTPD {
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
        } else if ("/channelsong".equals(uri) || "/radiosong".equals(uri)) {
            long tagId = parseLongParam(session, "tagid", 1L);
            long catId = tagId >= 3000 ? ((tagId - 3000) / 10) : tagId;
            if (catId <= 0) {
                catId = tagId >= 3000 ? (tagId - 3000) : 1L;
            }
            String kw = FakeOnlineMusicCategoryResult.getKeywordForCategoryId(catId);
            result = OnlineMusicBridge.buildOnlineMediaItemsJson(kw, parseIntParam(session, "page", 1), parseIntParam(session, "size", 25));
        } else if ("/v2/songs/search".equals(uri) || "/s/song_with_out".equals(uri) || "/v2/songs/singersearch".equals(uri)) {
            String q = getParam(session, "q", "周杰伦");
            result = OnlineMusicBridge.buildOnlineMediaItemsJson(q, parseIntParam(session, "page", 1), parseIntParam(session, "size", 25));
        } else if ("/recomm/module_detail".equals(uri)) {
            result = "{\"code\":1,\"message\":\"ok\",\"data\":{\"desc\":\"精选在线音乐合集\"}}";
        } else {
            result = "{\"code\":1,\"message\":\"ok\"}";
        }
        return newFixedLengthResponse(Status.OK, MIME_JSON, result);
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
