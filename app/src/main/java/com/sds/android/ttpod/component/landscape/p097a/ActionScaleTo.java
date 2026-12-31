package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.j */
/* loaded from: classes.dex */
public class ActionScaleTo extends ActionInterval implements Cloneable {

    /* renamed from: e */
    protected float ratio17;

    /* renamed from: f */
    protected float ratio18;

    /* renamed from: g */
    protected float ratio19;

    /* renamed from: h */
    protected float ratio20;

    /* renamed from: i */
    protected float ratio21;

    /* renamed from: j */
    protected float ratio22;

    public ActionScaleTo(float f, float f2, float f3) {
        super(f);
        this.ratio19 = f2;
        this.ratio20 = f3;
    }

    public ActionScaleTo(float f, float f2) {
        this(f, f2, f2);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio17 = scene.getItemHolder3().getRatio72();
        this.ratio18 = scene.getItemHolder3().getRatio73();
        this.ratio21 = this.ratio19 - this.ratio17;
        this.ratio22 = this.ratio20 - this.ratio18;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio6(this.ratio17 + (this.ratio21 * f));
        this.scene2.getItemHolder3().handleRatio5(this.ratio18 + (this.ratio22 * f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: c */
    public ActionScaleTo clone() {
        return (ActionScaleTo) super.clone();
    }
}
