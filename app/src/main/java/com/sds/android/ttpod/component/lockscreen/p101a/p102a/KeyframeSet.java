package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.view.animation.Interpolator;
import com.sds.android.ttpod.component.lockscreen.p101a.p102a.Keyframe;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.g */
/* loaded from: classes.dex */
public class KeyframeSet {

    /* renamed from: a */
    int stateValue4;

    /* renamed from: b */
    Keyframe keyframe;

    /* renamed from: c */
    Keyframe keyframe2;

    /* renamed from: d */
    Interpolator interpolator;

    /* renamed from: e */
    ArrayList<Keyframe> keyframeList = new ArrayList<>();

    /* renamed from: f */
    TypeEvaluator typeEvaluator;

    public KeyframeSet(Keyframe... keyframeArr) {
        this.stateValue4 = keyframeArr.length;
        this.keyframeList.addAll(Arrays.asList(keyframeArr));
        this.keyframe = this.keyframeList.get(0);
        this.keyframe2 = this.keyframeList.get(this.stateValue4 - 1);
        this.interpolator = this.keyframe2.getInterpolatorValue();
    }

    /* renamed from: a */
    public static KeyframeSet getKeyframeSet(int... iArr) {
        int length = iArr.length;
        Keyframe.CustomKeyframe2[] c1285bArr = new Keyframe.CustomKeyframe2[Math.max(length, 2)];
        if (length == 1) {
            c1285bArr[0] = (Keyframe.CustomKeyframe2) Keyframe.getKeyframe4(0.0f);
            c1285bArr[1] = (Keyframe.CustomKeyframe2) Keyframe.getKeyframe2(1.0f, iArr[0]);
        } else {
            c1285bArr[0] = (Keyframe.CustomKeyframe2) Keyframe.getKeyframe2(0.0f, iArr[0]);
            for (int i = 1; i < length; i++) {
                c1285bArr[i] = (Keyframe.CustomKeyframe2) Keyframe.getKeyframe2(i / (length - 1), iArr[i]);
            }
        }
        return new IntKeyframeSet(c1285bArr);
    }

    /* renamed from: a */
    public static KeyframeSet getKeyframeSet2(float... fArr) {
        int length = fArr.length;
        Keyframe.CustomKeyframe[] c1284aArr = new Keyframe.CustomKeyframe[Math.max(length, 2)];
        if (length == 1) {
            c1284aArr[0] = (Keyframe.CustomKeyframe) Keyframe.getKeyframe(0.0f);
            c1284aArr[1] = (Keyframe.CustomKeyframe) Keyframe.getKeyframe3(1.0f, fArr[0]);
        } else {
            c1284aArr[0] = (Keyframe.CustomKeyframe) Keyframe.getKeyframe3(0.0f, fArr[0]);
            for (int i = 1; i < length; i++) {
                c1284aArr[i] = (Keyframe.CustomKeyframe) Keyframe.getKeyframe3(i / (length - 1), fArr[i]);
            }
        }
        return new FloatKeyframeSet(c1284aArr);
    }

    /* renamed from: a */
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
        this.typeEvaluator = typeEvaluator;
    }

    @Override // 
    /* renamed from: b */
    public KeyframeSet clone() {
        ArrayList<Keyframe> arrayList = this.keyframeList;
        int size = this.keyframeList.size();
        Keyframe[] keyframeArr = new Keyframe[size];
        for (int i = 0; i < size; i++) {
            keyframeArr[i] = arrayList.get(i).clone();
        }
        return new KeyframeSet(keyframeArr);
    }

    /* renamed from: a */
    public Object resolveResult(float f) {
        if (this.stateValue4 == 2) {
            if (this.interpolator != null) {
                f = this.interpolator.getInterpolation(f);
            }
            return this.typeEvaluator.getFloat(f, this.keyframe.resolveResult(), this.keyframe2.resolveResult());
        } else if (f <= 0.0f) {
            Keyframe keyframe = this.keyframeList.get(1);
            Interpolator getInterpolatorValue = keyframe.getInterpolatorValue();
            if (getInterpolatorValue != null) {
                f = getInterpolatorValue.getInterpolation(f);
            }
            float getRatio = this.keyframe.getRatio();
            return this.typeEvaluator.getFloat((f - getRatio) / (keyframe.getRatio() - getRatio), this.keyframe.resolveResult(), keyframe.resolveResult());
        } else if (f >= 1.0f) {
            Keyframe keyframe2 = this.keyframeList.get(this.stateValue4 - 2);
            Interpolator m6074d2 = this.keyframe2.getInterpolatorValue();
            if (m6074d2 != null) {
                f = m6074d2.getInterpolation(f);
            }
            float m6075c2 = keyframe2.getRatio();
            return this.typeEvaluator.getFloat((f - m6075c2) / (this.keyframe2.getRatio() - m6075c2), keyframe2.resolveResult(), this.keyframe2.resolveResult());
        } else {
            Keyframe keyframe3 = this.keyframe;
            int i = 1;
            while (i < this.stateValue4) {
                Keyframe keyframe4 = this.keyframeList.get(i);
                if (f >= keyframe4.getRatio()) {
                    i++;
                    keyframe3 = keyframe4;
                } else {
                    Interpolator m6074d3 = keyframe4.getInterpolatorValue();
                    if (m6074d3 != null) {
                        f = m6074d3.getInterpolation(f);
                    }
                    float m6075c3 = keyframe3.getRatio();
                    return this.typeEvaluator.getFloat((f - m6075c3) / (keyframe4.getRatio() - m6075c3), keyframe3.resolveResult(), keyframe4.resolveResult());
                }
            }
            return this.keyframe2.resolveResult();
        }
    }

    public String toString() {
        String str = " ";
        int i = 0;
        while (i < this.stateValue4) {
            String str2 = str + this.keyframeList.get(i).resolveResult() + "  ";
            i++;
            str = str2;
        }
        return str;
    }
}
