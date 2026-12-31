package com.sds.android.ttpod.widget.wheelview;

/* renamed from: com.sds.android.ttpod.widget.wheelview.a */
/* loaded from: classes.dex */
public class ItemsRange {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    public ItemsRange() {
        this(0, 0);
    }

    public ItemsRange(int i, int i2) {
        this.stateValue = i;
        this.stateValue2 = i2;
    }

    /* renamed from: a */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: b */
    public int computeValue() {
        return (getStateValue() + getStateValue2()) - 1;
    }

    /* renamed from: c */
    public int getStateValue2() {
        return this.stateValue2;
    }

    /* renamed from: a */
    public boolean checkCondition(int i) {
        return i >= getStateValue() && i <= computeValue();
    }
}
