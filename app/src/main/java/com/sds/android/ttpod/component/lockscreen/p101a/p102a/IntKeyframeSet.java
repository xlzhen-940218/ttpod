package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.view.animation.Interpolator;
import com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.e */
/* loaded from: classes.dex */
public class IntKeyframeSet extends KeyframeSet {

    /* renamed from: g */
    private int stateValue;

    /* renamed from: h */
    private int stateValue2;

    /* renamed from: i */
    private int stateValue3;

    /* renamed from: j */
    private boolean isEnabled2;

    public IntKeyframeSet(Keyframe.CustomKeyframe2... c1285bArr) {
        super(c1285bArr);
        this.isEnabled2 = true;
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.KeyframeSet
    /* renamed from: a */
    public Object resolveResult(float f) {
        return Integer.valueOf(computeValue(f));
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.KeyframeSet
    /* renamed from: a */
    public IntKeyframeSet clone() {
        ArrayList<Keyframe> arrayList = this.keyframeList;
        int size = this.keyframeList.size();
        Keyframe.CustomKeyframe2[] c1285bArr = new Keyframe.CustomKeyframe2[size];
        for (int i = 0; i < size; i++) {
            c1285bArr[i] = (Keyframe.CustomKeyframe2) arrayList.get(i).clone();
        }
        return new IntKeyframeSet(c1285bArr);
    }

    /* renamed from: b */
    public int computeValue(float f) {
        int i = 1;
        if (this.stateValue4 == 2) {
            if (this.isEnabled2) {
                this.isEnabled2 = false;
                this.stateValue = ((Keyframe.CustomKeyframe2) this.keyframeList.get(0)).getStateValue();
                this.stateValue2 = ((Keyframe.CustomKeyframe2) this.keyframeList.get(1)).getStateValue();
                this.stateValue3 = this.stateValue2 - this.stateValue;
            }
            if (this.interpolator != null) {
                f = this.interpolator.getInterpolation(f);
            }
            if (this.typeEvaluator == null) {
                return this.stateValue + ((int) (this.stateValue3 * f));
            }
            return ((Number) this.typeEvaluator.getFloat(f, Integer.valueOf(this.stateValue), Integer.valueOf(this.stateValue2))).intValue();
        } else if (f <= 0.0f) {
            Keyframe.CustomKeyframe2 c1285b = (Keyframe.CustomKeyframe2) this.keyframeList.get(0);
            Keyframe.CustomKeyframe2 c1285b2 = (Keyframe.CustomKeyframe2) this.keyframeList.get(1);
            int getStateValue = c1285b.getStateValue();
            int m6068f2 = c1285b2.getStateValue();
            float c = c1285b.getRatio();
            float c2 = c1285b2.getRatio();
            Interpolator d = c1285b2.getInterpolatorValue();
            if (d != null) {
                f = d.getInterpolation(f);
            }
            float f2 = (f - c) / (c2 - c);
            return this.typeEvaluator == null ? ((int) (f2 * (m6068f2 - getStateValue))) + getStateValue : ((Number) this.typeEvaluator.getFloat(f2, Integer.valueOf(getStateValue), Integer.valueOf(m6068f2))).intValue();
        } else if (f >= 1.0f) {
            Keyframe.CustomKeyframe2 c1285b3 = (Keyframe.CustomKeyframe2) this.keyframeList.get(this.stateValue4 - 2);
            Keyframe.CustomKeyframe2 c1285b4 = (Keyframe.CustomKeyframe2) this.keyframeList.get(this.stateValue4 - 1);
            int m6068f3 = c1285b3.getStateValue();
            int m6068f4 = c1285b4.getStateValue();
            float c3 = c1285b3.getRatio();
            float c4 = c1285b4.getRatio();
            Interpolator d2 = c1285b4.getInterpolatorValue();
            if (d2 != null) {
                f = d2.getInterpolation(f);
            }
            float f3 = (f - c3) / (c4 - c3);
            return this.typeEvaluator == null ? ((int) (f3 * (m6068f4 - m6068f3))) + m6068f3 : ((Number) this.typeEvaluator.getFloat(f3, Integer.valueOf(m6068f3), Integer.valueOf(m6068f4))).intValue();
        } else {
            Keyframe.CustomKeyframe2 c1285b5 = (Keyframe.CustomKeyframe2) this.keyframeList.get(0);
            while (true) {
                Keyframe.CustomKeyframe2 c1285b6 = c1285b5;
                if (i < this.stateValue4) {
                    c1285b5 = (Keyframe.CustomKeyframe2) this.keyframeList.get(i);
                    if (f >= c1285b5.getRatio()) {
                        i++;
                    } else {
                        Interpolator d3 = c1285b5.getInterpolatorValue();
                        if (d3 != null) {
                            f = d3.getInterpolation(f);
                        }
                        float c5 = (f - c1285b6.getRatio()) / (c1285b5.getRatio() - c1285b6.getRatio());
                        int m6068f5 = c1285b6.getStateValue();
                        int m6068f6 = c1285b5.getStateValue();
                        return this.typeEvaluator == null ? ((int) ((m6068f6 - m6068f5) * c5)) + m6068f5 : ((Number) this.typeEvaluator.getFloat(c5, Integer.valueOf(m6068f5), Integer.valueOf(m6068f6))).intValue();
                    }
                } else {
                    return ((Number) this.keyframeList.get(this.stateValue4 - 1).resolveResult()).intValue();
                }
            }
        }
    }
}
