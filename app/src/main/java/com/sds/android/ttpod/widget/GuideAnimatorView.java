package com.sds.android.ttpod.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Iterator;

@TargetApi(11)
/* loaded from: classes.dex */
public class GuideAnimatorView extends View implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    private Bitmap bitmap;

    /* renamed from: b */
    private Bitmap[] bitmapArray;

    /* renamed from: c */
    private  ArrayList<GuideHolder> guideHolderList;

    /* renamed from: d */
    private long timeMs;

    public GuideAnimatorView(Context context) {
        super(context);
    }

    public GuideAnimatorView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public void setDrawableResourceId(int... iArr) {
        this.bitmap = null;
        int length = iArr != null ? iArr.length : 0;
        this.bitmapArray = new Bitmap[length];
        for (int i = 0; i < length; i++) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) getResources().getDrawable(iArr[i]);
            if (this.bitmap == null) {
                this.bitmap = bitmapDrawable.getBitmap();
            }
            this.bitmapArray[i] = bitmapDrawable.getBitmap();
        }
    }

    /* renamed from: b */
    private GuideHolder getGuideHolder(int i, int i2) {
        GuideHolder guideHolder = new GuideHolder(this.bitmapArray);
        guideHolder.setPaint(new Paint(1));
        guideHolder.setX(i);
        guideHolder.setY(i2);
        return guideHolder;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator<GuideHolder> it = this.guideHolderList.iterator();
        while (it.hasNext()) {
            GuideHolder next = it.next();
            canvas.save();
            canvas.translate(next.getX(), next.getY());
            next.drawBitmap(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            checkCondition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return false;
    }

    /* renamed from: a */
    public boolean checkCondition(int i, int i2) {
        GuideHolder getGuideHolder = getGuideHolder(i, i2);
        int y = getGuideHolder.getY();
        int height = this.bitmap.getHeight();
        int height2 = getHeight() - (height >> 1);
        if (height2 - y < height) {
            return false;
        }
        this.guideHolderList.add(getGuideHolder);
        ObjectAnimator ofInt = ObjectAnimator.ofInt(getGuideHolder, "width", 0, this.bitmap.getWidth());
        ofInt.setDuration(300L);
        ofInt.addUpdateListener(this);
        ObjectAnimator ofInt2 = ObjectAnimator.ofInt(getGuideHolder, "height", 0, this.bitmap.getHeight());
        ofInt2.setDuration(300L);
        ofInt2.addUpdateListener(this);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getGuideHolder, "alpha", 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.addUpdateListener(this);
        ObjectAnimator ofInt3 = ObjectAnimator.ofInt(getGuideHolder, "y", y, height2);
        ofInt3.setDuration(500L);
        ofInt3.setInterpolator(new AccelerateInterpolator());
        ofInt3.addUpdateListener(this);
        ObjectAnimator ofInt4 = ObjectAnimator.ofInt(getGuideHolder, "x", getGuideHolder.getX(), (-this.bitmap.getWidth()) / 2);
        ofInt4.setDuration(1500L);
        ofInt4.setInterpolator(new AnticipateInterpolator());
        ofInt4.addListener(new AnimatorListenerAdapter() { // from class: com.sds.android.ttpod.widget.GuideAnimatorView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ((GuideHolder) ((ObjectAnimator) animator).getTarget()).setAnimationEnabled(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                GuideAnimatorView.this.guideHolderList.remove(((ObjectAnimator) animator).getTarget());
                GuideAnimatorView.this.invalidate();
            }
        });
        ofInt4.addUpdateListener(this);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofInt3).after(ofFloat);
        animatorSet.play(ofFloat).with(ofInt);
        animatorSet.play(ofFloat).with(ofInt2);
        animatorSet.play(ofInt4).after(ofInt3);
        animatorSet.start();
        return true;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        long nanoTime = System.nanoTime();
        if (nanoTime - this.timeMs > 50000000) {
            this.timeMs = nanoTime;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class GuideHolder {
        private static final float FLOAT_AMEND_VALUE = 0.5f;
        private static final float MAX_COLOR_VALUE = 255.0f;
        private boolean mAnimationEnabled;
        private Rect mBitmapRect;
        private Bitmap[] mBitmaps;
        private int mCurIndex;
        private int mHeight;
        private Paint mPaint;
        private int mWidth;

        /* renamed from: mX */
        private int stateValue;

        /* renamed from: mY */
        private int stateValue2;

        public void setPaint(Paint paint) {
            this.mPaint = paint;
        }

        public Paint getPaint() {
            return this.mPaint;
        }

        public void setX(int i) {
            this.stateValue = i;
        }

        public int getX() {
            return this.stateValue;
        }

        public void setY(int i) {
            this.stateValue2 = i;
        }

        public int getY() {
            return this.stateValue2;
        }

        public void setAlpha(float f) {
            this.mPaint.setAlpha((int) ((MAX_COLOR_VALUE * f) + FLOAT_AMEND_VALUE));
        }

        public int getWidth() {
            return this.mWidth;
        }

        public void setWidth(int i) {
            this.mWidth = i;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public void setHeight(int i) {
            this.mHeight = i;
        }

        public GuideHolder(Bitmap... bitmapArr) {
            this.mBitmaps = bitmapArr;
            this.mBitmapRect = new Rect(0, 0, this.mBitmaps[0].getWidth(), this.mBitmaps[0].getHeight());
        }

        public void drawBitmap(Canvas canvas) {
            int i = this.mWidth >> 1;
            int i2 = this.mHeight >> 1;
            if (this.mWidth >= this.mBitmapRect.width()) {
                canvas.drawBitmap(this.mBitmaps[this.mCurIndex], -i, -i2, this.mPaint);
            } else {
                canvas.drawBitmap(this.mBitmaps[this.mCurIndex], this.mBitmapRect, new Rect(-i, -i2, i, i2), this.mPaint);
            }
            if (this.mAnimationEnabled) {
                this.mCurIndex++;
                if (this.mCurIndex >= this.mBitmaps.length) {
                    this.mCurIndex = 0;
                }
            }
        }

        public void setAnimationEnabled(boolean z) {
            this.mAnimationEnabled = z;
            if (!z) {
                this.mCurIndex = 0;
            }
        }
    }
}
