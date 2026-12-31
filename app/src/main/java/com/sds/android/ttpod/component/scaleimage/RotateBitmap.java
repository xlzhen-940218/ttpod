package com.sds.android.ttpod.component.scaleimage;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* renamed from: com.sds.android.ttpod.component.scaleimage.c */
/* loaded from: classes.dex */
public class RotateBitmap {

    /* renamed from: a */
    private Bitmap bitmap;

    /* renamed from: b */
    private int stateValue = 0;

    public RotateBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    /* renamed from: a */
    public void setStateValue(int i) {
        this.stateValue = i;
    }

    /* renamed from: a */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: b */
    public Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: a */
    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    /* renamed from: c */
    public Matrix getMatrix() {
        Matrix matrix = new Matrix();
        if (this.stateValue != 0) {
            matrix.preTranslate(-(this.bitmap.getWidth() / 2), -(this.bitmap.getHeight() / 2));
            matrix.postRotate(this.stateValue);
            matrix.postTranslate(computeValue() / 2, computeValue2() / 2);
        }
        return matrix;
    }

    /* renamed from: d */
    public boolean checkCondition() {
        return (this.stateValue / 90) % 2 != 0;
    }

    /* renamed from: e */
    public int computeValue2() {
        return checkCondition() ? this.bitmap.getWidth() : this.bitmap.getHeight();
    }

    /* renamed from: f */
    public int computeValue() {
        return checkCondition() ? this.bitmap.getHeight() : this.bitmap.getWidth();
    }
}
