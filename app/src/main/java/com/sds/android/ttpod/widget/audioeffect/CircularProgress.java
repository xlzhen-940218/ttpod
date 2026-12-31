package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import com.sds.android.ttpod.R;

/* loaded from: classes.dex */
public class CircularProgress extends View {

    /* renamed from: a */
    private Bitmap backgroundBitmap;

    /* renamed from: b */
    private int background_resource;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private float ratio;

    /* renamed from: e */
    private RectF rectF;

    /* renamed from: f */
    private Paint paint;

    /* renamed from: g */
    private float border_width;

    /* renamed from: h */
    private float ratio2;

    /* renamed from: i */
    private float text_size;

    /* renamed from: j */
    private int border_color;

    /* renamed from: k */
    private float ratio3;

    /* renamed from: l */
    private int text_color;

    /* renamed from: m */
    private Rect rect;

    /* renamed from: n */
    private String paint_text;

    /* renamed from: o */
    private boolean show_text;

    /* renamed from: p */
    private Rect rect2;

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > i2) {
            this.stateValue = i2;
            this.ratio = (this.stateValue / 2) - (getPaddingTop() + getPaddingBottom());
        } else {
            this.stateValue = i;
            this.ratio = (this.stateValue / 2) - (getPaddingLeft() + getPaddingRight());
        }
        if (this.backgroundBitmap != null) {
            this.rect2 = new Rect(((getWidth() / 2) - (this.backgroundBitmap.getWidth() / 2)) + getPaddingLeft(), ((getWidth() / 2) - (this.backgroundBitmap.getHeight() / 2)) + getPaddingTop(), ((getWidth() / 2) + (this.backgroundBitmap.getWidth() / 2)) - getPaddingRight(), ((getWidth() / 2) + (this.backgroundBitmap.getHeight() / 2)) - getPaddingBottom());
            this.rectF = new RectF(this.rect2);
        }
    }

    /* renamed from: a */
    private void handleContext(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircularProgress, i, 0);
            this.background_resource = obtainStyledAttributes.getResourceId(R.styleable.CircularProgress_background_resource, R.drawable.effect_circle_green_small);
            this.paint_text = obtainStyledAttributes.getString(R.styleable.CircularProgress_paint_text);
            if (this.paint_text == null) {
                this.paint_text = "";
            }
            this.text_size = obtainStyledAttributes.getFloat(R.styleable.CircularProgress_text_size, 7.0f);
            this.text_color = obtainStyledAttributes.getColor(R.styleable.CircularProgress_text_color, -1);
            this.border_color = obtainStyledAttributes.getColor(R.styleable.CircularProgress_border_color, 0xff000000);
            this.border_width = obtainStyledAttributes.getFloat(R.styleable.CircularProgress_border_width, 5.0f);
            this.show_text = obtainStyledAttributes.getBoolean(R.styleable.CircularProgress_show_text, true);
            obtainStyledAttributes.recycle();
        }
        this.backgroundBitmap = BitmapFactory.decodeResource(getResources(), this.background_resource);
    }

    public CircularProgress(Context context) {
        this(context, null);
    }

    public CircularProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.background_resource = R.drawable.effect_circle_green_small;
        this.paint = new Paint(1);
        this.border_color = 0xff000000;
        this.ratio3 = 0.0f;
        this.text_color = Color.parseColor("#FFFFFF");
        this.rect = new Rect();
        this.paint_text = "";
        this.show_text = true;
        handleContext(context, attributeSet, 0);
    }

    public CircularProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.background_resource = R.drawable.effect_circle_green_small;
        this.paint = new Paint(1);
        this.border_color = 0xff000000;
        this.ratio3 = 0.0f;
        this.text_color = Color.parseColor("#FFFFFF");
        this.rect = new Rect();
        this.paint_text = "";
        this.show_text = true;
        handleContext(context, attributeSet, i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.backgroundBitmap != null) {
            canvas.drawBitmap(this.backgroundBitmap, (getWidth() / 2) - (this.backgroundBitmap.getWidth() / 2), (getWidth() / 2) - (this.backgroundBitmap.getHeight() / 2), (Paint) null);
        }
        this.paint.setStrokeWidth(this.border_width * getResources().getDisplayMetrics().density);
        this.paint.setColor(this.border_color);
        this.paint.setStyle(Paint.Style.STROKE);
        canvas.drawArc(this.rectF, 90.0f, (int) (this.ratio3 - 360.0f), false, this.paint);
        this.paint.setColor(this.text_color);
        this.paint.setTextSize(this.text_size * getResources().getDisplayMetrics().density);
        this.paint.setStrokeWidth(this.ratio2 * getResources().getDisplayMetrics().density);
        this.paint.setStyle(Paint.Style.FILL);
        String valueOf = String.valueOf((((int) this.ratio3) * 50) / 360);
        if (this.show_text) {
            if ("".equals(this.paint_text)) {
                this.paint_text = valueOf;
            }
            this.paint.getTextBounds(this.paint_text, 0, 1, this.rect);
            int width = this.rect.width();
            int height = this.rect.height();
            if (this.rect2 != null) {
                canvas.drawText(this.paint_text, (this.rect2.left + (this.rect2.width() / 2)) - (width / 2), (height / 2) + this.rect2.top + (this.rect2.height() / 2), this.paint);
            }
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.backgroundBitmap != null) {
            this.backgroundBitmap.recycle();
            this.backgroundBitmap = null;
        }
    }

    public void setValue(int i) {
        this.ratio3 = Math.min((i * 360) / 50, 360);
        invalidate();
    }

    public void setPaintText(String str) {
        this.paint_text = str;
    }

    public void setShowText(boolean z) {
        this.show_text = z;
    }
}
