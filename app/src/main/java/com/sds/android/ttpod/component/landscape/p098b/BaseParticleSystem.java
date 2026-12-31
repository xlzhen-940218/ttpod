package com.sds.android.ttpod.component.landscape.p098b;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.opengl.GLES10;
import com.sds.android.ttpod.component.landscape.p099c.Texture2D;
import com.sds.android.ttpod.component.landscape.p100d.Color4F;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.b.b */
/* loaded from: classes.dex */
public class BaseParticleSystem extends Scene {

    /* renamed from: a */
    protected ItemHolder[] c1254aArray;

    /* renamed from: b */
    protected int stateValue9;

    /* renamed from: c */
    protected float ratio31;

    /* renamed from: d */
    protected ItemHolder2 itemHolder2;

    /* renamed from: g */
    private float ratio32;

    /* renamed from: h */
    private float ratio33;

    /* renamed from: i */
    private FloatBuffer floatBuffer3;

    /* renamed from: j */
    private FloatBuffer floatBuffer4;

    /* renamed from: k */
    private ShortBuffer shortBuffer;

    /* renamed from: n */
    private FloatBuffer floatBuffer5;

    /* compiled from: BaseParticleSystem.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.b.b$b */
    /* loaded from: classes.dex */
    public static class ItemHolder2 {

        /* renamed from: A */
        protected Color4F color4F;

        /* renamed from: B */
        protected Color4F color4F2;

        /* renamed from: C */
        protected Color4F color4F3;

        /* renamed from: D */
        protected Color4F color4F4;

        /* renamed from: E */
        protected int stateValue10;

        /* renamed from: F */
        protected float ratio34;

        /* renamed from: G */
        protected String text;

        /* renamed from: a */
        protected int stateValue11;

        /* renamed from: b */
        protected float ratio35;

        /* renamed from: c */
        protected float ratio36;

        /* renamed from: d */
        protected float ratio37;

        /* renamed from: e */
        protected float ratio38;

        /* renamed from: f */
        protected float ratio39;

        /* renamed from: g */
        protected PointF pointF6;

        /* renamed from: h */
        protected PointF pointF7;

        /* renamed from: i */
        protected float ratio40;

        /* renamed from: j */
        protected float ratio41;

        /* renamed from: k */
        protected float ratio42;

        /* renamed from: l */
        protected float ratio43;

        /* renamed from: m */
        protected float ratio44;

        /* renamed from: n */
        protected float ratio45;

        /* renamed from: o */
        protected float ratio46;

        /* renamed from: p */
        protected float ratio47;

        /* renamed from: q */
        protected float ratio48;

        /* renamed from: r */
        protected float ratio49;

        /* renamed from: s */
        protected float ratio50;

        /* renamed from: t */
        protected float ratio51;

        /* renamed from: u */
        protected float ratio52;

        /* renamed from: v */
        protected float ratio53;

        /* renamed from: w */
        protected float ratio54;

        /* renamed from: x */
        protected float ratio55;

        /* renamed from: y */
        protected float ratio56;

        /* renamed from: z */
        protected float ratio57;

        /* JADX INFO: Access modifiers changed from: protected */
        public ItemHolder2() {
            this.pointF6 = new PointF();
            this.pointF7 = new PointF();
            this.color4F = new Color4F();
            this.color4F2 = new Color4F();
            this.color4F3 = new Color4F();
            this.color4F4 = new Color4F();
        }

        public ItemHolder2(ItemHolder2 c1255b) {
            this.pointF6 = new PointF();
            this.pointF7 = new PointF();
            this.color4F = new Color4F();
            this.color4F2 = new Color4F();
            this.color4F3 = new Color4F();
            this.color4F4 = new Color4F();
            this.ratio35 = c1255b.ratio35;
            this.ratio36 = c1255b.ratio36;
            this.ratio37 = c1255b.ratio37;
            this.ratio38 = c1255b.ratio38;
            this.ratio39 = c1255b.ratio39;
            this.pointF6.x = c1255b.pointF6.x;
            this.pointF6.y = c1255b.pointF6.y;
            this.pointF7.x = c1255b.pointF7.x;
            this.pointF7.y = c1255b.pointF7.y;
            this.ratio40 = c1255b.ratio40;
            this.ratio41 = c1255b.ratio41;
            this.ratio42 = c1255b.ratio42;
            this.ratio43 = c1255b.ratio43;
            this.ratio44 = c1255b.ratio44;
            this.ratio45 = c1255b.ratio45;
            this.ratio46 = c1255b.ratio46;
            this.ratio47 = c1255b.ratio47;
            this.ratio48 = c1255b.ratio48;
            this.ratio49 = c1255b.ratio49;
            this.ratio50 = c1255b.ratio50;
            this.ratio51 = c1255b.ratio51;
            this.ratio52 = c1255b.ratio52;
            this.ratio53 = c1255b.ratio53;
            this.ratio54 = c1255b.ratio54;
            this.ratio55 = c1255b.ratio55;
            this.ratio56 = c1255b.ratio56;
            this.ratio57 = c1255b.ratio57;
            this.color4F = new Color4F(c1255b.color4F);
            this.color4F2 = new Color4F(c1255b.color4F2);
            this.color4F3 = new Color4F(c1255b.color4F3);
            this.color4F4 = new Color4F(c1255b.color4F4);
            this.stateValue10 = c1255b.stateValue10;
            this.ratio34 = c1255b.ratio34;
            this.text = c1255b.text;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BaseParticleSystem.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.b.b$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* renamed from: b */
        private float ratio58;

        /* renamed from: e */
        private float ratio59;

        /* renamed from: f */
        private float ratio60;

        /* renamed from: g */
        private float ratio61;

        /* renamed from: h */
        private float ratio62;

        /* renamed from: i */
        private float ratio63;

        /* renamed from: j */
        private float ratio64;

        /* renamed from: k */
        private float ratio65;

        /* renamed from: l */
        private float ratio66;

        /* renamed from: o */
        private float ratio67;

        /* renamed from: c */
        private PointF pointF8 = new PointF();

        /* renamed from: d */
        private PointF pointF9 = new PointF();

        /* renamed from: m */
        private Color4F color4F5 = new Color4F();

        /* renamed from: n */
        private Color4F color4F6 = new Color4F();

        protected ItemHolder() {
        }

        /* renamed from: a */
        static  /* synthetic */ float computeValue7(ItemHolder c1254a, float f) {
            float f2 = c1254a.ratio67 - f;
            c1254a.ratio67 = f2;
            return f2;
        }

        /* renamed from: b */
        static /* synthetic */ float computeValue6(ItemHolder c1254a, float f) {
            float f2 = c1254a.ratio59 + f;
            c1254a.ratio59 = f2;
            return f2;
        }

        /* renamed from: c */
        static  /* synthetic */ float computeValue5(ItemHolder c1254a, float f) {
            float f2 = c1254a.ratio61 + f;
            c1254a.ratio61 = f2;
            return f2;
        }

        /* renamed from: d */
        static   /* synthetic */ float computeValue4(ItemHolder c1254a, float f) {
            float f2 = c1254a.ratio63 + f;
            c1254a.ratio63 = f2;
            return f2;
        }

        /* renamed from: e */
        static   /* synthetic */ float computeValue3(ItemHolder c1254a, float f) {
            float f2 = c1254a.ratio65 + f;
            c1254a.ratio65 = f2;
            return f2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseParticleSystem() {
        updateContent7(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: e_ */
    public void performAction30() {
        super.performAction30();
        if (this.floatBuffer3 != null) {
            this.floatBuffer3.clear();
        }
        if (this.floatBuffer4 != null) {
            this.floatBuffer4.clear();
        }
        if (this.shortBuffer != null) {
            this.shortBuffer.clear();
        }
        if (this.floatBuffer5 != null) {
            this.floatBuffer5.clear();
        }
    }

    public BaseParticleSystem(ItemHolder2 c1255b) {
        this();
        this.texture = new Texture2D("BaseParticleSystem");
        if (c1255b != null) {
            this.itemHolder2 = c1255b;
        } else {
            this.itemHolder2 = getItemHolder22();
        }
        performAction20();
    }

    /* renamed from: d */
    protected ItemHolder2 getItemHolder22() {
        ItemHolder2 c1255b = new ItemHolder2();
        c1255b.ratio56 = 1.0f;
        c1255b.ratio35 = 0.0f;
        c1255b.ratio36 = 2.0f;
        c1255b.ratio38 = 1.0f;
        c1255b.ratio52 = 2.0f;
        c1255b.ratio54 = 2.0f;
        c1255b.color4F.handleRatio(1.0f, 1.0f, 1.0f, 1.0f);
        c1255b.color4F3.handleRatio(0.0f, 0.0f, 0.0f, 0.0f);
        c1255b.stateValue10 = 16;
        c1255b.ratio34 = 10.0f;
        return c1255b;
    }

    /* renamed from: e */
    protected void performAction20() {
        if (this.itemHolder2.stateValue10 <= 0) {
            this.itemHolder2.stateValue10 = 16;
        }
        if (this.itemHolder2.ratio34 <= 0.0f) {
            this.itemHolder2.ratio34 = 10.0f;
        }
        int i = this.itemHolder2.stateValue10;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * 4 * 2 * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        if (this.floatBuffer3 != null) {
            this.floatBuffer3.clear();
        }
        this.floatBuffer3 = allocateDirect.asFloatBuffer();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(i * 4 * 4 * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        if (this.floatBuffer5 != null) {
            this.floatBuffer5.clear();
        }
        this.floatBuffer5 = allocateDirect2.asFloatBuffer();
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(i * 4 * 2 * 4);
        allocateDirect3.order(ByteOrder.nativeOrder());
        if (this.floatBuffer4 != null) {
            this.floatBuffer4.clear();
        }
        this.floatBuffer4 = allocateDirect3.asFloatBuffer();
        ByteBuffer allocateDirect4 = ByteBuffer.allocateDirect(i * 2 * 3 * 2);
        allocateDirect4.order(ByteOrder.nativeOrder());
        if (this.shortBuffer != null) {
            this.shortBuffer.clear();
        }
        this.shortBuffer = allocateDirect4.asShortBuffer();
        this.c1254aArray = new ItemHolder[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.c1254aArray[i2] = new ItemHolder();
            int i3 = i2 * 6;
            int i4 = i2 * 4;
            this.shortBuffer.put(i3 + 0, (short) (i4 + 0));
            this.shortBuffer.put(i3 + 1, (short) (i4 + 2));
            this.shortBuffer.put(i3 + 2, (short) (i4 + 1));
            this.shortBuffer.put(i3 + 3, (short) (i4 + 1));
            this.shortBuffer.put(i3 + 4, (short) (i4 + 2));
            this.shortBuffer.put(i3 + 5, (short) (i4 + 3));
        }
    }

    /* renamed from: a */
    public void handleBitmap4(Bitmap bitmap, boolean z) {
        ((Texture2D) this.texture).handleBitmap2(bitmap, z);
        performAction19();
        performAction18();
    }

    /* renamed from: f */
    protected void performAction19() {
        this.ratio32 = this.texture.getSizeF().getRatio2() / this.texture.getSizeF().getRatio();
        this.ratio33 = (float) Math.atan(this.ratio32);
    }

    /* renamed from: g */
    protected void performAction18() {
        float getRatio = this.texture.getRatio();
        float getRatio2 = this.texture.getRatio2();
        for (int i = 0; i < this.itemHolder2.stateValue10; i++) {
            int i2 = i * 8;
            this.floatBuffer4.put(i2 + 0, 0.0f);
            this.floatBuffer4.put(i2 + 1, 0.0f);
            this.floatBuffer4.put(i2 + 2, getRatio);
            this.floatBuffer4.put(i2 + 3, 0.0f);
            this.floatBuffer4.put(i2 + 4, 0.0f);
            this.floatBuffer4.put(i2 + 5, getRatio2);
            this.floatBuffer4.put(i2 + 6, getRatio);
            this.floatBuffer4.put(i2 + 7, getRatio2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public float computeValue13(float f) {
        return (this.itemHolder2.ratio34 * f) + this.ratio31;
    }

    /* renamed from: h */
    protected ItemHolder2 getItemHolder222() {
        return this.itemHolder2;
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
    /* renamed from: a */
    public void handleRatio13(float f) {
        int i = 0;
        float computeValue13 = computeValue13(f);
        this.stateValue9 = (int) computeValue13;
        this.ratio31 = computeValue13 - this.stateValue9;
        ItemHolder2 getItemHolder222 = getItemHolder222();
        getItemHolder222.ratio35 += getItemHolder222.ratio37 * f;
        for (int i2 = 0; i2 < getItemHolder222.stateValue10; i2++) {
            ItemHolder c1254a = this.c1254aArray[i2];
            if (c1254a.ratio67 > 0.0f) {
                ItemHolder.computeValue7(c1254a, f);
                PointF pointF = new PointF();
                handlePointF2(c1254a.pointF8, f, pointF);
                handlePointF(c1254a.pointF9, pointF, c1254a.pointF9);
                ItemHolder.computeValue6(c1254a, c1254a.ratio60 * f);
                ItemHolder.computeValue5(c1254a, c1254a.ratio62 * f);
                ItemHolder.computeValue4(c1254a, c1254a.ratio64 * f);
                ItemHolder.computeValue3(c1254a, c1254a.ratio66 * f);
                c1254a.color4F5.setRatio(c1254a.color4F5.getRatio() + (c1254a.color4F6.getRatio() * f));
                c1254a.color4F5.setRatio2(c1254a.color4F5.getRatio2() + (c1254a.color4F6.getRatio2() * f));
                c1254a.color4F5.setRatio3(c1254a.color4F5.getRatio3() + (c1254a.color4F6.getRatio3() * f));
                c1254a.color4F5.setRatio4(c1254a.color4F5.getRatio4() + (c1254a.color4F6.getRatio4() * f));
                handleC1254a(c1254a, i2);
            } else if (i >= this.stateValue9) {
                if (c1254a.ratio67 != -100.0f) {
                    handleC1254a3(c1254a, i2);
                }
            } else {
                handleC1254a2(c1254a, getItemHolder222);
                handleC1254a(c1254a, i2);
                i++;
            }
        }
    }

    /* renamed from: a */
    private void handleC1254a2(ItemHolder c1254a, ItemHolder2 c1255b) {
        c1254a.ratio67 = Math.max(0.0f, c1255b.ratio56 + (c1255b.ratio57 * computeValue8()));
        c1254a.ratio58 = (float) Math.toRadians(c1255b.ratio35 + (c1255b.ratio36 * computeValue8()));
        handlePointF2(new PointF((float) Math.cos(c1254a.ratio58), (float) Math.sin(c1254a.ratio58)), Math.max(0.0f, c1255b.ratio38 + (c1255b.ratio39 * computeValue8())), c1254a.pointF8);
        c1254a.pointF9.x = (c1255b.pointF7.x * computeValue8()) + c1255b.pointF6.x;
        c1254a.pointF9.y = (c1255b.pointF7.y * computeValue8()) + c1255b.pointF6.y;
        c1254a.ratio59 = (float) Math.toRadians((c1255b.ratio41 * computeValue8()) + c1255b.ratio40);
        c1254a.ratio60 = (float) Math.toRadians((c1255b.ratio43 * computeValue8()) + c1255b.ratio42);
        c1254a.ratio61 = Math.max(0.0f, (c1255b.ratio45 * computeValue8()) + c1255b.ratio44);
        c1254a.ratio62 = (Math.max(0.0f, (c1255b.ratio47 * computeValue8()) + c1255b.ratio46) - c1254a.ratio61) / c1254a.ratio67;
        c1254a.ratio63 = (float) Math.toRadians((c1255b.ratio49 * computeValue8()) + c1255b.ratio48);
        c1254a.ratio64 = (float) Math.toRadians((c1255b.ratio51 * computeValue8()) + c1255b.ratio50);
        c1254a.ratio65 = Math.max(1.0f, (c1255b.ratio53 * computeValue8()) + c1255b.ratio52);
        c1254a.ratio66 = (Math.max(1.0f, (c1255b.ratio55 * computeValue8()) + c1255b.ratio54) - c1254a.ratio65) / c1254a.ratio67;
        c1254a.color4F5.setRatio(computeValue9(0.0f, 1.0f, c1255b.color4F.getRatio() + (c1255b.color4F2.getRatio() * computeValue8())));
        c1254a.color4F5.setRatio2(computeValue9(0.0f, 1.0f, c1255b.color4F.getRatio2() + (c1255b.color4F2.getRatio2() * computeValue8())));
        c1254a.color4F5.setRatio3(computeValue9(0.0f, 1.0f, c1255b.color4F.getRatio3() + (c1255b.color4F2.getRatio3() * computeValue8())));
        c1254a.color4F5.setRatio4(computeValue9(0.0f, 1.0f, c1255b.color4F.getRatio4() + (c1255b.color4F2.getRatio4() * computeValue8())));
        Color4F color4F = new Color4F();
        color4F.setRatio(computeValue9(0.0f, 1.0f, c1255b.color4F3.getRatio() + (c1255b.color4F4.getRatio() * computeValue8())));
        color4F.setRatio2(computeValue9(0.0f, 1.0f, c1255b.color4F3.getRatio2() + (c1255b.color4F4.getRatio2() * computeValue8())));
        color4F.setRatio3(computeValue9(0.0f, 1.0f, c1255b.color4F3.getRatio3() + (c1255b.color4F4.getRatio3() * computeValue8())));
        color4F.setRatio4(computeValue9(0.0f, 1.0f, c1255b.color4F3.getRatio4() + (c1255b.color4F4.getRatio4() * computeValue8())));
        c1254a.color4F6.setRatio((color4F.getRatio() - c1254a.color4F5.getRatio()) / c1254a.ratio67);
        c1254a.color4F6.setRatio2((color4F.getRatio2() - c1254a.color4F5.getRatio2()) / c1254a.ratio67);
        c1254a.color4F6.setRatio3((color4F.getRatio3() - c1254a.color4F5.getRatio3()) / c1254a.ratio67);
        c1254a.color4F6.setRatio4((color4F.getRatio4() - c1254a.color4F5.getRatio4()) / c1254a.ratio67);
    }

    /* renamed from: a */
    private void handleC1254a3(ItemHolder c1254a, int i) {
        c1254a.ratio67 = -100.0f;
        this.floatBuffer5.put((i * 16) + 0, 0.0f);
        this.floatBuffer5.put((i * 16) + 1, 0.0f);
        this.floatBuffer5.put((i * 16) + 2, 0.0f);
        this.floatBuffer5.put((i * 16) + 3, 0.0f);
        this.floatBuffer5.put((i * 16) + 4, 0.0f);
        this.floatBuffer5.put((i * 16) + 5, 0.0f);
        this.floatBuffer5.put((i * 16) + 6, 0.0f);
        this.floatBuffer5.put((i * 16) + 7, 0.0f);
        this.floatBuffer5.put((i * 16) + 8, 0.0f);
        this.floatBuffer5.put((i * 16) + 9, 0.0f);
        this.floatBuffer5.put((i * 16) + 10, 0.0f);
        this.floatBuffer5.put((i * 16) + 11, 0.0f);
        this.floatBuffer5.put((i * 16) + 12, 0.0f);
        this.floatBuffer5.put((i * 16) + 13, 0.0f);
        this.floatBuffer5.put((i * 16) + 14, 0.0f);
        this.floatBuffer5.put((i * 16) + 15, 0.0f);
    }

    /* renamed from: b */
    private void handleC1254a(ItemHolder c1254a, int i) {
        this.floatBuffer5.put((i * 16) + 0, c1254a.color4F5.getRatio());
        this.floatBuffer5.put((i * 16) + 1, c1254a.color4F5.getRatio2());
        this.floatBuffer5.put((i * 16) + 2, c1254a.color4F5.getRatio3());
        this.floatBuffer5.put((i * 16) + 3, c1254a.color4F5.getRatio4());
        this.floatBuffer5.put((i * 16) + 4, c1254a.color4F5.getRatio());
        this.floatBuffer5.put((i * 16) + 5, c1254a.color4F5.getRatio2());
        this.floatBuffer5.put((i * 16) + 6, c1254a.color4F5.getRatio3());
        this.floatBuffer5.put((i * 16) + 7, c1254a.color4F5.getRatio4());
        this.floatBuffer5.put((i * 16) + 8, c1254a.color4F5.getRatio());
        this.floatBuffer5.put((i * 16) + 9, c1254a.color4F5.getRatio2());
        this.floatBuffer5.put((i * 16) + 10, c1254a.color4F5.getRatio3());
        this.floatBuffer5.put((i * 16) + 11, c1254a.color4F5.getRatio4());
        this.floatBuffer5.put((i * 16) + 12, c1254a.color4F5.getRatio());
        this.floatBuffer5.put((i * 16) + 13, c1254a.color4F5.getRatio2());
        this.floatBuffer5.put((i * 16) + 14, c1254a.color4F5.getRatio3());
        this.floatBuffer5.put((i * 16) + 15, c1254a.color4F5.getRatio4());
        float f = c1254a.ratio58 + c1254a.ratio59;
        PointF pointF = new PointF();
        pointF.x = (c1254a.ratio61 * ((float) Math.cos(f))) + c1254a.pointF9.x;
        pointF.y = (c1254a.ratio61 * ((float) Math.sin(f))) + c1254a.pointF9.y;
        float f2 = f + c1254a.ratio63;
        float f3 = c1254a.ratio65 / 2.0f;
        float f4 = this.ratio32 * f3;
        float sqrt = (float) Math.sqrt((f3 * f3) + (f4 * f4));
        float cos = ((float) Math.cos(this.ratio33 + f2)) * sqrt;
        float sin = ((float) Math.sin(this.ratio33 + f2)) * sqrt;
        float cos2 = ((float) Math.cos(f2 - this.ratio33)) * sqrt;
        float sin2 = ((float) Math.sin(f2 - this.ratio33)) * sqrt;
        PointF pointF2 = new PointF();
        PointF pointF3 = new PointF();
        PointF pointF4 = new PointF();
        PointF pointF5 = new PointF();
        pointF2.x = pointF.x + cos;
        pointF2.y = pointF.y + sin;
        pointF3.x = pointF.x - cos2;
        pointF3.y = pointF.y - sin2;
        pointF4.x = pointF.x - cos;
        pointF4.y = pointF.y - sin;
        pointF5.x = pointF.x + cos2;
        pointF5.y = sin2 + pointF.y;
        this.floatBuffer3.put((i * 8) + 0, pointF3.x);
        this.floatBuffer3.put((i * 8) + 1, pointF3.y);
        this.floatBuffer3.put((i * 8) + 2, pointF2.x);
        this.floatBuffer3.put((i * 8) + 3, pointF2.y);
        this.floatBuffer3.put((i * 8) + 4, pointF4.x);
        this.floatBuffer3.put((i * 8) + 5, pointF4.y);
        this.floatBuffer3.put((i * 8) + 6, pointF5.x);
        this.floatBuffer3.put((i * 8) + 7, pointF5.y);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        super.performAction26();
        GLES10.glBindTexture(3553, this.texture.getStateValue());
        GLES10.glVertexPointer(2, 5126, 0, this.floatBuffer3);
        GLES10.glColorPointer(4, 5126, 0, this.floatBuffer5);
        GLES10.glTexCoordPointer(2, 5126, 0, this.floatBuffer4);
        GLES10.glDrawElements(4, this.itemHolder2.stateValue10 * 2 * 3, 5123, this.shortBuffer);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        performAction30();
    }

    /* renamed from: i */
    public static float computeValue8() {
        return (((float) Math.random()) * 2.0f) - 1.0f;
    }

    /* renamed from: a */
    public static float computeValue9(float f, float f2, float f3) {
        return Math.max(f, Math.min(f2, f3));
    }

    /* renamed from: a */
    public static void handlePointF2(PointF pointF, float f, PointF pointF2) {
        pointF2.x = pointF.x * f;
        pointF2.y = pointF.y * f;
    }

    /* renamed from: a */
    public static void handlePointF(PointF pointF, PointF pointF2, PointF pointF3) {
        pointF3.x = pointF.x + pointF2.x;
        pointF3.y = pointF.y + pointF2.y;
    }
}
