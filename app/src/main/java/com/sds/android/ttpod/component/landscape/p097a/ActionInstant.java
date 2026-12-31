package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.f */
/* loaded from: classes.dex */
public class ActionInstant extends ActionFiniteTime implements Cloneable {

    /* renamed from: c */
    private ActionCallback actionCallback6;

    /* compiled from: ActionInstant.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.a.f$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleAction2(Action action);
    }

    public ActionInstant() {
        super(0.0f);
    }

    /* renamed from: a */
    public void setActionCallback6(ActionCallback interfaceC1253a) {
        this.actionCallback6 = interfaceC1253a;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        if (this.actionCallback6 != null) {
            this.actionCallback6.handleAction2(this);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public boolean checkCondition2() {
        return true;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleRatio16(float f) {
        handleRatio15(1.0f);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: c */
    public ActionInstant clone() {
        return (ActionInstant) super.clone();
    }
}
