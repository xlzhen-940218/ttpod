package com.sds.android.ttpod.framework.modules.core.p116d.p117a;

import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.a.a */
/* loaded from: classes.dex */
public class CDRWinSheetEntry {

    /* renamed from: b */
    private String text;

    /* renamed from: c */
    private String text2;

    /* renamed from: d */
    private int stateValue;

    /* renamed from: e */
    private int stateValue2;

    /* renamed from: f */
    private int stateValue3;

    /* renamed from: a */
    private final ArrayList<int[]> intList = new ArrayList<>(10);

    /* renamed from: g */
    private int stateValue4 = -1;

    /* renamed from: h */
    private int stateValue5 = -1;

    /* renamed from: a */
    public int getStartTime() {
        return this.stateValue2;
    }

    /* renamed from: b */
    public int getEndTime() {
        return this.stateValue3;
    }

    /* renamed from: a */
    public void addIndex(int[] iArr) {
        this.intList.add(iArr);
    }

    /* renamed from: a */
    public void setTitle(String str) {
        this.text = str;
    }

    /* renamed from: b */
    public void setPerformer(String str) {
        this.text2 = str;
    }

    /* renamed from: a */
    public void setTrackNumber(int i) {
        this.stateValue = i;
    }

    /* renamed from: b */
    public void setStartTime(int i) {
        this.stateValue2 = i;
    }

    /* renamed from: c */
    public void setEndTime(int i) {
        this.stateValue3 = i;
    }

    /* renamed from: d */
    public void setIndex00(int i) {
        this.stateValue4 = i;
    }

    /* renamed from: e */
    public void setIndex01(int i) {
        this.stateValue5 = i;
    }

    /* renamed from: c */
    public String getTitle() {
        return this.text;
    }

    /* renamed from: d */
    public String getPerformer() {
        return this.text2;
    }

    /* renamed from: e */
    public int getTrackNumber() {
        return this.stateValue;
    }

    /* renamed from: f */
    public int getIndex00() {
        return this.stateValue4;
    }

    /* renamed from: g */
    public int getIndex01() {
        return this.stateValue5;
    }

    /* renamed from: h */
    public int getStartTimeValue() {
        return this.stateValue2;
    }
}
