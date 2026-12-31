package com.sds.android.ttpod.component.landscape.p099c;

import android.graphics.Bitmap;
import android.opengl.GLES10;
import android.opengl.GLUtils;
import com.sds.android.ttpod.component.landscape.p100d.Size;
import com.sds.android.ttpod.component.landscape.p100d.SizeF;

/* renamed from: com.sds.android.ttpod.component.landscape.c.a */
/* loaded from: classes.dex */
public abstract class Texture {

    /* renamed from: a */
    protected String text;

    /* renamed from: b */
    protected int stateValue;

    /* renamed from: c */
    protected SizeF sizeF;

    /* renamed from: d */
    protected Size size;

    /* renamed from: e */
    protected float ratio;

    /* renamed from: f */
    protected float ratio2;

    public Texture(String str) {
        this.text = str;
    }

    /* renamed from: a */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: b */
    public SizeF getSizeF() {
        return this.sizeF;
    }

    /* renamed from: c */
    public float getRatio() {
        return this.ratio;
    }

    /* renamed from: d */
    public float getRatio2() {
        return this.ratio2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleBitmap3(Bitmap bitmap, boolean z) {
        int[] iArr = new int[1];
        if (this.stateValue != 0) {
            iArr[0] = this.stateValue;
            GLES10.glDeleteTextures(1, iArr, 0);
        }
        GLES10.glGenTextures(1, iArr, 0);
        this.stateValue = iArr[0];
        GLES10.glBindTexture(3553, this.stateValue);
        GLES10.glTexParameterf(3553, 10241, 9729.0f);
        GLES10.glTexParameterf(3553, 10240, 9729.0f);
        GLES10.glTexParameterf(3553, 10242, 10497.0f);
        GLES10.glTexParameterf(3553, 10243, 10497.0f);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        if (z) {
            bitmap.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int computeValue(int i) {
        int i2 = i - 1;
        int i3 = i2 | (i2 >> 1);
        int i4 = i3 | (i3 >> 2);
        int i5 = i4 | (i4 >> 4);
        int i6 = i5 | (i5 >> 8);
        int i7 = (i6 | (i6 >> 16)) + 1;
        if (i7 < 1) {
            return 1;
        }
        return i7;
    }
}
