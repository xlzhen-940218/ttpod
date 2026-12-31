package com.sds.android.ttpod.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.sds.android.ttpod.R;

@Deprecated
/* loaded from: classes.dex */
public class RoundRectImageView extends ImageView {

    /* renamed from: a */
    protected final RectF rectF;

    /* renamed from: b */
    private final PorterDuffXfermode porterDuffXfermode;

    /* renamed from: c */
    private int cornerLength;

    /* renamed from: d */
    private int frameColor;

    /* renamed from: e */
    private int frameWidth;

    public RoundRectImageView(Context context) {
        super(context);
        this.rectF = new RectF();
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.cornerLength = -1;
        this.frameColor = -1;
        this.frameWidth = 0;
    }

    public RoundRectImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rectF = new RectF();
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.cornerLength = -1;
        this.frameColor = -1;
        this.frameWidth = 0;
        handleContext(context, attributeSet, 0);
    }

    public RoundRectImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rectF = new RectF();
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.cornerLength = -1;
        this.frameColor = -1;
        this.frameWidth = 0;
        handleContext(context, attributeSet, i);
    }

    public void setRoundFrameColor(int i) {
        this.frameColor = i;
        invalidate();
    }

    /* renamed from: a */
    private void handleContext(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundRectImageView, i, 0);
        if (obtainStyledAttributes != null) {
            for (int indexCount = obtainStyledAttributes.getIndexCount() - 1; indexCount >= 0; indexCount--) {
                int index = obtainStyledAttributes.getIndex(indexCount);
                if (index == R.styleable.RoundRectImageView_cornerLength) {
                    this.cornerLength = obtainStyledAttributes.getDimensionPixelSize(index, this.cornerLength);
                } else if (index == R.styleable.RoundRectImageView_frameWidth) {
                    this.frameWidth = obtainStyledAttributes.getDimensionPixelSize(index, this.frameWidth);
                } else if (index == R.styleable.RoundRectImageView_frameColor) {
                    this.frameColor = obtainStyledAttributes.getColor(index, this.frameColor);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Drawable drawable = getDrawable();
        if ((drawable instanceof BitmapDrawable) && (paint = ((BitmapDrawable) drawable).getPaint()) != null) {
            int color = paint.getColor();
            Xfermode xfermode = paint.getXfermode();
            boolean isAntiAlias = paint.isAntiAlias();
            this.rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            canvas.saveLayer(this.rectF, null, Canvas.ALL_SAVE_FLAG);
            int i = this.frameWidth;
            this.rectF.inset(i, i);
            int i2 = this.cornerLength - (i * 2);
            paint.setAntiAlias(true);
            paint.setColor(0xff000000);
            float width = this.cornerLength == -1 ? this.rectF.width() : i2;
            float height = this.cornerLength == -1 ? this.rectF.height() : i2;
            canvas.drawRoundRect(this.rectF, width, height, paint);
            paint.setXfermode(this.porterDuffXfermode);
            super.onDraw(canvas);
            if (this.frameWidth > 0) {
                float strokeWidth = paint.getStrokeWidth();
                Paint.Style style = paint.getStyle();
                int i3 = i / 2;
                this.rectF.inset(-i3, -i3);
                handleCanvas(canvas, this.rectF, i + width, height + i, paint);
                paint.setStrokeWidth(strokeWidth);
                paint.setStyle(style);
            }
            paint.setXfermode(xfermode);
            paint.setColor(color);
            paint.setAntiAlias(isAntiAlias);
            canvas.restore();
            return;
        }
        super.onDraw(canvas);
    }

    /* renamed from: a */
    private void handleCanvas(Canvas canvas, RectF rectF, float f, float f2, Paint paint) {
        paint.setXfermode(null);
        paint.setColor(this.frameColor);
        paint.setStrokeWidth(this.frameWidth);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRoundRect(rectF, f, f2, paint);
    }
}
