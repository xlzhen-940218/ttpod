package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

import android.util.AttributeSet;
import android.view.View;
import com.sds.android.ttpod.common.p083b.DisplayUtils;

/* loaded from: classes.dex */
public class SoundSearchAnimView extends View {

    /* renamed from: f */
    private static final int[] CONST_INT_ARRAY = {0, 120, 240, 90, 210, 330, 10, 130, 250};

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private Paint paint;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private int stateValue3;

    /* renamed from: e */
    private int stateValue4;

    /* renamed from: g */
    private double amount;

    /* renamed from: h */
    private int stateValue5;

    /* renamed from: i */
    private int stateValue6;

    /* renamed from: j */
    private int stateValue7;

    /* renamed from: k */
    private int stateValue8;

    /* renamed from: l */
    private int stateValue9;

    public SoundSearchAnimView(Context context) {
        this(context, null);
    }

    public SoundSearchAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateValue = 5;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
        this.stateValue5 = 100;
        this.stateValue6 = 100;
        this.stateValue7 = 0;
        this.stateValue8 = 0;
        this.stateValue9 = 0;
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
    }

    public void setVolume(double d) {
        this.amount = d;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        this.stateValue8 = size >> 1;
        this.stateValue9 = size2 >> 1;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.stateValue2++;
        if (this.stateValue2 >= 360) {
            this.stateValue2 -= 360;
        }
        for (int i = 0; i < 3; i++) {
            handleCanvas(canvas, this.stateValue8, this.stateValue9, 85, this.stateValue2 + CONST_INT_ARRAY[i], 80, 20);
        }
        this.stateValue3 += 2;
        if (this.stateValue3 >= 360) {
            this.stateValue3 -= 360;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            handleCanvas(canvas, this.stateValue8, this.stateValue9, 95, this.stateValue3 + CONST_INT_ARRAY[i2 + 3], 110, 15);
        }
        this.stateValue7++;
        if (this.stateValue7 >= 4) {
            this.stateValue6 = ((int) (this.amount * 150.0d)) + 100;
            this.stateValue = (this.stateValue6 - this.stateValue5) / 4;
            this.stateValue7 -= 4;
        } else {
            this.stateValue5 += this.stateValue;
        }
        if (this.stateValue5 < 100) {
            this.stateValue5 = 100;
        }
        if (this.stateValue5 > 300) {
            this.stateValue5 = 300;
        }
        this.stateValue4 += 3;
        if (this.stateValue4 >= 360) {
            this.stateValue4 -= 360;
        }
        for (int i3 = 0; i3 < 3; i3++) {
            handleCanvas(canvas, this.stateValue8, this.stateValue9, this.stateValue5 + (i3 * 40), this.stateValue4 + CONST_INT_ARRAY[i3 + 6], 60, 30);
        }
    }

    /* renamed from: a */
    private void handleCanvas(Canvas canvas, int i, int i2, int i3, int i4, int i5, int i6) {
        this.paint.setColor(Color.argb(i6, 135, 206, 250));
        int m7229a = DisplayUtils.dp2px(i3);
        canvas.drawArc(new RectF(i - m7229a, i2 - m7229a, i + m7229a, m7229a + i2), i4, i5, true, this.paint);
    }
}
