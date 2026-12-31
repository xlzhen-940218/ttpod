package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.k */
/* loaded from: classes.dex */
public class ActionSequence extends ActionInterval implements Cloneable {

    /* renamed from: e */
    protected ActionFiniteTime[] actionFiniteTimeArray;

    /* renamed from: f */
    protected float ratio23;

    /* renamed from: g */
    protected int stateValue8;

    public ActionSequence(ActionFiniteTime actionFiniteTime, ActionFiniteTime actionFiniteTime2) {
        super(actionFiniteTime.ratio12 + actionFiniteTime2.ratio12);
        this.actionFiniteTimeArray = new ActionFiniteTime[2];
        this.actionFiniteTimeArray[0] = actionFiniteTime;
        this.actionFiniteTimeArray[1] = actionFiniteTime2;
        this.ratio23 = 0.0f;
        this.stateValue8 = 0;
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: a */
    public void handleScene2(Scene scene) {
        super.handleScene2(scene);
        this.ratio23 = this.actionFiniteTimeArray[0].ratio12 / this.ratio12;
        this.stateValue8 = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p097a.Action
    /* renamed from: b */
    public void handleRatio15(float f) {
        if (this.actionFiniteTimeArray[0].ratio12 == 0.0f) {
            if (this.stateValue8 == -1) {
                this.actionFiniteTimeArray[0].handleScene2(this.scene2);
                this.actionFiniteTimeArray[0].handleRatio15(1.0f);
                this.actionFiniteTimeArray[1].handleScene2(this.scene2);
            }
            this.actionFiniteTimeArray[1].handleRatio15(f);
            this.stateValue8 = 1;
        } else if (this.actionFiniteTimeArray[1].ratio12 == 0.0f) {
            if (this.stateValue8 == -1) {
                this.actionFiniteTimeArray[0].handleScene2(this.scene2);
            }
            this.actionFiniteTimeArray[0].handleRatio15(f);
            this.stateValue8 = 0;
            if (Math.abs(f - 1.0f) < 1.0E-6f) {
                this.actionFiniteTimeArray[1].handleScene2(this.scene2);
                this.actionFiniteTimeArray[1].handleRatio15(1.0f);
            }
        } else if (Math.abs(f - 1.0f) < 1.0E-6f) {
            if (this.stateValue8 == -1) {
                this.actionFiniteTimeArray[0].handleScene2(this.scene2);
                this.actionFiniteTimeArray[0].handleRatio15(1.0f);
                this.actionFiniteTimeArray[1].handleScene2(this.scene2);
                this.actionFiniteTimeArray[1].handleRatio15(1.0f);
            } else if (this.stateValue8 == 0) {
                this.actionFiniteTimeArray[0].handleRatio15(1.0f);
                this.actionFiniteTimeArray[1].handleScene2(this.scene2);
                this.actionFiniteTimeArray[1].handleRatio15(1.0f);
            } else if (this.stateValue8 == 1) {
                this.actionFiniteTimeArray[1].handleRatio15(1.0f);
            }
        } else if (f > this.ratio23) {
            if (this.stateValue8 == -1) {
                this.actionFiniteTimeArray[0].handleScene2(this.scene2);
                this.actionFiniteTimeArray[0].handleRatio15(1.0f);
                this.actionFiniteTimeArray[1].handleScene2(this.scene2);
            } else if (this.stateValue8 == 0) {
                this.actionFiniteTimeArray[0].handleRatio15(1.0f);
                this.actionFiniteTimeArray[1].handleScene2(this.scene2);
            }
            this.actionFiniteTimeArray[1].handleRatio15((f - this.ratio23) / (1.0f - this.ratio23));
            this.stateValue8 = 1;
        } else if (Math.abs(f - this.ratio23) < 1.0E-6f) {
            if (this.stateValue8 == -1) {
                this.actionFiniteTimeArray[0].handleScene2(this.scene2);
            }
            this.actionFiniteTimeArray[0].handleRatio15(1.0f);
            this.actionFiniteTimeArray[1].handleScene2(this.scene2);
            this.actionFiniteTimeArray[1].handleRatio15(0.0f);
            this.stateValue8 = 1;
        } else {
            if (this.stateValue8 == -1) {
                this.actionFiniteTimeArray[0].handleScene2(this.scene2);
            }
            this.actionFiniteTimeArray[0].handleRatio15(f / this.ratio23);
            this.stateValue8 = 0;
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInterval, com.sds.android.ttpod.component.landscape.p097a.ActionFiniteTime
    /* renamed from: c */
    public ActionSequence clone() {
        ActionSequence actionSequence = (ActionSequence) super.clone();
        actionSequence.actionFiniteTimeArray = new ActionFiniteTime[2];
        actionSequence.actionFiniteTimeArray[0] = this.actionFiniteTimeArray[0].clone();
        actionSequence.actionFiniteTimeArray[1] = this.actionFiniteTimeArray[1].clone();
        return actionSequence;
    }

    /* renamed from: a */
    public static ActionSequence getActionSequence(ActionFiniteTime... actionFiniteTimeArr) {
        ActionFiniteTime actionSequence;
        int length = actionFiniteTimeArr.length;
        ActionFiniteTime actionFiniteTime = actionFiniteTimeArr[0];
        if (length > 1) {
            actionSequence = actionFiniteTime;
            int i = 1;
            while (i < length) {
                ActionSequence actionSequence2 = new ActionSequence(actionSequence, actionFiniteTimeArr[i]);
                i++;
                actionSequence = actionSequence2;
            }
        } else {
            actionSequence = new ActionSequence(actionFiniteTime, new ActionDelayTime(0.0f));
        }
        return (ActionSequence) actionSequence;
    }
}
