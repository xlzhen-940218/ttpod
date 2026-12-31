package com.sds.android.ttpod.component.p090f;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.opengl.GLUtils;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.sds.android.ttpod.component.f.b */
/* loaded from: classes.dex */
public class SnowSceneRenderer implements GLSurfaceView.Renderer {

    /* renamed from: b */
    private Bitmap bitmap;

    /* renamed from: g */
    private FloatBuffer floatBuffer;

    /* renamed from: h */
    private FloatBuffer floatBuffer2;

    /* renamed from: i */
    private float ratio;

    /* renamed from: p */
    private Context context2;

    /* renamed from: a */
    private final Random random = new Random(System.currentTimeMillis());

    /* renamed from: c */
    private float ratio2 = 0.0f;

    /* renamed from: d */
    private float ratio3 = 2.0E-4f;

    /* renamed from: e */
    private int stateValue = 100;

    /* renamed from: f */
    private ItemHolder[] c1215aArray = new ItemHolder[0];

    /* renamed from: j */
    private float ratio4 = -0.005f;

    /* renamed from: k */
    private float ratio5 = 0.005f;

    /* renamed from: l */
    private float ratio6 = -0.005f;

    /* renamed from: m */
    private float ratio7 = 0.0f;

    /* renamed from: n */
    private float ratio8 = 10.0f;

    /* renamed from: o */
    private float ratio9 = 40.0f;

    public SnowSceneRenderer(Context context) {
        this.context2 = context;
    }

    /* renamed from: a */
    public void handleBitmap(Bitmap bitmap) {
        if (bitmap != this.bitmap && bitmap != null) {
            this.bitmap = bitmap;
        }
    }

    /* renamed from: j */
    private void performAction5() {
        try {
            InputStream open = this.context2.getAssets().open("scene/snow_flake.png");
            this.bitmap = new BitmapUtils().decodeStream(open);
            try {
                open.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: k */
    private void performAction4() {
        if (this.bitmap == null) {
            performAction5();
        }
        float[] fArr = new float[12];
        float[] fArr2 = new float[8];
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.floatBuffer = allocateDirect.asFloatBuffer();
        this.floatBuffer.put(fArr);
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(fArr2.length * 4);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.floatBuffer2 = allocateDirect2.asFloatBuffer();
        this.floatBuffer2.put(fArr2);
    }

    /* renamed from: l */
    private void performAction3() {
        this.floatBuffer.clear();
        this.floatBuffer2.clear();
    }

    /* renamed from: a */
    private void handleRatio3(float f, float f2, float f3, float f4, float f5) {
        this.floatBuffer2.put(f);
        this.floatBuffer2.put(f2);
        this.floatBuffer.put(f3);
        this.floatBuffer.put(f4);
        this.floatBuffer.put(f5);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        ItemHolder[] c1215aArr;
        gl10.glClear(16640);
        gl10.glLoadIdentity();
        gl10.glEnableClientState(32884);
        gl10.glEnableClientState(32888);
        performAction3();
        gl10.glVertexPointer(3, 5126, 0, this.floatBuffer);
        gl10.glTexCoordPointer(2, 5126, 0, this.floatBuffer2);
        for (ItemHolder c1215a : this.c1215aArray) {
            float f = c1215a.ratio10;
            float f2 = c1215a.ratio11;
            float f3 = -c1215a.ratio12;
            performAction3();
            handleRatio3(1.0f, 1.0f, f + 0.5f, f2 + 0.5f, f3);
            handleRatio3(1.0f, 0.0f, f + 0.5f, f2, f3);
            handleRatio3(0.0f, 1.0f, f, f2 + 0.5f, f3);
            handleRatio3(0.0f, 0.0f, f, f2, f3);
            gl10.glDrawArrays(5, 0, 4);
            c1215a.performAction();
            ItemHolder.computeValue2(c1215a, -this.ratio3);
            ItemHolder.computeValue(c1215a, this.ratio2);
            if (Math.abs(c1215a.ratio11) > 1.5f * c1215a.ratio12 || Math.abs(c1215a.ratio10) > (this.ratio + 0.5f) * c1215a.ratio12) {
                handleC1215a(c1215a);
            }
        }
        gl10.glDisableClientState(32884);
        gl10.glDisableClientState(32888);
        gl10.glFinish();
    }

    /* renamed from: d */
    private float computeValue3(float f, float f2) {
        return (this.random.nextFloat() * (f2 - f)) + f;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        gl10.glViewport(0, 0, i, i2);
        gl10.glMatrixMode(5889);
        gl10.glLoadIdentity();
        this.ratio = i / (i2 == 0 ? 1.0f : i2);
        gl10.glFrustumf(-this.ratio, this.ratio, -1.0f, 1.0f, 1.0f, 100.0f);
        gl10.glMatrixMode(5888);
        gl10.glLoadIdentity();
    }

    /* renamed from: a */
    public void updateContent(int i) {
        if (i != this.c1215aArray.length) {
            this.stateValue = i;
            ItemHolder[] c1215aArr = new ItemHolder[this.stateValue];
            for (int i2 = 0; i2 < c1215aArr.length; i2++) {
                c1215aArr[i2] = new ItemHolder();
                handleC1215a(c1215aArr[i2]);
            }
            this.c1215aArray = c1215aArr;
        }
    }

    /* renamed from: a */
    private void handleC1215a(ItemHolder c1215a) {
        float f = 1.0f;
        c1215a.performAction2();
        c1215a.ratio12 = computeValue3(this.ratio8, this.ratio9);
        float nextFloat = (this.ratio + 1.0f) * ((this.random.nextFloat() * 2.0f) - 1.0f);
        c1215a.ratio10 = Math.abs(c1215a.ratio12) * nextFloat;
        if (this.ratio2 != 0.0f && (nextFloat >= this.ratio || nextFloat < (-this.ratio))) {
            f = (this.random.nextFloat() * 2.0f) - 1.0f;
        }
        c1215a.ratio11 = f * c1215a.ratio12;
        c1215a.ratio13 = computeValue3(this.ratio4, this.ratio5);
        c1215a.ratio14 = computeValue3(this.ratio6, this.ratio7);
    }

    /* renamed from: a */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: a */
    public void handleRatio4(float f, float f2) {
        this.ratio8 = f;
        this.ratio9 = f2;
    }

    /* renamed from: b */
    public void handleRatio2(float f, float f2) {
        this.ratio6 = f;
        this.ratio7 = f2;
    }

    /* renamed from: c */
    public void handleRatio(float f, float f2) {
        this.ratio4 = f;
        this.ratio5 = f2;
    }

    /* renamed from: b */
    public float getRatio4() {
        return this.ratio4;
    }

    /* renamed from: c */
    public float getRatio5() {
        return this.ratio5;
    }

    /* renamed from: d */
    public float getRatio6() {
        return this.ratio6;
    }

    /* renamed from: e */
    public float getRatio7() {
        return this.ratio7;
    }

    /* renamed from: f */
    public float getRatio8() {
        return this.ratio8;
    }

    /* renamed from: g */
    public float getRatio9() {
        return this.ratio9;
    }

    /* renamed from: a */
    public void setRatio2(float f) {
        this.ratio2 = f;
    }

    /* renamed from: h */
    public float getRatio2() {
        return this.ratio2;
    }

    /* renamed from: b */
    public void setRatio3(float f) {
        this.ratio3 = f;
    }

    /* renamed from: i */
    public float getRatio3() {
        return this.ratio3;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        performAction4();
        gl10.glHint(3152, 4354);
        gl10.glClearColorx(0, 0, 0, 0);
        gl10.glShadeModel(7425);
        gl10.glDisable(2929);
        gl10.glEnable(3042);
        gl10.glBlendFunc(770, 1);
        gl10.glEnable(3553);
        int[] iArr = new int[1];
        gl10.glGenTextures(1, iArr, 0);
        gl10.glBindTexture(3553, iArr[0]);
        GLUtils.texImage2D(3553, 0, this.bitmap, 0);
        gl10.glTexParameterf(3553, 10240, 9729.0f);
        gl10.glTexParameterf(3553, 10241, 9729.0f);
        updateContent(this.stateValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnowSceneRenderer.java */
    /* renamed from: com.sds.android.ttpod.component.f.b$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* renamed from: a */
        private float ratio10;

        /* renamed from: b */
        private float ratio11;

        /* renamed from: c */
        private float ratio12;

        /* renamed from: d */
        private float ratio13;

        /* renamed from: e */
        private float ratio14;

        /* renamed from: f */
        private float ratio15;

        private ItemHolder() {
        }

        /* renamed from: a */
        static /* synthetic */ float computeValue2(ItemHolder c1215a, float f) {
            float f2 = c1215a.ratio14 + f;
            c1215a.ratio14 = f2;
            return f2;
        }

        /* renamed from: b */
        static /* synthetic */ float computeValue(ItemHolder c1215a, float f) {
            float f2 = c1215a.ratio13 + f;
            c1215a.ratio13 = f2;
            return f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void performAction2() {
            this.ratio10 = 0.0f;
            this.ratio11 = 0.0f;
            this.ratio12 = 0.0f;
            this.ratio13 = 0.0f;
            this.ratio14 = 0.0f;
            this.ratio15 = 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void performAction() {
            this.ratio10 += this.ratio13;
            this.ratio11 += this.ratio14;
            this.ratio12 += this.ratio15;
        }
    }
}
