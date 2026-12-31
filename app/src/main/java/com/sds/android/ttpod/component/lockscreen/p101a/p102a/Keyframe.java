package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.view.animation.Interpolator;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.f */
/* loaded from: classes.dex */
public abstract class Keyframe implements Cloneable {

    /* renamed from: a */
    float ratio;

    /* renamed from: b */
    Class fieldVal;

    /* renamed from: d */
    private Interpolator interpolator = null;

    /* renamed from: c */
    boolean isEnabled = false;

    /* renamed from: a */
    public abstract void updateContent(Object obj);

    /* renamed from: b */
    public abstract Object resolveResult();

    @Override // 
    /* renamed from: e */
    public abstract Keyframe clone();

    /* renamed from: a */
    public static Keyframe getKeyframe2(float f, int i) {
        return new CustomKeyframe2(f, i);
    }

    /* renamed from: a */
    public static Keyframe getKeyframe4(float f) {
        return new CustomKeyframe2(f);
    }

    /* renamed from: a */
    public static Keyframe getKeyframe3(float f, float f2) {
        return new CustomKeyframe(f, f2);
    }

    /* renamed from: b */
    public static Keyframe getKeyframe(float f) {
        return new CustomKeyframe(f);
    }

    /* renamed from: a */
    public boolean isEnabledState() {
        return this.isEnabled;
    }

    /* renamed from: c */
    public float getRatio() {
        return this.ratio;
    }

    /* renamed from: d */
    public Interpolator getInterpolatorValue() {
        return this.interpolator;
    }

    /* renamed from: a */
    public void setInterpolatorValue(Interpolator interpolator) {
        this.interpolator = interpolator;
    }

    /* compiled from: Keyframe.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.f$b */
    /* loaded from: classes.dex */
    static class CustomKeyframe2 extends Keyframe {

        /* renamed from: d */
        int stateValue;

        CustomKeyframe2(float f, int i) {
            this.ratio = f;
            this.stateValue = i;
            this.fieldVal = Integer.TYPE;
            this.isEnabled = true;
        }

        CustomKeyframe2(float f) {
            this.ratio = f;
            this.fieldVal = Integer.TYPE;
        }

        /* renamed from: f */
        public int getStateValue() {
            return this.stateValue;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe
        /* renamed from: b */
        public Object resolveResult() {
            return Integer.valueOf(this.stateValue);
        }

        @Override
        public Keyframe clone() {
            CustomKeyframe2 c1285b = new CustomKeyframe2(getRatio(), this.stateValue);
            c1285b.setInterpolatorValue(getInterpolatorValue());
            return c1285b;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe
        /* renamed from: a */
        public void updateContent(Object obj) {
            if (obj != null && obj.getClass() == Integer.class) {
                this.stateValue = ((Integer) obj).intValue();
                this.isEnabled = true;
            }
        }


    }

    /* compiled from: Keyframe.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.f$a */
    /* loaded from: classes.dex */
    static class CustomKeyframe extends Keyframe {

        /* renamed from: d */
        float ratio2;

        CustomKeyframe(float f, float f2) {
            this.ratio = f;
            this.ratio2 = f2;
            this.fieldVal = Float.TYPE;
            this.isEnabled = true;
        }

        CustomKeyframe(float f) {
            this.ratio = f;
            this.fieldVal = Float.TYPE;
        }

        /* renamed from: f */
        public float getRatio2() {
            return this.ratio2;
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe
        /* renamed from: b */
        public Object resolveResult() {
            return Float.valueOf(this.ratio2);
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe
        /* renamed from: a */
        public void updateContent(Object obj) {
            if (obj != null && obj.getClass() == Float.class) {
                this.ratio2 = ((Float) obj).floatValue();
                this.isEnabled = true;
            }
        }

        @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe
        /* renamed from: g */
        public CustomKeyframe clone() {
            CustomKeyframe c1284a = new CustomKeyframe(getRatio(), this.ratio2);
            c1284a.setInterpolatorValue(getInterpolatorValue());
            return c1284a;
        }
    }
}
