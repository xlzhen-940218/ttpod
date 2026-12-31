package com.sds.android.ttpod.widget.wheelview;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import androidx.core.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;

import com.sds.android.ttpod.widget.wheelview.p142a.WheelViewAdapter;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class WheelView extends View {

    /* renamed from: a */
    private static final int[] CONST_INT_ARRAY = {-1, -1996488705, 0x00ffffff};

    /* renamed from: b */
    private int stateValue;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private int stateValue3;

    /* renamed from: e */
    private GradientDrawable gradientDrawable;

    /* renamed from: f */
    private GradientDrawable gradientDrawable2;

    /* renamed from: g */
    private WheelScroller wheelScroller;

    /* renamed from: h */
    private boolean isEnabled;

    /* renamed from: i */
    private int stateValue4;

    /* renamed from: j */
    private boolean isEnabled2;

    /* renamed from: k */
    private LinearLayout linearLayout;

    /* renamed from: l */
    private int stateValue5;

    /* renamed from: m */
    private WheelViewAdapter wheelViewAdapter;

    /* renamed from: n */
    private WheelRecycle wheelRecycle;

    /* renamed from: o */
    private List<OnWheelChangedListener> onWheelChangedListenerList;

    /* renamed from: p */
    private List<OnWheelScrollListener> onWheelScrollListenerList;

    /* renamed from: q */
    private List<OnWheelClickedListener> onWheelClickedListenerList;

    /* renamed from: r */
    private WheelScroller.ActionCallback actionCallback;

    /* renamed from: s */
    private DataSetObserver dataSetObserver;

    public WheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue = 0;
        this.stateValue2 = 5;
        this.stateValue3 = 0;
        this.isEnabled2 = false;
        this.wheelRecycle = new WheelRecycle(this);
        this.onWheelChangedListenerList = new LinkedList();
        this.onWheelScrollListenerList = new LinkedList();
        this.onWheelClickedListenerList = new LinkedList();
        this.actionCallback = new WheelScroller.ActionCallback() { // from class: com.sds.android.ttpod.widget.wheelview.WheelView.1
            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: a */
            public void performAction9() {
                WheelView.this.isEnabled = true;
                WheelView.this.performAction6();
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: a */
            public void updateContent8(int i2) {
                WheelView.this.updateContent3(i2);
                int height = WheelView.this.getHeight();
                if (WheelView.this.stateValue4 > height) {
                    WheelView.this.stateValue4 = height;
                    WheelView.this.wheelScroller.performAction5();
                } else if (WheelView.this.stateValue4 < (-height)) {
                    WheelView.this.stateValue4 = -height;
                    WheelView.this.wheelScroller.performAction5();
                }
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: b */
            public void performAction8() {
                if (WheelView.this.isEnabled) {
                    WheelView.this.performAction5();
                    WheelView.this.isEnabled = false;
                }
                WheelView.this.stateValue4 = 0;
                WheelView.this.invalidate();
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: c */
            public void performAction7() {
                if (Math.abs(WheelView.this.stateValue4) > 1) {
                    WheelView.this.wheelScroller.updateContent(WheelView.this.stateValue4, 0);
                }
            }
        };
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.wheelview.WheelView.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                WheelView.this.updateContent4(false);
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                WheelView.this.updateContent4(true);
            }
        };
        handleContext(context);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateValue = 0;
        this.stateValue2 = 5;
        this.stateValue3 = 0;
        this.isEnabled2 = false;
        this.wheelRecycle = new WheelRecycle(this);
        this.onWheelChangedListenerList = new LinkedList();
        this.onWheelScrollListenerList = new LinkedList();
        this.onWheelClickedListenerList = new LinkedList();
        this.actionCallback = new WheelScroller.ActionCallback() { // from class: com.sds.android.ttpod.widget.wheelview.WheelView.1
            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: a */
            public void performAction9() {
                WheelView.this.isEnabled = true;
                WheelView.this.performAction6();
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: a */
            public void updateContent8(int i2) {
                WheelView.this.updateContent3(i2);
                int height = WheelView.this.getHeight();
                if (WheelView.this.stateValue4 > height) {
                    WheelView.this.stateValue4 = height;
                    WheelView.this.wheelScroller.performAction5();
                } else if (WheelView.this.stateValue4 < (-height)) {
                    WheelView.this.stateValue4 = -height;
                    WheelView.this.wheelScroller.performAction5();
                }
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: b */
            public void performAction8() {
                if (WheelView.this.isEnabled) {
                    WheelView.this.performAction5();
                    WheelView.this.isEnabled = false;
                }
                WheelView.this.stateValue4 = 0;
                WheelView.this.invalidate();
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: c */
            public void performAction7() {
                if (Math.abs(WheelView.this.stateValue4) > 1) {
                    WheelView.this.wheelScroller.updateContent(WheelView.this.stateValue4, 0);
                }
            }
        };
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.wheelview.WheelView.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                WheelView.this.updateContent4(false);
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                WheelView.this.updateContent4(true);
            }
        };
        handleContext(context);
    }

    public WheelView(Context context) {
        super(context);
        this.stateValue = 0;
        this.stateValue2 = 5;
        this.stateValue3 = 0;
        this.isEnabled2 = false;
        this.wheelRecycle = new WheelRecycle(this);
        this.onWheelChangedListenerList = new LinkedList();
        this.onWheelScrollListenerList = new LinkedList();
        this.onWheelClickedListenerList = new LinkedList();
        this.actionCallback = new WheelScroller.ActionCallback() { // from class: com.sds.android.ttpod.widget.wheelview.WheelView.1
            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: a */
            public void performAction9() {
                WheelView.this.isEnabled = true;
                WheelView.this.performAction6();
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: a */
            public void updateContent8(int i2) {
                WheelView.this.updateContent3(i2);
                int height = WheelView.this.getHeight();
                if (WheelView.this.stateValue4 > height) {
                    WheelView.this.stateValue4 = height;
                    WheelView.this.wheelScroller.performAction5();
                } else if (WheelView.this.stateValue4 < (-height)) {
                    WheelView.this.stateValue4 = -height;
                    WheelView.this.wheelScroller.performAction5();
                }
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: b */
            public void performAction8() {
                if (WheelView.this.isEnabled) {
                    WheelView.this.performAction5();
                    WheelView.this.isEnabled = false;
                }
                WheelView.this.stateValue4 = 0;
                WheelView.this.invalidate();
            }

            @Override // com.sds.android.ttpod.widget.wheelview.WheelScroller.InterfaceC2298a
            /* renamed from: c */
            public void performAction7() {
                if (Math.abs(WheelView.this.stateValue4) > 1) {
                    WheelView.this.wheelScroller.updateContent(WheelView.this.stateValue4, 0);
                }
            }
        };
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.wheelview.WheelView.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                WheelView.this.updateContent4(false);
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                WheelView.this.updateContent4(true);
            }
        };
        handleContext(context);
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        this.wheelScroller = new WheelScroller(getContext(), this.actionCallback);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.wheelScroller.handleInterpolator(interpolator);
    }

    public int getVisibleItems() {
        return this.stateValue2;
    }

    public void setVisibleItems(int i) {
        this.stateValue2 = i;
    }

    public WheelViewAdapter getViewAdapter() {
        return this.wheelViewAdapter;
    }

    public void setViewAdapter(WheelViewAdapter wheelViewAdapter) {
        if (this.wheelViewAdapter != null) {
            this.wheelViewAdapter.handleDataSetObserver(this.dataSetObserver);
        }
        this.wheelViewAdapter = wheelViewAdapter;
        if (this.wheelViewAdapter != null) {
            this.wheelViewAdapter.handleDataSetObserver2(this.dataSetObserver);
        }
        updateContent4(true);
    }

    /* renamed from: a */
    protected void updateContent6(int i, int i2) {
        for (OnWheelChangedListener onWheelChangedListener : this.onWheelChangedListenerList) {
            onWheelChangedListener.handleWheelView(this, i, i2);
        }
    }

    /* renamed from: a */
    protected void performAction6() {
        for (OnWheelScrollListener onWheelScrollListener : this.onWheelScrollListenerList) {
            onWheelScrollListener.handleWheelView2(this);
        }
    }

    /* renamed from: b */
    protected void performAction5() {
        for (OnWheelScrollListener onWheelScrollListener : this.onWheelScrollListenerList) {
            onWheelScrollListener.handleWheelView(this);
        }
    }

    /* renamed from: a */
    protected void updateContent7(int i) {
        for (OnWheelClickedListener onWheelClickedListener : this.onWheelClickedListenerList) {
            onWheelClickedListener.handleWheelView(this, i);
        }
    }

    public int getCurrentItem() {
        return this.stateValue;
    }

    /* renamed from: a */
    public void updateContent5(int i, boolean z) {
        int i2;
        if (this.wheelViewAdapter != null && this.wheelViewAdapter.computeValue() != 0) {
            int computeValue = this.wheelViewAdapter.computeValue();
            if (i < 0 || i >= computeValue) {
                if (this.isEnabled2) {
                    while (i < 0) {
                        i += computeValue;
                    }
                    i %= computeValue;
                } else {
                    return;
                }
            }
            if (i != this.stateValue) {
                if (z) {
                    int i3 = i - this.stateValue;
                    if (!this.isEnabled2 || (i2 = (computeValue + Math.min(i, this.stateValue)) - Math.max(i, this.stateValue)) >= Math.abs(i3)) {
                        i2 = i3;
                    } else if (i3 >= 0) {
                        i2 = -i2;
                    }
                    updateContent2(i2, 0);
                    return;
                }
                this.stateValue4 = 0;
                int i4 = this.stateValue;
                this.stateValue = i;
                updateContent6(i4, this.stateValue);
                invalidate();
            }
        }
    }

    public void setCurrentItem(int i) {
        updateContent5(i, false);
    }

    /* renamed from: c */
    public boolean isEnabled2() {
        return this.isEnabled2;
    }

    public void setCyclic(boolean z) {
        this.isEnabled2 = z;
        updateContent4(false);
    }

    /* renamed from: a */
    public void updateContent4(boolean z) {
        if (z) {
            this.wheelRecycle.performAction();
            if (this.linearLayout != null) {
                this.linearLayout.removeAllViews();
            }
            this.stateValue4 = 0;
        } else if (this.linearLayout != null) {
            this.wheelRecycle.computeValue(this.linearLayout, this.stateValue5, new ItemsRange());
        }
        invalidate();
    }

    /* renamed from: d */
    private void performAction4() {
        if (this.gradientDrawable == null) {
            this.gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CONST_INT_ARRAY);
        }
        if (this.gradientDrawable2 == null) {
            this.gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, CONST_INT_ARRAY);
        }
    }

    /* renamed from: a */
    private int computeValue2(LinearLayout linearLayout) {
        if (linearLayout != null && linearLayout.getChildAt(0) != null) {
            this.stateValue3 = linearLayout.getChildAt(0).getMeasuredHeight();
        }
        return Math.max((this.stateValue3 * this.stateValue2) - ((this.stateValue3 * 10) / 50), getSuggestedMinimumHeight());
    }

    private int getItemHeight() {
        if (this.stateValue3 != 0) {
            return this.stateValue3;
        }
        if (this.linearLayout != null && this.linearLayout.getChildAt(0) != null) {
            this.stateValue3 = this.linearLayout.getChildAt(0).getHeight();
            return this.stateValue3;
        }
        return getHeight() / this.stateValue2;
    }

    /* renamed from: c */
    private int computeValue(int i, int i2) {
        performAction4();
        this.linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.linearLayout.measure(View.MeasureSpec.makeMeasureSpec(i, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.linearLayout.getMeasuredWidth();
        if (i2 != 1073741824) {
            int max = Math.max(measuredWidth + 20, getSuggestedMinimumWidth());
            if (i2 != Integer.MIN_VALUE || i >= max) {
                i = max;
            }
        }
        this.linearLayout.measure(View.MeasureSpec.makeMeasureSpec(i - 20, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return i;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        performAction();
        int computeValue = computeValue(size, mode);
        if (mode2 != 1073741824) {
            int computeValue2 = computeValue2(this.linearLayout);
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(computeValue2, size2) : computeValue2;
        }
        setMeasuredDimension(computeValue, size2);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        updateContent(i3 - i, i4 - i2);
    }

    /* renamed from: d */
    private void updateContent(int i, int i2) {
        this.linearLayout.layout(0, 0, i - 20, i2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.wheelViewAdapter != null && this.wheelViewAdapter.computeValue() > 0) {
            performAction3();
            handleCanvas2(canvas);
            handleCanvas(canvas);
        }
        handleCanvas3(canvas);
    }

    /* renamed from: a */
    private void handleCanvas3(Canvas canvas) {
        int itemHeight = (int) (2.5f * getItemHeight());
        this.gradientDrawable.setBounds(0, 0, getWidth(), itemHeight);
        this.gradientDrawable.draw(canvas);
        this.gradientDrawable2.setBounds(0, getHeight() - itemHeight, getWidth(), getHeight());
        this.gradientDrawable2.draw(canvas);
    }

    /* renamed from: b */
    private void handleCanvas2(Canvas canvas) {
        canvas.save();
        canvas.translate(10.0f, (-(((this.stateValue - this.stateValue5) * getItemHeight()) + ((getItemHeight() - getHeight()) / 2))) + this.stateValue4);
        this.linearLayout.draw(canvas);
        canvas.restore();
    }

    /* renamed from: c */
    private void handleCanvas(Canvas canvas) {
        int height = getHeight() / 2;
        int itemHeight = (int) ((getItemHeight() / 2) * 1.2d);
        Paint paint = new Paint();
        paint.setColor(-13715221);
        paint.setStrokeWidth(2.0f);
        canvas.drawLine(0.0f, height - itemHeight, getWidth(), height - itemHeight, paint);
        canvas.drawLine(0.0f, height + itemHeight, getWidth(), height + itemHeight, paint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int itemHeight;
        if (!isEnabled() || getViewAdapter() == null) {
            return true;
        }
        switch (motionEvent.getAction()) {
            case 1:
                if (!this.isEnabled) {
                    int y = ((int) motionEvent.getY()) - (getHeight() / 2);
                    if (y > 0) {
                        itemHeight = y + (getItemHeight() / 2);
                    } else {
                        itemHeight = y - (getItemHeight() / 2);
                    }
                    int itemHeight2 = itemHeight / getItemHeight();
                    if (itemHeight2 != 0 && checkCondition2(this.stateValue + itemHeight2)) {
                        updateContent7(itemHeight2 + this.stateValue);
                        break;
                    }
                }
                break;
            case 2:
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
        }
        return this.wheelScroller.checkCondition(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void updateContent3(int i) {
        int i2;
        int i3;
        int i4;
        this.stateValue4 += i;
        int itemHeight = getItemHeight();
        int i5 = this.stateValue4 / itemHeight;
        int i6 = this.stateValue - i5;
        int computeValue = this.wheelViewAdapter.computeValue();
        int i7 = this.stateValue4 % itemHeight;
        if (Math.abs(i7) <= itemHeight / 2) {
            i7 = 0;
        }
        if (this.isEnabled2 && computeValue > 0) {
            if (i7 > 0) {
                i4 = i6 - 1;
                i3 = i5 + 1;
            } else if (i7 < 0) {
                i4 = i6 + 1;
                i3 = i5 - 1;
            } else {
                i4 = i6;
                i3 = i5;
            }
            while (i4 < 0) {
                i4 += computeValue;
            }
            i2 = i4 % computeValue;
        } else if (i6 < 0) {
            i3 = this.stateValue;
            i2 = 0;
        } else if (i6 >= computeValue) {
            i3 = (this.stateValue - computeValue) + 1;
            i2 = computeValue - 1;
        } else if (i6 > 0 && i7 > 0) {
            i2 = i6 - 1;
            i3 = i5 + 1;
        } else if (i6 >= computeValue - 1 || i7 >= 0) {
            i2 = i6;
            i3 = i5;
        } else {
            i2 = i6 + 1;
            i3 = i5 - 1;
        }
        int i8 = this.stateValue4;
        if (i2 != this.stateValue) {
            updateContent5(i2, false);
        } else {
            invalidate();
        }
        this.stateValue4 = i8 - (i3 * itemHeight);
        if (this.stateValue4 > getHeight()) {
            this.stateValue4 = (this.stateValue4 % getHeight()) + getHeight();
        }
    }

    /* renamed from: b */
    public void updateContent2(int i, int i2) {
        this.wheelScroller.updateContent((getItemHeight() * i) - this.stateValue4, i2);
    }

    private ItemsRange getItemsRange() {
        if (getItemHeight() == 0) {
            return null;
        }
        int i = this.stateValue;
        int i2 = 1;
        while (getItemHeight() * i2 < getHeight()) {
            i--;
            i2 += 2;
        }
        if (this.stateValue4 != 0) {
            if (this.stateValue4 > 0) {
                i--;
            }
            int itemHeight = this.stateValue4 / getItemHeight();
            i -= itemHeight;
            i2 = (int) (i2 + 1 + Math.asin(itemHeight));
        }
        return new ItemsRange(i, i2);
    }

    /* renamed from: e */
    private boolean checkCondition() {
        boolean z;
        ItemsRange itemsRange = getItemsRange();
        if (this.linearLayout != null) {
            int computeValue = this.wheelRecycle.computeValue(this.linearLayout, this.stateValue5, itemsRange);
            z = this.stateValue5 != computeValue;
            this.stateValue5 = computeValue;
        } else {
            performAction2();
            z = true;
        }
        if (!z) {
            z = (this.stateValue5 == itemsRange.getStateValue() && this.linearLayout.getChildCount() == itemsRange.getStateValue2()) ? false : true;
        }
        if (this.stateValue5 > itemsRange.getStateValue() && this.stateValue5 <= itemsRange.computeValue()) {
            int i = this.stateValue5;
            while (true) {
                i--;
                if (i < itemsRange.getStateValue() || !checkCondition3(i, true)) {
                    break;
                }
                this.stateValue5 = i;
            }
        } else {
            this.stateValue5 = itemsRange.getStateValue();
        }
        int i2 = this.stateValue5;
        for (int childCount = this.linearLayout.getChildCount(); childCount < itemsRange.getStateValue2(); childCount++) {
            if (!checkCondition3(this.stateValue5 + childCount, false) && this.linearLayout.getChildCount() == 0) {
                i2++;
            }
        }
        this.stateValue5 = i2;
        return z;
    }

    /* renamed from: f */
    private void performAction3() {
        if (checkCondition()) {
            computeValue(getWidth(), 1073741824);
            updateContent(getWidth(), getHeight());
        }
    }

    /* renamed from: g */
    private void performAction2() {
        if (this.linearLayout == null) {
            this.linearLayout = new LinearLayout(getContext());
            this.linearLayout.setOrientation(1);
        }
    }

    /* renamed from: h */
    private void performAction() {
        if (this.linearLayout != null) {
            this.wheelRecycle.computeValue(this.linearLayout, this.stateValue5, new ItemsRange());
        } else {
            performAction2();
        }
        int i = this.stateValue2 / 2;
        for (int i2 = this.stateValue + i; i2 >= this.stateValue - i; i2--) {
            if (checkCondition3(i2, true)) {
                this.stateValue5 = i2;
            }
        }
    }

    /* renamed from: b */
    private boolean checkCondition3(int i, boolean z) {
        View getViewValue = getViewValue(i);
        if (getViewValue != null) {
            if (z) {
                this.linearLayout.addView(getViewValue, 0);
            } else {
                this.linearLayout.addView(getViewValue);
            }
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private boolean checkCondition2(int i) {
        return this.wheelViewAdapter != null && this.wheelViewAdapter.computeValue() > 0 && (this.isEnabled2 || (i >= 0 && i < this.wheelViewAdapter.computeValue()));
    }

    /* renamed from: d */
    private View getViewValue(int i) {
        if (this.wheelViewAdapter == null || this.wheelViewAdapter.computeValue() == 0) {
            return null;
        }
        int computeValue = this.wheelViewAdapter.computeValue();
        if (!checkCondition2(i)) {
            return this.wheelViewAdapter.getViewValue(this.wheelRecycle.getViewValue(), this.linearLayout);
        }
        while (i < 0) {
            i += computeValue;
        }
        return this.wheelViewAdapter.getViewValue2(i % computeValue, this.wheelRecycle.getViewValue3(), this.linearLayout);
    }
}
