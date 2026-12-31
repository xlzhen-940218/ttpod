package com.sds.android.sdk.core.p058b;

import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.PostMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class ExceptionReportAPI {
    public static Request<BaseResult> createReportRequest(HashMap<String, Object> params) {
        try {
            return new PostMethodRequest(BaseResult.class, "http://feedback.ttpod.itlily.com/bug", "bug").putPart("json_bug", toJsonObject(params).toString());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static JSONObject toJsonObject(HashMap<String, Object> params) throws JSONException {
        JSONObject jsonObject = new JSONObject();
        if (params.size() > 0) {
            for (String key : params.keySet()) {
                jsonObject.put(key, params.get(key));
            }
        }
        return jsonObject;
    }
}
