package com.sds.android.ttpod.component.p085b;

import android.text.TextUtils;

/* renamed from: com.sds.android.ttpod.component.b.b */
/* loaded from: classes.dex */
public class AudioEffectItem {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private String text;

    /* renamed from: c */
    private String text2;

    public AudioEffectItem(int i, String str, String str2) {
        this.stateValue = i;
        this.text = str;
        this.text2 = str2;
        if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            this.text2 = str;
        }
    }

    /* renamed from: a */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: b */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: c */
    public String getText2() {
        return this.text2;
    }
}
