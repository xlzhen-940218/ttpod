package com.sds.android.sdk.lib.request;

import com.sds.android.sdk.lib.p059a.HttpRequest;

import java.util.HashMap;

public class PostContentRequest<R extends BaseResult> extends Request<R> {

    private String content;

    public PostContentRequest(Class<R> resultClass, String url, String content) {
        super(resultClass, url);
        this.content = content;
    }

    @Override
    protected HttpRequest.Response doHttpRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params, HashMap<String, Object> jsonFields) {
        return HttpRequest.doPostRequest(url, headers, this.content);
    }
}
