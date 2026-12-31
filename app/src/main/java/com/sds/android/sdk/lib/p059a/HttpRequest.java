package com.sds.android.sdk.lib.p059a;

import android.util.Base64;


import com.sds.android.sdk.lib.p064d.OriginalByteArrayOutputStream;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.UrlUtils;
import com.sds.android.sdk.lib.util.ZIPUtils;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.impl.cookie.DateParseException;
import org.apache.http.impl.cookie.DateUtils;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpProtocolParams;

/* renamed from: com.sds.android.sdk.lib.a.a */
/* loaded from: classes.dex */
public class HttpRequest {

    /* renamed from: b */
    private static ThreadSafeClientConnManager threadSafeClientConnManager;

    /* renamed from: a */
    private static HttpClient httpClient = null;

    /* renamed from: c */
    private static boolean proxy = false;

    /* renamed from: d */
    private static String username = "";

    /* renamed from: e */
    private static String password = "";

    /* renamed from: f */
    private static String hostname = "";

    /* renamed from: g */
    private static int port = 8080;

    /* renamed from: h */
    private static boolean hasNetwork = false;

    /* renamed from: i */
    private static long contentLength = 0;

    /* renamed from: d */
    private static synchronized HttpClient getHttpClient() {
        HttpClient httpClient;
        synchronized (HttpRequest.class) {
            if (HttpRequest.httpClient == null) {
                HttpRequest.httpClient = initHttpClient();
            }
            if (isProxy()) {
                HttpRequest.httpClient.getParams().setParameter("http.route.default-proxy", new HttpHost(hostname, port));
                LogUtils.debug("HttpRequest", "set use proxy " + proxy);
            } else {
                HttpRequest.httpClient.getParams().removeParameter("http.route.default-proxy");
                LogUtils.debug("HttpRequest", "set remove proxy" + proxy);
            }
            httpClient = HttpRequest.httpClient;
        }
        return httpClient;
    }

    /* renamed from: a */
    public static void setData(String hostname, int port, String username, String password) {
        HttpRequest.hostname = hostname;
        HttpRequest.port = port;
        HttpRequest.username = username;
        HttpRequest.password = password;
    }

    /* renamed from: a */
    public static long getContentLength() {
        return contentLength;
    }

    /* renamed from: a */
    public static void setContentLength(long j) {
        contentLength = j;
    }

    /* renamed from: a */
    private static void addAuthorization(HttpRequestBase httpRequestBase) {
        httpRequestBase.addHeader(new BasicHeader("Authorization", "Basic " + Base64.encodeToString((username + ":" + password).getBytes(), 0).trim()));
    }

    /* renamed from: b */
    public static boolean isProxy() {
        return proxy;
    }

    /* renamed from: a */
    public static void setProxy(boolean proxy) {
        HttpRequest.proxy = proxy;
    }

    /* renamed from: b */
    public static void setHasNetwork(boolean hasNetwork) {
        HttpRequest.hasNetwork = hasNetwork;
    }

    /* renamed from: c */
    public static boolean hasNetwork() {
        return hasNetwork;
    }

    /* renamed from: e */
    private static HttpClient initHttpClient() {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        ConnManagerParams.setMaxTotalConnections(basicHttpParams, 100);
        ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRouteBean((int) 400));
        HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
        HttpProtocolParams.setContentCharset(basicHttpParams, "UTF-8");
        HttpProtocolParams.setUseExpectContinue(basicHttpParams, false);
        HttpProtocolParams.setUserAgent(basicHttpParams, "Mozilla/5.0 (Linux; U; Android 2.3.6; en-us; Nexus S Build/GRK39F) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 Mobile Safari/533.1");
        ConnManagerParams.setTimeout(basicHttpParams, (long) 6000);
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 6000);
        HttpConnectionParams.setSoTimeout(basicHttpParams, 6000);
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
        schemeRegistry.register(new Scheme("https", SSLSocketFactory.getSocketFactory(), 443));
        if (threadSafeClientConnManager == null) {
            threadSafeClientConnManager = new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry);
        }
        return new DefaultHttpClient(threadSafeClientConnManager, basicHttpParams);
    }

    public static Response doGetRequest(String url, HashMap<String, Object> headers, HashMap<String, Object> params) {
        LogUtils.debug("HttpRequest", "doGetRequest: " + url);
        return executeGetRequest(new HttpGet(UrlUtils.buildGetParamsUrl(url, params)), headers, params);
    }

    public static Response executeGetRequest(HttpGet httpGet, HashMap<String, Object> headers, HashMap<String, Object> params) {
        try {
            buildHeader((HttpRequestBase) httpGet, headers);
            Response response = createResultFromHttpResponse(getHttpClient().execute(httpGet), (HttpRequestBase) httpGet);
            closeIdleConnections();
            return response;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } catch (Throwable th) {
            LogUtils.error("HttpRequest", "doGetRequest exception:" + th.toString());
            th.printStackTrace();
            return null;
        }
    }

    private static void closeIdleConnections() {
        threadSafeClientConnManager.closeIdleConnections(30000L, TimeUnit.MILLISECONDS);
    }

    public static Response doPostRequest(String uri, HashMap<String, Object> headerMaps, HttpEntity httpEntity) {
        LogUtils.debug("HttpRequest", "doPostRequest: " + uri);
        try {
            HttpPost httpPost = new HttpPost(uri);
            httpPost.setEntity(httpEntity);
            String connection = (String) headerMaps.get("Connection");
            if (connection == null || !"close".equals(connection)) {
                headerMaps.put("Connection", "close");
            }
            buildHeader((HttpRequestBase) httpPost, headerMaps);
            Response response = createResultFromHttpResponse(getHttpClient().execute(httpPost), (HttpRequestBase) httpPost);
            closeIdleConnections();
            return response;
        } catch (Exception e) {
            LogUtils.error("HttpRequest", "doPostRequest exception: " + e.toString());
            e.printStackTrace();
            return null;
        }
    }

    public static Response doPostRequest(String uri, HashMap<String, Object> headers, HashMap<String, Object> params) {
        try {
            LogUtils.debug("HttpRequest", "doPostRequest Content: " + params.toString());
            return doPostRequest(uri, headers, buildFormEntity(params));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Response doPostRequest(String uri, HashMap<String, Object> headers, String content) {
        try {
            LogUtils.debug("HttpRequest", "doPostRequest Content: " + content);
            return doPostRequest(uri, headers, buildStringEntity(content, headers));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static HttpEntity buildFormEntity(HashMap<String, Object> params) throws Exception {
        ArrayList<BasicNameValuePair> nameValuePairs = new ArrayList<>();
        if (params != null && params.size() > 0) {
            for (String key : params.keySet()) {
                Object value = params.get(key);
                if (value != null) {
                    if (value.getClass().isArray() || (value instanceof Collection)) {
                        value = JSONUtils.build(value);
                    }
                    String valueStr = value.toString();
                    LogUtils.debug("HttpRequest", "POST:key=%s,value=%s", key, valueStr);
                    nameValuePairs.add(new BasicNameValuePair(key, valueStr));
                }
            }
        }
        return new UrlEncodedFormEntity(nameValuePairs, "UTF-8");
    }

    private static HttpEntity buildStringEntity(String content, Map<String, Object> headers) throws Exception {
        StringEntity stringEntity = new StringEntity(content, "UTF-8");
        if (!"not-gzip".equals(headers.get("Accept-Gzip")) && stringEntity.getContentLength() > 500) {
            OriginalByteArrayOutputStream compressed = ZIPUtils.gzipCompress(content);
            InputStreamEntity inputStreamEntity = new InputStreamEntity(new ByteArrayInputStream(compressed.getBuffer()), compressed.size());
            headers.put("Content-Encoding", "gzip");
            return inputStreamEntity;
        }
        return stringEntity;
    }

    /* renamed from: a */
    private static void buildHeader(HttpRequestBase httpRequestBase, HashMap<String, Object> hashMap) {
        httpRequestBase.addHeader(new BasicHeader("Accept-Encoding", "gzip"));
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                httpRequestBase.addHeader(new BasicHeader(str, String.valueOf(hashMap.get(str))));
            }
        }
        if (isProxy()) {
            addAuthorization(httpRequestBase);
        }
    }

    private static Response createResultFromHttpResponse(HttpResponse httpResponse, HttpRequestBase httpRequestBase) throws Exception {
        InputStream contentStream;
        LogUtils.info("HttpRequest", "in createResultFromHttpResponse lookNetProblem");
        Header[] allHeaders = httpResponse.getAllHeaders();
        HttpEntity entity = httpResponse.getEntity();
        Header contentEncoding = entity.getContentEncoding();
        String value = contentEncoding != null ? contentEncoding.getValue() : null;
        if ("gzip".equalsIgnoreCase(value) || "deflate".equalsIgnoreCase(value)) {
            LogUtils.debug("HttpRequest", "TEST: unzip GZip or Deflate stream... lookNetProblem");
            contentStream = ZIPUtils.gzipDecompress(entity.getContent());
        } else {
            LogUtils.info("HttpRequest", "createResultFromHttpResponse not zip format lookNetProblem");
            contentStream = entity.getContent();
        }
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        long contentLength = entity.getContentLength();
        LogUtils.info("HttpRequest", "createResultFromHttpResponse statusCode=%d lookNetProblem", Integer.valueOf(statusCode));
        Response response = new Response(statusCode, allHeaders, contentStream, (int) contentLength, httpRequestBase);
        LogUtils.info("HttpRequest", "createResultFromHttpResponse lookNetProblem isUseProxy=" + proxy + "  host=" + hostname + "  port=" + port);
        if (hasNetwork && contentLength > 0) {
            HttpRequest.contentLength += contentLength;
        }
        response.ranges = "bytes".equals(response.getHeader("Accept-Ranges"));
        Header contentType = entity.getContentType();
        response.contentType = contentType != null ? contentType.getValue() : null;
        response.contentEncoding = value;
        response.chunked = entity.isChunked();
        if (statusCode < 200 || statusCode >= 400) {
            String uri = httpRequestBase.getURI().toString();
            int indexOf = uri.indexOf('?');
            if (indexOf > 0) {
                uri = uri.substring(0, indexOf);
            }
            LogUtils.error("HttpRequest", "createResultFromHttpResponse lookNetProblem status=" + statusCode + " url=" + uri);
            notifyHttpRequestError(statusCode, uri);
        }
        LogUtils.info("HttpRequest", "createResultFromHttpResponse statusCode=%d exit function lookNetProblem", Integer.valueOf(statusCode));
        return response;
    }

    private static void notifyHttpRequestError(int statusCode, String url) {
        try {
            for (Method method : Class.forName(EnvironmentUtils.getAppPackageName() + ".HttpRequestErrorHook").getMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 2 && parameterTypes[0] == Integer.TYPE && parameterTypes[1] == String.class) {
                    method.invoke(null, Integer.valueOf(statusCode), url);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* compiled from: HttpRequest.java */
    /* renamed from: com.sds.android.sdk.lib.a.a$a */
    /* loaded from: classes.dex */
    public static final class Response {

        /* renamed from: j */
        private static long age = 0;

        /* renamed from: k */
        private static long date = 0;

        /* renamed from: a */
        private int statusCode;

        /* renamed from: b */
        private Header[] headers;

        /* renamed from: c */
        private InputStream inputStream;

        /* renamed from: d */
        private int contentLength;

        /* renamed from: e */
        private HttpRequestBase httpRequestBase;

        /* renamed from: f */
        private String contentType;

        /* renamed from: g */
        private String contentEncoding;

        /* renamed from: h */
        private boolean ranges;

        /* renamed from: i */
        private boolean chunked;

        /* renamed from: a */
        public static long getAge() {
            return age;
        }

        /* renamed from: b */
        public static long getDate() {
            return date;
        }

        public Response(int i, Header[] headerArr, InputStream inputStream, int i2, HttpRequestBase httpRequestBase) {
            this.statusCode = i;
            this.headers = headerArr;
            this.inputStream = inputStream;
            this.contentLength = i2;
            this.httpRequestBase = httpRequestBase;
            age = initAge();
            date = initDate();
        }

        /* renamed from: c */
        public int getStatusCode() {
            return this.statusCode;
        }

        /* renamed from: d */
        public Header[] getHeaders() {
            return this.headers;
        }

        /* renamed from: a */
        public String getHeader(String str) {
            Header[] headerArr;
            if (this.headers != null && this.headers.length > 0) {
                for (Header header : this.headers) {
                    if (header.getName().equals(str)) {
                        return header.getValue();
                    }
                }
            }
            return null;
        }

        /* renamed from: e */
        public InputStream getInputStream() {
            return this.inputStream;
        }

        /* renamed from: f */
        public int getContentLength() {
            return this.contentLength;
        }

        /* renamed from: g */
        public void close() {
            if (this.inputStream != null) {
                try {
                    this.httpRequestBase.abort();
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    this.inputStream = null;
                    this.httpRequestBase = null;
                }
            }
        }

        private long initAge() {
            long ageValue = 0;
            Header[] headers = getHeaders();
            if (headers != null) {
                for (Header header : headers) {
                    if ("age".equals(header.getName())) {
                        try {
                            ageValue = Long.parseLong(header.getValue());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            return ageValue;
        }

        /* renamed from: i */
        private long initDate() {
            Header[] headers = getHeaders();
            int length = headers.length;
            int i = 0;
            while (i < length) {
                Header header = headers[i];
                if (header == null || !"Date".equals(header.getName())) {
                    i++;
                } else {
                    try {
                        return TimeUnit.MILLISECONDS.toSeconds(DateUtils.parseDate(header.getValue()).getTime());
                    } catch (DateParseException e) {
                        e.printStackTrace();
                        return 0L;
                    }
                }
            }
            return 0;
        }
    }
}
