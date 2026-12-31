package com.sds.android.ttpod.component.scaleimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ImageViewTouch extends ImageView {

    /* renamed from: a */
    protected Matrix matrix;

    /* renamed from: b */
    protected Matrix matrix2;

    /* renamed from: c */
    protected final Matrix matrix3;

    /* renamed from: d */
    protected final RotateBitmap rotateBitmap;

    /* renamed from: e */
    protected Handler handler;

    /* renamed from: f */
    private final float[] floatArray;

    /* renamed from: g */
    private int stateValue;

    /* renamed from: h */
    private int stateValue2;

    /* renamed from: i */
    private float ratio;

    /* renamed from: j */
    private float ratio2;

    /* renamed from: k */
    private float ratio3;

    /* renamed from: l */
    private Runnable runnable;

    /* renamed from: a */
    public float getRatio() {
        return this.ratio;
    }

    /* renamed from: b */
    public float getRatio2() {
        return this.ratio2;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.stateValue = i3 - i;
        this.stateValue2 = i4 - i2;
        Runnable runnable = this.runnable;
        if (runnable != null) {
            this.runnable = null;
            runnable.run();
        }
        if (this.rotateBitmap.getBitmap() != null) {
            handleRotateBitmap2(this.rotateBitmap, this.matrix);
            setImageMatrix(getMatrix());
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        handleBitmap2(bitmap, 0);
    }

    /* renamed from: a */
    private void handleBitmap2(Bitmap bitmap, int i) {
        super.setImageBitmap(bitmap);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setDither(true);
        }
        this.rotateBitmap.getBitmap();
        this.rotateBitmap.setBitmap(bitmap);
        this.rotateBitmap.setStateValue(i);
    }

    /* renamed from: c */
    public void performAction2() {
        handleBitmap((Bitmap) null, true);
    }

    /* renamed from: a */
    public void handleBitmap(Bitmap bitmap, boolean z) {
        handleRotateBitmap(new RotateBitmap(bitmap), z);
    }

    /* renamed from: a */
    public void handleRotateBitmap(final RotateBitmap rotateBitmap, final boolean z) {
        if (getWidth() <= 0) {
            this.runnable = new Runnable() { // from class: com.sds.android.ttpod.component.scaleimage.ImageViewTouch.1
                @Override // java.lang.Runnable
                public void run() {
                    ImageViewTouch.this.handleRotateBitmap(rotateBitmap, z);
                }
            };
            return;
        }
        if (rotateBitmap.getBitmap() != null) {
            handleRotateBitmap2(rotateBitmap, this.matrix);
            handleBitmap2(rotateBitmap.getBitmap(), rotateBitmap.getStateValue());
        } else {
            this.matrix.reset();
            setImageBitmap(null);
        }
        if (z) {
            this.matrix2.reset();
        }
        setImageMatrix(getMatrix());
        this.ratio3 = computeValue3(this.matrix);
        this.ratio = 2.0f;
        this.ratio2 = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void updateContent2(boolean z, boolean z2) {
        updateContent(z, z2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateContent(boolean z, boolean z2, boolean z3) {
        float f = 0;
        float f2 = 0.0f;
        if (this.rotateBitmap.getBitmap() != null) {
            Matrix getMatrix = getMatrix();
            RectF rectF = new RectF(0.0f, 0.0f, this.rotateBitmap.getBitmap().getWidth(), this.rotateBitmap.getBitmap().getHeight());
            getMatrix.mapRect(rectF);
            float height = rectF.height();
            float width = rectF.width();
            if (z2) {
                int height2 = getHeight();
                if (height < height2) {
                    f = ((height2 - height) / 2.0f) - rectF.top;
                } else if (rectF.top > 0.0f) {
                    f = -rectF.top;
                } else if (rectF.bottom < height2) {
                    f = getHeight() - rectF.bottom;
                }
                if (z) {
                    int width2 = getWidth();
                    if (width < width2) {
                        f2 = ((width2 - width) / 2.0f) - rectF.left;
                    } else if (rectF.left > 0.0f) {
                        f2 = -rectF.left;
                    } else if (rectF.right < width2) {
                        f2 = width2 - rectF.right;
                    }
                }
                handleRatio7(f2, f);
                if (z3) {
                    setImageMatrix(getMatrix());
                    return;
                }
                return;
            }
            f = 0.0f;
            if (z) {
            }
            handleRatio7(f2, f);
            if (z3) {
            }
        }
    }

    public ImageViewTouch(Context context) {
        super(context);
        this.matrix = new Matrix();
        this.matrix2 = new Matrix();
        this.matrix3 = new Matrix();
        this.floatArray = new float[9];
        this.rotateBitmap = new RotateBitmap(null);
        this.stateValue = -1;
        this.stateValue2 = -1;
        this.handler = new Handler();
        this.runnable = null;
        performAction();
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.matrix = new Matrix();
        this.matrix2 = new Matrix();
        this.matrix3 = new Matrix();
        this.floatArray = new float[9];
        this.rotateBitmap = new RotateBitmap(null);
        this.stateValue = -1;
        this.stateValue2 = -1;
        this.handler = new Handler();
        this.runnable = null;
        performAction();
    }

    /* renamed from: f */
    private void performAction() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: a */
    protected float computeValue2(Matrix matrix, int i) {
        matrix.getValues(this.floatArray);
        return this.floatArray[i];
    }

    /* renamed from: a */
    protected float computeValue3(Matrix matrix) {
        return computeValue2(matrix, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public float computeValue() {
        return computeValue3(this.matrix2);
    }

    /* renamed from: a */
    private void handleRotateBitmap2(RotateBitmap rotateBitmap, Matrix matrix) {
        float width = getWidth();
        float height = getHeight();
        float computeValue = rotateBitmap.computeValue();
        float computeValue2 = rotateBitmap.computeValue2();
        matrix.reset();
        float min = Math.min(width / computeValue, height / computeValue2);
        matrix.postConcat(rotateBitmap.getMatrix());
        matrix.postScale(min, min);
        matrix.postTranslate((width - (computeValue * min)) / 2.0f, (height - (computeValue2 * min)) / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public Matrix getMatrix() {
        this.matrix3.set(this.matrix);
        this.matrix3.postConcat(this.matrix2);
        return this.matrix3;
    }

    /* renamed from: a */
    protected void handleRatio6(float f, float f2, float f3) {
        if (f > this.ratio) {
            f = this.ratio;
        }
        float computeValue = f / computeValue();
        this.matrix2.postScale(computeValue, computeValue, f2, f3);
        setImageMatrix(getMatrix());
        updateContent2(true, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleRatio8(float f) {
        handleRatio6(f, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void handleRatio3(float f, float f2, float f3) {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        handleRatio4(width - f2, height - f3);
        handleRatio6(f, width, height);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void handleRatio2(float f, float f2, float f3) {
        float computeValue = f / computeValue();
        this.matrix2.postScale(computeValue, computeValue, f2, f3);
        setImageMatrix(getMatrix());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void handleRatio(float f, float f2, float f3) {
        float computeValue = f / computeValue();
        this.matrix2.postScale(computeValue, computeValue, f2, f3);
        getMatrix();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleRatio5(float f, float f2, float f3, float f4) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, f3, f4);
        scaleAnimation.setDuration(500L);
        startAnimation(scaleAnimation);
    }

    /* renamed from: a */
    protected void handleRatio7(float f, float f2) {
        this.matrix2.postTranslate(f, f2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void handleRatio4(float f, float f2) {
        handleRatio7(f, f2);
        setImageMatrix(getMatrix());
    }
}
