package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.view.animation.Interpolator;
import com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.c */
/* loaded from: classes.dex */
class FloatKeyframeSet extends KeyframeSet {

    /* renamed from: g */
    private float ratio;

    /* renamed from: h */
    private float ratio2;

    /* renamed from: i */
    private float ratio3;

    /* renamed from: j */
    private boolean isEnabled;

    public FloatKeyframeSet(Keyframe.CustomKeyframe... c1284aArr) {
        super(c1284aArr);
        this.isEnabled = true;
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.KeyframeSet
    /* renamed from: a */
    public Object resolveResult(float f) {
        return Float.valueOf(computeValue2(f));
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.KeyframeSet
    /* renamed from: a */
    public FloatKeyframeSet clone() {
        ArrayList<Keyframe> arrayList = this.keyframeList;
        int size = this.keyframeList.size();
        Keyframe.CustomKeyframe[] c1284aArr = new Keyframe.CustomKeyframe[size];
        for (int i = 0; i < size; i++) {
            c1284aArr[i] = (Keyframe.CustomKeyframe) arrayList.get(i).clone();
        }
        return new FloatKeyframeSet(c1284aArr);
    }

    /* renamed from: b */
    public float computeValue2(float f) {
        int i = 1;
        if (this.stateValue4 == 2) {
            if (this.isEnabled) {
                this.isEnabled = false;
                this.ratio = ((Keyframe.CustomKeyframe) this.keyframeList.get(0)).getRatio2();
                this.ratio2 = ((Keyframe.CustomKeyframe) this.keyframeList.get(1)).getRatio2();
                this.ratio3 = this.ratio2 - this.ratio;
            }
            if (this.interpolator != null) {
                f = this.interpolator.getInterpolation(f);
            }
            if (this.typeEvaluator == null) {
                return this.ratio + (this.ratio3 * f);
            }
            return ((Number) this.typeEvaluator.getFloat(f, Float.valueOf(this.ratio), Float.valueOf(this.ratio2))).floatValue();
        } else if (f <= 0.0f) {
            Keyframe.CustomKeyframe c1284a = (Keyframe.CustomKeyframe) this.keyframeList.get(0);
            Keyframe.CustomKeyframe c1284a2 = (Keyframe.CustomKeyframe) this.keyframeList.get(1);
            float getRatio2 = c1284a.getRatio2();
            float m6073f2 = c1284a2.getRatio2();
            float c = c1284a.getRatio();
            float c2 = c1284a2.getRatio();
            Interpolator d = c1284a2.getInterpolatorValue();
            if (d != null) {
                f = d.getInterpolation(f);
            }
            float f2 = (f - c) / (c2 - c);
            return this.typeEvaluator == null ? (f2 * (m6073f2 - getRatio2)) + getRatio2 : ((Number) this.typeEvaluator.getFloat(f2, Float.valueOf(getRatio2), Float.valueOf(m6073f2))).floatValue();
        } else if (f >= 1.0f) {
            Keyframe.CustomKeyframe c1284a3 = (Keyframe.CustomKeyframe) this.keyframeList.get(this.stateValue4 - 2);
            Keyframe.CustomKeyframe c1284a4 = (Keyframe.CustomKeyframe) this.keyframeList.get(this.stateValue4 - 1);
            float m6073f3 = c1284a3.getRatio2();
            float m6073f4 = c1284a4.getRatio2();
            float c3 = c1284a3.getRatio();
            float c4 = c1284a4.getRatio();
            Interpolator d2 = c1284a4.getInterpolatorValue();
            if (d2 != null) {
                f = d2.getInterpolation(f);
            }
            float f3 = (f - c3) / (c4 - c3);
            return this.typeEvaluator == null ? (f3 * (m6073f4 - m6073f3)) + m6073f3 : ((Number) this.typeEvaluator.getFloat(f3, Float.valueOf(m6073f3), Float.valueOf(m6073f4))).floatValue();
        } else {
            Keyframe.CustomKeyframe c1284a5 = (Keyframe.CustomKeyframe) this.keyframeList.get(0);
            while (true) {
                Keyframe.CustomKeyframe c1284a6 = c1284a5;
                if (i < this.stateValue4) {
                    c1284a5 = (Keyframe.CustomKeyframe) this.keyframeList.get(i);
                    if (f >= c1284a5.getRatio()) {
                        i++;
                    } else {
                        Interpolator d3 = c1284a5.getInterpolatorValue();
                        if (d3 != null) {
                            f = d3.getInterpolation(f);
                        }
                        float c5 = (f - c1284a6.getRatio()) / (c1284a5.getRatio() - c1284a6.getRatio());
                        float m6073f5 = c1284a6.getRatio2();
                        float m6073f6 = c1284a5.getRatio2();
                        return this.typeEvaluator == null ? ((m6073f6 - m6073f5) * c5) + m6073f5 : ((Number) this.typeEvaluator.getFloat(c5, Float.valueOf(m6073f5), Float.valueOf(m6073f6))).floatValue();
                    }
                } else {
                    return ((Number) this.keyframeList.get(this.stateValue4 - 1).resolveResult()).floatValue();
                }
            }
        }
    }
}
