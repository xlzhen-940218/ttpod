package com.sds.android.ttpod.framework.modules.core.p116d.p117a;

import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.a.a */
/* loaded from: classes.dex */
public class CDRWinSheetEntry {

    /* renamed from: b */
    private String f5968b;

    /* renamed from: c */
    private String f5969c;

    /* renamed from: d */
    private int f5970d;

    /* renamed from: e */
    private int f5971e;

    /* renamed from: f */
    private int f5972f;

    /* renamed from: a */
    private final ArrayList<int[]> f5967a = new ArrayList<>(10);

    /* renamed from: g */
    private int f5973g = -1;

    /* renamed from: h */
    private int f5974h = -1;

    /* renamed from: a */
    public int getStartTime() {
        return this.f5971e;
    }

    /* renamed from: b */
    public int getEndTime() {
        return this.f5972f;
    }

    /* renamed from: a */
    public void addIndex(int[] iArr) {
        this.f5967a.add(iArr);
    }

    /* renamed from: a */
    public void setTitle(String str) {
        this.f5968b = str;
    }

    /* renamed from: b */
    public void setPerformer(String str) {
        this.f5969c = str;
    }

    /* renamed from: a */
    public void setTrackNumber(int i) {
        this.f5970d = i;
    }

    /* renamed from: b */
    public void setStartTime(int i) {
        this.f5971e = i;
    }

    /* renamed from: c */
    public void setEndTime(int i) {
        this.f5972f = i;
    }

    /* renamed from: d */
    public void setIndex00(int i) {
        this.f5973g = i;
    }

    /* renamed from: e */
    public void setIndex01(int i) {
        this.f5974h = i;
    }

    /* renamed from: c */
    public String getTitle() {
        return this.f5968b;
    }

    /* renamed from: d */
    public String getPerformer() {
        return this.f5969c;
    }

    /* renamed from: e */
    public int getTrackNumber() {
        return this.f5970d;
    }

    /* renamed from: f */
    public int getIndex00() {
        return this.f5973g;
    }

    /* renamed from: g */
    public int getIndex01() {
        return this.f5974h;
    }

    /* renamed from: h */
    public int getStartTimeValue() {
        return this.f5971e;
    }
}
