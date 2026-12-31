package com.sds.android.ttpod.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;

import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;

import com.sds.android.cloudapi.ttpod.data.VIPPolicy;
import com.sds.android.ttpod.R;

import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class NumberPicker extends LinearLayout {

    /* renamed from: a */
    private static final ItemHolder2 CONST_ITEM_HOLDER2 = new ItemHolder2();

    /* renamed from: ag */
    private static final char[] CONST_CHAR_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 1632, 1633, 1634, 1635, 1636, 1637, 1638, 1639, 1640, 1641, 1776, 1777, 1778, 1779, 1780, 1781, 1782, 1783, 1784, 1785};

    /* renamed from: A */
    private int stateValue;

    /* renamed from: B */
    private final Scroller scroller;

    /* renamed from: C */
    private final Scroller scroller2;

    /* renamed from: D */
    private int stateValue2;

    /* renamed from: E */
    private ActionRunnable4 actionRunnable4;

    /* renamed from: F */
    private ActionRunnable2 actionRunnable2;

    /* renamed from: G */
    private ActionRunnable actionRunnable;

    /* renamed from: H */
    private float ratio;

    /* renamed from: I */
    private long timeMs;

    /* renamed from: J */
    private float ratio2;

    /* renamed from: K */
    private VelocityTracker velocityTracker;

    /* renamed from: L */
    private int stateValue3;

    /* renamed from: M */
    private int stateValue4;

    /* renamed from: N */
    private int stateValue5;

    /* renamed from: O */
    private boolean isEnabled;

    /* renamed from: P */
    private final int solidColor;

    /* renamed from: Q */
    private final boolean isEnabled2;

    /* renamed from: R */
    private final Drawable selectionDivider;

    /* renamed from: S */
    private final int selectionDividerHeight;

    /* renamed from: T */
    private int stateValue6;

    /* renamed from: U */
    private boolean isEnabled3;

    /* renamed from: V */
    private boolean isEnabled4;

    /* renamed from: W */
    private int height;

    /* renamed from: Z */
    private int height2;

    /* renamed from: aa */
    private int stateValue7;

    /* renamed from: ab */
    private boolean isEnabled5;

    /* renamed from: ac */
    private boolean isEnabled6;

    /* renamed from: ad */
    private ItemHolder itemHolder;

    /* renamed from: ae */
    private final ActionRunnable3 actionRunnable3;

    /* renamed from: af */
    private int stateValue8;

    /* renamed from: b */
    private final ImageButton npIncrement;

    /* renamed from: c */
    private final ImageButton npDecrement;

    /* renamed from: d */
    private final EditText npNumberpickerInput;

    /* renamed from: e */
    private final int selectionDividersDistance;

    /* renamed from: f */
    private final int internalMinHeight;

    /* renamed from: g */
    private final int internalMaxHeight;

    /* renamed from: h */
    private final int internalMinWidth;

    /* renamed from: i */
    private int internalMaxWidth;

    /* renamed from: j */
    private final boolean isEnabled7;

    /* renamed from: k */
    private final int stateValue9;

    /* renamed from: l */
    private int stateValue10;

    /* renamed from: m */
    private String[] stringArray;

    /* renamed from: n */
    private int stateValue11;

    /* renamed from: o */
    private int stateValue12;

    /* renamed from: p */
    private int stateValue13;

    /* renamed from: q */
    private ActionCallback3 actionCallback3;

    /* renamed from: r */
    private ActionCallback2 actionCallback2;

    /* renamed from: s */
    private ActionCallback actionCallback;

    /* renamed from: t */
    private long timeMs2;

    /* renamed from: u */
    private final SparseArray<String> stringMap;

    /* renamed from: v */
    private final int[] intArray;

    /* renamed from: w */
    private final Paint paint;

    /* renamed from: x */
    private final Drawable virtualButtonPressedDrawable;

    /* renamed from: y */
    private int stateValue14;

    /* renamed from: z */
    private int stateValue15;

    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$d */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        String buildText5(int i);
    }

    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$f */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleNumberPicker2(NumberPicker numberPicker, int i);
    }

    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$g */
    /* loaded from: classes.dex */
    public interface ActionCallback3 {
        /* renamed from: a */
        void handleNumberPicker(NumberPicker numberPicker, int i, int i2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, byte] */
    /* renamed from: a */
    static /* synthetic */ boolean checkCondition7(NumberPicker numberPicker, int i) {
        byte r0 = (byte) ((numberPicker.isEnabled5 ? 1 : 0) ^ i);
        numberPicker.isEnabled5 = r0 == 0x01;
        return r0 == 0x01;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, byte] */
    /* renamed from: b */
    static /* synthetic */ boolean checkCondition6(NumberPicker numberPicker, int i) {
        byte r0 = (byte) ((numberPicker.isEnabled6 ? 1 : 0) ^ i);
        numberPicker.isEnabled6 = r0 == 0x01;
        return r0 == 0x01;
    }

    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$k */
    /* loaded from: classes.dex */
    private static class ItemHolder2 implements ActionCallback {

        /* renamed from: b */
        char ch;

        /* renamed from: c */
        Formatter formatter;

        /* renamed from: a */
        final StringBuilder stringBuilder = new StringBuilder();

        /* renamed from: d */
        final Object[] objectArray = new Object[1];

        ItemHolder2() {
            handleLocale(Locale.getDefault());
        }

        /* renamed from: a */
        private void handleLocale(Locale locale) {
            this.formatter = getFormatter(locale);
            this.ch = getCh(locale);
        }

        @Override // com.sds.android.ttpod.widget.NumberPicker.InterfaceC2213d
        /* renamed from: a */
        public String buildText5(int i) {
            Locale locale = Locale.getDefault();
            if (this.ch != getCh(locale)) {
                handleLocale(locale);
            }
            this.objectArray[0] = Integer.valueOf(i);
            this.stringBuilder.delete(0, this.stringBuilder.length());
            this.formatter.format("%02d", this.objectArray);
            return this.formatter.toString();
        }

        /* renamed from: b */
        private static char getCh(Locale locale) {
            return new DecimalFormatSymbols(locale).getZeroDigit();
        }

        /* renamed from: c */
        private Formatter getFormatter(Locale locale) {
            return new Formatter(this.stringBuilder, locale);
        }
    }

    public static final ActionCallback getTwoDigitFormatter() {
        return CONST_ITEM_HOLDER2;
    }

    public NumberPicker(Context context) {
        this(context, null);
    }

    public NumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.numberPickerStyle);
    }

    @SuppressLint("ResourceType")
    public NumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.timeMs2 = 300L;
        this.stringMap = new SparseArray<>();
        this.intArray = new int[3];
        this.stateValue15 = Integer.MIN_VALUE;
        this.stateValue6 = 0;
        this.stateValue8 = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.NumberPicker, i, 0);
        @SuppressLint("ResourceType") int internalLayout = obtainStyledAttributes.getResourceId(R.styleable.NumberPicker_internalLayout, 0);
        this.isEnabled2 = internalLayout != 0;
        this.solidColor = obtainStyledAttributes.getColor(R.styleable.NumberPicker_solidColor, 0);
        this.selectionDivider = obtainStyledAttributes.getDrawable(R.styleable.NumberPicker_selectionDivider);
        this.selectionDividerHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPicker_selectionDividerHeight, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2.0f, getResources().getDisplayMetrics()));
        this.selectionDividersDistance = obtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPicker_selectionDividersDistance, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 48.0f, getResources().getDisplayMetrics()));
        this.internalMinHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPicker_internalMinHeight, -1);
        this.internalMaxHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPicker_internalMaxHeight, -1);
        if (this.internalMinHeight != -1 && this.internalMaxHeight != -1 && this.internalMinHeight > this.internalMaxHeight) {
            throw new IllegalArgumentException("minHeight > maxHeight");
        }
        this.internalMinWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPicker_internalMinWidth, -1);
        this.internalMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.NumberPicker_internalMaxWidth, -1);
        if (this.internalMinWidth != -1 && this.internalMaxWidth != -1 && this.internalMinWidth > this.internalMaxWidth) {
            throw new IllegalArgumentException("minWidth > maxWidth");
        }
        this.isEnabled7 = this.internalMaxWidth == -1;
        this.virtualButtonPressedDrawable = obtainStyledAttributes.getDrawable(R.styleable.NumberPicker_virtualButtonPressedDrawable);
        obtainStyledAttributes.recycle();
        this.actionRunnable3 = new ActionRunnable3();
        setWillNotDraw(!this.isEnabled2);
        ((LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(internalLayout, (ViewGroup) this, true);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.NumberPicker.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NumberPicker.this.performAction11();
                NumberPicker.this.npNumberpickerInput.clearFocus();
                if (view.getId() == R.id.np__increment) {
                    NumberPicker.this.updateContent13(true);
                } else {
                    NumberPicker.this.updateContent13(false);
                }
            }
        };
        View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: com.sds.android.ttpod.widget.NumberPicker.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                NumberPicker.this.performAction11();
                NumberPicker.this.npNumberpickerInput.clearFocus();
                if (view.getId() == R.id.np__increment) {
                    NumberPicker.this.updateContent12(true, 0L);
                } else {
                    NumberPicker.this.updateContent12(false, 0L);
                }
                return true;
            }
        };
        if (!this.isEnabled2) {
            this.npIncrement = (ImageButton) findViewById(R.id.np__increment);
            this.npIncrement.setOnClickListener(onClickListener);
            this.npIncrement.setOnLongClickListener(onLongClickListener);
        } else {
            this.npIncrement = null;
        }
        if (!this.isEnabled2) {
            this.npDecrement = (ImageButton) findViewById(R.id.np__decrement);
            this.npDecrement.setOnClickListener(onClickListener);
            this.npDecrement.setOnLongClickListener(onLongClickListener);
        } else {
            this.npDecrement = null;
        }
        this.npNumberpickerInput = (EditText) findViewById(R.id.np__numberpicker_input);
        this.npNumberpickerInput.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.sds.android.ttpod.widget.NumberPicker.3
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    NumberPicker.this.npNumberpickerInput.selectAll();
                } else {
                    NumberPicker.this.performAction13();
                }
            }
        });
        this.npNumberpickerInput.setFilters(new InputFilter[]{new InternalNumberKeyListener()});
        this.npNumberpickerInput.setRawInputType(2);
        this.npNumberpickerInput.setImeOptions(6);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.stateValue3 = viewConfiguration.getScaledTouchSlop();
        this.stateValue4 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.stateValue5 = viewConfiguration.getScaledMaximumFlingVelocity() / 8;
        this.stateValue9 = (int) this.npNumberpickerInput.getTextSize();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(this.stateValue9);
        paint.setTypeface(this.npNumberpickerInput.getTypeface());
        paint.setColor(this.npNumberpickerInput.getTextColors().getColorForState(ENABLED_STATE_SET, -1));
        this.paint = paint;
        if (Build.VERSION.SDK_INT >= 11) {
            this.scroller = new Scroller(getContext(), null, true);
        } else {
            this.scroller = new Scroller(getContext(), null);
        }
        this.scroller2 = new Scroller(getContext(), new DecelerateInterpolator(2.5f));
        checkCondition5();
        if (Build.VERSION.SDK_INT >= 16 && getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: a */
    public void performAction13() {
        this.npNumberpickerInput.setSelection(0, 0);
        handleView(this.npNumberpickerInput);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.isEnabled2) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredWidth2 = this.npNumberpickerInput.getMeasuredWidth();
        int measuredHeight2 = this.npNumberpickerInput.getMeasuredHeight();
        int i5 = (measuredWidth - measuredWidth2) / 2;
        int i6 = (measuredHeight - measuredHeight2) / 2;
        this.npNumberpickerInput.layout(i5, i6, measuredWidth2 + i5, measuredHeight2 + i6);
        if (z) {
            performAction8();
            performAction7();
            this.height = ((getHeight() - this.selectionDividersDistance) / 2) - this.selectionDividerHeight;
            this.height2 = this.height + (this.selectionDividerHeight * 2) + this.selectionDividersDistance;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!this.isEnabled2) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(computeValue5(i, this.internalMaxWidth), computeValue5(i2, this.internalMaxHeight));
        setMeasuredDimension(computeValue2(this.internalMinWidth, getMeasuredWidth(), i), computeValue2(this.internalMinHeight, getMeasuredHeight(), i2));
    }

    /* renamed from: a */
    private boolean checkCondition8(Scroller scroller) {
        scroller.forceFinished(true);
        int finalY = scroller.getFinalY() - scroller.getCurrY();
        int i = this.stateValue15 - ((this.stateValue + finalY) % this.stateValue14);
        if (i != 0) {
            if (Math.abs(i) > this.stateValue14 / 2) {
                if (i > 0) {
                    i -= this.stateValue14;
                } else {
                    i += this.stateValue14;
                }
            }
            scrollBy(0, i + finalY);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.isEnabled2 && isEnabled()) {
            switch (motionEvent.getAction() & 255) {
                case 0:
                    performAction3();
                    this.npNumberpickerInput.setVisibility(View.INVISIBLE);
                    float y = motionEvent.getY();
                    this.ratio = y;
                    this.ratio2 = y;
                    this.timeMs = motionEvent.getEventTime();
                    this.isEnabled3 = false;
                    this.isEnabled4 = false;
                    if (this.ratio < this.height) {
                        if (this.stateValue6 == 0) {
                            this.actionRunnable3.updateContent3(2);
                        }
                    } else if (this.ratio > this.height2 && this.stateValue6 == 0) {
                        this.actionRunnable3.updateContent3(1);
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (!this.scroller.isFinished()) {
                        this.scroller.forceFinished(true);
                        this.scroller2.forceFinished(true);
                        updateContent15(0);
                        return true;
                    } else if (!this.scroller2.isFinished()) {
                        this.scroller.forceFinished(true);
                        this.scroller2.forceFinished(true);
                        return true;
                    } else if (this.ratio < this.height) {
                        performAction11();
                        updateContent12(false, ViewConfiguration.getLongPressTimeout());
                        return true;
                    } else if (this.ratio > this.height2) {
                        performAction11();
                        updateContent12(true, ViewConfiguration.getLongPressTimeout());
                        return true;
                    } else {
                        this.isEnabled4 = true;
                        performAction5();
                        return true;
                    }
                default:
                    return false;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.isEnabled2) {
            if (this.velocityTracker == null) {
                this.velocityTracker = VelocityTracker.obtain();
            }
            this.velocityTracker.addMovement(motionEvent);
            switch (motionEvent.getAction() & 255) {
                case 1:
                    performAction4();
                    performAction6();
                    this.actionRunnable3.performAction2();
                    VelocityTracker velocityTracker = this.velocityTracker;
                    velocityTracker.computeCurrentVelocity(1000, this.stateValue5);
                    int yVelocity = (int) velocityTracker.getYVelocity();
                    if (Math.abs(yVelocity) > this.stateValue4) {
                        updateContent11(yVelocity);
                        updateContent15(2);
                    } else {
                        int y = (int) motionEvent.getY();
                        int abs = (int) Math.abs(y - this.ratio);
                        long eventTime = motionEvent.getEventTime() - this.timeMs;
                        ViewConfiguration.getTapTimeout();
                        if (abs <= this.stateValue3) {
                            if (this.isEnabled4) {
                                this.isEnabled4 = false;
                                performAction12();
                            } else {
                                int i = (y / this.stateValue14) - 1;
                                if (i > 0) {
                                    updateContent13(true);
                                    this.actionRunnable3.updateContent2(1);
                                } else if (i < 0) {
                                    updateContent13(false);
                                    this.actionRunnable3.updateContent2(2);
                                }
                            }
                        } else {
                            checkCondition4();
                        }
                        updateContent15(0);
                    }
                    this.velocityTracker.recycle();
                    this.velocityTracker = null;
                    return true;
                case 2:
                    if (this.isEnabled3) {
                        return true;
                    }
                    float y2 = motionEvent.getY();
                    if (this.stateValue6 != 1) {
                        if (((int) Math.abs(y2 - this.ratio)) > this.stateValue3) {
                            performAction3();
                            updateContent15(1);
                        }
                    } else {
                        scrollBy(0, (int) (y2 - this.ratio2));
                        invalidate();
                    }
                    this.ratio2 = y2;
                    return true;
                default:
                    return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction() & 255) {
            case 1:
            case 3:
                performAction3();
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        switch (keyCode) {
            case 19:
            case 20:
                if (this.isEnabled2) {
                    switch (keyEvent.getAction()) {
                        case 0:
                            if (this.isEnabled || keyCode == 20 ? getValue() < getMaxValue() : getValue() > getMinValue()) {
                                requestFocus();
                                this.stateValue8 = keyCode;
                                performAction3();
                                if (this.scroller.isFinished()) {
                                    updateContent13(keyCode == 20);
                                    return true;
                                }
                                return true;
                            }
                            break;
                        case 1:
                            if (this.stateValue8 == keyCode) {
                                this.stateValue8 = -1;
                                return true;
                            }
                            break;
                    }
                }
                break;
            case 23:
            case 66:
                performAction3();
                break;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction() & 255) {
            case 1:
            case 3:
                performAction3();
                break;
        }
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.isEnabled2) {
            return super.dispatchHoverEvent(motionEvent);
        }
        if (((AccessibilityManager) getContext().getSystemService(Context.ACCESSIBILITY_SERVICE)).isEnabled()) {
            int y = (int) motionEvent.getY();
            if (y < this.height) {
                i = 3;
            } else if (y > this.height2) {
                i = 1;
            } else {
                i = 2;
            }
            int action = motionEvent.getAction() & 255;
            ItemHolder supportAccessibilityNodeProvider = getSupportAccessibilityNodeProvider();
            switch (action) {
                case 7:
                    if (this.stateValue7 != i && this.stateValue7 != -1) {
                        supportAccessibilityNodeProvider.updateContent(this.stateValue7, 256);
                        supportAccessibilityNodeProvider.updateContent(i, 128);
                        this.stateValue7 = i;
                        supportAccessibilityNodeProvider.checkCondition(i, 64, null);
                        break;
                    }
                    break;
                case 9:
                    supportAccessibilityNodeProvider.updateContent(i, 128);
                    this.stateValue7 = i;
                    supportAccessibilityNodeProvider.checkCondition(i, 64, null);
                    break;
                case 10:
                    supportAccessibilityNodeProvider.updateContent(i, 256);
                    this.stateValue7 = -1;
                    break;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.scroller;
        if (scroller.isFinished()) {
            scroller = this.scroller2;
            if (scroller.isFinished()) {
                return;
            }
        }
        scroller.computeScrollOffset();
        int currY = scroller.getCurrY();
        if (this.stateValue2 == 0) {
            this.stateValue2 = scroller.getStartY();
        }
        scrollBy(0, currY - this.stateValue2);
        this.stateValue2 = currY;
        if (scroller.isFinished()) {
            handleScroller(scroller);
        } else {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.isEnabled2) {
            this.npIncrement.setEnabled(z);
        }
        if (!this.isEnabled2) {
            this.npDecrement.setEnabled(z);
        }
        this.npNumberpickerInput.setEnabled(z);
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        int[] iArr = this.intArray;
        if (!this.isEnabled && i2 > 0 && iArr[1] <= this.stateValue11) {
            this.stateValue = this.stateValue15;
        } else if (!this.isEnabled && i2 < 0 && iArr[1] >= this.stateValue12) {
            this.stateValue = this.stateValue15;
        } else {
            this.stateValue += i2;
            while (this.stateValue - this.stateValue15 > this.stateValue10) {
                this.stateValue -= this.stateValue14;
                handleIntArray(iArr);
                updateContent14(iArr[1], true);
                if (!this.isEnabled && iArr[1] <= this.stateValue11) {
                    this.stateValue = this.stateValue15;
                }
            }
            while (this.stateValue - this.stateValue15 < (-this.stateValue10)) {
                this.stateValue += this.stateValue14;
                handleIntArray2(iArr);
                updateContent14(iArr[1], true);
                if (!this.isEnabled && iArr[1] >= this.stateValue12) {
                    this.stateValue = this.stateValue15;
                }
            }
        }
    }

    @Override // android.view.View
    public int getSolidColor() {
        return this.solidColor;
    }

    public void setOnValueChangedListener(ActionCallback3 interfaceC2216g) {
        this.actionCallback3 = interfaceC2216g;
    }

    public void setOnScrollListener(ActionCallback2 interfaceC2215f) {
        this.actionCallback2 = interfaceC2215f;
    }

    public void setFormatter(ActionCallback interfaceC2213d) {
        if (interfaceC2213d != this.actionCallback) {
            this.actionCallback = interfaceC2213d;
            performAction9();
            checkCondition5();
        }
    }

    public void setValue(int i) {
        updateContent14(i, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void performAction12() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        if (inputMethodManager != null) {
            if (this.isEnabled2) {
                this.npNumberpickerInput.setVisibility(View.VISIBLE);
            }
            this.npNumberpickerInput.requestFocus();
            inputMethodManager.showSoftInput(this.npNumberpickerInput, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void performAction11() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        if (inputMethodManager != null && inputMethodManager.isActive(this.npNumberpickerInput)) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            if (this.isEnabled2) {
                this.npNumberpickerInput.setVisibility(View.INVISIBLE);
            }
        }
    }

    /* renamed from: e */
    private void performAction10() {
        int i;
        int i2 = 0;
        if (this.isEnabled7) {
            if (this.stringArray == null) {
                float f = 0.0f;
                int i3 = 0;
                while (i3 <= 9) {
                    float measureText = this.paint.measureText(buildText3(i3));
                    if (measureText <= f) {
                        measureText = f;
                    }
                    i3++;
                    f = measureText;
                }
                for (int i4 = this.stateValue12; i4 > 0; i4 /= 10) {
                    i2++;
                }
                i = (int) (i2 * f);
            } else {
                int length = this.stringArray.length;
                i = 0;
                for (int i5 = 0; i5 < length; i5++) {
                    float measureText2 = this.paint.measureText(this.stringArray[i5]);
                    if (measureText2 > i) {
                        i = (int) measureText2;
                    }
                }
            }
            int paddingLeft = i + this.npNumberpickerInput.getPaddingLeft() + this.npNumberpickerInput.getPaddingRight();
            if (this.internalMaxWidth != paddingLeft) {
                if (paddingLeft > this.internalMinWidth) {
                    this.internalMaxWidth = paddingLeft;
                } else {
                    this.internalMaxWidth = this.internalMinWidth;
                }
                invalidate();
            }
        }
    }

    public boolean getWrapSelectorWheel() {
        return this.isEnabled;
    }

    public void setWrapSelectorWheel(boolean z) {
        boolean z2 = this.stateValue12 - this.stateValue11 >= this.intArray.length;
        if ((!z || z2) && z != this.isEnabled) {
            this.isEnabled = z;
        }
    }

    public void setOnLongPressUpdateInterval(long j) {
        this.timeMs2 = j;
    }

    public int getValue() {
        return this.stateValue13;
    }

    public int getMinValue() {
        return this.stateValue11;
    }

    public void setMinValue(int i) {
        if (this.stateValue11 != i) {
            if (i < 0) {
                throw new IllegalArgumentException("minValue must be >= 0");
            }
            this.stateValue11 = i;
            if (this.stateValue11 > this.stateValue13) {
                this.stateValue13 = this.stateValue11;
            }
            setWrapSelectorWheel(this.stateValue12 - this.stateValue11 > this.intArray.length);
            performAction9();
            checkCondition5();
            performAction10();
            invalidate();
        }
    }

    public int getMaxValue() {
        return this.stateValue12;
    }

    public void setMaxValue(int i) {
        if (this.stateValue12 != i) {
            if (i < 0) {
                throw new IllegalArgumentException("maxValue must be >= 0");
            }
            this.stateValue12 = i;
            if (this.stateValue12 < this.stateValue13) {
                this.stateValue13 = this.stateValue12;
            }
            setWrapSelectorWheel(this.stateValue12 - this.stateValue11 > this.intArray.length);
            performAction9();
            checkCondition5();
            performAction10();
            invalidate();
        }
    }

    public String[] getDisplayedValues() {
        return this.stringArray;
    }

    public void setDisplayedValues(String[] strArr) {
        if (this.stringArray != strArr) {
            this.stringArray = strArr;
            if (this.stringArray != null) {
                this.npNumberpickerInput.setRawInputType(524289);
            } else {
                this.npNumberpickerInput.setRawInputType(2);
            }
            checkCondition5();
            performAction9();
            performAction10();
        }
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        return 0.9f;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        return 0.9f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        performAction3();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.isEnabled2) {
            super.onDraw(canvas);
            return;
        }
        float right = (getRight() - getLeft()) / 2;
        float f = this.stateValue;
        if (this.virtualButtonPressedDrawable != null && this.stateValue6 == 0) {
            if (this.isEnabled6) {
                this.virtualButtonPressedDrawable.setState(PRESSED_ENABLED_STATE_SET);
                this.virtualButtonPressedDrawable.setBounds(0, 0, getRight(), this.height);
                this.virtualButtonPressedDrawable.draw(canvas);
            }
            if (this.isEnabled5) {
                this.virtualButtonPressedDrawable.setState(PRESSED_ENABLED_STATE_SET);
                this.virtualButtonPressedDrawable.setBounds(0, this.height2, getRight(), getBottom());
                this.virtualButtonPressedDrawable.draw(canvas);
            }
        }
        int[] iArr = this.intArray;
        float f2 = f;
        for (int i = 0; i < iArr.length; i++) {
            String str = this.stringMap.get(iArr[i]);
            if (i != 1 || this.npNumberpickerInput.getVisibility() != View.VISIBLE) {
                canvas.drawText(str, right, f2, this.paint);
            }
            f2 += this.stateValue14;
        }
        if (this.selectionDivider != null) {
            int i2 = this.height;
            this.selectionDivider.setBounds(0, i2, getRight(), this.selectionDividerHeight + i2);
            this.selectionDivider.draw(canvas);
            int i3 = this.height2;
            this.selectionDivider.setBounds(0, i3 - this.selectionDividerHeight, getRight(), i3);
            this.selectionDivider.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(NumberPicker.class.getName());
        accessibilityEvent.setScrollable(true);
        accessibilityEvent.setScrollY((this.stateValue11 + this.stateValue13) * this.stateValue14);
        accessibilityEvent.setMaxScrollY((this.stateValue12 - this.stateValue11) * this.stateValue14);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        if (!this.isEnabled2) {
            return super.getAccessibilityNodeProvider();
        }
        if (this.itemHolder == null) {
            this.itemHolder = new ItemHolder();
        }
        return this.itemHolder.customAccessibilityNodeProvider;
    }

    /* renamed from: a */
    private int computeValue5(int i, int i2) {
        if (i2 != -1) {
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            switch (mode) {
                case Integer.MIN_VALUE /* -2147483648 */:
                    return View.MeasureSpec.makeMeasureSpec(Math.min(size, i2), MeasureSpec.EXACTLY);
                case 0:
                    return View.MeasureSpec.makeMeasureSpec(i2, MeasureSpec.EXACTLY);
                case 1073741824:
                    return i;
                default:
                    throw new IllegalArgumentException("Unknown measure mode: " + mode);
            }
        }
        return i;
    }

    /* renamed from: b */
    private int computeValue2(int i, int i2, int i3) {
        if (i != -1) {
            return computeValue4(Math.max(i, i2), i3, 0);
        }
        return i2;
    }

    /* renamed from: a */
    public static int computeValue4(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        switch (mode) {
            case Integer.MIN_VALUE /* -2147483648 */:
                if (size < i) {
                    i = size | 16777216;
                    break;
                }
                break;
            case 1073741824:
                i = size;
                break;
        }
        return ((-16777216) & i3) | i;
    }

    /* renamed from: f */
    private void performAction9() {
        this.stringMap.clear();
        int[] iArr = this.intArray;
        int value = getValue();
        for (int i = 0; i < this.intArray.length; i++) {
            int i2 = (i - 1) + value;
            if (this.isEnabled) {
                i2 = computeValue(i2);
            }
            iArr[i] = i2;
            updateContent8(iArr[i]);
        }
    }

    /* renamed from: a */
    private void updateContent14(int i, boolean z) {
        int min;
        if (this.stateValue13 != i) {
            if (this.isEnabled) {
                min = computeValue(i);
            } else {
                min = Math.min(Math.max(i, this.stateValue11), this.stateValue12);
            }
            int i2 = this.stateValue13;
            this.stateValue13 = min;
            checkCondition5();
            if (z) {
                updateContent10(i2, min);
            }
            performAction9();
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent13(boolean z) {
        if (this.isEnabled2) {
            this.npNumberpickerInput.setVisibility(View.INVISIBLE);
            if (!checkCondition8(this.scroller)) {
                checkCondition8(this.scroller2);
            }
            this.stateValue2 = 0;
            if (z) {
                this.scroller.startScroll(0, 0, 0, -this.stateValue14, 300);
            } else {
                this.scroller.startScroll(0, 0, 0, this.stateValue14, 300);
            }
            invalidate();
        } else if (z) {
            updateContent14(this.stateValue13 + 1, true);
        } else {
            updateContent14(this.stateValue13 - 1, true);
        }
    }

    /* renamed from: g */
    private void performAction8() {
        performAction9();
        int[] iArr = this.intArray;
        this.stateValue10 = (int) ((((getBottom() - getTop()) - (iArr.length * this.stateValue9)) / iArr.length) + 0.5f);
        this.stateValue14 = this.stateValue9 + this.stateValue10;
        this.stateValue15 = (this.npNumberpickerInput.getBaseline() + this.npNumberpickerInput.getTop()) - (this.stateValue14 * 1);
        this.stateValue = this.stateValue15;
        checkCondition5();
    }

    /* renamed from: h */
    private void performAction7() {
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(((getBottom() - getTop()) - this.stateValue9) / 2);
    }

    /* renamed from: b */
    private void handleScroller(Scroller scroller) {
        if (scroller == this.scroller) {
            if (!checkCondition4()) {
                checkCondition5();
            }
            updateContent15(0);
        } else if (this.stateValue6 != 1) {
            checkCondition5();
        }
    }

    /* renamed from: a */
    private void updateContent15(int i) {
        if (this.stateValue6 != i) {
            this.stateValue6 = i;
            if (this.actionCallback2 != null) {
                this.actionCallback2.handleNumberPicker2(this, i);
            }
        }
    }

    /* renamed from: b */
    private void updateContent11(int i) {
        this.stateValue2 = 0;
        if (i > 0) {
            this.scroller.fling(0, 0, 0, i, 0, 0, 0, VIPPolicy.Entry.MAX_LIMIT);
        } else {
            this.scroller.fling(0, VIPPolicy.Entry.MAX_LIMIT, 0, i, 0, 0, 0, VIPPolicy.Entry.MAX_LIMIT);
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int computeValue(int i) {
        if (i > this.stateValue12) {
            return (this.stateValue11 + ((i - this.stateValue12) % (this.stateValue12 - this.stateValue11))) - 1;
        }
        if (i < this.stateValue11) {
            return (this.stateValue12 - ((this.stateValue11 - i) % (this.stateValue12 - this.stateValue11))) + 1;
        }
        return i;
    }

    /* renamed from: a */
    private void handleIntArray2(int[] iArr) {
        for (int i = 0; i < iArr.length - 1; i++) {
            iArr[i] = iArr[i + 1];
        }
        int i2 = iArr[iArr.length - 2] + 1;
        if (this.isEnabled && i2 > this.stateValue12) {
            i2 = this.stateValue11;
        }
        iArr[iArr.length - 1] = i2;
        updateContent8(i2);
    }

    /* renamed from: b */
    private void handleIntArray(int[] iArr) {
        for (int length = iArr.length - 1; length > 0; length--) {
            iArr[length] = iArr[length - 1];
        }
        int i = iArr[1] - 1;
        if (this.isEnabled && i < this.stateValue11) {
            i = this.stateValue12;
        }
        iArr[0] = i;
        updateContent8(i);
    }

    /* renamed from: d */
    private void updateContent8(int i) {
        String str;
        SparseArray<String> sparseArray = this.stringMap;
        if (sparseArray.get(i) == null) {
            if (i < this.stateValue11 || i > this.stateValue12) {
                str = "";
            } else if (this.stringArray != null) {
                str = this.stringArray[i - this.stateValue11];
            } else {
                str = buildText4(i);
            }
            sparseArray.put(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String buildText4(int i) {
        return this.actionCallback != null ? this.actionCallback.buildText5(i) : buildText3(i);
    }

    /* renamed from: a */
    private void handleView(View view) {
        String valueOf = String.valueOf(((TextView) view).getText());
        if (TextUtils.isEmpty(valueOf)) {
            checkCondition5();
        } else {
            updateContent14(computeValue3(valueOf.toString()), true);
        }
    }

    /* renamed from: i */
    private boolean checkCondition5() {
        String buildText4 = this.stringArray == null ? buildText4(this.stateValue13) : this.stringArray[this.stateValue13 - this.stateValue11];
        if (!TextUtils.isEmpty(buildText4) && !buildText4.equals(this.npNumberpickerInput.getText().toString())) {
            this.npNumberpickerInput.setText(buildText4);
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private void updateContent10(int i, int i2) {
        if (this.actionCallback3 != null) {
            this.actionCallback3.handleNumberPicker(this, i, this.stateValue13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent12(boolean z, long j) {
        if (this.actionRunnable2 == null) {
            this.actionRunnable2 = new ActionRunnable2();
        } else {
            removeCallbacks(this.actionRunnable2);
        }
        this.actionRunnable2.setIsEnabled8(z);
        postDelayed(this.actionRunnable2, j);
    }

    /* renamed from: j */
    private void performAction6() {
        if (this.actionRunnable2 != null) {
            removeCallbacks(this.actionRunnable2);
        }
    }

    /* renamed from: k */
    private void performAction5() {
        if (this.actionRunnable == null) {
            this.actionRunnable = new ActionRunnable();
        } else {
            removeCallbacks(this.actionRunnable);
        }
        postDelayed(this.actionRunnable, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: l */
    private void performAction4() {
        if (this.actionRunnable != null) {
            removeCallbacks(this.actionRunnable);
        }
    }

    /* renamed from: m */
    private void performAction3() {
        if (this.actionRunnable2 != null) {
            removeCallbacks(this.actionRunnable2);
        }
        if (this.actionRunnable4 != null) {
            removeCallbacks(this.actionRunnable4);
        }
        if (this.actionRunnable != null) {
            removeCallbacks(this.actionRunnable);
        }
        this.actionRunnable3.performAction2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int computeValue3(String str) {
        if (this.stringArray == null) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
            }
        } else {
            for (int i = 0; i < this.stringArray.length; i++) {
                str = str.toLowerCase();
                if (this.stringArray[i].toLowerCase().startsWith(str)) {
                    return i + this.stateValue11;
                }
            }
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e2) {
            }
        }
        return this.stateValue11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void updateContent9(int i, int i2) {
        if (this.actionRunnable4 == null) {
            this.actionRunnable4 = new ActionRunnable4();
        } else {
            removeCallbacks(this.actionRunnable4);
        }
        this.actionRunnable4.stateValue20 = i;
        this.actionRunnable4.stateValue21 = i2;
        post(this.actionRunnable4);
    }

    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$e */
    /* loaded from: classes.dex */
    class InternalNumberKeyListener extends NumberKeyListener {
        InternalNumberKeyListener() {
        }

        @Override // android.text.method.KeyListener
        public int getInputType() {
            return 1;
        }

        @Override // android.text.method.NumberKeyListener
        protected char[] getAcceptedChars() {
            return NumberPicker.CONST_CHAR_ARRAY;
        }

        @Override // android.text.method.NumberKeyListener, android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            String valueOf = null;
            String[] strArr;
            if (NumberPicker.this.stringArray == null) {
                CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
                if (filter == null) {
                    filter = charSequence.subSequence(i, i2);
                }
                String str = String.valueOf(spanned.subSequence(0, i3)) + ((Object) filter) + ((Object) spanned.subSequence(i4, spanned.length()));
                if ("".equals(str)) {
                    return str;
                }
                if (NumberPicker.this.computeValue3(str) > NumberPicker.this.stateValue12) {
                    return "";
                }
                return filter;
            }
            if (TextUtils.isEmpty(String.valueOf(charSequence.subSequence(i, i2)))) {
                return "";
            }
            String str2 = String.valueOf(spanned.subSequence(0, i3)) + ((Object) valueOf) + ((Object) spanned.subSequence(i4, spanned.length()));
            String lowerCase = String.valueOf(str2).toLowerCase();
            for (String str3 : NumberPicker.this.stringArray) {
                if (str3.toLowerCase().startsWith(lowerCase)) {
                    NumberPicker.this.updateContent9(str2.length(), str3.length());
                    return str3.subSequence(i3, str3.length());
                }
            }
            return "";
        }
    }

    /* renamed from: n */
    private boolean checkCondition4() {
        int i = this.stateValue15 - this.stateValue;
        if (i != 0) {
            this.stateValue2 = 0;
            if (Math.abs(i) > this.stateValue14 / 2) {
                i += i > 0 ? -this.stateValue14 : this.stateValue14;
            }
            this.scroller2.startScroll(0, 0, 0, i, 800);
            invalidate();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$h */
    /* loaded from: classes.dex */
    public class ActionRunnable3 implements Runnable {

        /* renamed from: b */
        private final int stateValue16 = 1;

        /* renamed from: c */
        private final int stateValue17 = 2;

        /* renamed from: d */
        private int stateValue18;

        /* renamed from: e */
        private int stateValue19;

        ActionRunnable3() {
        }

        /* renamed from: a */
        public void performAction2() {
            this.stateValue19 = 0;
            this.stateValue18 = 0;
            NumberPicker.this.removeCallbacks(this);
            if (NumberPicker.this.isEnabled5) {
                NumberPicker.this.isEnabled5 = false;
                NumberPicker.this.invalidate(0, NumberPicker.this.height2, NumberPicker.this.getRight(), NumberPicker.this.getBottom());
            }
            NumberPicker.this.isEnabled6 = false;
            if (NumberPicker.this.isEnabled6) {
                NumberPicker.this.invalidate(0, 0, NumberPicker.this.getRight(), NumberPicker.this.height);
            }
        }

        /* renamed from: a */
        public void updateContent3(int i) {
            performAction2();
            this.stateValue19 = 1;
            this.stateValue18 = i;
            NumberPicker.this.postDelayed(this, ViewConfiguration.getTapTimeout());
        }

        /* renamed from: b */
        public void updateContent2(int i) {
            performAction2();
            this.stateValue19 = 2;
            this.stateValue18 = i;
            NumberPicker.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (this.stateValue19) {
                case 1:
                    switch (this.stateValue18) {
                        case 1:
                            NumberPicker.this.isEnabled5 = true;
                            NumberPicker.this.invalidate(0, NumberPicker.this.height2, NumberPicker.this.getRight(), NumberPicker.this.getBottom());
                            return;
                        case 2:
                            NumberPicker.this.isEnabled6 = true;
                            NumberPicker.this.invalidate(0, 0, NumberPicker.this.getRight(), NumberPicker.this.height);
                            return;
                        default:
                            return;
                    }
                case 2:
                    switch (this.stateValue18) {
                        case 1:
                            if (!NumberPicker.this.isEnabled5) {
                                NumberPicker.this.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                            }
                            NumberPicker.checkCondition7(NumberPicker.this, 1);
                            NumberPicker.this.invalidate(0, NumberPicker.this.height2, NumberPicker.this.getRight(), NumberPicker.this.getBottom());
                            return;
                        case 2:
                            if (!NumberPicker.this.isEnabled6) {
                                NumberPicker.this.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                            }
                            NumberPicker.checkCondition6(NumberPicker.this, 1);
                            NumberPicker.this.invalidate(0, 0, NumberPicker.this.getRight(), NumberPicker.this.height);
                            return;
                        default:
                            return;
                    }
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$i */
    /* loaded from: classes.dex */
    public class ActionRunnable4 implements Runnable {

        /* renamed from: b */
        private int stateValue20;

        /* renamed from: c */
        private int stateValue21;

        ActionRunnable4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NumberPicker.this.npNumberpickerInput.setSelection(this.stateValue20, this.stateValue21);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$c */
    /* loaded from: classes.dex */
    public class ActionRunnable2 implements Runnable {

        /* renamed from: b */
        private boolean isEnabled8;

        ActionRunnable2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setIsEnabled8(boolean z) {
            this.isEnabled8 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            NumberPicker.this.updateContent13(this.isEnabled8);
            NumberPicker.this.postDelayed(this, NumberPicker.this.timeMs2);
        }
    }

    /* loaded from: classes.dex */
    public static class CustomEditText extends android.widget.EditText {
        public CustomEditText(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.widget.TextView
        public void onEditorAction(int i) {
            super.onEditorAction(i);
            if (i == 6) {
                clearFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$b */
    /* loaded from: classes.dex */
    public class ActionRunnable implements Runnable {
        ActionRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NumberPicker.this.performAction12();
            NumberPicker.this.isEnabled3 = true;
        }
    }

    private ItemHolder getSupportAccessibilityNodeProvider() {
        return new ItemHolder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$j */
    /* loaded from: classes.dex */
    public class ItemHolder {

        /* renamed from: a */
        CustomAccessibilityNodeProvider customAccessibilityNodeProvider;

        private ItemHolder() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.customAccessibilityNodeProvider = new CustomAccessibilityNodeProvider();
            }
        }

        /* renamed from: a */
        public boolean checkCondition(int i, int i2, Bundle bundle) {
            if (this.customAccessibilityNodeProvider != null) {
                return this.customAccessibilityNodeProvider.performAction(i, i2, bundle);
            }
            return false;
        }

        /* renamed from: a */
        public void updateContent(int i, int i2) {
            if (this.customAccessibilityNodeProvider != null) {
                this.customAccessibilityNodeProvider.updateContent6(i, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sds.android.ttpod.widget.NumberPicker$a */
    /* loaded from: classes.dex */
    public class CustomAccessibilityNodeProvider extends AccessibilityNodeProvider {

        /* renamed from: b */
        private final Rect rect = new Rect();

        /* renamed from: c */
        private final int[] intArray2 = new int[2];

        /* renamed from: d */
        private int stateValue22 = Integer.MIN_VALUE;

        CustomAccessibilityNodeProvider() {
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            switch (i) {
                case -1:
                    return getAccessibilityNodeInfo2(NumberPicker.this.getScrollX(), NumberPicker.this.getScrollY(), NumberPicker.this.getScrollX() + (NumberPicker.this.getRight() - NumberPicker.this.getLeft()), NumberPicker.this.getScrollY() + (NumberPicker.this.getBottom() - NumberPicker.this.getTop()));
                case 0:
                default:
                    return super.createAccessibilityNodeInfo(i);
                case 1:
                    return getAccessibilityNodeInfo(1, buildText(), NumberPicker.this.getScrollX(), NumberPicker.this.height2 - NumberPicker.this.selectionDividerHeight, (NumberPicker.this.getRight() - NumberPicker.this.getLeft()) + NumberPicker.this.getScrollX(), (NumberPicker.this.getBottom() - NumberPicker.this.getTop()) + NumberPicker.this.getScrollY());
                case 2:
                    return getAccessibilityNodeInfo3();
                case 3:
                    return getAccessibilityNodeInfo(3, buildText2(), NumberPicker.this.getScrollX(), NumberPicker.this.getScrollY(), (NumberPicker.this.getRight() - NumberPicker.this.getLeft()) + NumberPicker.this.getScrollX(), NumberPicker.this.selectionDividerHeight + NumberPicker.this.height);
            }
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            if (TextUtils.isEmpty(str)) {
                return Collections.emptyList();
            }
            String lowerCase = str.toLowerCase();
            ArrayList arrayList = new ArrayList();
            switch (i) {
                case -1:
                    updateContent4(lowerCase, 3, arrayList);
                    updateContent4(lowerCase, 2, arrayList);
                    updateContent4(lowerCase, 1, arrayList);
                    return arrayList;
                case 0:
                default:
                    return super.findAccessibilityNodeInfosByText(str, i);
                case 1:
                case 2:
                case 3:
                    updateContent4(lowerCase, i, arrayList);
                    return arrayList;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            switch (i) {
                case -1:
                    switch (i2) {
                        case 64:
                            if (this.stateValue22 != i) {
                                this.stateValue22 = i;
                                NumberPicker.this.performAccessibilityAction(64, null);
                                return true;
                            }
                            return false;
                        case 128:
                            if (this.stateValue22 == i) {
                                this.stateValue22 = Integer.MIN_VALUE;
                                NumberPicker.this.performAccessibilityAction(128, null);
                                return true;
                            }
                            return false;
                        case 4096:
                            if (NumberPicker.this.isEnabled()) {
                                if (NumberPicker.this.getWrapSelectorWheel() || NumberPicker.this.getValue() < NumberPicker.this.getMaxValue()) {
                                    NumberPicker.this.updateContent13(true);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        case 8192:
                            if (NumberPicker.this.isEnabled()) {
                                if (NumberPicker.this.getWrapSelectorWheel() || NumberPicker.this.getValue() > NumberPicker.this.getMinValue()) {
                                    NumberPicker.this.updateContent13(false);
                                    return true;
                                }
                                return false;
                            }
                            return false;
                    }
                case 1:
                    switch (i2) {
                        case 16:
                            if (NumberPicker.this.isEnabled()) {
                                NumberPicker.this.updateContent13(true);
                                updateContent6(i, 1);
                                return true;
                            }
                            return false;
                        case 64:
                            if (this.stateValue22 != i) {
                                this.stateValue22 = i;
                                updateContent6(i, 32768);
                                NumberPicker.this.invalidate(0, NumberPicker.this.height2, NumberPicker.this.getRight(), NumberPicker.this.getBottom());
                                return true;
                            }
                            return false;
                        case 128:
                            if (this.stateValue22 == i) {
                                this.stateValue22 = Integer.MIN_VALUE;
                                updateContent6(i, 65536);
                                NumberPicker.this.invalidate(0, NumberPicker.this.height2, NumberPicker.this.getRight(), NumberPicker.this.getBottom());
                                return true;
                            }
                            return false;
                        default:
                            return false;
                    }
                case 2:
                    switch (i2) {
                        case 1:
                            if (!NumberPicker.this.isEnabled() || NumberPicker.this.npNumberpickerInput.isFocused()) {
                                return false;
                            }
                            return NumberPicker.this.npNumberpickerInput.requestFocus();
                        case 2:
                            if (NumberPicker.this.isEnabled() && NumberPicker.this.npNumberpickerInput.isFocused()) {
                                NumberPicker.this.npNumberpickerInput.clearFocus();
                                return true;
                            }
                            return false;
                        case 16:
                            if (NumberPicker.this.isEnabled()) {
                                NumberPicker.this.performAction12();
                                return true;
                            }
                            return false;
                        case 64:
                            if (this.stateValue22 != i) {
                                this.stateValue22 = i;
                                updateContent6(i, 32768);
                                NumberPicker.this.npNumberpickerInput.invalidate();
                                return true;
                            }
                            return false;
                        case 128:
                            if (this.stateValue22 == i) {
                                this.stateValue22 = Integer.MIN_VALUE;
                                updateContent6(i, 65536);
                                NumberPicker.this.npNumberpickerInput.invalidate();
                                return true;
                            }
                            return false;
                        default:
                            return NumberPicker.this.npNumberpickerInput.performAccessibilityAction(i2, bundle);
                    }
                case 3:
                    switch (i2) {
                        case 16:
                            if (NumberPicker.this.isEnabled()) {
                                NumberPicker.this.updateContent13(i == 1);
                                updateContent6(i, 1);
                                return true;
                            }
                            return false;
                        case 64:
                            if (this.stateValue22 != i) {
                                this.stateValue22 = i;
                                updateContent6(i, 32768);
                                NumberPicker.this.invalidate(0, 0, NumberPicker.this.getRight(), NumberPicker.this.height);
                                return true;
                            }
                            return false;
                        case 128:
                            if (this.stateValue22 == i) {
                                this.stateValue22 = Integer.MIN_VALUE;
                                updateContent6(i, 65536);
                                NumberPicker.this.invalidate(0, 0, NumberPicker.this.getRight(), NumberPicker.this.height);
                                return true;
                            }
                            return false;
                        default:
                            return false;
                    }
            }
            return super.performAction(i, i2, bundle);
        }

        /* renamed from: a */
        public void updateContent6(int i, int i2) {
            switch (i) {
                case 1:
                    if (checkCondition2()) {
                        updateContent5(i, i2, buildText());
                        return;
                    }
                    return;
                case 2:
                    updateContent7(i2);
                    return;
                case 3:
                    if (checkCondition3()) {
                        updateContent5(i, i2, buildText2());
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        /* renamed from: a */
        private void updateContent7(int i) {
            if (((AccessibilityManager) NumberPicker.this.getContext().getSystemService(Context.ACCESSIBILITY_SERVICE)).isEnabled()) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain(i);
                NumberPicker.this.npNumberpickerInput.onInitializeAccessibilityEvent(obtain);
                NumberPicker.this.npNumberpickerInput.onPopulateAccessibilityEvent(obtain);
                obtain.setSource(NumberPicker.this, 2);
                NumberPicker.this.requestSendAccessibilityEvent(NumberPicker.this, obtain);
            }
        }

        /* renamed from: a */
        private void updateContent5(int i, int i2, String str) {
            if (((AccessibilityManager) NumberPicker.this.getContext().getSystemService(Context.ACCESSIBILITY_SERVICE)).isEnabled()) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
                obtain.setClassName(Button.class.getName());
                obtain.setPackageName(NumberPicker.this.getContext().getPackageName());
                obtain.getText().add(str);
                obtain.setEnabled(NumberPicker.this.isEnabled());
                obtain.setSource(NumberPicker.this, i);
                NumberPicker.this.requestSendAccessibilityEvent(NumberPicker.this, obtain);
            }
        }

        /* renamed from: a */
        private void updateContent4(String str, int i, List<AccessibilityNodeInfo> list) {
            switch (i) {
                case 1:
                    String buildText = buildText();
                    if (!TextUtils.isEmpty(buildText) && buildText.toString().toLowerCase().contains(str)) {
                        list.add(createAccessibilityNodeInfo(1));
                        return;
                    }
                    return;
                case 2:
                    Editable text = NumberPicker.this.npNumberpickerInput.getText();
                    if (TextUtils.isEmpty(text) || !text.toString().toLowerCase().contains(str)) {
                        Editable text2 = NumberPicker.this.npNumberpickerInput.getText();
                        if (!TextUtils.isEmpty(text2) && text2.toString().toLowerCase().contains(str)) {
                            list.add(createAccessibilityNodeInfo(2));
                            return;
                        }
                        return;
                    }
                    list.add(createAccessibilityNodeInfo(2));
                    return;
                case 3:
                    String buildText2 = buildText2();
                    if (!TextUtils.isEmpty(buildText2) && buildText2.toString().toLowerCase().contains(str)) {
                        list.add(createAccessibilityNodeInfo(3));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        /* renamed from: a */
        private AccessibilityNodeInfo getAccessibilityNodeInfo3() {
            AccessibilityNodeInfo createAccessibilityNodeInfo = NumberPicker.this.npNumberpickerInput.createAccessibilityNodeInfo();
            createAccessibilityNodeInfo.setSource(NumberPicker.this, 2);
            if (this.stateValue22 != 2) {
                createAccessibilityNodeInfo.addAction(64);
            }
            if (this.stateValue22 == 2) {
                createAccessibilityNodeInfo.addAction(128);
            }
            return createAccessibilityNodeInfo;
        }

        /* renamed from: a */
        private AccessibilityNodeInfo getAccessibilityNodeInfo(int i, String str, int i2, int i3, int i4, int i5) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setClassName(Button.class.getName());
            obtain.setPackageName(NumberPicker.this.getContext().getPackageName());
            obtain.setSource(NumberPicker.this, i);
            obtain.setParent(NumberPicker.this);
            obtain.setText(str);
            obtain.setClickable(true);
            obtain.setLongClickable(true);
            obtain.setEnabled(NumberPicker.this.isEnabled());
            Rect rect = this.rect;
            rect.set(i2, i3, i4, i5);
            obtain.setBoundsInParent(rect);
            int[] iArr = this.intArray2;
            NumberPicker.this.getLocationOnScreen(iArr);
            rect.offset(iArr[0], iArr[1]);
            obtain.setBoundsInScreen(rect);
            if (this.stateValue22 != i) {
                obtain.addAction(64);
            }
            if (this.stateValue22 == i) {
                obtain.addAction(128);
            }
            if (NumberPicker.this.isEnabled()) {
                obtain.addAction(16);
            }
            return obtain;
        }

        /* renamed from: a */
        private AccessibilityNodeInfo getAccessibilityNodeInfo2(int i, int i2, int i3, int i4) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setClassName(NumberPicker.class.getName());
            obtain.setPackageName(NumberPicker.this.getContext().getPackageName());
            obtain.setSource(NumberPicker.this);
            if (checkCondition3()) {
                obtain.addChild(NumberPicker.this, 3);
            }
            obtain.addChild(NumberPicker.this, 2);
            if (checkCondition2()) {
                obtain.addChild(NumberPicker.this, 1);
            }
            obtain.setParent((View) NumberPicker.this.getParentForAccessibility());
            obtain.setEnabled(NumberPicker.this.isEnabled());
            obtain.setScrollable(true);
            if (this.stateValue22 != -1) {
                obtain.addAction(64);
            }
            if (this.stateValue22 == -1) {
                obtain.addAction(128);
            }
            if (NumberPicker.this.isEnabled()) {
                if (NumberPicker.this.getWrapSelectorWheel() || NumberPicker.this.getValue() < NumberPicker.this.getMaxValue()) {
                    obtain.addAction(4096);
                }
                if (NumberPicker.this.getWrapSelectorWheel() || NumberPicker.this.getValue() > NumberPicker.this.getMinValue()) {
                    obtain.addAction(8192);
                }
            }
            return obtain;
        }

        /* renamed from: b */
        private boolean checkCondition3() {
            return NumberPicker.this.getWrapSelectorWheel() || NumberPicker.this.getValue() > NumberPicker.this.getMinValue();
        }

        /* renamed from: c */
        private boolean checkCondition2() {
            return NumberPicker.this.getWrapSelectorWheel() || NumberPicker.this.getValue() < NumberPicker.this.getMaxValue();
        }

        /* renamed from: d */
        private String buildText2() {
            int i = NumberPicker.this.stateValue13 - 1;
            if (NumberPicker.this.isEnabled) {
                i = NumberPicker.this.computeValue(i);
            }
            if (i >= NumberPicker.this.stateValue11) {
                return NumberPicker.this.stringArray == null ? NumberPicker.this.buildText4(i) : NumberPicker.this.stringArray[i - NumberPicker.this.stateValue11];
            }
            return null;
        }

        /* renamed from: e */
        private String buildText() {
            int i = NumberPicker.this.stateValue13 + 1;
            if (NumberPicker.this.isEnabled) {
                i = NumberPicker.this.computeValue(i);
            }
            if (i <= NumberPicker.this.stateValue12) {
                return NumberPicker.this.stringArray == null ? NumberPicker.this.buildText4(i) : NumberPicker.this.stringArray[i - NumberPicker.this.stateValue11];
            }
            return null;
        }
    }

    /* renamed from: f */
    private static String buildText3(int i) {
        return String.format(Locale.getDefault(), "%d", Integer.valueOf(i));
    }
}
