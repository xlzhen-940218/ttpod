package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.p */
/* loaded from: classes.dex */
public class ActionZDecelerateMoveTo extends ActionZMoveTo implements Cloneable {

    /* renamed from: e */
    protected float ratio26;

    /* renamed from: f */
    protected float ratio27;

    public ActionZDecelerateMoveTo(float f, float f2) {
        super(f, f2);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionZMoveTo, com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio26 = 2.0f * this.ratio30;
        this.ratio27 = -this.ratio26;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionZMoveTo, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio11(this.ratio28 + (this.ratio26 * f) + (((this.ratio27 * f) * f) / 2.0f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionZMoveTo
    /* renamed from: c */
    public ActionZDecelerateMoveTo clone() {
        return (ActionZDecelerateMoveTo) super.clone();
    }
}
