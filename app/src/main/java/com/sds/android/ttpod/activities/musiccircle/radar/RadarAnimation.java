package com.sds.android.ttpod.activities.musiccircle.radar;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.b */
/* loaded from: classes.dex */
public class RadarAnimation extends Animation {

    /* renamed from: a */
    private float ratio = 359.0f;

    /* renamed from: b */
    private int stateValue;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private float ratio2;

    /* renamed from: e */
    private float ratio3;

    /* renamed from: f */
    private float ratio4;

    /* renamed from: g */
    private float ratio5;

    /* renamed from: h */
    private ActionCallback2 actionCallback2;

    /* compiled from: RadarAnimation.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.b$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleRatio2(float f);
    }

    public RadarAnimation() {
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.ratio2 = 0.0f;
        this.ratio3 = 0.0f;
        this.stateValue = 1;
        this.stateValue2 = 1;
        this.ratio2 = 0.5f;
        this.ratio3 = 0.45f;
        setDuration(3000L);
    }

    /* renamed from: a */
    public void setActionCallback2(ActionCallback2 interfaceC0831a) {
        this.actionCallback2 = interfaceC0831a;
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        float f2 = this.ratio * f;
        this.actionCallback2.handleRatio2(f2);
        transformation.getMatrix().setRotate(f2, this.ratio4, this.ratio5);
    }

    @Override // android.view.animation.Animation
    public void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
        this.ratio4 = resolveSize(this.stateValue, this.ratio2, i, i3);
        this.ratio5 = resolveSize(this.stateValue2, this.ratio3, i2, i4);
    }
}
