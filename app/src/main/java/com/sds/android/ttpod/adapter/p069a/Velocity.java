package com.sds.android.ttpod.adapter.p069a;

import java.text.NumberFormat;

/* renamed from: com.sds.android.ttpod.adapter.a.f */
/* loaded from: classes.dex */
public class Velocity {

    /* renamed from: a */
    private double amount;

    /* renamed from: b */
    private long timeMs;

    /* renamed from: c */
    private long timeMs2;

    /* renamed from: d */
    private double amount2 = 0.0d;

    public Velocity(long j) {
        this.timeMs = j;
    }

    /* renamed from: a */
    public String buildText(long j, long j2) {
        this.timeMs2 = j2 - this.timeMs;
        this.amount = j;
        if (this.timeMs2 != 0) {
            this.amount2 = (((this.amount / 1024.0d) / 1024.0d) / this.timeMs2) * 1000.0d;
        }
        return buildText2(this.amount2, 2);
    }

    /* renamed from: a */
    public String buildText3() {
        return buildText2(this.amount2, 2) + "MB/s";
    }

    public String toString() {
        return "transfer: " + this.amount + ", duaring: " + this.timeMs2 + ", speed: " + buildText3() + "MB/s";
    }

    /* renamed from: a */
    private String buildText2(double d, int i) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMaximumIntegerDigits(i);
        return numberInstance.format(d);
    }
}
