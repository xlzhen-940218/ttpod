package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.a */
/* loaded from: classes.dex */
public abstract class Animator implements Cloneable {

    /* renamed from: a */
    ArrayList<ActionCallback> interfaceC1283aList = null;

    /* compiled from: Animator.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleAnimator3(Animator animator);

        /* renamed from: b */
        void executePlayLocalRandom(Animator animator);

        /* renamed from: c */
        void handleAnimator2(Animator animator);

        /* renamed from: d */
        void handleAnimator(Animator animator);
    }

    /* renamed from: a */
    public void performAction5() {
    }

    /* renamed from: b */
    public void performAction4() {
    }

    /* renamed from: a */
    public void handleInterfaceC1283a(ActionCallback interfaceC1283a) {
        if (this.interfaceC1283aList == null) {
            this.interfaceC1283aList = new ArrayList<>();
        }
        this.interfaceC1283aList.add(interfaceC1283a);
    }

    @Override // 
    /* renamed from: c */
    public Animator clone() {
        try {
            Animator animator = (Animator) super.clone();
            if (this.interfaceC1283aList != null) {
                ArrayList<ActionCallback> arrayList = this.interfaceC1283aList;
                animator.interfaceC1283aList = new ArrayList<>();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    animator.interfaceC1283aList.add(arrayList.get(i));
                }
            }
            return animator;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
