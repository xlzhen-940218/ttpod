package com.sds.android.ttpod.component.landscape.p098b;

import android.opengl.GLES10;
import com.sds.android.ttpod.component.landscape.p099c.TextureLyric;
import com.sds.android.ttpod.component.landscape.p100d.SizeF;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.b.c */
/* loaded from: classes.dex */
public class LyricSentence extends Scene {

    /* renamed from: a */
    private FloatBuffer floatBuffer6;

    /* renamed from: b */
    private FloatBuffer floatBuffer7;

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        this.floatBuffer6.clear();
        this.floatBuffer7.clear();
    }

    public LyricSentence() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.floatBuffer6 = allocateDirect.asFloatBuffer();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.floatBuffer7 = allocateDirect2.asFloatBuffer();
        this.texture = new TextureLyric("LyricSentence");
        updateContent8("");
    }

    /* renamed from: a */
    public void updateContent8(String str) {
        ((TextureLyric) this.texture).updateContent2(str);
        SizeF getSizeF = this.texture.getSizeF();
        float getRatio = getSizeF.getRatio() / 2.0f;
        float getRatio2 = getSizeF.getRatio2() / 2.0f;
        this.floatBuffer6.put(new float[]{-getRatio, -getRatio2, getRatio, -getRatio2, -getRatio, getRatio2, getRatio, getRatio2});
        this.floatBuffer6.position(0);
        this.floatBuffer7.put(new float[]{0.0f, this.texture.getRatio2(), this.texture.getRatio(), this.texture.getRatio2(), 0.0f, 0.0f, this.texture.getRatio(), 0.0f});
        this.floatBuffer7.position(0);
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        super.performAction26();
        GLES10.glBindTexture(3553, this.texture.getStateValue());
        GLES10.glVertexPointer(2, 5126, 0, this.floatBuffer6);
        GLES10.glTexCoordPointer(2, 5126, 0, this.floatBuffer7);
        GLES10.glColor4f(this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77());
        GLES10.glDrawArrays(5, 0, 4);
    }
}
