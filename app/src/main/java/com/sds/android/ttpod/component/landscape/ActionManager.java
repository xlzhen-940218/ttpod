package com.sds.android.ttpod.component.landscape;

import com.sds.android.ttpod.component.landscape.Scheduler;
import com.sds.android.ttpod.component.landscape.p097a.Action;
import com.sds.android.ttpod.component.landscape.p098b.Scene;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.landscape.a */
/* loaded from: classes.dex */
public final class ActionManager implements Scheduler.ActionCallback11 {

    /* renamed from: a */
    private static ActionManager actionManager = null;

    /* renamed from: b */
    private ArrayList<ItemHolder> c1252aList;

    /* renamed from: c */
    private ArrayList<ItemHolder> c1252aList2;

    /* renamed from: d */
    private ArrayList<ItemHolder> c1252aList3;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionManager.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.a$a */
    /* loaded from: classes.dex */
    public class ItemHolder {

        /* renamed from: b */
        private Scene scene;

        /* renamed from: c */
        private Action action;

        private ItemHolder() {
        }
    }

    /* renamed from: a */
    public static ActionManager getActionManager() {
        if (actionManager == null) {
            actionManager = new ActionManager();
        }
        return actionManager;
    }

    private ActionManager() {
        Scheduler.getScheduler().handleInterfaceC1275a(this, 5);
        this.c1252aList = new ArrayList<>(5);
        this.c1252aList2 = new ArrayList<>(5);
        this.c1252aList3 = new ArrayList<>(5);
    }

    /* renamed from: b */
    public void performAction21() {
        Scheduler.getScheduler().handleInterfaceC1275a2(this);
        Iterator<ItemHolder> it = this.c1252aList.iterator();
        while (it.hasNext()) {
            Scene scene = it.next().scene;
            if (scene != null) {
                scene.performAction27();
            }
        }
        this.c1252aList.clear();
        Iterator<ItemHolder> it2 = this.c1252aList2.iterator();
        while (it2.hasNext()) {
            Scene scene2 = it2.next().scene;
            if (scene2 != null) {
                scene2.performAction27();
            }
        }
        this.c1252aList2.clear();
        Iterator<ItemHolder> it3 = this.c1252aList3.iterator();
        while (it3.hasNext()) {
            Scene scene3 = it3.next().scene;
            if (scene3 != null) {
                scene3.performAction27();
            }
        }
        this.c1252aList3.clear();
        actionManager = null;
    }

    /* renamed from: a */
    private ItemHolder getItemHolder4(Scene scene) {
        Iterator<ItemHolder> it = this.c1252aList.iterator();
        while (it.hasNext()) {
            ItemHolder next = it.next();
            if (scene == next.scene) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void handleScene(Scene scene, Action action) {
        ItemHolder getItemHolder4 = getItemHolder4(scene);
        if (getItemHolder4 != null) {
            if (getItemHolder4.action != action) {
                this.c1252aList3.add(getItemHolder4);
                ItemHolder c1252a = new ItemHolder();
                c1252a.scene = scene;
                c1252a.action = action;
                this.c1252aList2.add(c1252a);
            }
        } else {
            ItemHolder c1252a2 = new ItemHolder();
            c1252a2.scene = scene;
            c1252a2.action = action;
            this.c1252aList2.add(c1252a2);
        }
        action.handleScene2(scene);
    }

    @Override // com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
    /* renamed from: a */
    public void handleRatio13(float f) {
        if (this.c1252aList3.size() > 0) {
            Iterator<ItemHolder> it = this.c1252aList3.iterator();
            while (it.hasNext()) {
                this.c1252aList.remove(it.next());
            }
            this.c1252aList3.clear();
        }
        if (this.c1252aList2.size() > 0) {
            Iterator<ItemHolder> it2 = this.c1252aList2.iterator();
            while (it2.hasNext()) {
                this.c1252aList.add(it2.next());
            }
            this.c1252aList2.clear();
        }
        for (int size = this.c1252aList.size() - 1; size >= 0; size--) {
            ItemHolder c1252a = this.c1252aList.get(size);
            c1252a.action.handleRatio16(f);
            if (c1252a.action.checkCondition2()) {
                this.c1252aList.remove(c1252a);
            }
        }
    }
}
