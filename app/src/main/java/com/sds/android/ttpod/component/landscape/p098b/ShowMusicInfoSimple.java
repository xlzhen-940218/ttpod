package com.sds.android.ttpod.component.landscape.p098b;

import android.opengl.GLES10;
import com.sds.android.ttpod.component.landscape.p099c.TextureMusicInfo;
import com.sds.android.ttpod.component.landscape.p100d.SizeF;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.b.j */
/* loaded from: classes.dex */
public class ShowMusicInfoSimple extends Scene {

    /* renamed from: a */
    private FloatBuffer floatBuffer12;

    /* renamed from: b */
    private FloatBuffer floatBuffer13;

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        this.floatBuffer12.clear();
        this.floatBuffer13.clear();
    }

    public ShowMusicInfoSimple() {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        this.floatBuffer12 = allocateDirect.asFloatBuffer();
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        this.floatBuffer13 = allocateDirect2.asFloatBuffer();
        this.texture = new TextureMusicInfo("ShowMusicInfoSimple");
    }

    /* renamed from: a */
    public void updateContent6(String str, String str2) {
        ((TextureMusicInfo) this.texture).updateContent(str, str2);
        SizeF getSizeF = this.texture.getSizeF();
        float getRatio = getSizeF.getRatio() / 2.0f;
        float getRatio2 = getSizeF.getRatio2() / 2.0f;
        this.floatBuffer12.put(new float[]{-getRatio, -getRatio2, getRatio, -getRatio2, -getRatio, getRatio2, getRatio, getRatio2});
        this.floatBuffer12.position(0);
        this.floatBuffer13.put(new float[]{0.0f, this.texture.getRatio2(), this.texture.getRatio(), this.texture.getRatio2(), 0.0f, 0.0f, this.texture.getRatio(), 0.0f});
        this.floatBuffer13.position(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene
    /* renamed from: b */
    public void performAction26() {
        super.performAction26();
        GLES10.glBindTexture(3553, this.texture.getStateValue());
        GLES10.glColor4f(this.itemHolder.getRatio74(), this.itemHolder.getRatio75(), this.itemHolder.getRatio76(), this.itemHolder.getRatio77());
        GLES10.glVertexPointer(2, 5126, 0, this.floatBuffer12);
        GLES10.glTexCoordPointer(2, 5126, 0, this.floatBuffer13);
        GLES10.glDrawArrays(5, 0, 4);
    }
}
