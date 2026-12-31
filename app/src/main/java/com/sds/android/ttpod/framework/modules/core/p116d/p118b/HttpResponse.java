package com.sds.android.ttpod.framework.modules.core.p116d.p118b;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Properties;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.b.a */
/* loaded from: classes.dex */
class HttpResponse {

    /* renamed from: a */
    private String text;

    /* renamed from: b */
    private String text2;

    /* renamed from: c */
    private InputStream inputStream;

    /* renamed from: d */
    private Properties properties;

    public HttpResponse() {
        this.properties = new Properties();
        this.text = "200 OK";
    }

    public HttpResponse(String str, String str2, InputStream inputStream) {
        this.properties = new Properties();
        this.text = str;
        this.text2 = str2;
        this.inputStream = inputStream;
    }

    public HttpResponse(String str, String str2, String str3) {
        this.properties = new Properties();
        this.text = str;
        this.text2 = str2;
        try {
            this.inputStream = new ByteArrayInputStream(str3.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void addHeader(String str, String str2) {
        this.properties.put(str, str2);
    }

    /* renamed from: a */
    public String getStatus() {
        return this.text;
    }

    /* renamed from: b */
    public String getMimeType() {
        return this.text2;
    }

    /* renamed from: c */
    public InputStream getData() {
        return this.inputStream;
    }

    /* renamed from: d */
    public Properties getHeaders() {
        return this.properties;
    }
}
