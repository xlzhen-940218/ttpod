package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.m */
/* loaded from: classes.dex */
public class ActionXDecelerateRotateTo extends ActionXRotateTo implements Cloneable {

    /* renamed from: h */
    protected float ratio24;

    /* renamed from: i */
    protected float ratio25;

    public ActionXDecelerateRotateTo(float f, float f2) {
        super(f, f2);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionXRotateTo, com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio24 = 2.0f * this.ratio16;
        this.ratio25 = -this.ratio24;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionXRotateTo, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio9(this.ratio14 + (this.ratio24 * f) + (((this.ratio25 * f) * f) / 2.0f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionXRotateTo
    /* renamed from: f */
    public ActionXDecelerateRotateTo clone() {
        return (ActionXDecelerateRotateTo) super.clone();
    }
}
