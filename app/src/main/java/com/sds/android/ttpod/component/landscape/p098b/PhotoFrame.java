package com.sds.android.ttpod.component.landscape.p098b;

import android.graphics.Bitmap;
import android.opengl.GLES10;
import com.sds.android.ttpod.component.landscape.p099c.TextureArtist;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.b.h */
/* loaded from: classes.dex */
public class PhotoFrame extends Scene {

    /* renamed from: a */
    private FloatBuffer floatBuffer8;

    /* renamed from: b */
    private FloatBuffer floatBuffer9;

    /* renamed from: c */
    private FloatBuffer floatBuffer10;

    /* renamed from: d */
    private FloatBuffer floatBuffer11;

    /* renamed from: g */
    private ShortBuffer shortBuffer2;

    public PhotoFrame() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(64);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.floatBuffer8 = allocateDirect.asFloatBuffer();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(128);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.floatBuffer9 = allocateDirect2.asFloatBuffer();
        ByteBuffer allocateDirect3 = ByteBuffer.allocateDirect(128);
        allocateDirect3.order(ByteOrder.nativeOrder());
        this.floatBuffer10 = allocateDirect3.asFloatBuffer();
        ByteBuffer allocateDirect4 = ByteBuffer.allocateDirect(64);
        allocateDirect4.order(ByteOrder.nativeOrder());
        this.floatBuffer11 = allocateDirect4.asFloatBuffer();
        ByteBuffer allocateDirect5 = ByteBuffer.allocateDirect(24);
        allocateDirect5.order(ByteOrder.nativeOrder());
        this.shortBuffer2 = allocateDirect5.asShortBuffer();
        this.shortBuffer2.put(new short[]{0, 1, 2, 2, 1, 3, 4, 5, 6, 6, 5, 7});
        this.shortBuffer2.position(0);
        this.floatBuffer9.put(new float[]{this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), 0.0f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), 0.0f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.5f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.5f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77(), this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77(), this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77(), this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77()});
        this.floatBuffer9.position(0);
        this.floatBuffer10.put(new float[]{this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), 0.0f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), 0.0f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.3f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.3f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.3f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.3f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.3f, this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77() * 0.3f});
        this.floatBuffer10.position(0);
        this.texture = new TextureArtist("PhotoFrame");
    }

    /* renamed from: a */
    public void handleBitmap3(Bitmap bitmap) {
        ((TextureArtist) this.texture).handleBitmap(bitmap);
        this.floatBuffer11.clear();
        this.floatBuffer11.position(0);
        this.floatBuffer11.put(new float[]{0.0f, this.texture.getRatio2() * 0.9f, this.texture.getRatio(), this.texture.getRatio2() * 0.9f, 0.0f, this.texture.getRatio2(), this.texture.getRatio(), this.texture.getRatio2(), 0.0f, this.texture.getRatio2(), this.texture.getRatio(), this.texture.getRatio2(), 0.0f, 0.0f, this.texture.getRatio(), 0.0f});
        this.floatBuffer11.position(0);
    }

    /* renamed from: b */
    public void handleRatio12(float f) {
        float f2 = f / 2.0f;
        this.floatBuffer8.clear();
        this.floatBuffer8.position(0);
        this.floatBuffer8.put(new float[]{-f2, (-f) * 0.1f, f2, (-f) * 0.1f, -f2, 0.0f, f2, 0.0f, -f2, 0.0f, f2, 0.0f, -f2, f, f2, f});
        this.floatBuffer8.position(0);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        super.performAction26();
        GLES10.glEnable(2929);
        GLES10.glEnable(32925);
        GLES10.glEnableClientState(32886);
        GLES10.glBindTexture(3553, this.texture.getStateValue());
        GLES10.glVertexPointer(2, 5126, 0, this.floatBuffer8);
        GLES10.glColorPointer(4, 5126, 0, this.floatBuffer10);
        GLES10.glTexCoordPointer(2, 5126, 0, this.floatBuffer11);
        GLES10.glPushMatrix();
        GLES10.glTranslatef(0.0f, 0.0f, -100.0f);
        GLES10.glScalef(2.0f, 2.0f, 1.0f);
        GLES10.glDrawElements(4, 12, 5123, this.shortBuffer2);
        GLES10.glPopMatrix();
        GLES10.glColorPointer(4, 5126, 0, this.floatBuffer9);
        GLES10.glDrawElements(4, 12, 5123, this.shortBuffer2);
        GLES10.glDisable(2929);
        GLES10.glDisable(32925);
        GLES10.glDisableClientState(32886);
    }
}
