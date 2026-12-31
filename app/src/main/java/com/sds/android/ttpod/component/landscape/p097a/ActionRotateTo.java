package com.sds.android.ttpod.component.landscape.p097a;

/* renamed from: com.sds.android.ttpod.component.landscape.a.i */
/* loaded from: classes.dex */
public class ActionRotateTo extends ActionInterval implements Cloneable {

    /* renamed from: e */
    protected float ratio14;

    /* renamed from: f */
    protected float ratio15;

    /* renamed from: g */
    protected float ratio16;

    public ActionRotateTo(float f, float f2) {
        super(f);
        this.ratio15 = f2;
    }

    /* renamed from: c */
    public void setRatio15(float f) {
        this.ratio15 = f;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: c */
    public ActionRotateTo clone() {
        return (ActionRotateTo) super.clone();
    }
}
