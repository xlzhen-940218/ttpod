package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public class SignalView extends View {

    /* renamed from: a */
    private boolean isEnabled;

    /* renamed from: b */
    private final int stateValue;

    /* renamed from: c */
    private int color;

    /* renamed from: d */
    private int color2;

    /* renamed from: e */
    private final int stateValue2;

    /* renamed from: f */
    private int sizePx;

    /* renamed from: g */
    private int[] intArray;

    /* renamed from: h */
    private int stateValue3;

    /* renamed from: i */
    private int stateValue4;

    /* renamed from: j */
    private int stateValue5;

    /* renamed from: k */
    private TimerTask timerTask;

    /* renamed from: l */
    private Timer timer;

    public void setLoop(boolean z) {
        this.isEnabled = z;
    }

    public SignalView(Context context) {
        super(context);
        this.stateValue = 2;
        this.color = Color.parseColor("#7ccded");
        this.color2 = Color.parseColor("#F5FDFD");
        this.stateValue2 = 4;
        handleContext(context);
    }

    public SignalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateValue = 2;
        this.color = Color.parseColor("#7ccded");
        this.color2 = Color.parseColor("#F5FDFD");
        this.stateValue2 = 4;
        handleContext(context);
    }

    public SignalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue = 2;
        this.color = Color.parseColor("#7ccded");
        this.color2 = Color.parseColor("#F5FDFD");
        this.stateValue2 = 4;
        handleContext(context);
    }

    /* renamed from: a */
    private void performAction2() {
        int i = this.stateValue3 / 3;
        for (int i2 = 0; i2 < 4; i2++) {
            this.intArray[i2] = -(i * i2);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        if (this.timer != null) {
            this.timer.cancel();
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        this.sizePx = DisplayUtils.dp2px(60);
        this.stateValue3 = 20;
        this.intArray = new int[4];
        performAction2();
        this.isEnabled = true;
        performAction();
    }

    /* renamed from: b */
    private void performAction() {
        this.timerTask = new TimerTask() { // from class: com.sds.android.ttpod.widget.SignalView.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (SignalView.this.isEnabled) {
                    SignalView.this.postInvalidate();
                }
            }
        };
        this.timer = new Timer();
        this.timer.schedule(this.timerTask, 50L, 50L);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        this.stateValue5 = height >> 1;
        this.stateValue4 = width >> 1;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setColor(this.color);
        int min = ((Math.min(width, height) >> 1) - this.sizePx) / this.stateValue3;
        for (int i = 0; i < 4; i++) {
            handleCanvas(canvas, paint, i, min);
        }
        if (this.intArray[3] > this.stateValue3) {
            performAction2();
            this.timer.cancel();
            performAction();
        }
    }

    /* renamed from: a */
    private void handleCanvas(Canvas canvas, Paint paint, int i, int i2) {
        int i3;
        int i4 = this.intArray[i];
        if (i4 <= this.stateValue3) {
            if (i4 > 0) {
                int i5 = (i2 * i4) + this.sizePx;
                int i6 = this.stateValue3 >> 1;
                if (i4 <= i6) {
                    i3 = (int) ((i4 * 255.0f) / i6);
                } else {
                    i3 = (int) (((this.stateValue3 - i4) * 255.0f) / i6);
                }
                paint.setAlpha(i3);
                canvas.drawCircle(this.stateValue4, this.stateValue5, i5, paint);
            }
            int[] iArr = this.intArray;
            iArr[i] = iArr[i] + 1;
        }
    }
}
