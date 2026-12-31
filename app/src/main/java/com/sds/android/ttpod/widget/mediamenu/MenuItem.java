package com.sds.android.ttpod.widget.mediamenu;

/* renamed from: com.sds.android.ttpod.widget.mediamenu.a */
/* loaded from: classes.dex */
public class MenuItem {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    /* renamed from: c */
    private int stateValue3;

    /* renamed from: d */
    private int stateValue4;

    public MenuItem(int i, int i2, int i3) {
        this.stateValue2 = i;
        this.stateValue = i2;
        this.stateValue3 = 0;
        this.stateValue4 = i3;
    }

    public MenuItem(int i, int i2, int i3, int i4) {
        this.stateValue2 = i;
        this.stateValue = i2;
        this.stateValue3 = i3;
        this.stateValue4 = i4;
    }

    /* renamed from: a */
    public int getStateValue2() {
        return this.stateValue2;
    }

    /* renamed from: b */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: c */
    public int getStateValue3() {
        return this.stateValue3;
    }

    /* renamed from: d */
    public int getStateValue4() {
        return this.stateValue4;
    }
}
