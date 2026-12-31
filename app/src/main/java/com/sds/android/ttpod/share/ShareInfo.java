package com.sds.android.ttpod.share;

import java.io.Serializable;

/* renamed from: com.sds.android.ttpod.share.d */
/* loaded from: classes.dex */
public class ShareInfo implements Serializable {

    /* renamed from: a */
    private String text;

    /* renamed from: b */
    private String text2;

    /* renamed from: c */
    private String text3;

    /* renamed from: d */
    private String text4;

    /* renamed from: e */
    private String text5;

    /* renamed from: f */
    private Long fieldVal;

    /* renamed from: g */
    private long timeMs;

    /* renamed from: h */
    private boolean isEnabled;

    /* renamed from: i */
    private String text6;

    /* renamed from: j */
    private String text7;

    /* renamed from: k */
    private boolean isEnabled2;

    /* renamed from: l */
    private String text8;

    /* renamed from: m */
    private boolean isEnabled3;

    /* renamed from: n */
    private String text9;

    /* renamed from: o */
    private String text10;

    /* renamed from: p */
    private long timeMs2;

    /* renamed from: q */
    private long timeMs3;

    public ShareInfo() {
        this.text = "";
        this.text2 = "";
        this.text3 = "";
        this.text4 = "";
        this.text5 = "";
        this.fieldVal = 0L;
        this.timeMs = 0L;
        this.text6 = "";
        this.text7 = "";
        this.text8 = "";
        this.text9 = "";
        this.text10 = "";
    }

    public ShareInfo(String str, String str2, Long l) {
        this.text = "";
        this.text2 = "";
        this.text3 = "";
        this.text4 = "";
        this.text5 = "";
        this.fieldVal = 0L;
        this.timeMs = 0L;
        this.text6 = "";
        this.text7 = "";
        this.text8 = "";
        this.text9 = "";
        this.text10 = "";
        this.text4 = str;
        this.text5 = str2;
        this.isEnabled2 = true;
        handleLong(l);
    }

    /* renamed from: a */
    public String getText8() {
        return this.text8;
    }

    /* renamed from: a */
    public void setText8(String str) {
        this.text8 = str;
    }

    /* renamed from: b */
    public boolean isEnabled2() {
        return this.isEnabled2;
    }

    /* renamed from: a */
    public void setIsEnabled2(boolean z) {
        this.isEnabled2 = z;
    }

    /* renamed from: c */
    public String getText2() {
        return this.text2;
    }

    /* renamed from: b */
    public void setText2(String str) {
        this.text2 = str;
    }

    /* renamed from: d */
    public String buildText() {
        return this.text == null ? "" : this.text;
    }

    /* renamed from: c */
    public void setTextValue(String str) {
        this.text = str;
    }

    /* renamed from: e */
    public String getText3() {
        return this.text3;
    }

    /* renamed from: d */
    public void setText3(String str) {
        this.text3 = str;
    }

    /* renamed from: f */
    public String getText4() {
        return this.text4;
    }

    /* renamed from: e */
    public void setText4(String str) {
        this.text4 = str;
    }

    /* renamed from: g */
    public String getText5() {
        return this.text5;
    }

    /* renamed from: h */
    public Long getFieldVal() {
        return this.fieldVal;
    }

    /* renamed from: a */
    public void handleLong(Long l) {
        if (l == null) {
            this.fieldVal = 0L;
        } else {
            this.fieldVal = l;
        }
    }

    /* renamed from: i */
    public long getTimeMs() {
        return this.timeMs;
    }

    /* renamed from: a */
    public void setTimeMs(long j) {
        this.timeMs = j;
    }

    /* renamed from: j */
    public boolean isEnabledState() {
        return this.isEnabled;
    }

    /* renamed from: b */
    public void setIsEnabled(boolean z) {
        this.isEnabled = z;
    }

    /* renamed from: k */
    public String getText6() {
        return this.text6;
    }

    /* renamed from: f */
    public void setText6(String str) {
        this.text6 = str;
    }

    /* renamed from: l */
    public String getText7() {
        return this.text7;
    }

    /* renamed from: g */
    public void setText7(String str) {
        this.text7 = str;
    }

    /* renamed from: m */
    public long getTimeMs3() {
        return this.timeMs3;
    }

    /* renamed from: b */
    public void setTimeMs3(long j) {
        this.timeMs3 = j;
    }

    /* renamed from: n */
    public long getTimeMs2() {
        return this.timeMs2;
    }

    /* renamed from: c */
    public void setTimeMs2(long j) {
        this.timeMs2 = j;
    }

    /* renamed from: o */
    public String getText9() {
        return this.text9;
    }

    /* renamed from: h */
    public void setText9(String str) {
        this.text9 = str;
    }

    /* renamed from: i */
    public void setText10(String str) {
        this.text10 = str;
    }

    /* renamed from: p */
    public boolean isEnabled3() {
        return this.isEnabled3;
    }

    /* renamed from: c */
    public void setIsEnabled3(boolean z) {
        this.isEnabled3 = z;
    }

    public String toString() {
        return "ShareInfo{mImageUrl='" + this.text + "', mMessage='" + this.text3 + "'}";
    }
}
