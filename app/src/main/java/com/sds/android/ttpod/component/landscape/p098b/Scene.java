package com.sds.android.ttpod.component.landscape.p098b;

import android.graphics.PointF;
import android.opengl.GLES11;
import android.opengl.Matrix;
import com.sds.android.ttpod.component.landscape.ActionManager;
import com.sds.android.ttpod.component.landscape.Scheduler;
import com.sds.android.ttpod.component.landscape.p097a.Action;
import com.sds.android.ttpod.component.landscape.p099c.Texture;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.landscape.b.i */
/* loaded from: classes.dex */
public class Scene extends Node implements Scheduler.ActionCallback11 {

    /* renamed from: l */
    protected Texture texture;

    /* renamed from: m */
    protected ItemHolder itemHolder = new ItemHolder();

    /* compiled from: Scene.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.b.i$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* renamed from: b */
        private float ratio68;

        /* renamed from: c */
        private float ratio69;

        /* renamed from: d */
        private float ratio70;

        /* renamed from: e */
        private float ratio71;

        /* renamed from: a */
        private PointF pointF10 = new PointF(0.0f, 0.0f);

        /* renamed from: f */
        private float ratio72 = 1.0f;

        /* renamed from: g */
        private float ratio73 = 1.0f;

        /* renamed from: h */
        private float[] floatArray = new float[16];

        /* renamed from: i */
        private boolean isEnabled17 = true;

        /* renamed from: j */
        private boolean isEnabled18 = true;

        /* renamed from: k */
        private float ratio74 = 1.0f;

        /* renamed from: l */
        private float ratio75 = 1.0f;

        /* renamed from: m */
        private float ratio76 = 1.0f;

        /* renamed from: n */
        private float ratio77 = 1.0f;

        /* renamed from: a */
        public void setIsEnabled18(boolean z) {
            this.isEnabled18 = z;
        }

        /* renamed from: a */
        public void handleRatio10(float f, float f2) {
            this.pointF10.set(f, f2);
            this.isEnabled17 = true;
        }

        /* renamed from: a */
        public PointF getPointF() {
            return new PointF(this.pointF10.x, this.pointF10.y);
        }

        /* renamed from: a */
        public void handleRatio11(float f) {
            this.ratio68 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: b */
        public float getRatio68() {
            return this.ratio68;
        }

        /* renamed from: b */
        public void handleRatio9(float f) {
            this.ratio69 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: c */
        public float getRatio69() {
            return this.ratio69;
        }

        /* renamed from: c */
        public void handleRatio8(float f) {
            this.ratio70 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: d */
        public float getRatio70() {
            return this.ratio70;
        }

        /* renamed from: d */
        public void handleRatio7(float f) {
            this.ratio71 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: e */
        public float getRatio71() {
            return this.ratio71;
        }

        /* renamed from: e */
        public void handleRatio6(float f) {
            this.ratio72 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: f */
        public float getRatio72() {
            return this.ratio72;
        }

        /* renamed from: f */
        public void handleRatio5(float f) {
            this.ratio73 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: g */
        public float getRatio73() {
            return this.ratio73;
        }

        /* renamed from: g */
        public void handleRatio4(float f) {
            this.ratio72 = f;
            this.ratio73 = f;
            this.isEnabled17 = true;
        }

        /* renamed from: h */
        public float getRatio74() {
            return this.ratio74;
        }

        /* renamed from: i */
        public float getRatio75() {
            return this.ratio75;
        }

        /* renamed from: j */
        public float getRatio76() {
            return this.ratio76;
        }

        /* renamed from: h */
        public void setRatio77(float f) {
            this.ratio77 = f;
        }

        /* renamed from: k */
        public float getRatio77() {
            return this.ratio77;
        }
    }

    /* renamed from: m */
    public ItemHolder getItemHolder3() {
        return this.itemHolder;
    }

    /* renamed from: d */
    private void performAction11() {
        if (0.0f != this.itemHolder.ratio69) {
            Matrix.rotateM(this.itemHolder.floatArray, 0, this.itemHolder.ratio69, 1.0f, 0.0f, 0.0f);
        }
    }

    /* renamed from: e */
    private void performAction10() {
        if (0.0f != this.itemHolder.ratio70) {
            Matrix.rotateM(this.itemHolder.floatArray, 0, this.itemHolder.ratio70, 0.0f, 1.0f, 0.0f);
        }
    }

    /* renamed from: f */
    private void performAction9() {
        if (0.0f != this.itemHolder.ratio71) {
            Matrix.rotateM(this.itemHolder.floatArray, 0, this.itemHolder.ratio71, 0.0f, 0.0f, 1.0f);
        }
    }

    /* renamed from: n */
    protected void performAction8() {
        performAction11();
        performAction10();
        performAction9();
    }

    /* renamed from: g */
    private float[] getFloatArray() {
        if (this.itemHolder.isEnabled17) {
            Matrix.setIdentityM(this.itemHolder.floatArray, 0);
            if (!this.itemHolder.pointF10.equals(0.0f, 0.0f)) {
                Matrix.translateM(this.itemHolder.floatArray, 0, this.itemHolder.pointF10.x, this.itemHolder.pointF10.y, this.itemHolder.ratio68);
            }
            performAction8();
            if (this.itemHolder.ratio72 != 1.0f || this.itemHolder.ratio73 != 1.0f) {
                Matrix.scaleM(this.itemHolder.floatArray, 0, this.itemHolder.ratio72, this.itemHolder.ratio73, 1.0f);
            }
            this.itemHolder.isEnabled17 = false;
        }
        return this.itemHolder.floatArray;
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: j */
    public final void performAction29() {
        if (this.itemHolder.isEnabled18) {
            GLES11.glPushMatrix();
            GLES11.glMultMatrixf(getFloatArray(), 0);
            if (this.nodeList.size() > 0) {
                Iterator<Node> it = this.nodeList.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Node next = it.next();
                    if (!z && next.stateValue15 > 0) {
                        performAction26();
                        z = true;
                    }
                    next.performAction29();
                }
            } else {
                performAction26();
            }
            GLES11.glPopMatrix();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void performAction26() {
    }

    /* renamed from: b */
    public void handleAction(Action action) {
        ActionManager.getActionManager().handleScene(this, action);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void updateContent7(int i) {
        Scheduler.getScheduler().handleInterfaceC1275a(this, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e_ */
    public void performAction30() {
        Scheduler.getScheduler().handleInterfaceC1275a2(this);
    }

    /* renamed from: a */
    public void handleRatio13(float f) {
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
    }
}
