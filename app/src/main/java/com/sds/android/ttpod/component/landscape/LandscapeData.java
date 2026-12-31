package com.sds.android.ttpod.component.landscape;

import android.content.Context;

/* renamed from: com.sds.android.ttpod.component.landscape.b */
/* loaded from: classes.dex */
public class LandscapeData {

    /* renamed from: a */
    private static float ratio;

    /* renamed from: b */
    private static int stateValue;

    /* renamed from: c */
    private static int stateValue2;

    /* renamed from: d */
    private static int stateValue3;

    /* renamed from: e */
    private static int stateValue4;

    /* renamed from: f */
    private static int stateValue5;

    /* renamed from: g */
    private static int stateValue6;

    /* renamed from: h */
    private static float ratio2;

    /* renamed from: i */
    private static float ratio3;

    /* renamed from: j */
    private static float ratio4;

    /* renamed from: a */
    public static void handleContext(Context context) {
        ratio = context.getResources().getDisplayMetrics().density;
        stateValue = context.getResources().getDisplayMetrics().widthPixels;
        stateValue2 = context.getResources().getDisplayMetrics().heightPixels;
        if ((Math.min(stateValue2, stateValue) / ratio) - 320.0f < 0.1f) {
            stateValue3 = 24;
            stateValue4 = 26;
            stateValue5 = 22;
            stateValue6 = 3;
            ratio2 = 0.12f;
            ratio3 = 0.45f;
            return;
        }
        stateValue3 = 26;
        stateValue4 = 30;
        stateValue5 = 24;
        stateValue6 = 5;
        ratio2 = 0.12f;
        ratio3 = 0.23f;
    }

    /* renamed from: a */
    public static float getRatio() {
        return ratio;
    }

    /* renamed from: b */
    public static int getStateValue() {
        return stateValue;
    }

    /* renamed from: c */
    public static int getStateValue2() {
        return stateValue2;
    }

    /* renamed from: d */
    public static int getStateValue3() {
        return stateValue3;
    }

    /* renamed from: e */
    public static int getStateValue4() {
        return stateValue4;
    }

    /* renamed from: f */
    public static int getStateValue5() {
        return stateValue5;
    }

    /* renamed from: g */
    public static int getStateValue6() {
        return stateValue6;
    }

    /* renamed from: h */
    public static float getRatio2() {
        return ratio2;
    }

    /* renamed from: i */
    public static float getRatio3() {
        return ratio3;
    }

    /* renamed from: a */
    public static void setRatio4(float f) {
        ratio4 = f;
    }

    /* renamed from: j */
    public static float getRatio4() {
        return ratio4;
    }
}
