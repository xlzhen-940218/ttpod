package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.o */
/* loaded from: classes.dex */
public class ActionYRotateTo extends ActionRotateTo implements Cloneable {
    public ActionYRotateTo(float f, float f2) {
        super(f, f2);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio14 = scene.getItemHolder3().getRatio70();
        this.ratio14 = this.ratio14 > 0.0f ? this.ratio14 % 360.0f : this.ratio14 % (-360.0f);
        this.ratio16 = ActionXRotateTo.computeValue10(this.ratio15, this.ratio14, 360.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio8(this.ratio14 + (this.ratio16 * f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionRotateTo, com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: f */
    public ActionYRotateTo clone() {
        return (ActionYRotateTo) super.clone();
    }
}
