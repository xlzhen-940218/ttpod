package com.sds.android.ttpod.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;

import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class SlidingClosableRelativeLayout extends RelativeLayout {

    /* renamed from: c */
    private static final Interpolator CONST_INTERPOLATOR = new Interpolator() { // from class: com.sds.android.ttpod.widget.SlidingClosableRelativeLayout.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: A */
    private int stateValue;

    /* renamed from: B */
    private int stateValue2;

    /* renamed from: C */
    private boolean isEnabled;

    /* renamed from: D */
    private ActionCallback actionCallback;

    /* renamed from: E */
    private OnSlidingCloseListener onSlidingCloseListener;

    /* renamed from: F */
    private ActionCallback2 actionCallback2;

    /* renamed from: G */
    private Bitmap bitmap;

    /* renamed from: H */
    private Rect rect;

    /* renamed from: I */
    private boolean isEnabled2;

    /* renamed from: J */
    private List<Rect> rectList;

    /* renamed from: a */
    protected int stateValue3;

    /* renamed from: b */
    private boolean isEnabled3;

    /* renamed from: d */
    private int stateValue4;

    /* renamed from: e */
    private boolean isEnabled4;

    /* renamed from: f */
    private boolean isEnabled5;

    /* renamed from: g */
    private int stateValue5;

    /* renamed from: h */
    private float ratio;

    /* renamed from: i */
    private float ratio2;

    /* renamed from: j */
    private Scroller scroller;

    /* renamed from: k */
    private boolean isEnabled6;

    /* renamed from: l */
    private boolean isEnabled7;

    /* renamed from: m */
    private int stateValue6;

    /* renamed from: n */
    private float ratio3;

    /* renamed from: o */
    private float ratio4;

    /* renamed from: p */
    private VelocityTracker velocityTracker;

    /* renamed from: q */
    private int stateValue7;

    /* renamed from: r */
    private int stateValue8;

    /* renamed from: s */
    private int stateValue9;

    /* renamed from: t */
    private int stateValue10;

    /* renamed from: u */
    private Drawable drawable;

    /* renamed from: v */
    private Drawable drawable2;

    /* renamed from: w */
    private Drawable drawable3;

    /* renamed from: x */
    private Drawable drawable4;

    /* renamed from: y */
    private int stateValue11;

    /* renamed from: z */
    private int stateValue12;

    /* renamed from: com.sds.android.ttpod.widget.SlidingClosableRelativeLayout$a */
    /* loaded from: classes.dex */
    public interface OnSlidingCloseListener {
        /* renamed from: a */
        void close();
    }

    /* renamed from: com.sds.android.ttpod.widget.SlidingClosableRelativeLayout$b */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void performAction();
    }

    /* renamed from: com.sds.android.ttpod.widget.SlidingClosableRelativeLayout$c */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void performAction63();

        /* renamed from: b */
        void performAction62();
    }

    public SlidingClosableRelativeLayout(Context context) {
        super(context);
        this.isEnabled3 = false;
        this.stateValue4 = 0;
        this.isEnabled7 = true;
        this.stateValue6 = 3;
        this.stateValue3 = -1;
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.isEnabled = true;
        this.rect = new Rect();
        this.isEnabled2 = true;
        this.rectList = new ArrayList();
        handleContext(context, (AttributeSet) null);
    }

    public SlidingClosableRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled3 = false;
        this.stateValue4 = 0;
        this.isEnabled7 = true;
        this.stateValue6 = 3;
        this.stateValue3 = -1;
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.isEnabled = true;
        this.rect = new Rect();
        this.isEnabled2 = true;
        this.rectList = new ArrayList();
        handleContext(context, attributeSet);
    }

    public SlidingClosableRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled3 = false;
        this.stateValue4 = 0;
        this.isEnabled7 = true;
        this.stateValue6 = 3;
        this.stateValue3 = -1;
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.isEnabled = true;
        this.rect = new Rect();
        this.isEnabled2 = true;
        this.rectList = new ArrayList();
        handleContext(context, attributeSet);
    }

    /* renamed from: a */
    @SuppressLint("ResourceType")
    void handleContext(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SlidingClosableRelativeLayout);
            setInitSlidingOpenState(obtainStyledAttributes.getBoolean(R.styleable.SlidingClosableRelativeLayout_open_state, true));
            setSlidingCloseMode(obtainStyledAttributes.getInt(R.styleable.SlidingClosableRelativeLayout_close_mode, 3));
            obtainStyledAttributes.recycle();
        }
        setWillNotDraw(true);
        setDescendantFocusability(AccessibilityEventCompat.TYPE_GESTURE_DETECTION_START);
        setFocusable(true);
        this.scroller = new Scroller(context, CONST_INTERPOLATOR);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.stateValue5 = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.stateValue7 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.stateValue8 = viewConfiguration.getScaledMaximumFlingVelocity();
        float f = context.getResources().getDisplayMetrics().density;
        this.stateValue9 = (int) (80.0f * f);
        this.stateValue10 = (int) (2.0f * f);
        this.stateValue11 = (int) (5.0f * f);
        this.stateValue12 = (int) (f * 5.0f);
        if (ViewCompat.getImportantForAccessibility(this) == ViewCompat.IMPORTANT_FOR_ACCESSIBILITY_AUTO) {
            ViewCompat.setImportantForAccessibility(this, ViewCompat.IMPORTANT_FOR_ACCESSIBILITY_YES);
        }
    }

    /* renamed from: a */
    public void updateContent6(int i, int i2, int i3, int i4) {
        this.rect.set(i, i2, i3, i4);
    }

    public void setEnableScrollingMask(boolean z) {
        this.isEnabled7 = z;
    }

    public void setOnSlidingOpenListener(ActionCallback interfaceC2238b) {
        this.actionCallback = interfaceC2238b;
    }

    public void setOnSlidingCloseListener(OnSlidingCloseListener interfaceC2237a) {
        this.onSlidingCloseListener = interfaceC2237a;
    }

    public void setEnableMarginOpen(boolean z) {
        this.isEnabled2 = z;
    }

    public void setOnSlidingScrollListener(ActionCallback2 interfaceC2239c) {
        this.actionCallback2 = interfaceC2239c;
    }

    /* renamed from: a */
    private void handleMotionEvent3(MotionEvent motionEvent, int i) {
        int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        this.ratio3 = MotionEventCompat.getX(motionEvent, findPointerIndex);
        this.ratio4 = MotionEventCompat.getY(motionEvent, findPointerIndex);
    }

    /* renamed from: i */
    private void performAction11() {
        this.ratio = this.ratio3;
        this.ratio2 = this.ratio4;
    }

    private void setScrollState(int i) {
        if (this.stateValue4 != i) {
            this.stateValue4 = i;
        }
    }

    private void setMotionState(int i) {
        if (this.stateValue != i) {
            this.stateValue = i;
        }
    }

    /* renamed from: a */
    public boolean checkCondition23() {
        return this.stateValue == 1;
    }

    public void setSlidingCloseMode(int i) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        this.stateValue6 = i;
        if (this.stateValue11 <= 0) {
            this.drawable = null;
            this.drawable3 = null;
            this.drawable2 = null;
            this.drawable4 = null;
            return;
        }
        if (!checkCondition17()) {
            i2 = 0;
            i3 = 0;
        } else if (this.drawable == null || this.drawable3 == null) {
            i3 = R.drawable.xml_shadow_left;
            i2 = R.drawable.xml_shadow_right;
        } else {
            return;
        }
        if (!checkCondition12()) {
            i4 = 0;
        } else if (this.drawable2 == null || this.drawable4 == null) {
            i4 = R.drawable.xml_shadow_top;
            i5 = R.drawable.xml_shadow_bottom;
        } else {
            return;
        }
        updateContent3(i3, i4, i2, i5);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            handleDrawable((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            setSlidingCloseMode(this.stateValue6);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && i3 - i > 0 && i4 - i2 > 0) {
            if (this.stateValue2 == 2) {
                if (!checkCondition9(false)) {
                    performAction5();
                }
            } else if (this.stateValue2 == 1 && !checkCondition5(false)) {
                performAction6();
            }
            this.stateValue2 = -1;
        }
    }

    /* renamed from: a */
    public void handleRect(Rect rect) {
        this.rectList.add(rect);
    }

    /* renamed from: b */
    public boolean checkCondition14(Rect rect) {
        for (Rect rect2 : this.rectList) {
            if (rect2 == rect) {
                this.rectList.remove(rect2);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean checkCondition20(MotionEvent motionEvent) {
        for (Rect rect : this.rectList) {
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.isEnabled4 = false;
            this.isEnabled5 = false;
            this.stateValue3 = -1;
            performAction7();
            return false;
        }
        if (action != 0) {
            if (this.isEnabled4) {
                return true;
            }
            if (this.isEnabled5) {
                return false;
            }
        }
        switch (action) {
            case 0:
                if (!checkCondition7(motionEvent)) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                if (checkCondition20(motionEvent)) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                this.stateValue3 = MotionEventCompat.getPointerId(motionEvent, 0);
                handleMotionEvent3(motionEvent, this.stateValue3);
                performAction11();
                this.isEnabled5 = false;
                this.scroller.computeScrollOffset();
                if (this.stateValue4 == 2 && checkCondition10(this.scroller.getCurrX(), this.scroller.getCurrY(), this.scroller.getFinalX(), this.scroller.getFinalY())) {
                    this.scroller.abortAnimation();
                    this.isEnabled4 = true;
                    setScrollState(1);
                    break;
                } else {
                    performAction4();
                    this.isEnabled4 = false;
                    break;
                }
            case 2:
                int i = this.stateValue3;
                if (i != -1) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
                    float x = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float y = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float f = x - this.ratio3;
                    float f2 = y - this.ratio4;
                    if (checkCondition16(f, f2) || (checkCondition11(f, f2) && checkCondition18(this, false, (int) f, (int) f2, (int) x, (int) y))) {
                        this.ratio3 = x;
                        this.ratio4 = y;
                        performAction11();
                        this.isEnabled5 = true;
                        return false;
                    }
                    if (checkCondition22(f, f2)) {
                        handleRatio(x, y);
                    }
                    if (this.isEnabled4 && checkCondition3(x, y)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                        break;
                    }
                }
                break;
            case 6:
                handleMotionEvent(motionEvent);
                break;
            default:
                performAction8();
                break;
        }
        handleMotionEvent2(motionEvent);
        return this.isEnabled4;
    }

    public void setCacheEnable(boolean z) {
        this.isEnabled3 = z;
    }

    private void setScrollingCacheEnabled(boolean z) {
        boolean z2;
        if (this.isEnabled6 != z) {
            this.isEnabled6 = z;
            this.bitmap = null;
            if (this.isEnabled3) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt.getVisibility() != View.GONE) {
                        if (SDKVersionUtils.sdkThan19()) {
                            childAt.setDrawingCacheEnabled(z);
                        } else {
                            if (SDKVersionUtils.sdkThan11()) {
                                z2 = !childAt.isHardwareAccelerated();
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                childAt.setDrawingCacheEnabled(z);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void performAction10() {
        this.isEnabled4 = true;
        performAction3();
        if (this.stateValue4 == 3) {
            setMotionState(1);
        }
        setScrollState(1);
        setScrollingCacheEnabled(true);
    }

    /* renamed from: d */
    private void handleRatio(float f, float f2) {
        this.ratio3 = computeValue(f, this.ratio);
        this.ratio4 = computeValue(f2, this.ratio2);
        performAction10();
    }

    /* renamed from: k */
    private void performAction9() {
        this.isEnabled4 = false;
        this.isEnabled5 = false;
        this.stateValue3 = -1;
        performAction7();
    }

    /* renamed from: l */
    private void performAction8() {
        performAction9();
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (scrollX != 0 || scrollY != 0) {
            if (Math.abs(scrollX) > (getWidth() >> 1) || Math.abs(scrollY) > (getHeight() >> 1)) {
                updateContent2(true);
            } else {
                setScrollState(2);
                this.scroller.startScroll(scrollX, scrollY, -scrollX, -scrollY, 600);
                ViewCompat.postInvalidateOnAnimation(this);
            }
        } else {
            setScrollState(0);
            performAction2();
        }
        this.bitmap = null;
    }

    /* renamed from: m */
    private void performAction7() {
        if (this.velocityTracker != null) {
            this.velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    /* renamed from: b */
    private void handleMotionEvent2(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        if (this.velocityTracker != null) {
            this.velocityTracker.addMovement(motionEvent);
        }
    }

    /* renamed from: c */
    private void handleMotionEvent(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.stateValue3) {
            this.stateValue3 = MotionEventCompat.getPointerId(motionEvent, actionIndex == 0 ? 1 : 0);
            handleMotionEvent3(motionEvent, this.stateValue3);
        }
    }

    /* renamed from: d */
    private boolean checkCondition7(MotionEvent motionEvent) {
        boolean z = true;
        if (this.stateValue4 != 3) {
            if (this.stateValue6 == 0 || getChildCount() <= 0) {
                z = false;
            }
            return z;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int width = getWidth();
        int height = getHeight();
        if (!this.rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            if (!this.isEnabled2) {
                return false;
            }
            if ((!checkCondition8() || x >= this.stateValue12) && ((!checkCondition6() || x >= width || x <= width - this.stateValue12) && ((!checkCondition4() || y >= this.stateValue12) && (!checkCondition2() || y >= height || y <= height - this.stateValue12)))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!checkCondition7(motionEvent)) {
            performAction7();
            return super.onTouchEvent(motionEvent);
        } else if (motionEvent.getAction() != 0 || motionEvent.getEdgeFlags() == 0) {
            handleMotionEvent2(motionEvent);
            switch (motionEvent.getAction() & 255) {
                case 0:
                    this.scroller.abortAnimation();
                    performAction10();
                    this.stateValue3 = MotionEventCompat.getPointerId(motionEvent, 0);
                    handleMotionEvent3(motionEvent, this.stateValue3);
                    performAction11();
                    break;
                case 1:
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.stateValue3);
                    float x = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float y = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    if (this.isEnabled4) {
                        VelocityTracker velocityTracker = this.velocityTracker;
                        velocityTracker.computeCurrentVelocity(1000, this.stateValue8);
                        int xVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.stateValue3);
                        int yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.stateValue3);
                        int i = (int) (x - this.ratio);
                        int i2 = (int) (y - this.ratio2);
                        if (this.rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && !this.isEnabled) {
                            updateContent4(true);
                            performAction9();
                            break;
                        } else if (checkCondition15(xVelocity, yVelocity, i, i2)) {
                            performAction9();
                            break;
                        } else {
                            performAction8();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (!this.isEnabled4) {
                        int findPointerIndex2 = MotionEventCompat.findPointerIndex(motionEvent, this.stateValue3);
                        float x2 = MotionEventCompat.getX(motionEvent, findPointerIndex2);
                        float y2 = MotionEventCompat.getY(motionEvent, findPointerIndex2);
                        if (checkCondition22(Math.abs(x2 - this.ratio3), Math.abs(y2 - this.ratio4))) {
                            handleRatio(x2, y2);
                        }
                    }
                    if (this.isEnabled4) {
                        int findPointerIndex3 = MotionEventCompat.findPointerIndex(motionEvent, this.stateValue3);
                        z = checkCondition3(MotionEventCompat.getX(motionEvent, findPointerIndex3), MotionEventCompat.getY(motionEvent, findPointerIndex3));
                        break;
                    }
                    break;
                case 3:
                    if (this.isEnabled4) {
                        performAction8();
                        break;
                    }
                    break;
                case 5:
                    this.stateValue3 = MotionEventCompat.getPointerId(motionEvent, MotionEventCompat.getActionIndex(motionEvent));
                    handleMotionEvent3(motionEvent, this.stateValue3);
                    break;
                case 6:
                    handleMotionEvent(motionEvent);
                    handleMotionEvent3(motionEvent, this.stateValue3);
                    break;
            }
            if (z) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            return true;
        } else {
            return false;
        }
    }

    /* renamed from: e */
    private float computeValue(float f, float f2) {
        return f - f2 > 0.0f ? this.stateValue5 + f2 : f2 - this.stateValue5;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.scroller.isFinished() && this.scroller.computeScrollOffset()) {
            scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            ViewCompat.postInvalidateOnAnimation(this);
            return;
        }
        performAction4();
    }

    /* renamed from: n */
    private void performAction6() {
        setScrollState(0);
        if (!this.isEnabled) {
            this.isEnabled = true;
            if (this.stateValue == 1 && this.actionCallback != null) {
                this.actionCallback.performAction();
            }
        }
    }

    /* renamed from: o */
    private void performAction5() {
        setScrollState(3);
        if (this.isEnabled) {
            this.isEnabled = false;
            if (this.onSlidingCloseListener != null) {
                this.onSlidingCloseListener.close();
            }
        }
    }

    /* renamed from: p */
    private void performAction4() {
        if (this.stateValue4 == 2) {
            setScrollingCacheEnabled(false);
            this.scroller.abortAnimation();
            if (this.stateValue == 2 || Math.abs(getScrollX()) >= getWidth() || Math.abs(getScrollY()) >= getHeight()) {
                performAction5();
            } else {
                performAction6();
            }
            setMotionState(0);
            performAction2();
        }
    }

    /* renamed from: f */
    private boolean checkCondition3(float f, float f2) {
        this.ratio3 = f;
        this.ratio4 = f2;
        return checkCondition21((int) (f - this.ratio3), (int) (f2 - this.ratio4));
    }

    /* renamed from: a */
    private boolean checkCondition18(View view, boolean z, int i, int i2, int i3, int i4) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = i3 + view.getScrollX();
            int scrollY = i4 + view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (scrollX >= childAt.getLeft() && scrollX < childAt.getRight() && scrollY >= childAt.getTop() && scrollY < childAt.getBottom() && checkCondition18(childAt, true, i, i2, scrollX - childAt.getLeft(), scrollY - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && checkCondition19(view, i, i2);
    }

    /* renamed from: b */
    protected boolean checkCondition15(int i, int i2, int i3, int i4) {
        boolean z = Math.abs(i3) > this.stateValue9;
        boolean z2 = Math.abs(i4) > this.stateValue9;
        if ((z && checkCondition8() && i < (-this.stateValue7)) || ((z && checkCondition6() && i > this.stateValue7) || ((z2 && checkCondition4() && i2 < (-this.stateValue7)) || (z2 && checkCondition2() && i2 > this.stateValue7)))) {
            updateContent2(true);
            return true;
        } else if ((z && checkCondition17() && Math.abs(i) > this.stateValue7) || (z2 && checkCondition12() && Math.abs(i2) > this.stateValue7)) {
            updateContent(true);
            return true;
        } else {
            return false;
        }
    }

    /* renamed from: a */
    protected boolean checkCondition21(int i, int i2) {
        int scrollX = getScrollX() - i;
        int scrollY = getScrollY() - i2;
        if ((!checkCondition8() && scrollX > 0) || ((!checkCondition6() && scrollX < 0) || !checkCondition17())) {
            i = 0;
        }
        if ((!checkCondition4() && scrollY > 0) || ((!checkCondition2() && scrollY < 0) || !checkCondition12())) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        scrollBy(-i, -i2);
        return true;
    }

    /* renamed from: c */
    protected boolean checkCondition10(int i, int i2, int i3, int i4) {
        return checkCondition17() ? Math.abs(i3 - i) > this.stateValue10 : Math.abs(i4 - i2) > this.stateValue10;
    }

    /* renamed from: a */
    protected boolean checkCondition22(float f, float f2) {
        return (this.stateValue4 == 3 && (Math.abs(f) > ((float) this.stateValue5) || Math.abs(f2) > ((float) this.stateValue5))) || (checkCondition8() && f < ((float) (-this.stateValue5))) || ((checkCondition6() && f > ((float) this.stateValue5)) || ((checkCondition4() && f2 < ((float) (-this.stateValue5))) || (checkCondition2() && f2 > ((float) this.stateValue5))));
    }

    /* renamed from: b */
    protected boolean checkCondition16(float f, float f2) {
        boolean z = false;
        boolean checkCondition17 = checkCondition17();
        boolean checkCondition12 = checkCondition12();
        if (checkCondition17 && !checkCondition12) {
            return Math.abs(f2) > ((float) this.stateValue5);
        } else if (!checkCondition17 && checkCondition12) {
            return Math.abs(f) > ((float) this.stateValue5);
        } else {
            if (!checkCondition17 || !checkCondition12) {
                z = true;
            }
            return z;
        }
    }

    /* renamed from: c */
    protected boolean checkCondition11(float f, float f2) {
        return checkCondition17() ? f != 0.0f : checkCondition12() && f2 != 0.0f;
    }

    /* renamed from: a */
    protected boolean checkCondition19(View view, int i, int i2) {
        if (checkCondition17()) {
            return ViewCompat.canScrollHorizontally(view, -i);
        }
        return checkCondition12() && ViewCompat.canScrollVertically(view, -i2);
    }

    public int getSlidingCloseMode() {
        return this.stateValue6;
    }

    /* renamed from: b */
    public boolean checkCondition17() {
        return checkCondition8() || checkCondition6();
    }

    /* renamed from: c */
    public boolean checkCondition12() {
        return checkCondition2() || checkCondition4();
    }

    /* renamed from: d */
    public boolean checkCondition8() {
        return (this.stateValue6 & 1) == 1;
    }

    /* renamed from: e */
    public boolean checkCondition6() {
        return (this.stateValue6 & 2) == 2;
    }

    /* renamed from: f */
    public boolean checkCondition4() {
        return (this.stateValue6 & 4) == 4;
    }

    /* renamed from: g */
    public boolean checkCondition2() {
        return (this.stateValue6 & 8) == 8;
    }

    /* renamed from: h */
    public boolean checkCondition() {
        return this.stateValue2 != 2 && this.isEnabled;
    }

    /* renamed from: a */
    public void updateContent5(final boolean z) {
        setMotionState(2);
        post(new Runnable() { // from class: com.sds.android.ttpod.widget.SlidingClosableRelativeLayout.2
            @Override // java.lang.Runnable
            public void run() {
                SlidingClosableRelativeLayout.this.updateContent2(z);
            }
        });
    }

    /* renamed from: c */
    private boolean checkCondition9(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int width = getWidth();
        int height = getHeight();
        if (checkCondition12()) {
            i = checkCondition4() ? height : -height;
            i2 = 0;
        } else if (checkCondition17()) {
            i2 = checkCondition6() ? -width : width;
            i = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (scrollX > 0) {
            i3 = width - scrollX;
        } else {
            i3 = scrollX < 0 ? (-scrollX) - width : i2;
        }
        if (scrollY > 0) {
            i4 = height - scrollY;
        } else {
            i4 = scrollY < 0 ? (-scrollY) - height : i;
        }
        if (i3 == 0 && i4 == 0) {
            return false;
        }
        if (z && isShown()) {
            this.scroller.startScroll(scrollX, scrollY, i3, i4, 600);
            ViewCompat.postInvalidateOnAnimation(this);
            return true;
        }
        scrollBy(i3, i4);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void updateContent2(boolean z) {
        boolean z2 = this.stateValue4 == 1;
        setScrollState(2);
        if (checkCondition9(z)) {
            if (!z2) {
                performAction3();
                return;
            }
            return;
        }
        performAction4();
    }

    public void setInitSlidingOpenState(boolean z) {
        if (this.stateValue2 >= 0) {
            this.stateValue2 = z ? 1 : 2;
        }
    }

    /* renamed from: e */
    private boolean checkCondition5(boolean z) {
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (z && isShown()) {
            this.scroller.startScroll(scrollX, scrollY, -scrollX, -scrollY, 600);
            ViewCompat.postInvalidateOnAnimation(this);
            return true;
        }
        scrollBy(-scrollX, -scrollY);
        return false;
    }

    /* renamed from: b */
    public void updateContent4(final boolean z) {
        setMotionState(1);
        post(new Runnable() { // from class: com.sds.android.ttpod.widget.SlidingClosableRelativeLayout.3
            @Override // java.lang.Runnable
            public void run() {
                SlidingClosableRelativeLayout.this.updateContent(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void updateContent(boolean z) {
        boolean z2 = this.stateValue4 == 1;
        setScrollState(2);
        if (checkCondition5(z)) {
            if (!z2) {
                performAction3();
                return;
            }
            return;
        }
        performAction4();
    }

    /* renamed from: q */
    private void performAction3() {
        if (this.actionCallback2 != null) {
            this.actionCallback2.performAction63();
        }
    }

    /* renamed from: r */
    private void performAction2() {
        if (this.actionCallback2 != null) {
            this.actionCallback2.performAction62();
        }
    }

    /* renamed from: a */
    public void handleDrawable(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        this.drawable = drawable;
        this.drawable2 = drawable2;
        this.drawable3 = drawable3;
        this.drawable4 = drawable4;
    }

    /* renamed from: d */
    public void updateContent3(int i, int i2, int i3, int i4) {
        handleDrawable(getDrawableValue(i), getDrawableValue(i2), getDrawableValue(i3), getDrawableValue(i4));
    }

    public void setShadowWidth(int i) {
        this.stateValue11 = i;
    }

    /* renamed from: a */
    private Drawable getDrawableValue(int i) {
        if (i == 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            return getContext().getDrawable(i);
        }else{
            return getResources().getDrawable(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        float width;
        float min;
        if (this.stateValue6 != 0 && this.stateValue4 != 0 && this.stateValue11 > 0 && getChildCount() == 1) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() == View.VISIBLE) {
                if (this.isEnabled7) {
                    if (checkCondition12()) {
                        width = getHeight();
                        min = Math.min(Math.abs(getScrollY()), width);
                    } else {
                        width = getWidth();
                        min = Math.min(Math.abs(getScrollX()), width);
                    }
                    if (min != 0.0f && width != 0.0f) {
                        canvas.drawARGB((int) (176.0f - ((min * 176.0f) / width)), 0, 0, 0);
                    }
                }
                handleView(childAt, canvas);
                if (checkCondition13(childAt, canvas)) {
                    return;
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    /* renamed from: b */
    private boolean checkCondition13(View view, Canvas canvas) {
        if (this.bitmap == null) {
            this.bitmap = view.getDrawingCache();
        }
        Bitmap bitmap = this.bitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        canvas.drawBitmap(bitmap, view.getLeft(), view.getTop(), (Paint) null);
        return true;
    }

    /* renamed from: a */
    public void handleView(View view, Canvas canvas) {
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        int i = left - this.stateValue11;
        int i2 = this.stateValue11 + right;
        int i3 = top - this.stateValue11;
        int i4 = this.stateValue11 + bottom;
        if (checkCondition17()) {
            if (this.drawable != null) {
                this.drawable.setBounds(i, top, left, bottom);
                this.drawable.draw(canvas);
            }
            if (this.drawable3 != null) {
                this.drawable3.setBounds(right, top, i2, bottom);
                this.drawable3.draw(canvas);
            }
        }
        if (checkCondition12()) {
            if (this.drawable2 != null) {
                this.drawable2.setBounds(left, i3, right, top);
                this.drawable2.draw(canvas);
            }
            if (this.drawable4 != null) {
                this.drawable4.setBounds(left, bottom, right, i4);
                this.drawable4.draw(canvas);
            }
        }
    }
}
