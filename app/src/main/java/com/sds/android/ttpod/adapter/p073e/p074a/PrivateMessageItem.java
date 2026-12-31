package com.sds.android.ttpod.adapter.p073e.p074a;

import com.sds.android.cloudapi.ttpod.data.TTPodUser;

/* renamed from: com.sds.android.ttpod.adapter.e.a.e */
/* loaded from: classes.dex */
public class PrivateMessageItem {

    /* renamed from: a */
    private TTPodUser ttPodUser;

    /* renamed from: b */
    private long timeMs;

    /* renamed from: c */
    private String text;

    /* renamed from: d */
    private int stateValue;

    /* renamed from: e */
    private String text2;

    public PrivateMessageItem(TTPodUser tTPodUser, String str, long j, String str2, int i) {
        this.ttPodUser = tTPodUser;
        this.timeMs = j;
        this.text = str2;
        this.stateValue = i;
        this.text2 = str;
    }

    /* renamed from: a */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: b */
    public long getTimeMs() {
        return this.timeMs;
    }

    /* renamed from: c */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: d */
    public String getText2() {
        return this.text2;
    }

    /* renamed from: e */
    public TTPodUser getTtPodUser() {
        return this.ttPodUser;
    }
}
