package com.sds.android.ttpod.ThirdParty;

import com.sds.android.sdk.lib.util.StringUtils;
import java.io.Serializable;

/* renamed from: com.sds.android.ttpod.ThirdParty.c */
/* loaded from: classes.dex */
public class ThirdPartyApp implements Serializable {

    /* renamed from: a */
    private String text;

    /* renamed from: b */
    private String text2;

    /* renamed from: c */
    private String text3;

    /* renamed from: d */
    private String text4;

    /* renamed from: e */
    private long timeMs;

    /* renamed from: f */
    private long timeMs2;

    /* renamed from: a */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: b */
    public String getText2() {
        return this.text2;
    }

    /* renamed from: c */
    public String getText3() {
        return this.text3;
    }

    /* renamed from: d */
    public String getText4() {
        return this.text4;
    }

    /* renamed from: e */
    public void performAction() {
        this.timeMs2 = System.currentTimeMillis();
    }

    /* renamed from: f */
    public long getTimeMs2() {
        return this.timeMs2;
    }

    /* renamed from: g */
    public boolean checkCondition() {
        return (StringUtils.isEmpty(this.text2) || StringUtils.isEmpty(this.text3) || StringUtils.isEmpty(this.text4)) ? false : true;
    }

    /* renamed from: h */
    public long getTimeMs() {
        return this.timeMs;
    }
}
