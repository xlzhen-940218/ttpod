package com.sds.android.ttpod.component.landscape;

import com.sds.android.ttpod.component.landscape.p098b.Scene;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.landscape.i */
/* loaded from: classes.dex */
public final class Scheduler {

    /* renamed from: a */
    private static Scheduler scheduler = null;

    /* renamed from: b */
    private ArrayList<ItemHolder> c1276bList = new ArrayList<>(5);

    /* renamed from: c */
    private ArrayList<ItemHolder> c1276bList2 = new ArrayList<>(5);

    /* renamed from: d */
    private ArrayList<ItemHolder> c1276bList3 = new ArrayList<>(5);

    /* compiled from: Scheduler.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.i$a */
    /* loaded from: classes.dex */
    public interface ActionCallback11 {
        /* renamed from: a */
        void handleRatio13(float f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Scheduler.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.i$b */
    /* loaded from: classes.dex */
    public class ItemHolder {

        /* renamed from: b */
        private ActionCallback11 actionCallback11;

        /* renamed from: c */
        private int stateValue7;

        private ItemHolder() {
        }
    }

    /* renamed from: a */
    public static Scheduler getScheduler() {
        if (scheduler == null) {
            scheduler = new Scheduler();
        }
        return scheduler;
    }

    private Scheduler() {
    }

    /* renamed from: b */
    public void performAction() {
        Iterator<ItemHolder> it = this.c1276bList.iterator();
        while (it.hasNext()) {
            ActionCallback11 interfaceC1275a = it.next().actionCallback11;
            if (interfaceC1275a instanceof Scene) {
                ((Scene) interfaceC1275a).performAction27();
            }
        }
        this.c1276bList.clear();
        Iterator<ItemHolder> it2 = this.c1276bList2.iterator();
        while (it2.hasNext()) {
            ActionCallback11 interfaceC1275a2 = it2.next().actionCallback11;
            if (interfaceC1275a2 instanceof Scene) {
                ((Scene) interfaceC1275a2).performAction27();
            }
        }
        this.c1276bList2.clear();
        Iterator<ItemHolder> it3 = this.c1276bList3.iterator();
        while (it3.hasNext()) {
            ActionCallback11 interfaceC1275a3 = it3.next().actionCallback11;
            if (interfaceC1275a3 instanceof Scene) {
                ((Scene) interfaceC1275a3).performAction27();
            }
        }
        this.c1276bList3.clear();
        scheduler = null;
    }

    /* renamed from: b */
    private ItemHolder getItemHolder(ActionCallback11 interfaceC1275a) {
        if (this.c1276bList != null) {
            Iterator<ItemHolder> it = this.c1276bList.iterator();
            while (it.hasNext()) {
                ItemHolder next = it.next();
                if (next.actionCallback11 == interfaceC1275a) {
                    return next;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public void handleInterfaceC1275a(ActionCallback11 interfaceC1275a, int i) {
        ItemHolder getItemHolder = getItemHolder(interfaceC1275a);
        if (getItemHolder != null) {
            if (getItemHolder.stateValue7 != i) {
                synchronized (this.c1276bList3) {
                    this.c1276bList3.add(getItemHolder);
                }
                ItemHolder c1276b = new ItemHolder();
                c1276b.actionCallback11 = interfaceC1275a;
                c1276b.stateValue7 = i;
                synchronized (this.c1276bList2) {
                    this.c1276bList2.add(c1276b);
                }
                return;
            }
            return;
        }
        ItemHolder c1276b2 = new ItemHolder();
        c1276b2.actionCallback11 = interfaceC1275a;
        c1276b2.stateValue7 = i;
        synchronized (this.c1276bList2) {
            this.c1276bList2.add(c1276b2);
        }
    }

    /* renamed from: a */
    public void handleInterfaceC1275a2(ActionCallback11 interfaceC1275a) {
        ItemHolder getItemHolder;
        if (interfaceC1275a != null && (getItemHolder = getItemHolder(interfaceC1275a)) != null) {
            synchronized (this.c1276bList3) {
                this.c1276bList3.add(getItemHolder);
            }
        }
    }

    /* renamed from: a */
    private void handleC1276b(ItemHolder c1276b) {
        boolean z = false;
        Iterator<ItemHolder> it = this.c1276bList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().stateValue7 < c1276b.stateValue7) {
                this.c1276bList.add(i, c1276b);
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            this.c1276bList.add(c1276b);
        }
    }

    /* renamed from: a */
    public void handleRatio(float f) {
        Iterator<ItemHolder> it = this.c1276bList.iterator();
        while (it.hasNext()) {
            it.next().actionCallback11.handleRatio13(f);
        }
        synchronized (this.c1276bList3) {
            if (this.c1276bList3.size() > 0) {
                Iterator<ItemHolder> it2 = this.c1276bList3.iterator();
                while (it2.hasNext()) {
                    this.c1276bList.remove(it2.next());
                }
                this.c1276bList3.clear();
            }
        }
        synchronized (this.c1276bList2) {
            if (this.c1276bList2.size() > 0) {
                Iterator<ItemHolder> it3 = this.c1276bList2.iterator();
                while (it3.hasNext()) {
                    handleC1276b(it3.next());
                }
                this.c1276bList2.clear();
            }
        }
    }
}
