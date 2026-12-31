package com.sds.android.ttpod.component.landscape.temporary;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.landscape.temporary.a */
/* loaded from: classes.dex */
public final class ShowFrame {

    /* renamed from: d */
    private static ShowFrame showFrame;

    /* renamed from: a */
    private long timeMs;

    /* renamed from: b */
    private int stateValue = 0;

    /* renamed from: c */
    private ArrayList<ActionCallback> interfaceC1279aList = new ArrayList<>();

    /* compiled from: ShowFrame.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.temporary.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleRatio(float f);
    }

    /* renamed from: a */
    public static ShowFrame getShowFrame() {
        if (showFrame == null) {
            showFrame = new ShowFrame();
        }
        return showFrame;
    }

    private ShowFrame() {
    }

    /* renamed from: b */
    public void performAction4() {
        this.interfaceC1279aList.clear();
    }

    /* renamed from: c */
    public void performAction3() {
        performAction4();
        showFrame = null;
    }

    /* renamed from: d */
    public void performAction2() {
        this.stateValue = 0;
    }

    /* renamed from: e */
    public void performAction() {
        if (this.interfaceC1279aList.size() > 0) {
            if (this.stateValue == 0) {
                this.timeMs = System.currentTimeMillis();
                this.stateValue = 1;
            } else if (this.stateValue == 50) {
                long currentTimeMillis = System.currentTimeMillis();
                int i = 50000 / ((int) (currentTimeMillis - this.timeMs));
                Iterator<ActionCallback> it = this.interfaceC1279aList.iterator();
                while (it.hasNext()) {
                    ActionCallback next = it.next();
                    if (next != null) {
                        next.handleRatio(i);
                    }
                }
                this.timeMs = currentTimeMillis;
                this.stateValue = 1;
            } else {
                this.stateValue++;
            }
        }
    }
}
