package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.core.view.ViewCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.sds.android.ttpod.R;

/* loaded from: classes.dex */
public class EqualizerBaseWaveView extends RelativeLayout {

    /* renamed from: a */
    protected final float[] floatArray2;

    /* renamed from: b */
    protected final PointF[] pointFArray;

    /* renamed from: c */
    private int waveShadowColor;

    /* renamed from: d */
    private float waveShadowRadius;

    /* renamed from: e */
    private int waveColor;

    /* renamed from: f */
    private int waveStrokeWidth;

    /* renamed from: g */
    private final Path path;

    /* renamed from: h */
    private float PathEffectRadius;

    /* renamed from: i */
    private CornerPathEffect cornerPathEffect;

    /* renamed from: j */
    private boolean isEnabled;

    /* renamed from: k */
    private Paint paint;

    public EqualizerBaseWaveView(Context context) {
        this(context, null);
    }

    public EqualizerBaseWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.waveShadowColor = -16711936;
        this.waveShadowRadius = 5.0f;
        this.waveColor = 0xff000000;
        this.waveStrokeWidth = 3;
        this.floatArray2 = new float[10];
        this.pointFArray = new PointF[10];
        this.path = new Path();
        this.PathEffectRadius = 50.0f;
        this.isEnabled = true;
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.STROKE);
        handleContext(context, attributeSet, 0);
    }

    public EqualizerBaseWaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.waveShadowColor = -16711936;
        this.waveShadowRadius = 5.0f;
        this.waveColor = 0xff000000;
        this.waveStrokeWidth = 3;
        this.floatArray2 = new float[10];
        this.pointFArray = new PointF[10];
        this.path = new Path();
        this.PathEffectRadius = 50.0f;
        this.isEnabled = true;
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.STROKE);
        handleContext(context, attributeSet, i);
    }

    /* renamed from: a */
    private void handleContext(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WaveView, i, 0);
            this.waveShadowColor = obtainStyledAttributes.getColor(R.styleable.WaveView_waveShadowColor, -16711936);
            this.waveShadowRadius = obtainStyledAttributes.getFloat(R.styleable.WaveView_waveShadowRadius, 5.0f);
            this.waveColor = obtainStyledAttributes.getColor(R.styleable.WaveView_waveColor, -16776961);
            this.waveStrokeWidth = obtainStyledAttributes.getInteger(R.styleable.WaveView_waveStrokeWidth, 1);
            this.PathEffectRadius = obtainStyledAttributes.getFloat(R.styleable.WaveView_PathEffectRadius, 50.0f);
            obtainStyledAttributes.recycle();
        }
        for (int i2 = 0; i2 < 10; i2++) {
            this.pointFArray[i2] = new PointF();
        }
        this.cornerPathEffect = new CornerPathEffect(this.PathEffectRadius);
    }

    /* renamed from: a */
    private void performAction2() {
        synchronized (this) {
            this.isEnabled = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getHeightWithoutPadding() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* renamed from: b */
    private void performAction() {
        synchronized (this) {
            int heightWithoutPadding = getHeightWithoutPadding();
            if (heightWithoutPadding > 0) {
                int paddingTop = getPaddingTop();
                int i = heightWithoutPadding >> 1;
                for (int i2 = 0; i2 < 10; i2++) {
                    this.pointFArray[i2].y = ((1.0f - (this.floatArray2[i2] / 1500)) * i) + paddingTop;
                }
                this.path.reset();
                this.path.moveTo(this.pointFArray[0].x, this.pointFArray[0].y);
                float f = 10.0f * getContext().getResources().getDisplayMetrics().density;
                for (int i3 = 1; i3 < 10; i3++) {
                    if (i3 == 9) {
                        this.path.lineTo(this.pointFArray[i3].x - 1.0f, this.pointFArray[i3].y);
                        this.path.lineTo(this.pointFArray[i3].x + 1.0f, this.pointFArray[i3].y);
                    } else {
                        this.path.lineTo(this.pointFArray[i3].x - f, this.pointFArray[i3].y);
                    }
                }
                this.isEnabled = false;
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / 9.0f;
        int paddingLeft = getPaddingLeft();
        for (int i5 = 0; i5 < 10; i5++) {
            this.pointFArray[i5].x = (i5 * width) + paddingLeft;
        }
        performAction2();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.isEnabled) {
            performAction();
        }
        Paint paint = this.paint;
        paint.setShadowLayer(this.waveShadowRadius, 0.0f, 0.0f, this.waveShadowColor);
        paint.setPathEffect(this.cornerPathEffect);
        paint.setColor(this.waveColor);
        paint.setStrokeWidth(this.waveStrokeWidth);
        canvas.drawPath(this.path, paint);
    }

    public void setWaveShadowColor(int i) {
        this.waveShadowColor = i;
    }

    public void setWaveShadowRadius(float f) {
        this.waveShadowRadius = f;
    }

    public void setWaveColor(int i) {
        this.waveColor = i;
    }

    public void setWaveStrokeWidth(int i) {
        this.waveStrokeWidth = i;
    }

    public void setPathEffectRadius(float f) {
        this.PathEffectRadius = f;
        this.cornerPathEffect = new CornerPathEffect(this.PathEffectRadius);
    }

    /* renamed from: a */
    public void updateContent(int i, float f) {
        this.floatArray2[i] = f;
        performAction2();
        invalidate();
    }

    public void setWaveValue(float[] fArr) {
        System.arraycopy(fArr, 0, this.floatArray2, 0, 10);
        performAction2();
        invalidate();
    }

    public void setWaveValue(short[] sArr) {
        boolean z = false;
        for (int i = 0; i < 10; i++) {
            float f = sArr[i];
            if (this.floatArray2[i] != f) {
                this.floatArray2[i] = f;
                z = true;
            }
        }
        if (z) {
            performAction2();
            invalidate();
        }
    }
}
