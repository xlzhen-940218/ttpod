package com.sds.android.sdk.lib.request;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.LogUtils;
import java.io.File;
import java.nio.charset.Charset;
import java.util.HashMap;

import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.entity.mime.content.StringBody;
import org.json.JSONException;
import org.json.JSONObject;


public class PostMethodRequest<R extends BaseResult> extends MethodRequest<R> {

    private HashMap<String, Object> multipartParts;

    public PostMethodRequest(Class<R> resultClass, String url, String method) {
        super(resultClass, url, method);
        this.multipartParts = new HashMap<>();
    }

    public PostMethodRequest(Class<R> resultClass, String url) {
        super(resultClass, url, null);
        this.multipartParts = new HashMap<>();
    }

    public PostMethodRequest<R> putFilePart(String key, File file) {
        this.multipartParts.put(key, file);
        clear();
        return this;
    }

    public PostMethodRequest<R> putPart(String key, Object value) {
        this.multipartParts.put(key, value);
        clear();
        return this;
    }

    @Override
    protected HttpRequest.Response doHttpRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params, HashMap<String, Object> jsonFields) {
        try {
            String jsonBody = buildJsonBody(params, jsonFields);
            LogUtils.debug("MethodRequest", "post url: %s", url);
            LogUtils.debug("MethodRequest", "post argument: %s", jsonBody);
            if (this.multipartParts.size() > 0) {
                Charset utf8 = Charset.forName("UTF-8");
                MultipartEntity multipartEntity = new MultipartEntity();
                multipartEntity.addPart("json_data", new StringBody(jsonBody, utf8));
                for (String key : this.multipartParts.keySet()) {
                    Object value = this.multipartParts.get(key);
                    if (value instanceof File) {
                        multipartEntity.addPart(key, new FileBody((File) value));
                    } else {
                        multipartEntity.addPart(key, new StringBody(value.toString(), utf8));
                    }
                }
                return HttpRequest.doPostRequest(url, headers, multipartEntity);
            }
            return HttpRequest.doPostRequest(url, headers, jsonBody);
        } catch (Exception e) {
            LogUtils.error("MethodRequest", "%s create arguments error, cause by %s", e.getMessage());
            return null;
        }
    }

    protected String buildJsonBody(HashMap<String, Object> params, HashMap<String, Object> jsonFields) throws JSONException {
        JSONObject jsonObject = new JSONObject();
        appendMethod(jsonObject);
        appendJsonFields(jsonObject, jsonFields);
        appendArgs(jsonObject, params);
        return jsonObject.toString();
    }

    private void appendJsonFields(JSONObject jsonObject, HashMap<String, Object> jsonFields) throws JSONException {
        if (jsonFields != null && jsonFields.size() > 0) {
            for (String key : jsonFields.keySet()) {
                jsonObject.put(key, jsonFields.get(key));
            }
        }
    }

    protected void appendMethod(JSONObject jsonObject) throws JSONException {
        jsonObject.put("method", getMethod());
    }

    protected void appendArgs(JSONObject jsonObject, HashMap<String, Object> params) throws JSONException {
        if (params.size() > 0) {
            JSONObject argsObject = new JSONObject();
            for (String key : params.keySet()) {
                argsObject.put(key, params.get(key));
            }
            jsonObject.put("args", argsObject);
        }
    }
}
