package com.sds.android.ttpod.component.scaleimage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.widget.EdgeEffectCompat;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;

import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes.dex */
public class ImageViewPager extends ViewGroup {

    /* renamed from: a */
    private static final Comparator<ItemHolder2> CONST_COMPARATOR = new Comparator<ItemHolder2>() { // from class: com.sds.android.ttpod.component.scaleimage.ImageViewPager.1
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(ItemHolder2 c1317b, ItemHolder2 c1317b2) {
            return c1317b.stateValue12 - c1317b2.stateValue12;
        }
    };

    /* renamed from: b */
    private static final Interpolator CONST_INTERPOLATOR = new Interpolator() { // from class: com.sds.android.ttpod.component.scaleimage.ImageViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: A */
    private VelocityTracker velocityTracker;

    /* renamed from: B */
    private int stateValue2;

    /* renamed from: C */
    private int stateValue3;

    /* renamed from: D */
    private float ratio;

    /* renamed from: E */
    private float ratio2;

    /* renamed from: F */
    private int stateValue4;

    /* renamed from: G */
    private boolean isEnabled7;

    /* renamed from: H */
    private EdgeEffectCompat edgeEffectCompat;

    /* renamed from: I */
    private EdgeEffectCompat edgeEffectCompat2;

    /* renamed from: J */
    private boolean isEnabled12;

    /* renamed from: K */
    private ActionCallback actionCallback4;

    /* renamed from: L */
    private int stateValue5;

    /* renamed from: c */
    private final ArrayList<ItemHolder2> c1317bList;

    /* renamed from: d */
    private ImagePagerAdapter imagePagerAdapter;

    /* renamed from: e */
    private int stateValue6;

    /* renamed from: f */
    private int stateValue7;

    /* renamed from: g */
    private Parcelable parcelable;

    /* renamed from: h */
    private ClassLoader classLoader;

    /* renamed from: i */
    private Scroller scroller;

    /* renamed from: j */
    private ImagePagerAdapter.ActionCallback2 actionCallback25;

    /* renamed from: k */
    private int stateValue8;

    /* renamed from: l */
    private Drawable drawable2;

    /* renamed from: m */
    private int width;

    /* renamed from: n */
    private int height;

    /* renamed from: o */
    private boolean isEnabled13;

    /* renamed from: p */
    private boolean isEnabled14;

    /* renamed from: q */
    private boolean isEnabled15;

    /* renamed from: r */
    private boolean isEnabled16;

    /* renamed from: s */
    private int stateValue9;

    /* renamed from: t */
    private boolean isEnabled17;

    /* renamed from: u */
    private boolean isEnabled18;

    /* renamed from: v */
    private int stateValue10;

    /* renamed from: w */
    private float ratio3;

    /* renamed from: x */
    private float ratio4;

    /* renamed from: y */
    private float ratio5;

    /* renamed from: z */
    private int stateValue11;

    /* renamed from: com.sds.android.ttpod.component.scaleimage.ImageViewPager$c */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void updateContent26(int i);

        /* renamed from: a */
        void updateContent25(int i, float f, int i2);

        /* renamed from: a */
        void updateContent24(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.component.scaleimage.ImageViewPager$b */
    /* loaded from: classes.dex */
    public class ItemHolder2 {

        /* renamed from: b */
        private Object data2;

        /* renamed from: c */
        private int stateValue12;

        /* renamed from: d */
        private boolean isEnabled19;

        private ItemHolder2() {
        }
    }

    public ImageViewPager(Context context) {
        super(context);
        this.c1317bList = new ArrayList<>();
        this.stateValue7 = -1;
        this.parcelable = null;
        this.classLoader = null;
        this.stateValue9 = 1;
        this.stateValue11 = -1;
        this.isEnabled12 = true;
        this.stateValue5 = 0;
        performAction4();
    }

    public ImageViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c1317bList = new ArrayList<>();
        this.stateValue7 = -1;
        this.parcelable = null;
        this.classLoader = null;
        this.stateValue9 = 1;
        this.stateValue11 = -1;
        this.isEnabled12 = true;
        this.stateValue5 = 0;
        performAction4();
    }

    /* renamed from: a */
    void performAction4() {
        setWillNotDraw(false);
        setDescendantFocusability(AccessibilityEventCompat.TYPE_GESTURE_DETECTION_START);
        setFocusable(true);
        Context context = getContext();
        this.scroller = new Scroller(context, CONST_INTERPOLATOR);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.stateValue10 = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.stateValue2 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.stateValue3 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.edgeEffectCompat = new EdgeEffectCompat(context);
        this.edgeEffectCompat2 = new EdgeEffectCompat(context);
        this.ratio = context.getResources().getDisplayMetrics().density * 2500.0f;
        this.ratio2 = 0.4f;
        this.stateValue4 = Math.round(getResources().getDisplayMetrics().density * 40.0f);
    }

    private void setScrollState(int i) {
        if (this.stateValue5 != i) {
            this.stateValue5 = i;
            if (this.actionCallback4 != null) {
                this.actionCallback4.updateContent26(i);
            }
        }
    }

    public void setAdapter(ImagePagerAdapter imagePagerAdapter) {
        if (this.imagePagerAdapter != null) {
            this.imagePagerAdapter.setActionCallback24((ImagePagerAdapter.ActionCallback2) null);
            this.imagePagerAdapter.handleView5(this);
            for (int i = 0; i < this.c1317bList.size(); i++) {
                ItemHolder2 c1317b = this.c1317bList.get(i);
                this.imagePagerAdapter.handleView4(this, c1317b.stateValue12, c1317b.data2);
            }
            this.imagePagerAdapter.handleView3(this);
            this.c1317bList.clear();
            removeAllViews();
            this.stateValue6 = 0;
            scrollTo(0, 0);
        }
        this.imagePagerAdapter = imagePagerAdapter;
        if (this.imagePagerAdapter != null) {
            if (this.actionCallback25 == null) {
                this.actionCallback25 = new ItemHolder();
            }
            this.imagePagerAdapter.setActionCallback24(this.actionCallback25);
            this.isEnabled15 = false;
            if (this.stateValue7 >= 0) {
                this.imagePagerAdapter.handleParcelable(this.parcelable, this.classLoader);
                updateContent2(this.stateValue7, false, true);
                this.stateValue7 = -1;
                this.parcelable = null;
                this.classLoader = null;
                return;
            }
            performAction3();
        }
    }

    public ImagePagerAdapter getAdapter() {
        return this.imagePagerAdapter;
    }

    public void setCurrentItem(int i) {
        this.isEnabled15 = false;
        updateContent2(i, !this.isEnabled12, false);
    }

    /* renamed from: a */
    public void updateContent3(int i, boolean z) {
        this.isEnabled15 = false;
        updateContent2(i, z, false);
    }

    public int getCurrentItem() {
        return this.stateValue6;
    }

    /* renamed from: a */
    void updateContent2(int i, boolean z, boolean z2) {
        updateContent(i, z, z2, 0);
    }

    /* renamed from: a */
    void updateContent(int i, boolean z, boolean z2, int i2) {
        int i3 = this.stateValue6;
        if (this.imagePagerAdapter == null || this.imagePagerAdapter.computeValue4() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (!z2 && this.stateValue6 == i && this.c1317bList.size() != 0) {
            setScrollingCacheEnabled(false);
        } else {
            if (i < 0) {
                i = 0;
            } else if (i >= this.imagePagerAdapter.computeValue4()) {
                i = this.imagePagerAdapter.computeValue4() - 1;
            }
            int i4 = this.stateValue9;
            if (i > this.stateValue6 + i4 || i < this.stateValue6 - i4) {
                for (int i5 = 0; i5 < this.c1317bList.size(); i5++) {
                    this.c1317bList.get(i5).isEnabled19 = true;
                }
            }
            boolean z3 = this.stateValue6 != i;
            this.stateValue6 = i;
            performAction3();
            int width = (getWidth() + this.stateValue8) * i;
            if (z) {
                updateContent5(width, 0, i2);
                if (z3 && this.actionCallback4 != null) {
                    this.actionCallback4.updateContent24(i, i3);
                    return;
                }
                return;
            }
            if (z3 && this.actionCallback4 != null) {
                this.actionCallback4.updateContent24(i, i3);
            }
            performAction2();
            scrollTo(width, 0);
        }
    }

    public void setOnPageChangeListener(ActionCallback interfaceC1318c) {
        this.actionCallback4 = interfaceC1318c;
    }

    public int getOffscreenPageLimit() {
        return this.stateValue9;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            i = 1;
        }
        if (i != this.stateValue9) {
            this.stateValue9 = i;
            performAction3();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.stateValue8;
        this.stateValue8 = i;
        int width = getWidth();
        updateContent4(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.stateValue8;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.drawable2 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.drawable2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.drawable2;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    /* renamed from: a */
    void updateContent5(int i, int i2, int i3) {
        int i4;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i5 = i - scrollX;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            performAction2();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        this.isEnabled16 = true;
        setScrollState(2);
        int abs = (int) ((Math.abs(i5) / (getWidth() + this.stateValue8)) * 100.0f);
        int abs2 = Math.abs(i3);
        if (abs2 > 0) {
            i4 = (int) (((abs / (abs2 / this.ratio)) * this.ratio2) + abs);
        } else {
            i4 = abs + 100;
        }
        this.scroller.startScroll(scrollX, scrollY, i5, i6, Math.min(i4, 600));
        invalidate();
    }

    /* renamed from: a */
    void updateContent6(int i, int i2) {
        ItemHolder2 c1317b = new ItemHolder2();
        c1317b.stateValue12 = i;
        c1317b.data2 = this.imagePagerAdapter.resolveResult(this, i);
        if (i2 < 0) {
            this.c1317bList.add(c1317b);
        } else {
            this.c1317bList.add(i2, c1317b);
        }
    }

    /* renamed from: b */
    void performAction3() {
        ItemHolder2 c1317b;
        if (this.imagePagerAdapter != null && !this.isEnabled15 && getWindowToken() != null) {
            this.imagePagerAdapter.handleView5(this);
            int i = this.stateValue9;
            int max = Math.max(0, this.stateValue6 - i);
            int min = Math.min(this.imagePagerAdapter.computeValue4() - 1, i + this.stateValue6);
            int i2 = 0;
            int i3 = -1;
            while (i2 < this.c1317bList.size()) {
                ItemHolder2 c1317b2 = this.c1317bList.get(i2);
                if ((c1317b2.stateValue12 < max || c1317b2.stateValue12 > min) && !c1317b2.isEnabled19) {
                    this.c1317bList.remove(i2);
                    i2--;
                    this.imagePagerAdapter.handleView4(this, c1317b2.stateValue12, c1317b2.data2);
                } else if (i3 < min && c1317b2.stateValue12 > max) {
                    int i4 = i3 + 1;
                    if (i4 < max) {
                        i4 = max;
                    }
                    while (i4 <= min && i4 < c1317b2.stateValue12) {
                        updateContent6(i4, i2);
                        i4++;
                        i2++;
                    }
                }
                int i5 = i2;
                int i6 = c1317b2.stateValue12;
                int i7 = i5 + 1;
                i3 = i6;
                i2 = i7;
            }
            int i8 = this.c1317bList.size() > 0 ? this.c1317bList.get(this.c1317bList.size() - 1).stateValue12 : -1;
            if (i8 < min) {
                int i9 = i8 + 1;
                if (i9 <= max) {
                    i9 = max;
                }
                while (i9 <= min) {
                    updateContent6(i9, -1);
                    i9++;
                }
            }
            int i10 = 0;
            while (true) {
                if (i10 < this.c1317bList.size()) {
                    if (this.c1317bList.get(i10).stateValue12 != this.stateValue6) {
                        i10++;
                    } else {
                        c1317b = this.c1317bList.get(i10);
                        break;
                    }
                } else {
                    c1317b = null;
                    break;
                }
            }
            this.imagePagerAdapter.handleView(this, this.stateValue6, c1317b != null ? c1317b.data2 : null);
            this.imagePagerAdapter.handleView3(this);
            if (hasFocus()) {
                View findFocus = findFocus();
                ItemHolder2 getItemHolder2 = findFocus != null ? getItemHolder2(findFocus) : null;
                if (getItemHolder2 == null || getItemHolder2.stateValue12 != this.stateValue6) {
                    for (int i11 = 0; i11 < getChildCount(); i11++) {
                        View childAt = getChildAt(i11);
                        ItemHolder2 getItemHolder22 = getItemHolder22(childAt);
                        if (getItemHolder22 != null && getItemHolder22.stateValue12 == this.stateValue6 && childAt.requestFocus(2)) {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: com.sds.android.ttpod.component.scaleimage.ImageViewPager.SavedState.1
            @Override // android.support.v4.p008os.ParcelableCompatCreatorCallbacks
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.support.v4.p008os.ParcelableCompatCreatorCallbacks
            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        });

        /* renamed from: a */
        private int stateValue13;

        /* renamed from: b */
        private Parcelable parcelable2;

        /* renamed from: c */
        private ClassLoader classLoader2;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.stateValue13);
            parcel.writeParcelable(this.parcelable2, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.stateValue13 + "}";
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.stateValue13 = parcel.readInt();
            this.parcelable2 = parcel.readParcelable(classLoader);
            this.classLoader2 = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.stateValue13 = this.stateValue6;
        if (this.imagePagerAdapter != null) {
            savedState.parcelable2 = this.imagePagerAdapter.getNull();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (this.imagePagerAdapter != null) {
            this.imagePagerAdapter.handleParcelable(savedState.parcelable2, savedState.classLoader2);
            updateContent2(savedState.stateValue13, false, true);
            return;
        }
        this.stateValue7 = savedState.stateValue13;
        this.parcelable = savedState.parcelable2;
        this.classLoader = savedState.classLoader2;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.isEnabled13) {
            addViewInLayout(view, i, layoutParams);
            view.measure(this.width, this.height);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    /* renamed from: a */
    ItemHolder2 getItemHolder22(View view) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.c1317bList.size()) {
                ItemHolder2 c1317b = this.c1317bList.get(i2);
                if (!this.imagePagerAdapter.checkCondition12(view, c1317b.data2)) {
                    i = i2 + 1;
                } else {
                    return c1317b;
                }
            } else {
                return null;
            }
        }
    }

    /* renamed from: b */
    ItemHolder2 getItemHolder2(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return getItemHolder22(view);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isEnabled12 = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        this.width = View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), MeasureSpec.EXACTLY);
        this.height = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), MeasureSpec.EXACTLY);
        this.isEnabled13 = true;
        performAction3();
        this.isEnabled13 = false;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != View.GONE) {
                childAt.measure(this.width, this.height);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            updateContent4(i, i3, this.stateValue8, this.stateValue8);
        }
    }

    /* renamed from: a */
    private void updateContent4(int i, int i2, int i3, int i4) {
        int i5 = i + i3;
        if (i2 > 0) {
            int scrollX = getScrollX();
            int i6 = i2 + i4;
            int i7 = (int) ((((scrollX % i6) / i6) + (scrollX / i6)) * i5);
            scrollTo(i7, getScrollY());
            if (!this.scroller.isFinished()) {
                this.scroller.startScroll(i7, 0, i5 * this.stateValue6, 0, this.scroller.getDuration() - this.scroller.timePassed());
                return;
            }
            return;
        }
        int i8 = this.stateValue6 * i5;
        if (i8 != getScrollX()) {
            performAction2();
            scrollTo(i8, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.isEnabled13 = true;
        performAction3();
        this.isEnabled13 = false;
        int childCount = getChildCount();
        int i5 = i3 - i;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            ItemHolder2 getItemHolder22 = getItemHolder22(childAt);
            if (childAt.getVisibility() != View.GONE && getItemHolder22 != null) {
                int paddingLeft = (getItemHolder22.stateValue12 * (this.stateValue8 + i5)) + getPaddingLeft();
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
            }
        }
        this.isEnabled12 = false;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.scroller.isFinished() && this.scroller.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.scroller.getCurrX();
            int currY = this.scroller.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            if (this.actionCallback4 != null) {
                int width = getWidth() + this.stateValue8;
                int i = currX / width;
                int i2 = currX % width;
                this.actionCallback4.updateContent25(i, i2 / width, i2);
            }
            invalidate();
            return;
        }
        performAction2();
    }

    /* renamed from: e */
    private void performAction2() {
        boolean z = this.isEnabled16;
        if (z) {
            setScrollingCacheEnabled(false);
            this.scroller.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.scroller.getCurrX();
            int currY = this.scroller.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            setScrollState(0);
        }
        this.isEnabled15 = false;
        this.isEnabled16 = false;
        boolean z2 = z;
        for (int i = 0; i < this.c1317bList.size(); i++) {
            ItemHolder2 c1317b = this.c1317bList.get(i);
            if (c1317b.isEnabled19) {
                z2 = true;
                c1317b.isEnabled19 = false;
            }
        }
        if (z2) {
            performAction3();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.isEnabled17 = false;
            this.isEnabled18 = false;
            this.stateValue11 = -1;
            return false;
        }
        if (action != 0) {
            if (this.isEnabled17) {
                return true;
            }
            if (this.isEnabled18) {
                return false;
            }
        }
        switch (action) {
            case 0:
                this.ratio3 = motionEvent.getX();
                this.ratio4 = this.ratio3;
                this.ratio5 = motionEvent.getY();
                this.stateValue11 = MotionEventCompat.getPointerId(motionEvent, 0);
                if (this.stateValue5 == 2) {
                    this.isEnabled17 = true;
                    this.isEnabled18 = false;
                    setScrollState(1);
                    break;
                } else {
                    performAction2();
                    this.isEnabled17 = false;
                    this.isEnabled18 = false;
                    break;
                }
            case 2:
                int i = this.stateValue11;
                if (i != -1) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
                    float x = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float f = x - this.ratio4;
                    float abs = Math.abs(f);
                    float y = MotionEventCompat.getY(motionEvent, findPointerIndex);
                    float abs2 = Math.abs(y - this.ratio5);
                    int scrollX = getScrollX();
                    if ((f <= 0.0f || scrollX != 0) && f < 0.0f && this.imagePagerAdapter != null && scrollX >= ((this.imagePagerAdapter.computeValue4() - 1) * getWidth()) - 1) {
                    }
                    if (checkCondition3(this, false, (int) f, (int) x, (int) y)) {
                        this.ratio4 = x;
                        this.ratio3 = this.ratio4;
                        this.ratio5 = y;
                        return false;
                    } else if (abs > this.stateValue10 && abs > abs2) {
                        this.isEnabled17 = true;
                        setScrollState(1);
                        this.ratio4 = x;
                        setScrollingCacheEnabled(true);
                        break;
                    } else if (abs2 > this.stateValue10) {
                        this.isEnabled18 = true;
                        break;
                    }
                }
                break;
            case 6:
                handleMotionEvent(motionEvent);
                break;
        }
        return this.isEnabled17;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        boolean r0 = false;
        if (this.isEnabled7) {
            return true;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || this.imagePagerAdapter == null || this.imagePagerAdapter.computeValue4() == 0) {
            return false;
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        switch (motionEvent.getAction() & 255) {
            case 0:
                performAction2();
                this.ratio3 = motionEvent.getX();
                this.ratio4 = this.ratio3;
                this.stateValue11 = MotionEventCompat.getPointerId(motionEvent, 0);
                break;
            case 1:
                if (this.isEnabled17) {
                    VelocityTracker velocityTracker = this.velocityTracker;
                    velocityTracker.computeCurrentVelocity(1000, this.stateValue3);
                    int xVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.stateValue11);
                    this.isEnabled15 = true;
                    int width = this.stateValue8 + getWidth();
                    int scrollX = getScrollX();
                    int i = scrollX / width;
                    int i2 = scrollX % width;
                    if (xVelocity > 0.0f) {
                        if (width - i2 <= this.stateValue4) {
                            i++;
                        }
                    } else if (i2 > this.stateValue4) {
                        i++;
                    }
                    updateContent(i, true, true, xVelocity);
                    this.stateValue11 = -1;
                    performAction();
                    r0 = this.edgeEffectCompat.onRelease() | this.edgeEffectCompat2.onRelease();
                    break;
                }
                break;
            case 2:
                if (!this.isEnabled17) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.stateValue11);
                    if (findPointerIndex < 0) {
                        return true;
                    }
                    float x = MotionEventCompat.getX(motionEvent, findPointerIndex);
                    float abs = Math.abs(x - this.ratio4);
                    float abs2 = Math.abs(MotionEventCompat.getY(motionEvent, findPointerIndex) - this.ratio5);
                    if (abs > this.stateValue10 && abs > abs2) {
                        this.isEnabled17 = true;
                        this.ratio4 = x;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                    }
                }
                if (this.isEnabled17) {
                    float x2 = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.stateValue11));
                    float f2 = this.ratio4 - x2;
                    this.ratio4 = x2;
                    float scrollX2 = getScrollX() + f2;
                    int width2 = getWidth();
                    int i3 = width2 + this.stateValue8;
                    int computeValue4 = this.imagePagerAdapter.computeValue4() - 1;
                    float max = Math.max(0, (this.stateValue6 - 1) * i3);
                    float min = Math.min(this.stateValue6 + 1, computeValue4) * i3;
                    if (scrollX2 < max) {
                        z = max == 0.0f ? this.edgeEffectCompat.onPull((-scrollX2) / width2) : false;
                        f = max;
                    } else if (scrollX2 > min) {
                        z = min == ((float) (computeValue4 * i3)) ? this.edgeEffectCompat2.onPull((scrollX2 - min) / width2) : false;
                        f = min;
                    } else {
                        z = false;
                        f = scrollX2;
                    }
                    this.ratio4 += f - ((int) f);
                    scrollTo((int) f, getScrollY());
                    if (this.actionCallback4 != null) {
                        int i4 = ((int) f) % i3;
                        this.actionCallback4.updateContent25(((int) f) / i3, i4 / i3, i4);
                    }
                    r0 = z;
                    break;
                }
                break;
            case 3:
                if (this.isEnabled17) {
                    updateContent2(this.stateValue6, true, true);
                    this.stateValue11 = -1;
                    performAction();
                    r0 = this.edgeEffectCompat.onRelease() | this.edgeEffectCompat2.onRelease();
                    break;
                }
                break;
            case 5:
                int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                this.ratio4 = MotionEventCompat.getX(motionEvent, actionIndex);
                this.stateValue11 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                break;
            case 6:
                handleMotionEvent(motionEvent);
                this.ratio4 = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.stateValue11));
                break;
        }
        if (r0) {
            invalidate();
        }
        return true;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        boolean z = false;
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        if (overScrollMode == 0 || (overScrollMode == 1 && this.imagePagerAdapter != null && this.imagePagerAdapter.computeValue4() > 1)) {
            if (!this.edgeEffectCompat.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), 0.0f);
                this.edgeEffectCompat.setSize(height, getWidth());
                z = false | this.edgeEffectCompat.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.edgeEffectCompat2.isFinished()) {
                int save2 = canvas.save();
                int width = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int computeValue4 = this.imagePagerAdapter != null ? this.imagePagerAdapter.computeValue4() : 1;
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), ((-computeValue4) * (this.stateValue8 + width)) + this.stateValue8);
                this.edgeEffectCompat2.setSize(height2, width);
                z |= this.edgeEffectCompat2.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.edgeEffectCompat.finish();
            this.edgeEffectCompat2.finish();
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.stateValue8 > 0 && this.drawable2 != null) {
            int scrollX = getScrollX();
            int width = getWidth();
            int i = scrollX % (this.stateValue8 + width);
            if (i != 0) {
                int i2 = (scrollX - i) + width;
                this.drawable2.setBounds(i2, 0, this.stateValue8 + i2, getHeight());
                this.drawable2.draw(canvas);
            }
        }
    }

    /* renamed from: a */
    private void handleMotionEvent(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.stateValue11) {
            int i = actionIndex == 0 ? 1 : 0;
            this.ratio4 = MotionEventCompat.getX(motionEvent, i);
            this.stateValue11 = MotionEventCompat.getPointerId(motionEvent, i);
            if (this.velocityTracker != null) {
                this.velocityTracker.clear();
            }
        }
    }

    /* renamed from: f */
    private void performAction() {
        this.isEnabled17 = false;
        this.isEnabled18 = false;
        if (this.velocityTracker != null) {
            this.velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.isEnabled14 != z) {
            this.isEnabled14 = z;
        }
    }

    /* renamed from: a */
    protected boolean checkCondition3(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (i2 + scrollX >= childAt.getLeft() && i2 + scrollX < childAt.getRight() && i3 + scrollY >= childAt.getTop() && i3 + scrollY < childAt.getBottom() && checkCondition3(childAt, true, i, (i2 + scrollX) - childAt.getLeft(), (i3 + scrollY) - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.canScrollHorizontally(view, -i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || checkCondition4(keyEvent);
    }

    /* renamed from: a */
    public boolean checkCondition4(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (keyEvent.getKeyCode()) {
            case 21:
                return checkCondition5(17);
            case 22:
                return checkCondition5(66);
            case 61 /* 61 */:
                if (keyEvent.hasNoModifiers()) {
                    return checkCondition5(2);
                }
                if (!keyEvent.hasModifiers(1)) {
                    return false;
                }
                return checkCondition5(1);
            default:
                return false;
        }
    }

    /* renamed from: a */
    public boolean checkCondition5(int i) {
        boolean checkCondition2;
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        if (findNextFocus != null && findNextFocus != findFocus) {
            if (i == 17) {
                if (findFocus != null && findNextFocus.getLeft() >= findFocus.getLeft()) {
                    checkCondition2 = checkCondition2();
                } else {
                    checkCondition2 = findNextFocus.requestFocus();
                }
            } else {
                if (i == 66) {
                    if (findFocus != null && findNextFocus.getLeft() <= findFocus.getLeft()) {
                        checkCondition2 = checkCondition();
                    } else {
                        checkCondition2 = findNextFocus.requestFocus();
                    }
                }
                checkCondition2 = false;
            }
        } else if (i == 17 || i == 1) {
            checkCondition2 = checkCondition2();
        } else {
            if (i == 66 || i == 2) {
                checkCondition2 = checkCondition();
            }
            checkCondition2 = false;
        }
        if (checkCondition2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return checkCondition2;
    }

    /* renamed from: c */
    boolean checkCondition2() {
        if (this.stateValue6 > 0) {
            updateContent3(this.stateValue6 - 1, true);
            return true;
        }
        return false;
    }

    /* renamed from: d */
    boolean checkCondition() {
        if (this.imagePagerAdapter == null || this.stateValue6 >= this.imagePagerAdapter.computeValue4() - 1) {
            return false;
        }
        updateContent3(this.stateValue6 + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        ItemHolder2 getItemHolder22;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == View.VISIBLE && (getItemHolder22 = getItemHolder22(childAt)) != null && getItemHolder22.stateValue12 == this.stateValue6) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
                arrayList.add(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ItemHolder2 getItemHolder22;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == View.VISIBLE && (getItemHolder22 = getItemHolder22(childAt)) != null && getItemHolder22.stateValue12 == this.stateValue6) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        ItemHolder2 getItemHolder22;
        int i3 = -1;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = 1;
            i2 = 0;
        } else {
            i2 = childCount - 1;
            childCount = -1;
        }
        while (i2 != childCount) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == View.VISIBLE && (getItemHolder22 = getItemHolder22(childAt)) != null && getItemHolder22.stateValue12 == this.stateValue6 && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemHolder2 getItemHolder22;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == View.VISIBLE && (getItemHolder22 = getItemHolder22(childAt)) != null && getItemHolder22.stateValue12 == this.stateValue6 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: com.sds.android.ttpod.component.scaleimage.ImageViewPager$a */
    /* loaded from: classes.dex */
    private class ItemHolder implements ImagePagerAdapter.ActionCallback2 {
        private ItemHolder() {
        }
    }
}
