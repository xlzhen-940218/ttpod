package com.sds.android.sdk.lib.request;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class Request<R extends BaseResult> {

    private Class<R> resultModel;

    private Class<?> resultHookClass;

    private R result;

    private long requestTime;

    private HashMap<String, Object> paramsMaps = new HashMap<>();

    private HashMap<String, Object> jsonFields = new HashMap<>();

    private HashMap<String, Object> headers = new HashMap<>();

    private ArrayList<Object> pathSegments = new ArrayList<>();

    private String url;

    private AsyncRequestTask asyncRequestTask;

    private ResponsePreprocessor responsePreprocessor;

    private String uri;

    public interface ResponsePreprocessor {
        String preprocess(String responseBody);
    }

    protected abstract HttpRequest.Response doHttpRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params, HashMap<String, Object> jsonFields);

    public Request<R> setResultHookClass(Class<?> cls) {
        this.resultHookClass = cls;
        return this;
    }

    protected Class<?> getResultHookClass() {
        return this.resultHookClass;
    }

    public Request(Class<R> resultClass, String url) {
        if (!BaseResult.class.isAssignableFrom(resultClass)) {
            throw new IllegalArgumentException("resultClass must be subClass of BaseResult!");
        }
        this.resultModel = resultClass;
        this.asyncRequestTask = new AsyncRequestTask();
        this.url = url;
        clear();
    }

    public void setResponsePreprocessor(ResponsePreprocessor preprocessor) {
        this.responsePreprocessor = preprocessor;
    }

    protected String getUrl() {
        return this.url;
    }

    public Request<R> putParams(Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            putParams(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public Request<R> putParams(String key, Object value) {
        if (!isNull(value)) {
            this.paramsMaps.put(key, value.toString());
            clear();
        }
        return this;
    }

    public Request<R> putJsonField(String key, Object value) {
        this.jsonFields.put(key, value);
        return this;
    }

    public Request<R> addPathSegment(Object segment) {
        if (!isNull(segment)) {
            if (segment.getClass().isArray() || (segment instanceof Collection)) {
                segment = StringUtils.spliceStringAndArray("_", segment);
            }
            this.pathSegments.add(segment);
            clear();
        }
        return this;
    }

    private boolean isNull(Object obj) {
        return obj == null || StringUtils.isEmpty(obj.toString());
    }

    public Request<R> putHeader(String key, Object value) {
        if (!isNull(value)) {
            this.headers.put(key, String.valueOf(value));
            clear();
        }
        return this;
    }

    public String getFinalUri() {
        return this.uri;
    }

    public R execute() {
        LogUtils.info("Request", "in execute lookNetProblem");
        if (checkResultAndRequestTime()) {
            return this.result;
        }
        this.uri = buildUrl();
        LogUtils.info("Request", "in execute lookNetProblem url=%s", this.uri);
        return parseResponse(doHttpRequest(this.uri + (this.uri.indexOf("?") == -1 ? "?" : "&") + "utdid=" + EnvironmentUtils.UUIDConfig.getUtdid(), this.headers, this.paramsMaps, this.jsonFields));
    }

    public void executeAsync(RequestCallback<R> requestCallback) {
        this.asyncRequestTask.execute(this, requestCallback, new Object[0]);
    }

    protected boolean checkResultAndRequestTime() {
        return this.result != null && System.currentTimeMillis() < this.requestTime;
    }

    public void clear() {
        this.result = null;
        this.requestTime = 0L;
    }

    public String buildUrl() {
        String baseUrl = getUrl();
        String path = StringUtils.arrayToString("/", this.pathSegments);
        if (!StringUtils.isEmpty(path)) {
            baseUrl = StringUtils.spliceStringAndArray("/", baseUrl, path);
        }
        LogUtils.debug("Request", baseUrl);
        return baseUrl;
    }

    protected R getResult(HttpRequest.Response response) {
        if (response == null) {
            LogUtils.error("Request", "Http request result is null, stop parse.");
            return null;
        }
        try {
            try {
                String jsonString = StringUtils.streamToString(response.getInputStream());
                LogUtils.debug("Request", "TEST: jsonString %s", jsonString);
                if (this.responsePreprocessor != null) {
                    jsonString = this.responsePreprocessor.preprocess(jsonString);
                }
                R parsed = (R) JSONUtils.fromJson(jsonString, this.resultModel);
                try {
                    response.getInputStream().close();
                    return parsed;
                } catch (Exception e) {
                    e.printStackTrace();
                    return parsed;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        } finally {
            try {
                response.getInputStream().close();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public R newResultInstance() {
        R instance;
        try {
            instance = this.resultModel.newInstance();
        } catch (IllegalAccessException | InstantiationException e) {
            e.printStackTrace();
            instance = null;
        }
        if (instance == null) {
            LogUtils.error("Request", "return null, this should not happen.");
        }
        return instance;
    }

    private R parseResponse(HttpRequest.Response response) {
        R parsedResult = getResult(response);
        if (parsedResult != null) {
            this.requestTime = (parsedResult.getTTL() - HttpRequest.Response.getAge()) + System.currentTimeMillis();
        } else {
            parsedResult = newResultInstance();
            if (response == null) {
                parsedResult.setCode(-1);
                parsedResult.setMessage("无法连接到服务器");
            } else {
                parsedResult.setCode(-2);
                parsedResult.setMessage(String.format("无法解析数据，HTTP返回代码%d", Integer.valueOf(response.getStatusCode())));
            }
        }
        this.result = parsedResult;
        return parsedResult;
    }

    public String toString() {
        String headerStr;
        String paramStr;
        String jsonFieldStr;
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
        Iterator<String> it2 = this.paramsMaps.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next()).append(":").append(this.paramsMaps.get(next2)).append(" ");
        }
        paramStr = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        Iterator<String> it3 = this.jsonFields.keySet().iterator();
        while (it3.hasNext()) {
            sb3.append(it3.next()).append(":").append(this.jsonFields.get(next)).append(" ");
        }
        jsonFieldStr = sb3.toString();
        String resultStr = "url: " + buildUrl();
        if (!StringUtils.isEmpty(headerStr)) {
            resultStr = resultStr + " " + headerStr;
        }
        if (!StringUtils.isEmpty(paramStr)) {
            resultStr = resultStr + " " + paramStr;
        }
        if (!StringUtils.isEmpty(jsonFieldStr)) {
            return resultStr + " " + jsonFieldStr;
        }
        return resultStr;
    }
}
