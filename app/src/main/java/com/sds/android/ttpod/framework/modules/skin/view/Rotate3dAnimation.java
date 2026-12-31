package com.sds.android.ttpod.framework.modules.skin.view;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Transformation;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.view.c */
/* loaded from: classes.dex */
public class Rotate3dAnimation extends android.view.animation.Animation {

    /* renamed from: a */
    private float ratio;

    /* renamed from: b */
    private float ratio2;

    /* renamed from: c */
    private float ratio3;

    /* renamed from: d */
    private float ratio4;

    /* renamed from: e */
    private float ratio5;

    /* renamed from: f */
    private boolean isEnabled;

    /* renamed from: g */
    private Camera camera;

    /* renamed from: h */
    private int stateValue;

    /* renamed from: i */
    private int stateValue2;

    /* renamed from: j */
    private float ratio6;

    /* renamed from: k */
    private float ratio7;

    public Rotate3dAnimation(float f, float f2, float f3, float f4, float f5, boolean z) {
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.ratio6 = 0.0f;
        this.ratio7 = 0.0f;
        this.ratio = f;
        this.ratio2 = f2;
        this.ratio6 = f3;
        this.ratio7 = f4;
        this.ratio3 = this.ratio6;
        this.ratio4 = this.ratio7;
        this.ratio5 = f5;
        this.isEnabled = z;
    }

    public Rotate3dAnimation(float f, float f2, float f3, boolean z) {
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.ratio6 = 0.0f;
        this.ratio7 = 0.0f;
        this.ratio = f;
        this.ratio2 = f2;
        this.stateValue = 1;
        this.stateValue2 = 1;
        this.ratio6 = 0.5f;
        this.ratio7 = 0.5f;
        this.ratio5 = f3;
        this.isEnabled = z;
    }

    @Override // android.view.animation.Animation
    public void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
        this.camera = new Camera();
        this.ratio3 = resolveSize(this.stateValue, this.ratio6, i, i3);
        this.ratio4 = resolveSize(this.stateValue2, this.ratio7, i2, i4);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        float f2 = this.ratio;
        float f3 = f2 + ((this.ratio2 - f2) * f);
        float f4 = this.ratio3;
        float f5 = this.ratio4;
        Camera camera = this.camera;
        Matrix matrix = transformation.getMatrix();
        camera.save();
        if (this.isEnabled) {
            camera.translate(0.0f, 0.0f, this.ratio5 * f);
        } else {
            camera.translate(0.0f, 0.0f, this.ratio5 * (1.0f - f));
        }
        camera.rotateY(f3);
        camera.getMatrix(matrix);
        camera.restore();
        matrix.preTranslate(-f4, -f5);
        matrix.postTranslate(f4, f5);
    }
}
