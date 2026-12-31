package com.sds.android.ttpod.component.landscape.p098b;

import android.graphics.Bitmap;
import android.opengl.GLES10;
import com.sds.android.ttpod.component.landscape.p099c.Texture2D;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.b.l */
/* loaded from: classes.dex */
public class Torus extends Scene {

    /* renamed from: a */
    private FloatBuffer floatBuffer14;

    /* renamed from: b */
    private FloatBuffer floatBuffer15;

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        this.floatBuffer14.clear();
        this.floatBuffer15.clear();
    }

    public Torus() {
        this.texture = new Texture2D("Torus");
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(5776);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.floatBuffer14 = allocateDirect.asFloatBuffer();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(5776);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.floatBuffer15 = allocateDirect2.asFloatBuffer();
    }

    /* renamed from: a */
    public void updateContent4(int i) {
        float f = 0.03f * i;
        float f2 = f * 1.5f;
        this.floatBuffer14.clear();
        this.floatBuffer14.position(0);
        for (int i2 = 0; i2 <= 360; i2++) {
            float cos = (float) Math.cos(i2 * 0.01745329f);
            float sin = (float) Math.sin(i2 * 0.01745329f);
            this.floatBuffer14.put(f * cos);
            this.floatBuffer14.put(f * sin);
            this.floatBuffer14.put(cos * f2);
            this.floatBuffer14.put(sin * f2);
        }
        this.floatBuffer14.position(0);
    }

    /* renamed from: a */
    public void handleBitmap2(Bitmap bitmap) {
        ((Texture2D) this.texture).handleBitmap2(bitmap, true);
        float getRatio = this.texture.getRatio();
        float getRatio2 = this.texture.getRatio2();
        float f = getRatio2 / 360.0f;
        this.floatBuffer15.clear();
        this.floatBuffer15.position(0);
        float f2 = getRatio2;
        for (int i = 0; i <= 360; i++) {
            this.floatBuffer15.put(0.0f);
            this.floatBuffer15.put(f2);
            this.floatBuffer15.put(getRatio);
            this.floatBuffer15.put(f2);
            f2 = Math.max(0.0f, f2 - f);
        }
        this.floatBuffer15.position(0);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        super.performAction26();
        GLES10.glDisableClientState(32886);
        GLES10.glBlendFunc(770, 771);
        GLES10.glBindTexture(3553, this.texture.getStateValue());
        GLES10.glVertexPointer(2, 5126, 0, this.floatBuffer14);
        GLES10.glTexCoordPointer(2, 5126, 0, this.floatBuffer15);
        GLES10.glColor4f(this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77());
        GLES10.glDrawArrays(5, 0, 722);
    }

    /* renamed from: b */
    public void handleRatio2(float f) {
        if (f <= 0.0f) {
            f = 0.0f;
        }
        this.itemHolder.handleRatio4((0.2f * f) + 2.0f);
    }
}
