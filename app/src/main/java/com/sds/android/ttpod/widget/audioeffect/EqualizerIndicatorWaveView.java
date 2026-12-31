package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class EqualizerIndicatorWaveView extends EqualizerBaseWaveView {

    /* renamed from: c */
    private final float ratio;

    /* renamed from: d */
    private final float ratio2;

    /* renamed from: e */
    private final float ratio3;

    /* renamed from: f */
    private int stateValue;

    /* renamed from: g */
    private boolean isEnabled2;

    public EqualizerIndicatorWaveView(Context context) {
        this(context, null);
        setWillNotDraw(false);
    }

    public EqualizerIndicatorWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setWillNotDraw(false);
    }

    public EqualizerIndicatorWaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled2 = false;
        float f = getResources().getDisplayMetrics().density;
        this.ratio = 0.0f * f;
        this.ratio2 = 12.0f * f;
        this.ratio3 = f * 8.0f;
        this.stateValue = -1;
        setWillNotDraw(false);
    }

    @Override // com.sds.android.ttpod.widget.audioeffect.EqualizerBaseWaveView
    /* renamed from: a */
    public void updateContent(int i, float f) {
        super.updateContent(i, f);
        this.stateValue = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.widget.audioeffect.EqualizerBaseWaveView
    public int getHeightWithoutPadding() {
        return super.getHeightWithoutPadding() - ((int) this.ratio);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.widget.audioeffect.EqualizerBaseWaveView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isEnabled2) {
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(this.ratio3);
            textPaint.setColor(-11607297);
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            float height = 2.0f + fontMetrics.descent + ((getHeight() - getPaddingBottom()) - fontMetrics.ascent);
            for (int i = 0; i < 10; i++) {
                String valueOf = String.valueOf((int) (this.floatArray2[i] / 100.0f));
                if (i == 0) {
                    textPaint.setTextAlign(Paint.Align.LEFT);
                } else if (i == 9) {
                    textPaint.setTextAlign(Paint.Align.RIGHT);
                } else {
                    textPaint.setTextAlign(Paint.Align.CENTER);
                }
                textPaint.setTextAlign(Paint.Align.CENTER);
                if (i == this.stateValue) {
                    textPaint.setTextSize(this.ratio2);
                    textPaint.setColor(-1);
                    canvas.drawText(valueOf, this.pointFArray[i].x, height, textPaint);
                    textPaint.setTextSize(this.ratio3);
                    textPaint.setColor(-11607297);
                    this.stateValue = -1;
                } else {
                    canvas.drawText(valueOf, this.pointFArray[i].x, height, textPaint);
                }
            }
        }
    }

    public void setCoordinateVisible(boolean z) {
        this.isEnabled2 = z;
    }
}
