package com.sds.android.sdk.lib.p060b;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public abstract class RequestRest {

    private BaseResultRest result;

    private long age;

    private String hostname;

    private ResponsePreprocessor responsePreprocessor;

    private String finalUrl;

    private HashMap<String, Object> params = new HashMap<>();

    private HashMap<String, Object> extraFields = new HashMap<>();

    private HashMap<String, Object> headers = new HashMap<>();

    private ArrayList<Object> pathSegments = new ArrayList<>();

    private AsyncRequestTaskRest asyncRequestTaskRest = new AsyncRequestTaskRest();

    public interface ResponsePreprocessor {
        String preprocess(String responseBody);
    }

    protected abstract HttpRequest.Response doHttpRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params, HashMap<String, Object> extraFields);

    public RequestRest(String hostname) {
        this.hostname = hostname;
        clear();
    }

    protected String getHostname() {
        return this.hostname;
    }

    public RequestRest putParam(String key, Object value) {
        if (!isNullOrEmpty(value)) {
            this.params.put(key, value.toString());
            clear();
        }
        return this;
    }

    private boolean isNullOrEmpty(Object obj) {
        return obj == null || StringUtils.isEmpty(obj.toString());
    }

    public RequestRest putHeader(String key, Object value) {
        if (!isNullOrEmpty(value)) {
            this.headers.put(key, String.valueOf(value));
            clear();
        }
        return this;
    }

    public BaseResultRest execute() {
        LogUtils.info("Request", "in execute lookNetProblem");
        if (isCacheValid()) {
            return this.result;
        }
        this.finalUrl = getUrl();
        LogUtils.info("Request", "in execute lookNetProblem url=%s", this.finalUrl);
        return parseAndCacheResult(doHttpRequest(this.finalUrl, this.headers, this.params, this.extraFields));
    }

    protected boolean isCacheValid() {
        return this.result != null && System.currentTimeMillis() < this.age;
    }

    public void clear() {
        this.result = null;
        this.age = 0L;
    }

    protected String getUrl() {
        String baseUrl = getHostname();
        String path = StringUtils.arrayToString("/", this.pathSegments);
        if (!StringUtils.isEmpty(path)) {
            baseUrl = StringUtils.spliceStringAndArray("/", baseUrl, path);
        }
        LogUtils.debug("Request", baseUrl);
        return baseUrl;
    }

    protected BaseResultRest parseHttpResponse(HttpRequest.Response response) {
        if (response == null) {
            LogUtils.error("Request", "Http request result is null, stop parse.");
            return null;
        }
        BaseResultRest resultRest = new BaseResultRest();
        resultRest.setCode(response.getStatusCode());
        resultRest.setLocation(response.getHeader("Location"));
        try {
            try {
                String body = StringUtils.streamToString(response.getInputStream());
                LogUtils.debug("Request", "TEST: jsonString %s", body);
                if (this.responsePreprocessor != null) {
                    body = this.responsePreprocessor.preprocess(body);
                }
                resultRest.setContent(body);
                try {
                    response.getInputStream().close();
                    return resultRest;
                } catch (Exception e) {
                    e.printStackTrace();
                    return resultRest;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                try {
                    response.getInputStream().close();
                    return resultRest;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return resultRest;
                }
            }
        } catch (Throwable th) {
            try {
                response.getInputStream().close();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    private BaseResultRest parseAndCacheResult(HttpRequest.Response response) {
        BaseResultRest parsedResult = parseHttpResponse(response);
        if (parsedResult != null) {
            this.age = (parsedResult.getAge() - HttpRequest.Response.getAge()) + System.currentTimeMillis();
        } else {
            parsedResult = new BaseResultRest(-1, "无法连接到服务器");
        }
        this.result = parsedResult;
        return parsedResult;
    }

    public String toString() {
        String headerStr;
        String paramStr;
        String extraStr;
        String next = null;
        String next2 = null;
        String next3 = null;
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.headers.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next()).append(":").append(this.headers.get(next3)).append(" ");
        }
        headerStr = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = this.params.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next()).append(":").append(this.params.get(next2)).append(" ");
        }
        paramStr = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        Iterator<String> it3 = this.extraFields.keySet().iterator();
        while (it3.hasNext()) {
            sb3.append(it3.next()).append(":").append(this.extraFields.get(next)).append(" ");
        }
        extraStr = sb3.toString();
        String resultStr = "url: " + getUrl();
        if (!StringUtils.isEmpty(headerStr)) {
            resultStr = resultStr + " " + headerStr;
        }
        if (!StringUtils.isEmpty(paramStr)) {
            resultStr = resultStr + " " + paramStr;
        }
        if (!StringUtils.isEmpty(extraStr)) {
            return resultStr + " " + extraStr;
        }
        return resultStr;
    }
}
