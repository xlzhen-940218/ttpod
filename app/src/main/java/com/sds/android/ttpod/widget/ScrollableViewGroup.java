package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.p106a.ViewUtils;

/* loaded from: classes.dex */
public class ScrollableViewGroup extends FrameLayout {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    /* renamed from: c */
    private int stateValue3;

    /* renamed from: d */
    private int stateValue4;

    /* renamed from: e */
    private int stateValue5;

    /* renamed from: f */
    private boolean isEnabled;

    /* renamed from: g */
    private Scroller scroller;

    /* renamed from: h */
    private int stateValue6;

    /* renamed from: i */
    private float ratio;

    /* renamed from: j */
    private float ratio2;

    /* renamed from: k */
    private int stateValue7;

    /* renamed from: l */
    private boolean isEnabled2;

    /* renamed from: m */
    private VelocityTracker velocityTracker;

    /* renamed from: n */
    private int stateValue8;

    /* renamed from: o */
    private ActionCallback actionCallback;

    /* renamed from: p */
    private boolean isEnabled3;

    /* renamed from: q */
    private boolean isEnabled4;

    /* renamed from: r */
    private Handler handler;

    /* renamed from: com.sds.android.ttpod.widget.ScrollableViewGroup$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleView15(View view, int i);
    }

    public void setEnableAutoScroll(boolean z) {
        this.isEnabled4 = z;
        this.handler.removeMessages(1);
        if (this.isEnabled4) {
            this.handler.sendEmptyMessageDelayed(1, 4000L);
        }
    }

    public ScrollableViewGroup(Context context) {
        super(context);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue5 = -1;
        this.isEnabled = true;
        this.stateValue8 = 0;
        this.isEnabled3 = false;
        this.isEnabled4 = true;
        this.handler = new Handler() { // from class: com.sds.android.ttpod.widget.ScrollableViewGroup.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                LogUtils.debug("ScrollableViewGroup", "handleMessage: " + message.toString());
                if (!ScrollableViewGroup.this.isEnabled3 && ScrollableViewGroup.this.getChildCount() > 1) {
                    ScrollableViewGroup.this.updateContent(ScrollableViewGroup.this.stateValue4 + 1);
                }
                if (ScrollableViewGroup.this.isEnabled4) {
                    ScrollableViewGroup.this.handler.removeMessages(1);
                    ScrollableViewGroup.this.handler.sendEmptyMessageDelayed(1, 4000L);
                }
            }
        };
        performAction2();
    }

    public ScrollableViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue5 = -1;
        this.isEnabled = true;
        this.stateValue8 = 0;
        this.isEnabled3 = false;
        this.isEnabled4 = true;
        this.handler = new Handler() { // from class: com.sds.android.ttpod.widget.ScrollableViewGroup.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                LogUtils.debug("ScrollableViewGroup", "handleMessage: " + message.toString());
                if (!ScrollableViewGroup.this.isEnabled3 && ScrollableViewGroup.this.getChildCount() > 1) {
                    ScrollableViewGroup.this.updateContent(ScrollableViewGroup.this.stateValue4 + 1);
                }
                if (ScrollableViewGroup.this.isEnabled4) {
                    ScrollableViewGroup.this.handler.removeMessages(1);
                    ScrollableViewGroup.this.handler.sendEmptyMessageDelayed(1, 4000L);
                }
            }
        };
        performAction2();
    }

    public ScrollableViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue5 = -1;
        this.isEnabled = true;
        this.stateValue8 = 0;
        this.isEnabled3 = false;
        this.isEnabled4 = true;
        this.handler = new Handler() { // from class: com.sds.android.ttpod.widget.ScrollableViewGroup.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                LogUtils.debug("ScrollableViewGroup", "handleMessage: " + message.toString());
                if (!ScrollableViewGroup.this.isEnabled3 && ScrollableViewGroup.this.getChildCount() > 1) {
                    ScrollableViewGroup.this.updateContent(ScrollableViewGroup.this.stateValue4 + 1);
                }
                if (ScrollableViewGroup.this.isEnabled4) {
                    ScrollableViewGroup.this.handler.removeMessages(1);
                    ScrollableViewGroup.this.handler.sendEmptyMessageDelayed(1, 4000L);
                }
            }
        };
        performAction2();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LogUtils.debug("ScrollableViewGroup", "onLayout %b %d %d %d %d", Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        int childCount = getChildCount();
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != View.GONE) {
                int measuredWidth = childAt.getMeasuredWidth();
                LogUtils.debug("ScrollableViewGroup", "onLayout childWidth=" + measuredWidth + " childHeighteight=" + childAt.getMeasuredHeight());
                childAt.layout(i5, 0, i5 + measuredWidth, childAt.getMeasuredHeight());
                i5 += measuredWidth;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        LogUtils.debug("ScrollableViewGroup", String.format("onMeasure %08X %d %08X %d", Integer.valueOf(View.MeasureSpec.getMode(i)), Integer.valueOf(View.MeasureSpec.getSize(i)), Integer.valueOf(View.MeasureSpec.getMode(i2)), Integer.valueOf(View.MeasureSpec.getSize(i2))));
        super.onMeasure(i, i2);
    }

    /* renamed from: c */
    private void performAction2() {
        this.scroller = new Scroller(getContext(), new DecelerateInterpolator());
        this.stateValue4 = this.stateValue3;
        this.stateValue7 = ViewConfiguration.get(getContext()).getScaledTouchSlop() << 1;
    }

    public int getCurrentView() {
        return this.stateValue4;
    }

    public void setCurrentView(int i) {
        this.stateValue4 = Math.max(0, Math.min(i, getChildCount() - 1));
        scrollTo(this.stateValue4 * getWidth(), 0);
        if (this.actionCallback != null) {
            this.actionCallback.handleView15(this, this.stateValue4);
        }
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.scroller.computeScrollOffset()) {
            int currX = this.scroller.getCurrX();
            int currY = this.scroller.getCurrY();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (currX != scrollX || currY != scrollY) {
                scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            } else {
                invalidate();
            }
        } else if (this.stateValue5 != -1) {
            this.stateValue4 = Math.max(0, Math.min(this.stateValue5, getChildCount() - 1));
            this.stateValue5 = -1;
            performAction3();
            int scrollX2 = getScrollX();
            int scrollY2 = getScrollY();
            int width = this.stateValue4 * getWidth();
            if (scrollX2 != width) {
                scrollTo(width, scrollY2);
            }
            if (this.actionCallback != null) {
                this.actionCallback.handleView15(this, this.stateValue4);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (getChildCount() != 0) {
            if (this.stateValue6 != 1 && this.stateValue5 == -1) {
                View childAt = getChildAt(this.stateValue4);
                if (childAt != null) {
                    drawChild(canvas, childAt, getDrawingTime());
                    return;
                }
                return;
            }
            long drawingTime = getDrawingTime();
            if (this.stateValue5 >= 0 && this.stateValue5 < getChildCount() && (Math.abs(this.stateValue4 - this.stateValue5) == 1 || this.stateValue8 != 0)) {
                View childAt2 = getChildAt(this.stateValue4);
                View childAt3 = getChildAt(this.stateValue5);
                drawChild(canvas, childAt2, drawingTime);
                if (this.stateValue8 == 0) {
                    drawChild(canvas, childAt3, drawingTime);
                    return;
                } else if (this.stateValue8 != 0) {
                    canvas.save();
                    if (this.stateValue8 < 0) {
                        canvas.translate((-getWidth()) * getChildCount(), 0.0f);
                    } else {
                        canvas.translate(getWidth() * getChildCount(), 0.0f);
                    }
                    drawChild(canvas, childAt3, drawingTime);
                    canvas.restore();
                    return;
                } else {
                    return;
                }
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                drawChild(canvas, getChildAt(i), drawingTime);
            }
            if (this.stateValue8 != 0) {
                View childAt4 = getChildAt(this.stateValue8 < 0 ? childCount - 1 : 0);
                canvas.save();
                if (this.stateValue8 < 0) {
                    canvas.translate(-(getWidth() * childCount), 0.0f);
                } else {
                    canvas.translate(getWidth() * childCount, 0.0f);
                }
                drawChild(canvas, childAt4, drawingTime);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        int indexOfChild = indexOfChild(view);
        if (indexOfChild == this.stateValue4 && this.scroller.isFinished()) {
            return false;
        }
        updateContent(indexOfChild);
        return true;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        if (this.stateValue5 != -1) {
            i2 = this.stateValue5;
        } else {
            i2 = this.stateValue4;
        }
        if (i2 < getChildCount()) {
            getChildAt(i2).requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchUnhandledMove(View view, int i) {
        if (i == 17) {
            if (getCurrentView() > 0) {
                updateContent(getCurrentView() - 1);
                return true;
            }
        } else if (i == 66 && getCurrentView() < getChildCount() - 1) {
            updateContent(getCurrentView() + 1);
            return true;
        }
        return super.dispatchUnhandledMove(view, i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 2 || this.stateValue6 == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int abs = (int) Math.abs(x - this.ratio);
            int abs2 = (int) Math.abs(y - this.ratio2);
            switch (action) {
                case 0:
                    this.ratio = x;
                    this.ratio2 = y;
                    this.isEnabled2 = true;
                    this.stateValue6 = this.scroller.isFinished() ? 0 : 1;
                    this.isEnabled3 = true;
                    break;
                case 1:
                case 3:
                    this.stateValue6 = 0;
                    this.isEnabled2 = false;
                    this.isEnabled3 = false;
                    this.handler.removeMessages(1);
                    this.handler.sendEmptyMessageDelayed(1, 4000L);
                    break;
                case 2:
                    int i = this.stateValue7;
                    boolean z = abs > i;
                    boolean z2 = abs2 > i;
                    if (z || z2) {
                        if (z) {
                            if (this.isEnabled) {
                                this.stateValue6 = 1;
                                performAction4();
                            } else if (abs > (getWidth() >> 3)) {
                                this.stateValue6 = 1;
                            } else {
                                this.stateValue6 = 0;
                            }
                        }
                        if (this.isEnabled2) {
                            this.isEnabled2 = false;
                            getChildAt(this.stateValue4).cancelLongPress();
                            break;
                        }
                    }
                    break;
            }
            ViewUtils.setParentDisallowIntercept(this, (abs <= this.stateValue7 && abs2 <= this.stateValue7) || abs >= abs2);
            return this.stateValue6 != 0;
        }
        return true;
    }

    /* renamed from: a */
    void performAction4() {
    }

    /* renamed from: b */
    void performAction3() {
        this.stateValue8 = 0;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getChildCount() == 0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        switch (action) {
            case 0:
                this.isEnabled3 = true;
                this.scroller.abortAnimation();
                this.ratio = x;
                break;
            case 1:
            case 3:
                if (this.stateValue6 == 1) {
                    VelocityTracker velocityTracker = this.velocityTracker;
                    velocityTracker.computeCurrentVelocity(1000);
                    int xVelocity = (int) velocityTracker.getXVelocity();
                    if (xVelocity > 500) {
                        updateContent(this.stateValue4 - 1);
                    } else if (xVelocity < -500) {
                        updateContent(this.stateValue4 + 1);
                    } else {
                        performAction();
                    }
                    if (this.velocityTracker != null) {
                        this.velocityTracker.recycle();
                        this.velocityTracker = null;
                    }
                }
                this.stateValue6 = 0;
                this.isEnabled3 = false;
                this.handler.removeMessages(1);
                this.handler.sendEmptyMessageDelayed(1, 4000L);
                break;
            case 2:
                if (this.isEnabled && this.stateValue6 == 1) {
                    int i = (int) (this.ratio - x);
                    this.ratio = x;
                    if (i < 0) {
                        if (getScrollX() <= 0) {
                            this.stateValue8 = -1;
                        }
                        scrollBy(i, 0);
                    } else if (i > 0) {
                        int right = (getChildAt(getChildCount() - 1).getRight() - getScrollX()) - getWidth();
                        if (right <= 0) {
                            this.stateValue8 = 1;
                            right += getWidth() << 1;
                        }
                        if (right > 0) {
                            scrollBy(Math.min(right, i), 0);
                        }
                    }
                }
                this.stateValue6 = 1;
                break;
        }
        if (action == 0 || action == 2) {
            ViewUtils.setParentDisallowIntercept((View) this, true);
            return true;
        }
        return true;
    }

    /* renamed from: d */
    private void performAction() {
        int width = getWidth();
        int scrollX = (width >> 1) + getScrollX();
        int childCount = getChildCount();
        if (scrollX < 0) {
            childCount = -1;
        } else if (scrollX <= width * childCount) {
            childCount = (getScrollX() + (width / 2)) / width;
        }
        updateContent(childCount);
    }

    /* renamed from: a */
    public void updateContent(int i) {
        if (!this.scroller.isFinished()) {
            this.scroller.abortAnimation();
        }
        boolean z = i != this.stateValue4;
        int childCount = getChildCount() - 1;
        int width = (getWidth() * i) - getScrollX();
        if (z || width != 0) {
            performAction4();
            if (i < 0) {
                this.stateValue8 = -1;
                i = childCount;
            } else if (i > childCount) {
                this.stateValue8 = 1;
                i = 0;
            } else {
                this.stateValue8 = 0;
            }
            this.stateValue5 = i;
            View focusedChild = getFocusedChild();
            if (focusedChild != null && z && focusedChild == getChildAt(this.stateValue4)) {
                focusedChild.clearFocus();
            }
            this.scroller.startScroll(getScrollX(), 0, width, 0, 300);
            invalidate();
        }
    }

    public ActionCallback getOnCurrentViewChangedListener() {
        return this.actionCallback;
    }

    public void setOnCurrentViewChangedListener(ActionCallback interfaceC2225a) {
        this.actionCallback = interfaceC2225a;
    }

    public void setEnableRuntimeScrollMotion(boolean z) {
        this.isEnabled = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.handler.removeMessages(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }
}
