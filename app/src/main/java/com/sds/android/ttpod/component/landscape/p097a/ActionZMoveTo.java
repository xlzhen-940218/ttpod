package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.q */
/* loaded from: classes.dex */
public class ActionZMoveTo extends ActionInterval implements Cloneable {

    /* renamed from: g */
    protected float ratio28;

    /* renamed from: h */
    protected float ratio29;

    /* renamed from: i */
    protected float ratio30;

    public ActionZMoveTo(float f, float f2) {
        super(f);
        this.ratio29 = f2;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio28 = scene.getItemHolder3().getRatio68();
        this.ratio30 = this.ratio29 - this.ratio28;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio11(this.ratio28 + (this.ratio30 * f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: f */
    public ActionZMoveTo clone() {
        return (ActionZMoveTo) super.clone();
    }
}
