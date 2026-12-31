package com.sds.android.cloudapi.ttpod.api;


import com.sds.android.cloudapi.ttpod.data.FeedbackItem;

import com.sds.android.sdk.lib.p060b.BaseResultRest;
import com.sds.android.sdk.lib.p060b.GetRequestRest;
import com.sds.android.sdk.lib.p060b.PostRequestRest;
import com.sds.android.sdk.lib.p060b.RequestRest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;


import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.sds.android.cloudapi.ttpod.a.g */
/* loaded from: classes.dex */
public class FeedbackAPI {

    /* renamed from: a */
    private static final String TAG = FeedbackAPI.class.getSimpleName();

    /* renamed from: b */
    private static final String THREADS_URL = "http://api.feedback.ttpod.cn/feedback/feedback/" + getEncodedUtdid() + "/threads";

    /* renamed from: c */
    private static final JSONObject BASE_PARAMS = buildBaseParams();

    /* renamed from: a */
    public static RequestRest createFeedbackThread(String str, String str2, String str3) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("ip", str2);
        hashMap.put("proposalContent", str);
        if (!StringUtils.isEmpty(str3)) {
            hashMap.put("contactWay", str3);
        }
        PostRequestRest postRequestRest = new PostRequestRest(THREADS_URL, buildThreadPayload(hashMap));
        postRequestRest.putHeader("Content-Type", "application/json");
        return postRequestRest;
    }

    /* renamed from: a */
    public static RequestRest getFeedbackThreads(Long l, String str) {
        GetRequestRest getRequestRest = new GetRequestRest(THREADS_URL);
        if (l != null) {
            getRequestRest.putParam("after", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(new Date(l.longValue())));
        }
        if (!StringUtils.isEmpty(str)) {
            getRequestRest.putParam("status", str);
        }
        return getRequestRest;
    }

    /* renamed from: a */
    public static RequestRest getFeedbackThreadsBySource(Long l) {
        GetRequestRest getRequestRest = new GetRequestRest(THREADS_URL);
        getRequestRest.putParam("after", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(new Date(l.longValue())));
        getRequestRest.putParam("source", 1);
        return getRequestRest;
    }

    /* renamed from: a */
    public static FeedbackItem getFeedbackThread(String str) {
        BaseResultRest execute = new GetRequestRest(THREADS_URL + "/" + str).execute();
        if (!execute.isConnected()) {
            return null;
        }
        return (FeedbackItem) JSONUtils.fromJson(execute.getContent(),  FeedbackItem.class);
    }

    /* renamed from: a */
    public static RequestRest getThreadMessages(String str, Long l, String str2) {
        GetRequestRest getRequestRest = new GetRequestRest(getThreadMessagesUrl(str));
        if (l != null) {
            getRequestRest.putParam("after", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(new Date(l.longValue())));
        }
        if (!StringUtils.isEmpty(str2)) {
            getRequestRest.putParam("isRead", str2);
        }
        return getRequestRest;
    }

    /* renamed from: b */
    public static RequestRest sendThreadMessage(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", str2);
            jSONObject.put("content", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        PostRequestRest postRequestRest = new PostRequestRest(getThreadMessagesUrl(str), jSONObject.toString());
        postRequestRest.putHeader("Content-Type", "application/json");
        return postRequestRest;
    }

    /* renamed from: a */
    private static JSONObject buildBaseParams() {
        HashMap<String, Object> uuidMaps = EnvironmentUtils.UUIDConfig.getUuidMaps();
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : uuidMaps.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static String buildThreadPayload(Map<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(BASE_PARAMS.toString());
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static String getThreadMessagesUrl(String str) {
        return THREADS_URL + "/" + str + "/" + "messages";
    }

    /* renamed from: b */
    private static String getEncodedUtdid() {
        String utdid = EnvironmentUtils.UUIDConfig.getUtdid();
        if (StringUtils.isEmpty(utdid)) {
            return null;
        }
        try {
            return URLEncoder.encode(utdid, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return utdid;
        }
    }
}
