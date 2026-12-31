package com.sds.android.sdk.lib.p060b;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import java.util.HashMap;

public class PostRequestRest extends RequestRest {

    private String content;

    public PostRequestRest(String url, String content) {
        super(url);
        this.content = content;
    }

    @Override
    protected HttpRequest.Response doHttpRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params, HashMap<String, Object> extraFields) {
        return HttpRequest.doPostRequest(url, headers, this.content);
    }
}
