package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.n */
/* loaded from: classes.dex */
public class ActionXRotateTo extends ActionRotateTo implements Cloneable {
    public ActionXRotateTo(float f, float f2) {
        super(f, f2);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio14 = scene.getItemHolder3().getRatio69();
        this.ratio14 = this.ratio14 > 0.0f ? this.ratio14 % 360.0f : this.ratio14 % (-360.0f);
        this.ratio16 = computeValue10(this.ratio15, this.ratio14, 360.0f);
    }

    /* renamed from: a */
    public static float computeValue10(float f, float f2, float f3) {
        float f4 = f - f2;
        if (f4 > 180.0f) {
            return f4 - f3;
        }
        if (f4 < -180.0f) {
            return f4 + f3;
        }
        return f4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio9(this.ratio14 + (this.ratio16 * f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionRotateTo, com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: g */
    public ActionXRotateTo clone() {
        return (ActionXRotateTo) super.clone();
    }
}
