package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;

/* loaded from: classes.dex */
public class RotatePic extends View {

    /* renamed from: e */
    static final /* synthetic */ boolean CONST_ENABLED;

    /* renamed from: i */
    private static final double[] CONST_DOUBLE_ARRAY;

    /* renamed from: j */
    private static final float[] CONST_FLOAT_ARRAY;

    /* renamed from: a */
    protected int stateValue;

    /* renamed from: b */
    protected int sizePx;

    /* renamed from: c */
    protected int sizePx2;

    /* renamed from: d */
    protected int resId;

    /* renamed from: f */
    private Bitmap bitmap;

    /* renamed from: g */
    private Bitmap bitmap2;

    /* renamed from: h */
    private Paint paint;

    /* renamed from: k */
    private Point[] pointArray;

    /* renamed from: l */
    private int stateValue2;

    /* renamed from: m */
    private Point point;

    /* renamed from: n */
    private float ratio;

    /* renamed from: o */
    private int stateValue3;

    static {
        CONST_ENABLED = !RotatePic.class.desiredAssertionStatus();
        CONST_DOUBLE_ARRAY = new double[]{225.0d, 198.0d, 171.0d, 144.0d, 117.0d, 90.0d, 63.0d, 36.0d, 9.0d, 342.0d, 315.0d, 288.0d, 261.0d, 234.0d, 207.0d};
        CONST_FLOAT_ARRAY = new float[]{225.0f, 252.0f, 279.0f, 306.0f, 333.0f, 360.0f, 27.0f, 54.0f, 81.0f, 108.0f, 135.0f};
    }

    /* renamed from: a */
    protected void performAction() {
    }

    public void setBackground(Bitmap bitmap) {
        this.bitmap = bitmap;
        if (this.bitmap != null) {
            handleRatio(Math.min(this.bitmap.getWidth() / 2, this.bitmap.getHeight() / 2) - (this.stateValue3 * this.ratio));
        }
        invalidate();
    }

    public void setCalibration(int i) {
        if (!CONST_ENABLED && CONST_FLOAT_ARRAY.length != 11) {
            throw new AssertionError();
        }
        if (i >= 0 && i < 11) {
            this.stateValue2 = i;
            postInvalidate();
        }
    }

    public RotatePic(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.bitmap = null;
        this.bitmap2 = null;
        this.paint = null;
        this.pointArray = new Point[14];
        this.stateValue2 = 5;
        this.point = new Point();
        this.ratio = getResources().getDisplayMetrics().density;
        this.stateValue = 20;
        this.sizePx = DisplayUtils.dp2px(14);
        this.sizePx2 = DisplayUtils.dp2px(6);
        this.resId = R.drawable.effect_circle_green;
        performAction();
        BitmapUtils c1780b = new BitmapUtils();
        c1780b.setNewSDK(false);
        Resources resources = getResources();
        setBackground(c1780b.decodeResource(resources, this.resId));
        this.bitmap2 = c1780b.decodeResource(resources, this.resId);
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.sizePx);
        this.paint.setColor(Color.parseColor("#232526"));
    }

    /* renamed from: a */
    private void handleRatio(float f) {
        for (int i = 0; i < 14; i++) {
            double cos = Math.cos(Math.toRadians(CONST_DOUBLE_ARRAY[i])) * f;
            double sin = Math.sin(Math.toRadians(CONST_DOUBLE_ARRAY[i])) * f;
            this.pointArray[i] = null;
            this.pointArray[i] = new Point(((int) cos) + this.point.x, this.point.y - ((int) sin));
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.point.x = ((i3 - i) + 1) / 2;
        this.point.y = ((i4 - i2) + 1) / 2;
        if (this.bitmap != null) {
            handleRatio(Math.min(this.bitmap.getWidth() / 2, this.bitmap.getHeight() / 2) - (this.stateValue3 * this.ratio));
        }
    }

    public void setRadiusOffset(int i) {
        this.stateValue3 = i;
    }

    /* renamed from: a */
    private void handleCanvas(Canvas canvas) {
        if (this.bitmap2 != null) {
            canvas.save();
            int width = this.point.x - (this.bitmap2.getWidth() / 2);
            int height = this.point.y - (this.bitmap2.getHeight() / 2);
            canvas.drawBitmap(this.bitmap2, width, height, (Paint) null);
            canvas.drawArc(new RectF(this.sizePx2 + width, this.sizePx2 + height, (width + this.bitmap2.getWidth()) - this.sizePx2, (height + this.bitmap2.getHeight()) - this.sizePx2), 90.0f, (this.stateValue2 * 36) - 360, false, this.paint);
            canvas.restore();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        handleCanvas(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.bitmap != null) {
            size = this.bitmap.getWidth();
            size2 = this.bitmap.getHeight();
        }
        setMeasuredDimension((int) (size + (this.stateValue * this.ratio)), (int) (size2 + (this.stateValue * this.ratio)));
    }
}
