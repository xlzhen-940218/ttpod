package com.sds.android.ttpod.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class IconPageIndicator extends View {

    /* renamed from: a */
    private Drawable drawable;

    /* renamed from: b */
    private Drawable drawable2;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private int stateValue2;

    public IconPageIndicator(Context context) {
        super(context);
    }

    public IconPageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconPageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public void updateContent2(int i, int i2) {
        Resources resources = getContext().getResources();
        handleDrawable(resources.getDrawable(i), resources.getDrawable(i2));
    }

    /* renamed from: a */
    public void handleDrawable(Drawable drawable, Drawable drawable2) {
        this.drawable = drawable;
        this.drawable2 = drawable2;
        invalidate();
    }

    /* renamed from: a */
    public void updateContent3(int i) {
        this.stateValue2 = i;
        if (this.stateValue2 >= this.stateValue) {
            this.stateValue2 = this.stateValue - 1;
        }
        invalidate();
    }

    /* renamed from: b */
    public void updateContent(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.stateValue != i) {
            this.stateValue = i;
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.stateValue != 0 && this.drawable2 != null && this.drawable != null) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int intrinsicWidth = this.drawable2.getIntrinsicWidth();
            int i = intrinsicWidth >> 2;
            int width = ((getWidth() - (((getPaddingRight() + paddingLeft) + (this.stateValue * intrinsicWidth)) + ((this.stateValue - 1) * i))) >> 1) + paddingLeft;
            int i2 = 0;
            while (i2 < this.stateValue) {
                Drawable drawable = i2 == this.stateValue2 ? this.drawable2 : this.drawable;
                drawable.setBounds(width, paddingTop, width + intrinsicWidth, paddingTop + intrinsicWidth);
                drawable.draw(canvas);
                width += intrinsicWidth + i;
                i2++;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(computeValue2(i), computeValue(i2));
    }

    /* renamed from: c */
    private int computeValue2(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int intrinsicWidth = this.drawable2 != null ? this.drawable2.getIntrinsicWidth() : 0;
            int paddingLeft = ((intrinsicWidth >> 2) * (this.stateValue - 1)) + getPaddingLeft() + getPaddingRight() + (this.stateValue * intrinsicWidth);
            if (mode == Integer.MIN_VALUE) {
                return Math.min(paddingLeft, size);
            }
            return paddingLeft;
        }
        return size;
    }

    /* renamed from: d */
    private int computeValue(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int intrinsicHeight = (this.drawable2 != null ? this.drawable2.getIntrinsicHeight() : 0) + getPaddingBottom() + getPaddingTop();
            if (mode == Integer.MIN_VALUE) {
                return Math.min(intrinsicHeight, size);
            }
            return intrinsicHeight;
        }
        return size;
    }
}
