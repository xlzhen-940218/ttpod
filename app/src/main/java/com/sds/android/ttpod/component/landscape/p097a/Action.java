package com.sds.android.ttpod.component.landscape.p097a;

import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.a.a */
/* loaded from: classes.dex */
public class Action implements Cloneable {

    /* renamed from: a */
    protected Scene scene2;

    /* renamed from: a */
    public boolean checkCondition2() {
        return true;
    }

    /* renamed from: a */
    public void handleScene2(Scene scene) {
        this.scene2 = scene;
    }

    /* renamed from: a */
    public void handleRatio16(float f) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void handleRatio15(float f) {
    }

    @Override // 
    /* renamed from: b */
    public Action clone() {
        try {
            return (Action) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
