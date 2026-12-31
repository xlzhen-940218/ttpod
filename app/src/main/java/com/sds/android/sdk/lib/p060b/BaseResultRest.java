package com.sds.android.sdk.lib.p060b;

import java.io.Serializable;

public class BaseResultRest<T> implements Serializable {

    private String location = null;

    private int code;

    private String content;

    private int age;

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String toString() {
        return getClass().getSimpleName() + "{mCode=" + this.code + ", mContent='" + this.content + "'}";
    }

    public BaseResultRest() {
    }

    public BaseResultRest(int code, String content) {
        this.code = code;
        this.content = content;
    }

    public int getCode() {
        return this.code;
    }

    public boolean isConnected() {
        return isConnected(this.code);
    }

    protected boolean isConnected(int code) {
        return this.code == 200;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getContent() {
        return this.content == null ? "" : this.content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getAge() {
        return this.age;
    }
}
