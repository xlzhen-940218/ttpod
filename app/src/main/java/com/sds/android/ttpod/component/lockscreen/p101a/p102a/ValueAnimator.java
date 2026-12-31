package com.sds.android.ttpod.component.lockscreen.p101a.p102a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.sds.android.ttpod.component.lockscreen.p101a.p102a.Animator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.l */
/* loaded from: classes.dex */
public class ValueAnimator extends Animator {

    /* renamed from: h */
    private static ThreadLocal<UiHandler> threadLocal = new ThreadLocal<>();

    /* renamed from: i */
    private static final ThreadLocal<ArrayList<ValueAnimator>> CONST_THREAD_LOCAL = new ThreadLocal<ArrayList<ValueAnimator>>() { // from class: com.sds.android.ttpod.component.lockscreen.a.a.l.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<ValueAnimator> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: j */
    private static final ThreadLocal<ArrayList<ValueAnimator>> CONST_THREAD_LOCAL2 = new ThreadLocal<ArrayList<ValueAnimator>>() { // from class: com.sds.android.ttpod.component.lockscreen.a.a.l.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<ValueAnimator> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: k */
    private static final ThreadLocal<ArrayList<ValueAnimator>> CONST_THREAD_LOCAL3 = new ThreadLocal<ArrayList<ValueAnimator>>() { // from class: com.sds.android.ttpod.component.lockscreen.a.a.l.3
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<ValueAnimator> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: l */
    private static final ThreadLocal<ArrayList<ValueAnimator>> CONST_THREAD_LOCAL4 = new ThreadLocal<ArrayList<ValueAnimator>>() { // from class: com.sds.android.ttpod.component.lockscreen.a.a.l.4
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<ValueAnimator> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: m */
    private static final ThreadLocal<ArrayList<ValueAnimator>> CONST_THREAD_LOCAL5 = new ThreadLocal<ArrayList<ValueAnimator>>() { // from class: com.sds.android.ttpod.component.lockscreen.a.a.l.5
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<ValueAnimator> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: n */
    private static final Interpolator CONST_INTERPOLATOR = new AccelerateDecelerateInterpolator();

    /* renamed from: o */
    private static final TypeEvaluator CONST_TYPE_EVALUATOR = new IntEvaluator();

    /* renamed from: p */
    private static final TypeEvaluator CONST_TYPE_EVALUATOR2 = new FloatEvaluator();

    /* renamed from: z */
    private static long timeMs = 10;

    /* renamed from: b */
    long timeMs2;

    /* renamed from: f */
    PropertyValuesHolder[] propertyValuesHolderArray;

    /* renamed from: g */
    HashMap<String, PropertyValuesHolder> propertyValuesHolderMap;

    /* renamed from: u */
    private long timeMs3;

    /* renamed from: c */
    long timeMs4 = -1;

    /* renamed from: q */
    private boolean isEnabled = false;

    /* renamed from: r */
    private int stateValue = 0;

    /* renamed from: s */
    private float ratio = 0.0f;

    /* renamed from: t */
    private boolean isEnabled2 = false;

    /* renamed from: d */
    int stateValue2 = 0;

    /* renamed from: v */
    private boolean isEnabled3 = false;

    /* renamed from: w */
    private boolean isEnabled4 = false;

    /* renamed from: e */
    boolean isEnabled5 = false;

    /* renamed from: x */
    private long timeMs5 = 300;

    /* renamed from: y */
    private long timeMs6 = 0;

    /* renamed from: A */
    private int stateValue3 = 0;

    /* renamed from: B */
    private int stateValue4 = 1;

    /* renamed from: C */
    private Interpolator interpolator = CONST_INTERPOLATOR;

    /* renamed from: D */
    private ArrayList<ActionCallback2> interfaceC1309bList = null;

    /* compiled from: ValueAnimator.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.l$b */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleValueAnimator(ValueAnimator valueAnimator);
    }

    /* renamed from: a */
    public void updateContent5(int... iArr) {
        if (iArr != null && iArr.length != 0) {
            if (this.propertyValuesHolderArray == null || this.propertyValuesHolderArray.length == 0) {
                updateContent2(PropertyValuesHolder.getPropertyValuesHolder("", iArr));
            } else {
                this.propertyValuesHolderArray[0].updateContent3(iArr);
            }
            this.isEnabled5 = false;
        }
    }

    /* renamed from: a */
    public void updateContent6(float... fArr) {
        if (fArr != null && fArr.length != 0) {
            if (this.propertyValuesHolderArray == null || this.propertyValuesHolderArray.length == 0) {
                updateContent2(PropertyValuesHolder.getPropertyValuesHolder2("", fArr));
            } else {
                this.propertyValuesHolderArray[0].updateContent4(fArr);
            }
            this.isEnabled5 = false;
        }
    }

    /* renamed from: a */
    public void updateContent2(PropertyValuesHolder... propertyValuesHolderArr) {
        int length = propertyValuesHolderArr.length;
        this.propertyValuesHolderArray = propertyValuesHolderArr;
        this.propertyValuesHolderMap = new HashMap<>(length);
        for (PropertyValuesHolder propertyValuesHolder : propertyValuesHolderArr) {
            this.propertyValuesHolderMap.put(propertyValuesHolder.getTextValue(), propertyValuesHolder);
        }
        this.isEnabled5 = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void performAction3() {
        if (!this.isEnabled5) {
            int length = this.propertyValuesHolderArray.length;
            for (int i = 0; i < length; i++) {
                this.propertyValuesHolderArray[i].performAction();
            }
            this.isEnabled5 = true;
        }
    }

    /* renamed from: b */
    public ValueAnimator getValueAnimator(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Animators cannot have negative duration: " + j);
        }
        this.timeMs5 = j;
        return this;
    }

    /* renamed from: c */
    public void updateContent(long j) {
        performAction3();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.stateValue2 != 1) {
            this.timeMs4 = j;
            this.stateValue2 = 2;
        }
        this.timeMs2 = currentAnimationTimeMillis - j;
        checkCondition(currentAnimationTimeMillis);
    }

    /* renamed from: g */
    public long computeValue() {
        if (!this.isEnabled5 || this.stateValue2 == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.timeMs2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ValueAnimator.java */
    /* renamed from: com.sds.android.ttpod.component.lockscreen.a.a.l$a */
    /* loaded from: classes.dex */
    public static class UiHandler extends Handler {
        private UiHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z;
            int i;
            ArrayList arrayList = (ArrayList) ValueAnimator.CONST_THREAD_LOCAL.get();
            ArrayList arrayList2 = (ArrayList) ValueAnimator.CONST_THREAD_LOCAL3.get();
            switch (message.what) {
                case 0:
                    ArrayList arrayList3 = (ArrayList) ValueAnimator.CONST_THREAD_LOCAL2.get();
                    if (arrayList.size() <= 0 && arrayList2.size() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (arrayList3.size() > 0) {
                        ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                        arrayList3.clear();
                        int size = arrayList4.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ValueAnimator valueAnimator = (ValueAnimator) arrayList4.get(i2);
                            if (valueAnimator.timeMs6 == 0) {
                                valueAnimator.performAction();
                            } else {
                                arrayList2.add(valueAnimator);
                            }
                        }
                    }
                    break;
                case 1:
                    z = true;
                    break;
                default:
                    return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) ValueAnimator.CONST_THREAD_LOCAL5.get();
            ArrayList arrayList6 = (ArrayList) ValueAnimator.CONST_THREAD_LOCAL4.get();
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ValueAnimator valueAnimator2 = (ValueAnimator) arrayList2.get(i3);
                if (valueAnimator2.checkCondition2(currentAnimationTimeMillis)) {
                    arrayList5.add(valueAnimator2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i4 = 0; i4 < size3; i4++) {
                    ValueAnimator valueAnimator3 = (ValueAnimator) arrayList5.get(i4);
                    valueAnimator3.performAction();
                    valueAnimator3.isEnabled3 = true;
                    arrayList2.remove(valueAnimator3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                ValueAnimator valueAnimator4 = (ValueAnimator) arrayList.get(i5);
                if (valueAnimator4.checkCondition(currentAnimationTimeMillis)) {
                    arrayList6.add(valueAnimator4);
                }
                if (arrayList.size() == size4) {
                    i = i5 + 1;
                } else {
                    size4--;
                    arrayList6.remove(valueAnimator4);
                    i = i5;
                }
                size4 = size4;
                i5 = i;
            }
            if (arrayList6.size() > 0) {
                int i6 = 0;
                while (true) {
                    int i7 = i6;
                    if (i7 < arrayList6.size()) {
                        ((ValueAnimator) arrayList6.get(i7)).performAction2();
                        i6 = i7 + 1;
                    } else {
                        arrayList6.clear();
                    }
                }
            }
            if (z) {
                if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                    sendEmptyMessageDelayed(1, Math.max(0L, ValueAnimator.timeMs - (AnimationUtils.currentAnimationTimeMillis() - currentAnimationTimeMillis)));
                }
            }
        }
    }

    /* renamed from: a */
    public void setStateValue3(int i) {
        this.stateValue3 = i;
    }

    /* renamed from: a */
    public void handleInterpolator(Interpolator interpolator) {
        if (interpolator != null) {
            this.interpolator = interpolator;
        } else {
            this.interpolator = new LinearInterpolator();
        }
    }

    /* renamed from: a */
    private void updateContent3(boolean z) {
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("Animators may only be run on Looper threads");
        }
        this.isEnabled = z;
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.isEnabled4 = true;
        this.isEnabled2 = false;
        CONST_THREAD_LOCAL2.get().add(this);
        if (this.timeMs6 == 0) {
            updateContent(computeValue());
            this.stateValue2 = 0;
            this.isEnabled3 = true;
            if (this.interfaceC1283aList != null) {
                ArrayList arrayList = (ArrayList) this.interfaceC1283aList.clone();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Animator.ActionCallback) arrayList.get(i)).handleAnimator3(this);
                }
            }
        }
        UiHandler handlerC1308a = threadLocal.get();
        if (handlerC1308a == null) {
            handlerC1308a = new UiHandler();
            threadLocal.set(handlerC1308a);
        }
        handlerC1308a.sendEmptyMessage(0);
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Animator
    /* renamed from: a */
    public void performAction5() {
        updateContent3(false);
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Animator
    /* renamed from: b */
    public void performAction4() {
        if (this.stateValue2 != 0 || CONST_THREAD_LOCAL2.get().contains(this) || CONST_THREAD_LOCAL3.get().contains(this)) {
            if (this.isEnabled3 && this.interfaceC1283aList != null) {
                Iterator it = ((ArrayList) this.interfaceC1283aList.clone()).iterator();
                while (it.hasNext()) {
                    ((Animator.ActionCallback) it.next()).handleAnimator2(this);
                }
            }
            performAction2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void performAction2() {
        CONST_THREAD_LOCAL.get().remove(this);
        CONST_THREAD_LOCAL2.get().remove(this);
        CONST_THREAD_LOCAL3.get().remove(this);
        this.stateValue2 = 0;
        if (this.isEnabled3 && this.interfaceC1283aList != null) {
            ArrayList arrayList = (ArrayList) this.interfaceC1283aList.clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animator.ActionCallback) arrayList.get(i)).executePlayLocalRandom(this);
            }
        }
        this.isEnabled3 = false;
        this.isEnabled4 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void performAction() {
        performAction3();
        CONST_THREAD_LOCAL.get().add(this);
        if (this.timeMs6 > 0 && this.interfaceC1283aList != null) {
            ArrayList arrayList = (ArrayList) this.interfaceC1283aList.clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animator.ActionCallback) arrayList.get(i)).handleAnimator3(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean checkCondition2(long j) {
        if (!this.isEnabled2) {
            this.isEnabled2 = true;
            this.timeMs3 = j;
        } else {
            long j2 = j - this.timeMs3;
            if (j2 > this.timeMs6) {
                this.timeMs2 = j - (j2 - this.timeMs6);
                this.stateValue2 = 1;
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    boolean checkCondition(long j) {
        float f;
        boolean z = false;
        if (this.stateValue2 == 0) {
            this.stateValue2 = 1;
            if (this.timeMs4 < 0) {
                this.timeMs2 = j;
            } else {
                this.timeMs2 = j - this.timeMs4;
                this.timeMs4 = -1L;
            }
        }
        switch (this.stateValue2) {
            case 1:
            case 2:
                float f2 = this.timeMs5 > 0 ? ((float) (j - this.timeMs2)) / ((float) this.timeMs5) : 1.0f;
                if (f2 < 1.0f) {
                    f = f2;
                } else if (this.stateValue < this.stateValue3 || this.stateValue3 == -1) {
                    if (this.interfaceC1283aList != null) {
                        int size = this.interfaceC1283aList.size();
                        for (int i = 0; i < size; i++) {
                            this.interfaceC1283aList.get(i).handleAnimator(this);
                        }
                    }
                    if (this.stateValue4 == 2) {
                        this.isEnabled = !this.isEnabled;
                    }
                    this.stateValue += (int) f2;
                    f = f2 % 1.0f;
                    this.timeMs2 += this.timeMs5;
                } else {
                    f = Math.min(f2, 1.0f);
                    z = true;
                }
                if (this.isEnabled) {
                    f = 1.0f - f;
                }
                handleRatio(f);
                break;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void handleRatio(float f) {
        float interpolation = this.interpolator.getInterpolation(f);
        this.ratio = interpolation;
        int length = this.propertyValuesHolderArray.length;
        for (int i = 0; i < length; i++) {
            this.propertyValuesHolderArray[i].handleRatio(interpolation);
        }
        if (this.interfaceC1309bList != null) {
            int size = this.interfaceC1309bList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.interfaceC1309bList.get(i2).handleValueAnimator(this);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p102a.Animator
    /* renamed from: f */
    public ValueAnimator clone() {
        ValueAnimator valueAnimator = (ValueAnimator) super.clone();
        if (this.interfaceC1309bList != null) {
            ArrayList<ActionCallback2> arrayList = this.interfaceC1309bList;
            valueAnimator.interfaceC1309bList = new ArrayList<>();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                valueAnimator.interfaceC1309bList.add(arrayList.get(i));
            }
        }
        valueAnimator.timeMs4 = -1L;
        valueAnimator.isEnabled = false;
        valueAnimator.stateValue = 0;
        valueAnimator.isEnabled5 = false;
        valueAnimator.stateValue2 = 0;
        valueAnimator.isEnabled2 = false;
        PropertyValuesHolder[] propertyValuesHolderArr = this.propertyValuesHolderArray;
        if (propertyValuesHolderArr != null) {
            int length = propertyValuesHolderArr.length;
            valueAnimator.propertyValuesHolderArray = new PropertyValuesHolder[length];
            valueAnimator.propertyValuesHolderMap = new HashMap<>(length);
            for (int i2 = 0; i2 < length; i2++) {
                PropertyValuesHolder clone = propertyValuesHolderArr[i2].clone();
                valueAnimator.propertyValuesHolderArray[i2] = clone;
                valueAnimator.propertyValuesHolderMap.put(clone.getTextValue(), clone);
            }
        }
        return valueAnimator;
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.propertyValuesHolderArray != null) {
            for (int i = 0; i < this.propertyValuesHolderArray.length; i++) {
                str = str + "\n    " + this.propertyValuesHolderArray[i].toString();
            }
        }
        return str;
    }
}
