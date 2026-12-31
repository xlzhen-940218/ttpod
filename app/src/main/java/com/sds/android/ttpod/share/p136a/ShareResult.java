package com.sds.android.ttpod.share.p136a;

/* renamed from: com.sds.android.ttpod.share.a.h */
/* loaded from: classes.dex */
public class ShareResult {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private String text;

    public ShareResult() {
        this.stateValue = 0;
        this.text = "";
    }

    public ShareResult(int i, String str) {
        this.stateValue = i;
        this.text = str;
    }

    /* renamed from: a */
    public boolean checkCondition() {
        return this.stateValue == 1;
    }

    /* renamed from: a */
    public void setStateValue(int i) {
        this.stateValue = i;
    }

    /* renamed from: b */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: a */
    public void setTextValue(String str) {
        this.text = str;
    }
}
