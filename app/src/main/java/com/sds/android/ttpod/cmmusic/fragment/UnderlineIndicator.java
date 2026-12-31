package com.sds.android.ttpod.cmmusic.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewConfigurationCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;

import com.sds.android.ttpod.R;


/* loaded from: classes.dex */
public class UnderlineIndicator extends View {

    /* renamed from: a */
    private final Paint paint;

    /* renamed from: b */
    private boolean isEnabled4;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private int stateValue16;

    /* renamed from: e */
    private int stateValue17;

    /* renamed from: f */
    private int stateValue18;

    /* renamed from: g */
    private int stateValue19;

    /* renamed from: h */
    private float ratio7;

    /* renamed from: i */
    private int stateValue20;

    /* renamed from: j */
    private float ratio8;

    /* renamed from: k */
    private int stateValue21;

    /* renamed from: l */
    private final float ratio9;

    /* renamed from: m */
    private final Runnable runnable;

    public UnderlineIndicator(Context context) {
        this(context, null);
    }

    public UnderlineIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.vpiUnderlinePageIndicatorStyle);
    }

    @SuppressLint("ResourceType")
    public UnderlineIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paint = new Paint(1);
        this.ratio8 = -1.0f;
        this.stateValue21 = -1;
        this.ratio9 = 30.0f;
        this.runnable = new Runnable() { // from class: com.sds.android.ttpod.cmmusic.fragment.UnderlineIndicator.1
            @Override // java.lang.Runnable
            public void run() {
                if (UnderlineIndicator.this.isEnabled4) {
                    int max = Math.max(UnderlineIndicator.this.paint.getAlpha() - UnderlineIndicator.this.stateValue17, 0);
                    UnderlineIndicator.this.paint.setAlpha(max);
                    UnderlineIndicator.this.invalidate();
                    if (max > 0) {
                        UnderlineIndicator.this.postDelayed(this, 30L);
                    }
                }
            }
        };
        if (!isInEditMode()) {
            Resources resources = getResources();
            boolean z = resources.getBoolean(R.bool.default_underline_indicator_fades);
            int integer = resources.getInteger(R.integer.default_underline_indicator_fade_delay);
            int integer2 = resources.getInteger(R.integer.default_underline_indicator_fade_length);
            int color = resources.getColor(R.color.default_underline_indicator_selected_color);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.UnderlineIndicator, i, 0);
            setFades(obtainStyledAttributes.getBoolean(R.styleable.UnderlineIndicator_fades, z));
            setSelectedColor(obtainStyledAttributes.getColor(R.styleable.UnderlineIndicator_selectedColor, color));
            setFadeDelay(obtainStyledAttributes.getInteger(R.styleable.UnderlineIndicator_fadeDelay, integer));
            setFadeLength(obtainStyledAttributes.getInteger(R.styleable.UnderlineIndicator_fadeLength, integer2));
            Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.UnderlineIndicator_android_background);
            if (drawable != null) {
                setBackground(drawable);
            }
            obtainStyledAttributes.recycle();
            this.stateValue20 = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        }
    }

    public boolean getFades() {
        return this.isEnabled4;
    }

    public void setFades(boolean z) {
        if (z != this.isEnabled4) {
            this.isEnabled4 = z;
            if (z) {
                post(this.runnable);
                return;
            }
            removeCallbacks(this.runnable);
            this.paint.setAlpha(255);
            invalidate();
        }
    }

    public int getFadeDelay() {
        return this.stateValue;
    }

    public void setFadeDelay(int i) {
        this.stateValue = i;
    }

    public int getFadeLength() {
        return this.stateValue16;
    }

    public void setFadeLength(int i) {
        this.stateValue16 = i;
        this.stateValue17 = 255 / (this.stateValue16 / 30);
    }

    public int getSelectedColor() {
        return this.paint.getColor();
    }

    public void setSelectedColor(int i) {
        this.paint.setColor(i);
        invalidate();
    }

    public void setCurrentItem(int i) {
        this.stateValue18 = i;
        invalidate();
    }

    public void setPageCount(int i) {
        this.stateValue19 = i;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.stateValue19 != 0) {
            if (this.stateValue18 >= this.stateValue19) {
                setCurrentItem(this.stateValue19 - 1);
                return;
            }
            int paddingLeft = getPaddingLeft();
            float width = (((getWidth() - paddingLeft) - getPaddingRight()) / (1.0f * this.stateValue19)) - 60.0f;
            float f = (30.0f * ((this.stateValue18 * 2) + 1)) + paddingLeft + ((this.stateValue18 + this.ratio7) * width);
            canvas.drawRect(f, getPaddingTop(), f + width, getHeight() - getPaddingBottom(), this.paint);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.stateValue18 = savedState.stateValue22;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.stateValue22 = this.stateValue18;
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.sds.android.ttpod.cmmusic.fragment.UnderlineIndicator.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        };

        /* renamed from: a */
        private int stateValue22;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.stateValue22 = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.stateValue22);
        }
    }
}
