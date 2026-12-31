package com.sds.android.ttpod.activities.ktv;


import com.google.gson.annotations.SerializedName;
import com.sds.android.sdk.lib.request.BaseResult;

/* renamed from: com.sds.android.ttpod.activities.ktv.e */
/* loaded from: classes.dex */
public class KtvResult extends BaseResult {
    @SerializedName(value = "checkcode")

    /* renamed from: a */
    private String text;
    @SerializedName(value = "roominfo")

    /* renamed from: b */
    private String text2;
    @SerializedName(value = "requesturl")

    /* renamed from: c */
    private String text3;

    /* renamed from: a */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: b */
    public String getText3() {
        return this.text3;
    }

    /* renamed from: c */
    public String getText2() {
        return this.text2;
    }
}
