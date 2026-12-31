package com.sds.android.ttpod.component.landscape.p098b;

import android.graphics.Bitmap;
import android.opengl.GLES10;
import com.sds.android.ttpod.component.landscape.p099c.Texture2D;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.b.a */
/* loaded from: classes.dex */
public class Background extends Scene {

    /* renamed from: a */
    private FloatBuffer floatBuffer;

    /* renamed from: b */
    private FloatBuffer floatBuffer2;

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        this.floatBuffer.clear();
        this.floatBuffer2.clear();
    }

    public Background() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.floatBuffer = allocateDirect.asFloatBuffer();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.floatBuffer2 = allocateDirect2.asFloatBuffer();
        this.texture = new Texture2D("Background");
    }

    /* renamed from: a */
    public void handleBitmap5(Bitmap bitmap) {
        ((Texture2D) this.texture).handleBitmap2(bitmap, true);
        this.floatBuffer2.clear();
        this.floatBuffer2.position(0);
        this.floatBuffer2.put(new float[]{0.0f, this.texture.getRatio2(), this.texture.getRatio(), this.texture.getRatio2(), 0.0f, 0.0f, this.texture.getRatio(), 0.0f});
        this.floatBuffer2.position(0);
    }

    /* renamed from: a */
    public void updateContent9(int i, int i2) {
        this.floatBuffer.clear();
        this.floatBuffer.position(0);
        this.floatBuffer.put(new float[]{0.0f, 0.0f, i, 0.0f, 0.0f, i2, i, i2});
        this.floatBuffer.position(0);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        super.performAction26();
        GLES10.glBindTexture(3553, this.texture.getStateValue());
        GLES10.glColor4f(this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77());
        GLES10.glVertexPointer(2, 5126, 0, this.floatBuffer);
        GLES10.glTexCoordPointer(2, 5126, 0, this.floatBuffer2);
        GLES10.glDrawArrays(5, 0, 4);
        GLES10.glBlendFunc(770, 1);
        GLES10.glEnableClientState(32886);
    }
}
