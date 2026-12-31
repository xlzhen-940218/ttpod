package com.sds.android.ttpod.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

@SuppressLint({"DrawAllocation"})
/* loaded from: classes.dex */
public class OutlineTextView extends TextView {

    /* renamed from: a */
    private TextPaint textPaint;

    /* renamed from: b */
    private TextPaint textPaint2;

    /* renamed from: c */
    private String text;

    /* renamed from: d */
    private int stateValue;

    /* renamed from: e */
    private float ratio;

    /* renamed from: f */
    private int stateValue2;

    /* renamed from: g */
    private int stateValue3;

    /* renamed from: h */
    private float ratio2;

    /* renamed from: i */
    private float ratio3;

    /* renamed from: j */
    private boolean isEnabled;

    public OutlineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.text = "";
        this.stateValue = 0;
        this.ratio2 = 1.0f;
        this.ratio3 = 0.0f;
        this.isEnabled = true;
        performAction();
    }

    public OutlineTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.text = "";
        this.stateValue = 0;
        this.ratio2 = 1.0f;
        this.ratio3 = 0.0f;
        this.isEnabled = true;
        performAction();
    }

    /* renamed from: a */
    private void performAction() {
        this.textPaint = new TextPaint();
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(getTextSize());
        this.textPaint.setColor(this.stateValue3);
        this.textPaint.setStyle(Paint.Style.FILL);
        this.textPaint.setTypeface(getTypeface());
        this.textPaint2 = new TextPaint();
        this.textPaint2.setAntiAlias(true);
        this.textPaint2.setTextSize(getTextSize());
        this.textPaint2.setColor(this.stateValue2);
        this.textPaint2.setStyle(Paint.Style.STROKE);
        this.textPaint2.setTypeface(getTypeface());
        this.textPaint2.setStrokeWidth(this.ratio);
    }

    public void setText(String str) {
        super.setText((CharSequence) str);
        this.text = str.toString();
        requestLayout();
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        requestLayout();
        invalidate();
        performAction();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.stateValue3 = i;
        invalidate();
        performAction();
    }

    @Override // android.widget.TextView
    public void setShadowLayer(float f, float f2, float f3, int i) {
        super.setShadowLayer(f, f2, f3, i);
        this.ratio = f;
        this.stateValue2 = i;
        requestLayout();
        invalidate();
        performAction();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        super.setTypeface(typeface, i);
        requestLayout();
        invalidate();
        performAction();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        requestLayout();
        invalidate();
        performAction();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        new StaticLayout(getText(), this.textPaint2, getWidth(), Layout.Alignment.ALIGN_CENTER, this.ratio2, this.ratio3, this.isEnabled).draw(canvas);
        new StaticLayout(getText(), this.textPaint, getWidth(), Layout.Alignment.ALIGN_CENTER, this.ratio2, this.ratio3, this.isEnabled).draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        StaticLayout staticLayout = new StaticLayout(getText(), this.textPaint2, computeValue2(i), Layout.Alignment.ALIGN_CENTER, this.ratio2, this.ratio3, this.isEnabled);
        int i3 = (int) ((this.ratio * 2.0f) + 1.0f);
        setMeasuredDimension(computeValue2(i) + i3, (staticLayout.getLineCount() * computeValue(i2)) + i3);
    }

    /* renamed from: a */
    private int computeValue2(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int measureText = ((int) this.textPaint2.measureText(this.text)) + getPaddingLeft() + getPaddingRight();
            return mode == Integer.MIN_VALUE ? Math.min(measureText, size) : measureText;
        }
        return size;
    }

    /* renamed from: b */
    private int computeValue(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        this.stateValue = (int) this.textPaint2.ascent();
        if (mode != 1073741824) {
            int descent = ((int) ((-this.stateValue) + this.textPaint2.descent())) + getPaddingTop() + getPaddingBottom();
            return mode == Integer.MIN_VALUE ? Math.min(descent, size) : descent;
        }
        return size;
    }
}
