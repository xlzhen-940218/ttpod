package com.sds.android.sdk.lib.request;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;

import java.util.HashMap;

public class PostMethodRequestV2<R extends BaseResult> extends PostMethodRequest<R> {
    public PostMethodRequestV2(Class<R> resultClass, String url, String method) {
        super(resultClass, url, method);
    }

    public PostMethodRequestV2(Class<R> resultClass, String url) {
        super(resultClass, url);
    }

    @Override
    protected HttpRequest.Response doHttpRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params, HashMap<String, Object> jsonFields) {
        try {
            return HttpRequest.doPostRequest(url, headers, params);
        } catch (Exception e) {
            LogUtils.error("PostMethodRequestV2", "%s create arguments error, cause by %s", e.getMessage());
            return null;
        }
    }

    @Override
    public String buildUrl() {
        String method = getMethod();
        String baseUrl = super.buildUrl();
        if (!StringUtils.isEmpty(method)) {
            return StringUtils.spliceStringAndArray("/", baseUrl, method);
        }
        return baseUrl;
    }
}
