package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.l */
/* loaded from: classes.dex */
public class ActionSpawn extends ActionInterval implements Cloneable {

    /* renamed from: e */
    protected ActionFiniteTime actionFiniteTime;

    /* renamed from: f */
    protected ActionFiniteTime actionFiniteTime2;

    public ActionSpawn(ActionFiniteTime actionFiniteTime, ActionFiniteTime actionFiniteTime2) {
        super(Math.max(actionFiniteTime.ratio12, actionFiniteTime2.ratio12));
        this.actionFiniteTime = actionFiniteTime;
        this.actionFiniteTime2 = actionFiniteTime2;
        float f = actionFiniteTime.ratio12;
        float f2 = actionFiniteTime2.ratio12;
        if (f > f2) {
            this.actionFiniteTime2 = new ActionSequence(actionFiniteTime2, new ActionDelayTime(f - f2));
        } else {
            this.actionFiniteTime = new ActionSequence(actionFiniteTime, new ActionDelayTime(f2 - f));
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.actionFiniteTime.handleScene2(scene);
        this.actionFiniteTime2.handleScene2(scene);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        this.actionFiniteTime.handleRatio15(f);
        this.actionFiniteTime2.handleRatio15(f);
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: c */
    public ActionSpawn clone() {
        ActionSpawn actionSpawn = (ActionSpawn) super.clone();
        actionSpawn.actionFiniteTime = this.actionFiniteTime.clone();
        actionSpawn.actionFiniteTime2 = this.actionFiniteTime2.clone();
        return actionSpawn;
    }
}
