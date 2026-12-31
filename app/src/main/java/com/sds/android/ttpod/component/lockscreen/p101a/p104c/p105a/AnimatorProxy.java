package com.sds.android.ttpod.component.lockscreen.p101a.p104c.p105a;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.c.a.a */
/* loaded from: classes.dex */
public final class AnimatorProxy extends Animation {

    /* renamed from: a */
    public static final boolean CONST_ENABLED;

    /* renamed from: b */
    private static final WeakHashMap<View, AnimatorProxy> CONST_WEAK_HASH_MAP;

    /* renamed from: c */
    private final WeakReference<View> viewRef;

    /* renamed from: e */
    private boolean isEnabled;

    /* renamed from: g */
    private float ratio;

    /* renamed from: h */
    private float ratio2;

    /* renamed from: i */
    private float ratio3;

    /* renamed from: j */
    private float ratio4;

    /* renamed from: k */
    private float ratio5;

    /* renamed from: n */
    private float ratio6;

    /* renamed from: o */
    private float ratio7;

    /* renamed from: d */
    private final Camera camera = new Camera();

    /* renamed from: f */
    private float ratio8 = 1.0f;

    /* renamed from: l */
    private float ratio9 = 1.0f;

    /* renamed from: m */
    private float ratio10 = 1.0f;

    /* renamed from: p */
    private final RectF rectF = new RectF();

    /* renamed from: q */
    private final RectF rectF2 = new RectF();

    /* renamed from: r */
    private final Matrix matrix = new Matrix();

    static {
        CONST_ENABLED = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        CONST_WEAK_HASH_MAP = new WeakHashMap<>();
    }

    /* renamed from: a */
    public static AnimatorProxy getAnimatorProxy(View view) {
        AnimatorProxy animatorProxy = CONST_WEAK_HASH_MAP.get(view);
        if (animatorProxy == null || animatorProxy != view.getAnimation()) {
            AnimatorProxy animatorProxy2 = new AnimatorProxy(view);
            CONST_WEAK_HASH_MAP.put(view, animatorProxy2);
            return animatorProxy2;
        }
        return animatorProxy;
    }

    private AnimatorProxy(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.viewRef = new WeakReference<>(view);
    }

    /* renamed from: a */
    public float getRatio8() {
        return this.ratio8;
    }

    /* renamed from: a */
    public void handleRatio12(float f) {
        if (this.ratio8 != f) {
            this.ratio8 = f;
            View view = this.viewRef.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* renamed from: b */
    public float getRatio() {
        return this.ratio;
    }

    /* renamed from: b */
    public void handleRatio11(float f) {
        if (!this.isEnabled || this.ratio != f) {
            performAction2();
            this.isEnabled = true;
            this.ratio = f;
            performAction();
        }
    }

    /* renamed from: c */
    public float getRatio2() {
        return this.ratio2;
    }

    /* renamed from: c */
    public void handleRatio10(float f) {
        if (!this.isEnabled || this.ratio2 != f) {
            performAction2();
            this.isEnabled = true;
            this.ratio2 = f;
            performAction();
        }
    }

    /* renamed from: d */
    public float getRatio5() {
        return this.ratio5;
    }

    /* renamed from: d */
    public void handleRatio9(float f) {
        if (this.ratio5 != f) {
            performAction2();
            this.ratio5 = f;
            performAction();
        }
    }

    /* renamed from: e */
    public float getRatio3() {
        return this.ratio3;
    }

    /* renamed from: e */
    public void handleRatio8(float f) {
        if (this.ratio3 != f) {
            performAction2();
            this.ratio3 = f;
            performAction();
        }
    }

    /* renamed from: f */
    public float getRatio4() {
        return this.ratio4;
    }

    /* renamed from: f */
    public void handleRatio7(float f) {
        if (this.ratio4 != f) {
            performAction2();
            this.ratio4 = f;
            performAction();
        }
    }

    /* renamed from: g */
    public float getRatio9() {
        return this.ratio9;
    }

    /* renamed from: g */
    public void handleRatio6(float f) {
        if (this.ratio9 != f) {
            performAction2();
            this.ratio9 = f;
            performAction();
        }
    }

    /* renamed from: h */
    public float getRatio10() {
        return this.ratio10;
    }

    /* renamed from: h */
    public void handleRatio5(float f) {
        if (this.ratio10 != f) {
            performAction2();
            this.ratio10 = f;
            performAction();
        }
    }

    /* renamed from: i */
    public int computeValue4() {
        View view = this.viewRef.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    /* renamed from: a */
    public void updateContent2(int i) {
        View view = this.viewRef.get();
        if (view != null) {
            view.scrollTo(i, view.getScrollY());
        }
    }

    /* renamed from: j */
    public int computeValue3() {
        View view = this.viewRef.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    /* renamed from: b */
    public void updateContent(int i) {
        View view = this.viewRef.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i);
        }
    }

    /* renamed from: k */
    public float getRatio6() {
        return this.ratio6;
    }

    /* renamed from: i */
    public void handleRatio4(float f) {
        if (this.ratio6 != f) {
            performAction2();
            this.ratio6 = f;
            performAction();
        }
    }

    /* renamed from: l */
    public float getRatio7() {
        return this.ratio7;
    }

    /* renamed from: j */
    public void handleRatio3(float f) {
        if (this.ratio7 != f) {
            performAction2();
            this.ratio7 = f;
            performAction();
        }
    }

    /* renamed from: m */
    public float computeValue2() {
        View view = this.viewRef.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.ratio6;
    }

    /* renamed from: k */
    public void handleRatio2(float f) {
        View view = this.viewRef.get();
        if (view != null) {
            handleRatio4(f - view.getLeft());
        }
    }

    /* renamed from: n */
    public float computeValue() {
        View view = this.viewRef.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.ratio7;
    }

    /* renamed from: l */
    public void handleRatio(float f) {
        View view = this.viewRef.get();
        if (view != null) {
            handleRatio3(f - view.getTop());
        }
    }

    /* renamed from: o */
    private void performAction2() {
        View view = this.viewRef.get();
        if (view != null) {
            handleRectF(this.rectF, view);
        }
    }

    /* renamed from: p */
    private void performAction() {
        View view = this.viewRef.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.rectF2;
            handleRectF(rectF, view);
            rectF.union(this.rectF);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    /* renamed from: a */
    private void handleRectF(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.matrix;
        matrix.reset();
        handleMatrix(matrix, view);
        this.matrix.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        if (rectF.right < rectF.left) {
            float f = rectF.right;
            rectF.right = rectF.left;
            rectF.left = f;
        }
        if (rectF.bottom < rectF.top) {
            float f2 = rectF.top;
            rectF.top = rectF.bottom;
            rectF.bottom = f2;
        }
    }

    /* renamed from: a */
    private void handleMatrix(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z = this.isEnabled;
        float f = z ? this.ratio : width / 2.0f;
        float f2 = z ? this.ratio2 : height / 2.0f;
        float f3 = this.ratio3;
        float f4 = this.ratio4;
        float f5 = this.ratio5;
        if (f3 != 0.0f || f4 != 0.0f || f5 != 0.0f) {
            Camera camera = this.camera;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.ratio9;
        float f7 = this.ratio10;
        if (f6 != 1.0f || f7 != 1.0f) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.ratio6, this.ratio7);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        View view = this.viewRef.get();
        if (view != null) {
            transformation.setAlpha(this.ratio8);
            handleMatrix(transformation.getMatrix(), view);
        }
    }
}
