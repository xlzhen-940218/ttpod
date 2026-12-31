package com.sds.android.ttpod.framework.modules.skin.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Scroller;
import com.sds.android.ttpod.framework.modules.skin.SkinLayoutParams;
import com.sds.android.ttpod.framework.modules.skin.p130c.ClipBitmapDrawable;
import com.sds.android.ttpod.framework.modules.skin.p130c.MovableBitmapDrawable;
import com.sds.android.ttpod.framework.modules.skin.p130c.TransitionDrawable;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;

/* loaded from: classes.dex */
public class MultiScreenLayout extends SkinAbsoluteLayout {

    /* renamed from: a */
    private int dp5;

    /* renamed from: b */
    private int maxScreen;

    /* renamed from: c */
    private int stateValue24;

    /* renamed from: d */
    private float distanceX;

    /* renamed from: e */
    private int currentOffsetX;

    /* renamed from: f */
    private Scroller scroller;

    /* renamed from: g */
    private int scaledTouchSlop;

    /* renamed from: h */
    private int stateValue25;

    /* renamed from: i */
    private ScreenChangeListener screenChangeListener;

    /* renamed from: j */
    private int currentScreen;

    /* renamed from: k */
    private int stateValue26;

    /* renamed from: l */
    private VelocityTracker velocityTracker;

    /* renamed from: m */
    private boolean enableBoundaryBounce;

    /* renamed from: n */
    private boolean enableBackgroundOffset;

    /* renamed from: o */
    private BackgroundHelper backgroundHelper;

    /* renamed from: com.sds.android.ttpod.framework.modules.skin.view.MultiScreenLayout$b */
    /* loaded from: classes.dex */
    public interface ScreenChangeListener {
        /* renamed from: a */
        void changed(int i, int i2);
    }

    /* renamed from: a */
    public void setCurrentScreen(int i) {
        int max = Math.max(0, Math.min(i, this.maxScreen - 1));
        if (this.stateValue25 <= 0) {
            int i2 = this.currentScreen;
            if (i2 != max) {
                if (isLayoutRequested()) {
                    this.stateValue26 = max;
                    return;
                }
                this.stateValue26 = -1;
                this.currentScreen = max;
                if (this.screenChangeListener != null) {
                    this.screenChangeListener.changed(this.currentScreen, i2);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.scroller.isFinished()) {
            this.scroller.abortAnimation();
        }
        int i3 = ((-max) * this.stateValue25) - this.currentOffsetX;
        if (max != this.currentScreen || i3 != 0) {
            this.stateValue26 = max;
            this.scroller.startScroll(this.currentOffsetX, 0, i3, 0, Math.abs(i3 >> 1));
            invalidate();
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout, android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
    }

    public int getCurrentScreen() {
        return this.currentScreen;
    }

    public int getCurrentOffsetX() {
        return this.currentOffsetX;
    }

    public int getMaxScreen() {
        return this.maxScreen;
    }

    public void setMaxScreen(int i) {
        this.maxScreen = i;
    }

    public void setEnableBoundaryBounce(boolean z) {
        this.enableBoundaryBounce = z;
    }

    public void setEnableBackgroundOffset(boolean z) {
        this.enableBackgroundOffset = z;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 2 || this.stateValue24 == 0) {
            float x = motionEvent.getX();
            switch (action) {
                case MotionEvent.ACTION_DOWN:
                    this.distanceX = x;
                    this.stateValue24 = this.scroller.isFinished() ? 0 : 1;
                    break;
                case 1:
                case 3:
                    this.stateValue24 = 0;
                    break;
                case 2:
                    if (((int) Math.abs(x - this.distanceX)) > this.scaledTouchSlop) {
                        this.stateValue24 = 1;
                        break;
                    } else {
                        this.stateValue24 = 0;
                        break;
                    }
            }
            return this.stateValue24 != 0;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        switch (action) {
            case 0:
                if (!this.scroller.isFinished()) {
                    this.scroller.abortAnimation();
                }
                this.distanceX = x;
                break;
            case 1:
            case 3:
                if (this.stateValue24 == 1) {
                    if (this.velocityTracker != null) {
                        VelocityTracker velocityTracker = this.velocityTracker;
                        velocityTracker.computeCurrentVelocity(1000);
                        int xVelocity = (int) velocityTracker.getXVelocity();
                        if (xVelocity > 500) {
                            setCurrentScreen(this.currentScreen - 1);
                        } else if (xVelocity < -500) {
                            setCurrentScreen(this.currentScreen + 1);
                        } else {
                            snapToDestination();
                        }
                        this.velocityTracker.recycle();
                        this.velocityTracker = null;
                    }
                } else if (isClickable() && action == 1) {
                    performClick();
                }
                this.stateValue24 = 0;
                break;
            case MotionEvent.ACTION_MOVE:
                int i = (int) (this.distanceX - x);
                this.distanceX = x;
                if (this.stateValue24 != 1 && Math.abs(i) > this.dp5) {
                    this.stateValue24 = 1;
                }
                if (this.stateValue24 == 1 && (this.enableBoundaryBounce || ((i < 0 && this.currentScreen > 0) || (i > 0 && this.currentScreen < this.maxScreen - 1)))) {
                    this.backgroundHelper.scrollBackground(i);
                    notifyScreenChanged(i);
                    break;
                }
                break;
        }
        return true;
    }

    /* renamed from: a */
    private void snapToDestination() {
        int i;
        int i2 = this.currentScreen;
        int i3 = this.stateValue25 * this.currentScreen;
        if (this.currentOffsetX < 0) {
            i = i3 + this.currentOffsetX;
        } else {
            i = this.currentOffsetX - i3;
        }
        if (i != 0) {
            int i4 = this.stateValue25 >> 1;
            if (i > i4) {
                setCurrentScreen(i2 - 1);
            } else if (i < (-i4)) {
                setCurrentScreen(i2 + 1);
            } else {
                setCurrentScreen(i2);
            }
        }
    }

    public MultiScreenLayout(Context context) {
        super(context);
        this.maxScreen = 1;
        this.currentOffsetX = 0;
        this.screenChangeListener = null;
        this.currentScreen = -1;
        this.stateValue26 = 0;
        this.enableBoundaryBounce = true;
        this.enableBackgroundOffset = true;
        this.backgroundHelper = new BackgroundHelper();
        initScroller(context);
    }

    public MultiScreenLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.maxScreen = 1;
        this.currentOffsetX = 0;
        this.screenChangeListener = null;
        this.currentScreen = -1;
        this.stateValue26 = 0;
        this.enableBoundaryBounce = true;
        this.enableBackgroundOffset = true;
        this.backgroundHelper = new BackgroundHelper();
        initScroller(context);
    }

    public MultiScreenLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maxScreen = 1;
        this.currentOffsetX = 0;
        this.screenChangeListener = null;
        this.currentScreen = -1;
        this.stateValue26 = 0;
        this.enableBoundaryBounce = true;
        this.enableBackgroundOffset = true;
        this.backgroundHelper = new BackgroundHelper();
        initScroller(context);
    }

    /* renamed from: a */
    private void initScroller(Context context) {
        this.scroller = new Scroller(context, new AccelerateDecelerateInterpolator());
        this.scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop() << 1;
        setAlwaysDrawnWithCacheEnabled(true);
        this.dp5 = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP
                , 5.0f, context.getResources().getDisplayMetrics());
    }

    public void setScreenChangeListener(ScreenChangeListener screenChangeListener) {
        this.screenChangeListener = screenChangeListener;
    }

    public ScreenChangeListener getScreenChangeListener() {
        return this.screenChangeListener;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.backgroundHelper.setBackground(drawable);
        setWillNotDraw(drawable == null);
    }

    public void setSecondBackgroundBitmap(Bitmap bitmap) {
        this.backgroundHelper.setSecondBackgroundBitmap(bitmap);
    }

    public void setEnableSecondBackground(boolean z) {
        this.backgroundHelper.setEnableSecondBackground(z);
    }

    public void setSecondBackgroundBlurRadius(int i) {
        this.backgroundHelper.setSecondBackgroundBlurRadius(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int i5 = this.currentScreen;
        if (this.stateValue26 != -1 && this.stateValue26 != this.currentScreen) {
            this.currentScreen = this.stateValue26;
            this.stateValue26 = -1;
        }
        super.onLayout(changed, left, top, right, bottom);
        if (this.screenChangeListener != null) {
            if (i5 != this.currentScreen || changed) {
                this.screenChangeListener.changed(this.currentScreen, i5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout
    /* renamed from: a */
    public void layout(boolean z, int i, int i2, int i3, int i4) {
        super.layout(z, i, i2, i3, i4);
        if (z) {
            this.stateValue25 = i3 - i;
            int i5 = this.currentScreen * this.stateValue25;
            setChildPositionOffset(i5);
            this.backgroundHelper.scrollBackground(i5, true);
        }
    }

    private void setChildPositionOffset(int i) {
        if (this.currentOffsetX == 0) {
            this.currentOffsetX = 0;
            notifyScreenChanged(i);
        }
    }

    /* renamed from: b */
    private void notifyScreenChanged(int i) {
        if (i != 0) {
            int i2 = -i;
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                SkinLayoutParams getSkinLayoutParams = SkinLayoutParams.getSkinLayoutParams(childAt);
                if (getSkinLayoutParams != null && getSkinLayoutParams.getScaleMode() >= 0) {
                    getSkinLayoutParams.offsetPosition(i2, 0);
                    childAt.offsetLeftAndRight(i2);
                }
            }
            this.currentOffsetX += i2;
        }
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            int currX = this.currentOffsetX - this.scroller.getCurrX();
            this.backgroundHelper.scrollBackground(currX);
            notifyScreenChanged(currX);
        } else if (this.stateValue26 != -1) {
            int i = this.currentScreen;
            if (this.currentScreen != this.stateValue26) {
                this.currentScreen = this.stateValue26;
            }
            if (this.screenChangeListener != null) {
                this.screenChangeListener.changed(this.currentScreen, i);
            }
            this.stateValue26 = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.framework.modules.skin.view.MultiScreenLayout$a */
    /* loaded from: classes.dex */
    public final class BackgroundHelper {

        /* renamed from: b */
        private AsyncTask<Object, Object, Bitmap> asyncTask;

        /* renamed from: c */
        private TransitionDrawable transitionDrawable;

        /* renamed from: d */
        private MovableBitmapDrawable movableBitmapDrawable;

        /* renamed from: e */
        private Drawable drawable2;

        /* renamed from: f */
        private Drawable drawable3;

        /* renamed from: g */
        private Bitmap secondBackgroundBitmap;

        /* renamed from: h */
        private boolean enableSecondBackground;

        /* renamed from: i */
        private int secondBackgroundBlurRadius;

        /* renamed from: j */
        private Rect rect6;

        private BackgroundHelper() {
            this.transitionDrawable = null;
            this.movableBitmapDrawable = null;
            this.enableSecondBackground = false;
            this.rect6 = new Rect();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setBackground(Drawable drawable) {
            if (drawable instanceof BitmapDrawable) {
                if (MultiScreenLayout.this.enableBackgroundOffset) {
                    if (!(drawable instanceof MovableBitmapDrawable)) {
                        drawable = new MovableBitmapDrawable(MultiScreenLayout.this.getResources()
                                , ((BitmapDrawable) drawable).getBitmap());
                    }
                } else {
                    drawable = wrapMovableDrawable(drawable);
                }
            }
            if (this.drawable2 != drawable) {
                this.drawable2 = drawable;
                if (this.drawable3 == null) {
                    configureMovableDrawable(drawable);
                }
            }
        }

        /* renamed from: b */
        private void updateSecondBackground(Drawable drawable) {
            if (this.enableSecondBackground) {
                if (this.drawable3 != drawable) {
                    this.drawable3 = drawable;
                    if (drawable == null) {
                        drawable = this.drawable2;
                    }
                    configureMovableDrawable(drawable);
                    return;
                }
                return;
            }
            resetBackground();
        }

        /* renamed from: a */
        private void resetBackground() {
            if (this.drawable3 != null) {
                this.drawable3 = null;
                configureMovableDrawable(this.drawable2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setSecondBackgroundBlurRadius(int i) {
            this.secondBackgroundBlurRadius = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setBackgroundBitmap(Bitmap bitmap) {
            BitmapDrawable bitmapDrawable = null;
            if (bitmap != null) {
                if (MultiScreenLayout.this.enableBackgroundOffset) {
                    bitmapDrawable = new MovableBitmapDrawable(MultiScreenLayout.this.getResources(), bitmap);
                } else {
                    BitmapDrawable bitmapDrawable2 = this.drawable2 instanceof BitmapDrawable ? (BitmapDrawable) this.drawable2 : null;
                    if (bitmapDrawable2 == null || (bitmapDrawable2.getTileModeX() == null && bitmapDrawable2.getTileModeY() == null)) {
                        bitmapDrawable = new ClipBitmapDrawable(MultiScreenLayout.this.getResources(), bitmap);
                    } else {
                        bitmapDrawable = new BitmapDrawable(MultiScreenLayout.this.getResources(), bitmap);
                        bitmapDrawable.setTileModeXY(bitmapDrawable2.getTileModeX(), bitmapDrawable2.getTileModeY());
                    }
                }
            }
            updateSecondBackground(bitmapDrawable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void setSecondBackgroundBitmap(final Bitmap bitmap) {
            if (this.enableSecondBackground) {
                if (this.secondBackgroundBitmap != bitmap) {
                    this.secondBackgroundBitmap = bitmap;
                    if (this.secondBackgroundBlurRadius > 1 && bitmap != null) {
                        if (this.asyncTask != null) {
                            this.asyncTask.cancel(true);
                        }
                        this.asyncTask = new AsyncTask<Object, Object, Bitmap>() { // from class: com.sds.android.ttpod.framework.modules.skin.view.MultiScreenLayout.a.1
                            /* JADX INFO: Access modifiers changed from: protected */
                            @Override // android.os.AsyncTask
                            /* renamed from: a */
                            public Bitmap doInBackground(Object... objArr) {
                                try {
                                    return BitmapUtils.fastBlur(MultiScreenLayout.this.getContext(), bitmap, BackgroundHelper.this.secondBackgroundBlurRadius);
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                    return null;
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: protected */
                            @Override // android.os.AsyncTask
                            /* renamed from: a */
                            public void onPostExecute(Bitmap bitmap2) {
                                if (bitmap2 != null && bitmap == BackgroundHelper.this.secondBackgroundBitmap) {
                                    BackgroundHelper.this.setBackgroundBitmap(bitmap2);
                                }
                            }
                        };
                        this.asyncTask.execute(new Object[0]);
                        return;
                    }
                    setBackgroundBitmap(bitmap);
                    return;
                }
                return;
            }
            resetBackground();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setEnableSecondBackground(boolean z) {
            this.enableSecondBackground = z;
        }

        /* renamed from: c */
        private void configureMovableDrawable(Drawable drawable) {
            if (drawable instanceof BitmapDrawable) {
                Bitmap bmp = ((BitmapDrawable) drawable).getBitmap();
                if (isBrightBitmap(bmp)) {
                    drawable.setColorFilter(0x52000000, PorterDuff.Mode.SRC_ATOP);
                } else {
                    drawable.clearColorFilter();
                }
            }
            if (drawable instanceof MovableBitmapDrawable) {
                this.movableBitmapDrawable = (MovableBitmapDrawable) drawable;
                scrollBackground(-MultiScreenLayout.this.currentOffsetX, true);
            } else {
                this.movableBitmapDrawable = null;
            }
            if (this.transitionDrawable == null) {
                this.transitionDrawable = new TransitionDrawable();
                this.transitionDrawable.setCrossFade(true);
                MultiScreenLayout.super.setBackground(this.transitionDrawable);
            }
            if (MultiScreenLayout.this.getGlobalVisibleRect(this.rect6)) {
                this.transitionDrawable.setDrawable(drawable);
            } else {
                this.transitionDrawable.setNextDrawable(drawable);
            }
        }

        private boolean isBrightBitmap(Bitmap bmp) {
            if (bmp == null || bmp.isRecycled()) {
                return false;
            }
            int w = bmp.getWidth();
            int h = bmp.getHeight();
            if (w <= 0 || h <= 0) {
                return false;
            }
            long lumSum = 0;
            int count = 0;
            int stepX = Math.max(1, w / 6);
            int stepY = Math.max(1, h / 6);
            for (int y = stepY / 2; y < h; y += stepY) {
                for (int x = stepX / 2; x < w; x += stepX) {
                    int px = bmp.getPixel(x, y);
                    int r = (px >> 16) & 0xFF;
                    int g = (px >> 8) & 0xFF;
                    int b = px & 0xFF;
                    lumSum += (long) (0.299 * r + 0.587 * g + 0.114 * b);
                    count++;
                }
            }
            return count > 0 && (lumSum / count) >= 165;
        }

        /* renamed from: d */
        private Drawable wrapMovableDrawable(Drawable drawable) {
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getTileModeX() == null && bitmapDrawable.getTileModeY() == null && !(bitmapDrawable instanceof ClipBitmapDrawable)) {
                    return new ClipBitmapDrawable(MultiScreenLayout.this.getResources(), bitmapDrawable.getBitmap());
                }
                return drawable;
            }
            return drawable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void scrollBackground(int i, boolean z) {
            if (this.movableBitmapDrawable != null) {
                this.movableBitmapDrawable.setBounds(0, 0, MultiScreenLayout.this.getWidth(), MultiScreenLayout.this.getHeight());
                int intrinsicWidth = MultiScreenLayout.this.stateValue25 - this.movableBitmapDrawable.getIntrinsicWidth();
                if (intrinsicWidth < 0) {
                    int i2 = MultiScreenLayout.this.stateValue25 * (MultiScreenLayout.this.maxScreen - 1);
                    if ((z || (MultiScreenLayout.this.currentOffsetX <= 0 && MultiScreenLayout.this.currentOffsetX >= (-i2))) && i != 0) {
                        if (i2 == 0) {
                            i2 = 1;
                        }
                        int abs = ((Math.abs(i * intrinsicWidth) + i2) - 1) / i2;
                        int getOffsetX = (z ? 0 : this.movableBitmapDrawable.getOffsetX()) + (i > 0 ? -abs : abs);
                        if (getOffsetX > 0) {
                            getOffsetX = 0;
                        }
                        if (getOffsetX < intrinsicWidth) {
                            getOffsetX = intrinsicWidth;
                        }
                        this.movableBitmapDrawable.setOffsetX(getOffsetX);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void scrollBackground(int i) {
            scrollBackground(i, false);
        }
    }
}
