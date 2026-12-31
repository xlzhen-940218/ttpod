package com.sds.android.ttpod.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.SlidingTabFragmentPagerAdapter;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import java.util.Locale;

/* loaded from: classes.dex */
public class SlidingTabHost extends HorizontalScrollView {

    /* renamed from: c */
    private static final int[] textAttr = {android.R.attr.textSize, android.R.attr.textColor};

    /* renamed from: A */
    private int dividerPaddingStrokeWidth;

    /* renamed from: B */
    private int stateValue14;

    /* renamed from: C */
    private ColorStateList colorStateList;

    /* renamed from: D */
    private Typeface typeface;

    /* renamed from: E */
    private int stateValue15;

    /* renamed from: F */
    private int stateValue27;

    /* renamed from: G */
    private int tabBackground;

    /* renamed from: H */
    private Locale locale;

    /* renamed from: I */
    private boolean isEnabled;

    /* renamed from: J */
    private Rect rect;

    /* renamed from: K */
    private boolean isEnabled2;

    /* renamed from: a */
    protected ViewPager.OnPageChangeListener onPageChangeListener;

    /* renamed from: b */
    protected int stateValue28;

    /* renamed from: d */
    private final LinearLayout.LayoutParams layoutParams;

    /* renamed from: e */
    private final LinearLayout.LayoutParams layoutParams2;

    /* renamed from: f */
    private final OnPageChangeListener onPageChangeListener2;

    /* renamed from: g */
    private LinearLayout linearLayout;

    /* renamed from: h */
    private ViewPager viewPager;

    /* renamed from: i */
    private int stateValue29;

    /* renamed from: j */
    private float ratio6;

    /* renamed from: k */
    private Paint underlinePaint;

    /* renamed from: l */
    private Paint dividerPaddingPaint;

    /* renamed from: m */
    private boolean isEnabled3;

    /* renamed from: n */
    private int indicatorColor;

    /* renamed from: o */
    private Drawable drawable;

    /* renamed from: p */
    private int underlineColor;

    /* renamed from: q */
    private int dividerColor;

    /* renamed from: r */
    private boolean shouldExpand;

    /* renamed from: s */
    private boolean textAllCaps;

    /* renamed from: t */
    private int scrollOffset;

    /* renamed from: u */
    private int indicatorHeight;

    /* renamed from: v */
    private int tabHeight;

    /* renamed from: w */
    private int indicatorPaddingBottom;

    /* renamed from: x */
    private int underlineHeight;

    /* renamed from: y */
    private int dividerPadding;

    /* renamed from: z */
    private int tabPaddingLeftRight;

    /* renamed from: com.sds.android.ttpod.widget.SlidingTabHost$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: b */
        int computeValue2(int i);

        /* renamed from: c */
        int computeValue(int i);
    }

    public SlidingTabHost(Context context) {
        this(context, null);
    }

    public SlidingTabHost(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint("ResourceType")
    public SlidingTabHost(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.onPageChangeListener2 = new OnPageChangeListener();
        this.stateValue28 = 0;
        this.ratio6 = 0.0f;
        this.isEnabled3 = false;
        this.indicatorColor = -10066330;
        this.drawable = null;
        this.underlineColor = 0;
        this.dividerColor = 436207616;
        this.shouldExpand = false;
        this.textAllCaps = true;
        this.scrollOffset = -1;
        this.indicatorHeight = 8;
        this.tabHeight = -1;
        this.indicatorPaddingBottom = 0;
        this.underlineHeight = 2;
        this.dividerPadding = 0;
        this.tabPaddingLeftRight = 5;
        this.dividerPaddingStrokeWidth = 0;
        this.stateValue14 = 12;
        this.colorStateList = ColorStateList.valueOf(-10066330);
        this.typeface = null;
        this.stateValue15 = 0;
        this.stateValue27 = 0;
        this.tabBackground = R.drawable.xml_background_tab_item;
        this.rect = new Rect();
        this.isEnabled2 = false;
        setFillViewport(true);
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (this.scrollOffset > 0) {
            this.scrollOffset = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.scrollOffset, displayMetrics);
        }
        this.indicatorHeight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.indicatorHeight, displayMetrics);
        this.indicatorPaddingBottom = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.indicatorPaddingBottom, displayMetrics);
        this.underlineHeight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.underlineHeight, displayMetrics);
        this.dividerPadding = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.dividerPadding, displayMetrics);
        this.tabPaddingLeftRight = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.tabPaddingLeftRight, displayMetrics);
        this.dividerPaddingStrokeWidth = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, this.dividerPaddingStrokeWidth, displayMetrics);
        this.stateValue14 = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, this.stateValue14, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, textAttr);
        this.stateValue14 = obtainStyledAttributes.getDimensionPixelSize(0, this.stateValue14);
        @SuppressLint("ResourceType") ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(1);
        if (colorStateList != null) {
            this.colorStateList = colorStateList;
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.SlidingTabHost);
        this.indicatorColor = obtainStyledAttributes2.getColor(R.styleable.SlidingTabHost_indicatorColor, this.indicatorColor);
        this.underlineColor = obtainStyledAttributes2.getColor(R.styleable.SlidingTabHost_underlineColor, this.underlineColor);
        this.dividerColor = obtainStyledAttributes2.getColor(R.styleable.SlidingTabHost_dividerColor, this.dividerColor);
        this.indicatorHeight = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_indicatorHeight, this.indicatorHeight);
        this.indicatorPaddingBottom = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_indicatorPaddingBottom, this.indicatorPaddingBottom);
        this.underlineHeight = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_underlineHeight, this.underlineHeight);
        this.dividerPadding = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_dividerPadding, this.dividerPadding);
        this.tabPaddingLeftRight = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_tabPaddingLeftRight, this.tabPaddingLeftRight);
        this.tabBackground = obtainStyledAttributes2.getResourceId(R.styleable.SlidingTabHost_tabBackground, this.tabBackground);
        this.shouldExpand = obtainStyledAttributes2.getBoolean(R.styleable.SlidingTabHost_shouldExpand, this.shouldExpand);
        this.scrollOffset = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_scrollOffset, this.scrollOffset);
        this.textAllCaps = obtainStyledAttributes2.getBoolean(R.styleable.SlidingTabHost_textAllCaps, this.textAllCaps);
        this.tabHeight = obtainStyledAttributes2.getDimensionPixelSize(R.styleable.SlidingTabHost_tabHeight, this.tabHeight);
        obtainStyledAttributes2.recycle();
        this.underlinePaint = new Paint();
        this.underlinePaint.setAntiAlias(true);
        this.underlinePaint.setStyle(Paint.Style.FILL);
        this.dividerPaddingPaint = new Paint();
        this.dividerPaddingPaint.setAntiAlias(true);
        this.dividerPaddingPaint.setStrokeWidth(this.dividerPaddingStrokeWidth);
        this.layoutParams = new LinearLayout.LayoutParams(-2, -1);
        this.layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.locale == null) {
            this.locale = getResources().getConfiguration().locale;
        }
        this.linearLayout = new LinearLayout(context);
        this.linearLayout.setOrientation(0);
        this.linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, this.tabHeight));
        addView(this.linearLayout);
        postDelayed(new Runnable() { // from class: com.sds.android.ttpod.widget.SlidingTabHost.1
            @Override // java.lang.Runnable
            public void run() {
                SlidingTabHost.this.linearLayout.getHitRect(SlidingTabHost.this.rect);
            }
        }, 200L);
    }

    public void setTabLayoutAverageSpace(boolean z) {
        this.isEnabled = z;
    }

    public void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        if (this.viewPager.getAdapter() instanceof SlidingTabFragmentPagerAdapter) {
            ((SlidingTabFragmentPagerAdapter) this.viewPager.getAdapter()).updateContent(this.viewPager.getCurrentItem());
        }
        viewPager.setOnPageChangeListener(this.onPageChangeListener2);
        performAction6();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
    }

    public ViewPager.OnPageChangeListener getOnPageChangeListener() {
        return this.onPageChangeListener;
    }

    /* renamed from: a */
    public void performAction6() {
        handlePagerAdapter(this.viewPager.getAdapter());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handlePagerAdapter(PagerAdapter pagerAdapter) {
        this.linearLayout.removeAllViews();
        this.stateValue29 = pagerAdapter.getCount();
        if (getCurrentItem() >= this.stateValue29) {
            setCurrentItem(this.stateValue29 - 1);
        }
        if (pagerAdapter instanceof ActionCallback2) {
            for (int i = 0; i < this.stateValue29; i++) {
                updateContent10(i, ((ActionCallback2) pagerAdapter).computeValue(i), ((ActionCallback2) pagerAdapter).computeValue2(i), pagerAdapter.getPageTitle(i));
            }
        } else {
            for (int i2 = 0; i2 < this.stateValue29; i2++) {
                setupClickListeners4(i2, pagerAdapter.getPageTitle(i2).toString(), 0);
            }
        }
        performAction5();
        this.isEnabled3 = false;
        this.stateValue28 = getCurrentItem();
        updateContent11(this.stateValue28, 0);
        updateContent8(this.stateValue28, true);
    }

    protected int getCurrentItem() {
        return this.viewPager.getCurrentItem();
    }

    protected void setCurrentItem(int i) {
        this.viewPager.setCurrentItem(i);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.isEnabled2 = false;
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.isEnabled2 = true;
        return true;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.isEnabled2 && super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public void updateContent9(int i, CharSequence charSequence) {
        View childAt = this.linearLayout.getChildAt(i);
        if (childAt instanceof TextView) {
            ((TextView) childAt).setText(charSequence);
            return;
        }
        throw new IllegalArgumentException("Tab at index:" + i + "is not a TextTab");
    }

    /* renamed from: a */
    private void updateContent10(int i, int i2, int i3, CharSequence charSequence) {
        if (i2 != 0) {
            setupClickListeners4(i, getContext().getText(i2), i3);
        } else if (charSequence == null) {
            setupClickListeners3(i, i3);
        } else {
            setupClickListeners4(i, charSequence, i3);
        }
    }

    /* renamed from: a */
    private void setupClickListeners4(final int i, CharSequence charSequence, int i2) {
        TextView textView = new TextView(getContext());
        textView.setText(charSequence);
        textView.setFocusable(true);
        textView.setGravity(17);
        textView.setSingleLine();
        textView.setCompoundDrawablesWithIntrinsicBounds(i2, 0, 0, 0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.SlidingTabHost.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SlidingTabHost.this.updateContent12(i);
            }
        });
        this.linearLayout.addView(textView);
    }

    /* renamed from: b */
    private void setupClickListeners3(final int i, int i2) {
        ImageButton imageButton = new ImageButton(getContext());
        imageButton.setFocusable(true);
        imageButton.setImageResource(i2);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.SlidingTabHost.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SlidingTabHost.this.updateContent12(i);
            }
        });
        this.linearLayout.addView(imageButton);
    }

    /* renamed from: a */
    protected void updateContent12(int i) {
        setCurrentItem(i);
    }

    /* renamed from: b */
    private void performAction5() {
        for (int i = 0; i < this.stateValue29; i++) {
            View childAt = this.linearLayout.getChildAt(i);
            childAt.setLayoutParams(this.isEnabled ? this.layoutParams2 : this.layoutParams);
            childAt.setBackgroundResource(this.tabBackground);
            if (this.shouldExpand) {
                childAt.setPadding(0, 0, 0, 0);
            } else {
                childAt.setPadding(this.tabPaddingLeftRight, 0, this.tabPaddingLeftRight, 0);
            }
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setTextSize(0, this.stateValue14);
                textView.setTypeface(this.typeface, this.stateValue15);
                textView.setTextColor(this.colorStateList);
                if (this.textAllCaps) {
                    if (SDKVersionUtils.sdkThan14()) {
                        textView.setAllCaps(true);
                    } else {
                        textView.setText(textView.getText().toString().toUpperCase(this.locale));
                    }
                }
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.shouldExpand && MeasureSpec.getMode(i) != MeasureSpec.UNSPECIFIED) {
            int measuredWidth = getMeasuredWidth();
            int i3 = 0;
            for (int i4 = 0; i4 < this.stateValue29; i4++) {
                i3 += this.linearLayout.getChildAt(i4).getMeasuredWidth();
            }
            if (!this.isEnabled3 && i3 > 0 && measuredWidth > 0) {
                if (i3 <= measuredWidth) {
                    for (int i5 = 0; i5 < this.stateValue29; i5++) {
                        this.linearLayout.getChildAt(i5).setLayoutParams(this.layoutParams2);
                    }
                }
                this.isEnabled3 = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void updateContent11(int i, int i2) {
        if (this.stateValue29 != 0) {
            if (this.scrollOffset < 0) {
                this.scrollOffset = this.linearLayout.getChildAt(0).getWidth();
            }
            int left = this.linearLayout.getChildAt(i).getLeft() + i2;
            if (i > 0 || i2 > 0) {
                left -= this.scrollOffset;
            }
            if (left != this.stateValue27) {
                this.stateValue27 = left;
                scrollTo(left, 0);
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        View childAt = null;
        Bitmap bitmap;
        super.onDraw(canvas);
        if (!isInEditMode() && this.stateValue29 != 0) {
            int height = getHeight();
            if (this.drawable == null || (this.drawable instanceof ColorDrawable)) {
                this.indicatorColor = this.drawable == null ? this.indicatorColor : ThemeManager.getColorFromDrawable((ColorDrawable) this.drawable);
                this.underlinePaint.setColor(this.indicatorColor);
                View childAt2 = this.linearLayout.getChildAt(this.stateValue28);
                float left = childAt2.getLeft();
                float right = childAt2.getRight();
                if (this.ratio6 > 0.0f && this.stateValue28 < this.stateValue29 - 1) {
                    View childAt3 = this.linearLayout.getChildAt(this.stateValue28 + 1);
                    left = (left * (1.0f - this.ratio6)) + (childAt3.getLeft() * this.ratio6);
                    right = (childAt3.getRight() * this.ratio6) + ((1.0f - this.ratio6) * right);
                }
                canvas.drawRect(left, (height - this.indicatorHeight) - this.indicatorPaddingBottom, right, height - this.indicatorPaddingBottom, this.underlinePaint);
                this.underlinePaint.setColor(this.underlineColor);
                canvas.drawRect(0.0f, height - this.underlineHeight, this.linearLayout.getWidth(), height, this.underlinePaint);
            } else {
                float left2 = this.linearLayout.getChildAt(this.stateValue28).getLeft();
                float left3 = (this.ratio6 <= 0.0f || this.stateValue28 >= this.stateValue29 + (-1)) ? left2 : (left2 * (1.0f - this.ratio6)) + (this.linearLayout.getChildAt(this.stateValue28 + 1).getLeft() * this.ratio6);
                if ((this.drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) this.drawable).getBitmap()) != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, new RectF(left3, 0.0f, childAt.getWidth() + left3, childAt.getHeight()), (Paint) null);
                }
            }
            this.dividerPaddingPaint.setColor(this.dividerColor);
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < this.stateValue29 - 1) {
                    View childAt4 = this.linearLayout.getChildAt(i2);
                    if (this.dividerPaddingStrokeWidth > 0) {
                        canvas.drawLine(childAt4.getRight(), this.dividerPadding, childAt4.getRight(), height - this.dividerPadding, this.dividerPaddingPaint);
                    }
                    i = i2 + 1;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void updateContent7(int i) {
        if (this.stateValue28 != i) {
            updateContent8(this.stateValue28, false);
            this.stateValue28 = i;
            updateContent8(this.stateValue28, true);
        }
    }

    /* renamed from: a */
    private void updateContent8(int i, boolean z) {
        if (i >= 0 && i < this.linearLayout.getChildCount()) {
            this.linearLayout.getChildAt(i).setSelected(z);
        }
    }

    /* renamed from: com.sds.android.ttpod.widget.SlidingTabHost$b */
    /* loaded from: classes.dex */
    private class OnPageChangeListener implements ViewPager.OnPageChangeListener {
        private OnPageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            SlidingTabHost.this.updateContent7(i);
            SlidingTabHost.this.ratio6 = f;
            View childAt = SlidingTabHost.this.linearLayout.getChildAt(i);
            if (childAt != null) {
                SlidingTabHost.this.updateContent11(i, (int) (childAt.getWidth() * f));
                SlidingTabHost.this.invalidate();
                if (SlidingTabHost.this.onPageChangeListener != null) {
                    SlidingTabHost.this.onPageChangeListener.onPageScrolled(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            if (i == 0) {
                SlidingTabHost.this.updateContent11(SlidingTabHost.this.getCurrentItem(), 0);
            }
            if (SlidingTabHost.this.onPageChangeListener != null) {
                SlidingTabHost.this.onPageChangeListener.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (SlidingTabHost.this.onPageChangeListener != null) {
                SlidingTabHost.this.onPageChangeListener.onPageSelected(i);
                if (SlidingTabHost.this.viewPager.getAdapter() instanceof SlidingTabFragmentPagerAdapter) {
                    ((SlidingTabFragmentPagerAdapter) SlidingTabHost.this.viewPager.getAdapter()).updateContent(i);
                }
            }
        }
    }

    public void setIndicatorColor(int i) {
        this.indicatorColor = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.indicatorColor = getResources().getColor(i);
        invalidate();
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.drawable = drawable;
    }

    public int getIndicatorColor() {
        return this.indicatorColor;
    }

    public void setIndicatorHeight(int i) {
        this.indicatorHeight = i;
        invalidate();
    }

    public int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public void setUnderlineColor(int i) {
        this.underlineColor = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.underlineColor = getResources().getColor(i);
        invalidate();
    }

    public int getUnderlineColor() {
        return this.underlineColor;
    }

    public void setDividerColor(int i) {
        this.dividerColor = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.dividerColor = getResources().getColor(i);
        invalidate();
    }

    public int getDividerColor() {
        return this.dividerColor;
    }

    public void setUnderlineHeight(int i) {
        this.underlineHeight = i;
        invalidate();
    }

    public int getUnderlineHeight() {
        return this.underlineHeight;
    }

    public void setDividerPadding(int i) {
        this.dividerPadding = i;
        invalidate();
    }

    public int getDividerPadding() {
        return this.dividerPadding;
    }

    public void setScrollOffset(int i) {
        this.scrollOffset = i;
        invalidate();
    }

    public int getScrollOffset() {
        return this.scrollOffset;
    }

    public void setShouldExpand(boolean z) {
        this.shouldExpand = z;
        requestLayout();
    }

    public boolean getShouldExpand() {
        return this.shouldExpand;
    }

    public void setAllCaps(boolean z) {
        this.textAllCaps = z;
    }

    public void setTextSize(int i) {
        this.stateValue14 = i;
        performAction5();
    }

    public int getTextSize() {
        return this.stateValue14;
    }

    public void setTextColor(int i) {
        this.colorStateList = ColorStateList.valueOf(i);
        performAction5();
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.colorStateList = colorStateList;
            performAction5();
        }
    }

    public void setTextColorResource(int i) {
        this.colorStateList = getResources().getColorStateList(i);
        performAction5();
    }

    public int getTextColor() {
        return this.colorStateList.getDefaultColor();
    }

    public void setTabBackground(int i) {
        this.tabBackground = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
    }

    public int getTabBackground() {
        return this.tabBackground;
    }

    public void setTabPaddingLeftRight(int i) {
        this.tabPaddingLeftRight = i;
        performAction5();
    }

    public int getTabPaddingLeftRight() {
        return this.tabPaddingLeftRight;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.stateValue28 = savedState.stateValue30;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.stateValue30 = this.stateValue28;
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.sds.android.ttpod.widget.SlidingTabHost.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        private int stateValue30;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.stateValue30 = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.stateValue30);
        }
    }
}
