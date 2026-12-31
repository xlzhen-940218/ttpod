package com.sds.android.ttpod.component.landscape.p097a;

import android.graphics.PointF;
import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.h */
/* loaded from: classes.dex */
public class ActionMoveTo extends ActionInterval implements Cloneable {

    /* renamed from: e */
    protected PointF pointF3;

    /* renamed from: f */
    protected PointF pointF4;

    /* renamed from: g */
    protected PointF pointF5;

    public ActionMoveTo(float f, PointF pointF) {
        super(f);
        this.pointF3 = new PointF();
        this.pointF4 = new PointF();
        this.pointF5 = new PointF();
        this.pointF4.set(pointF);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.pointF3.set(scene.getItemHolder3().getPointF());
        this.pointF5.set(this.pointF4.x - this.pointF3.x, this.pointF4.y - this.pointF3.y);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.scene2.getItemHolder3().handleRatio10(this.pointF3.x + (this.pointF5.x * f), this.pointF3.y + (this.pointF5.y * f));
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: c */
    public ActionMoveTo clone() {
        ActionMoveTo actionMoveTo = (ActionMoveTo) super.clone();
        actionMoveTo.pointF3 = new PointF();
        actionMoveTo.pointF3.set(this.pointF3);
        actionMoveTo.pointF4 = new PointF();
        actionMoveTo.pointF4.set(this.pointF4);
        actionMoveTo.pointF5 = new PointF();
        actionMoveTo.pointF5.set(this.pointF5);
        return actionMoveTo;
    }
}
