package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.g */
/* loaded from: classes.dex */
public class ActionInterval extends ActionFiniteTime implements Cloneable {

    /* renamed from: c */
    protected float ratio13;

    /* renamed from: d */
    protected boolean isEnabled15;

    /* JADX INFO: Access modifiers changed from: protected */
    public ActionInterval(float f) {
        super(f);
        this.ratio13 = 0.0f;
        this.isEnabled15 = true;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public boolean checkCondition2() {
        return this.ratio13 >= this.ratio12;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleRatio16(float f) {
        if (this.isEnabled15) {
            this.isEnabled15 = false;
            this.ratio13 = 0.0f;
        } else {
            this.ratio13 += f;
        }
        handleRatio15(Math.min(1.0f, this.ratio13 / this.ratio12));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio13 = 0.0f;
        this.isEnabled15 = true;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: d */
    public ActionInterval clone() {
        return (ActionInterval) super.clone();
    }
}
