package com.sds.android.ttpod.component.landscape.p098b;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.landscape.b.f */
/* loaded from: classes.dex */
public class Node {

    /* renamed from: e */
    protected ArrayList<Node> nodeList = new ArrayList<>(5);

    /* renamed from: f */
    protected int stateValue15;

    /* renamed from: a */
    public void handleNode(Node node, int i) {
        int size = this.nodeList.size();
        if (size == 0 || this.nodeList.get(size - 1).stateValue15 <= i) {
            this.nodeList.add(node);
        } else {
            int i2 = 0;
            Iterator<Node> it = this.nodeList.iterator();
            while (true) {
                int i3 = i2;
                if (!it.hasNext()) {
                    break;
                } else if (it.next().stateValue15 > i) {
                    this.nodeList.add(i3, node);
                    break;
                } else {
                    i2 = i3 + 1;
                }
            }
        }
        node.stateValue15 = i;
    }

    /* renamed from: a */
    public void performAction27() {
        if (this.nodeList != null) {
            Iterator<Node> it = this.nodeList.iterator();
            while (it.hasNext()) {
                it.next().performAction27();
            }
        }
    }

    /* renamed from: j */
    public void performAction29() {
    }
}
