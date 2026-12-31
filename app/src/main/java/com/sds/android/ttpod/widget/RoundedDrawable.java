package com.sds.android.ttpod.widget;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.core.view.ViewCompat;
import android.widget.ImageView;
import com.sds.android.sdk.lib.util.LogUtils;

/* renamed from: com.sds.android.ttpod.widget.g */
/* loaded from: classes.dex */
public class RoundedDrawable extends Drawable {

    /* renamed from: d */
    private final BitmapShader bitmapShader;

    /* renamed from: e */
    private final Paint paint;

    /* renamed from: f */
    private final int width;

    /* renamed from: g */
    private final int height;

    /* renamed from: i */
    private final Paint strokePaint;

    /* renamed from: a */
    private final RectF rectF = new RectF();

    /* renamed from: b */
    private final RectF rectF2 = new RectF();

    /* renamed from: c */
    private final RectF rectF3 = new RectF();

    /* renamed from: h */
    private final RectF rectF4 = new RectF();

    /* renamed from: j */
    private final Matrix matrix = new Matrix();

    /* renamed from: k */
    private float cornerRadius = 0.0f;

    /* renamed from: l */
    private boolean oval = false;

    /* renamed from: m */
    private float imageBorderWidth = 0.0f;

    /* renamed from: n */
    private ColorStateList imageBorderColor = ColorStateList.valueOf(0xff000000);

    /* renamed from: o */
    private ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;

    public RoundedDrawable(Bitmap bitmap) {
        this.width = bitmap.getWidth();
        this.height = bitmap.getHeight();
        this.rectF3.set(0.0f, 0.0f, this.width, this.height);
        this.bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.bitmapShader.setLocalMatrix(this.matrix);
        this.paint = new Paint();
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setAntiAlias(true);
        this.paint.setFilterBitmap(true);
        this.paint.setShader(this.bitmapShader);
        this.strokePaint = new Paint();
        this.strokePaint.setStyle(Paint.Style.STROKE);
        this.strokePaint.setAntiAlias(true);
        this.strokePaint.setColor(this.imageBorderColor.getColorForState(getState(), 0xff000000));
        this.strokePaint.setStrokeWidth(this.imageBorderWidth);
    }

    /* renamed from: a */
    public static RoundedDrawable getRoundedDrawable(Bitmap bitmap) {
        if (bitmap != null) {
            return new RoundedDrawable(bitmap);
        }
        return null;
    }

    /* renamed from: a */
    public static Drawable getDrawableValue(Drawable drawable) {
        if (drawable != null && !(drawable instanceof RoundedDrawable)) {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), getDrawableValue(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
            Bitmap getBitmap = getBitmap(drawable);
            if (getBitmap != null) {
                return new RoundedDrawable(getBitmap);
            }
            LogUtils.warning("RoundedDrawable", "Failed to create bitmap from drawable!");
            return drawable;
        }
        return drawable;
    }

    /* renamed from: b */
    public static Bitmap getBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 1), Math.max(drawable.getIntrinsicHeight(), 1), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.imageBorderColor.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.imageBorderColor.getColorForState(iArr, 0);
        if (this.strokePaint.getColor() != colorForState) {
            this.strokePaint.setColor(colorForState);
            return true;
        }
        return super.onStateChange(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoundedDrawable.java */
    /* renamed from: com.sds.android.ttpod.widget.g$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class ItemViewHolder {

        /* renamed from: a */
        static final /* synthetic */ int[] CONST_INT_ARRAY = new int[ImageView.ScaleType.values().length];

        static {
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                CONST_INT_ARRAY[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    /* renamed from: b */
    private void performAction() {
        float min;
        float width;
        float f;
        float f2 = 0.0f;
        switch (ItemViewHolder.CONST_INT_ARRAY[this.scaleType.ordinal()]) {
            case 1:
                this.rectF4.set(this.rectF);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.reset();
                this.matrix.setTranslate((int) (((this.rectF4.width() - this.width) * 0.5f) + 0.5f), (int) (((this.rectF4.height() - this.height) * 0.5f) + 0.5f));
                break;
            case 2:
                this.rectF4.set(this.rectF);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.reset();
                if (this.width * this.rectF4.height() > this.rectF4.width() * this.height) {
                    width = this.rectF4.height() / this.height;
                    f = (this.rectF4.width() - (this.width * width)) * 0.5f;
                } else {
                    width = this.rectF4.width() / this.width;
                    f = 0.0f;
                    f2 = (this.rectF4.height() - (this.height * width)) * 0.5f;
                }
                this.matrix.setScale(width, width);
                this.matrix.postTranslate(((int) (f + 0.5f)) + this.imageBorderWidth, ((int) (f2 + 0.5f)) + this.imageBorderWidth);
                break;
            case 3:
                this.matrix.reset();
                if (this.width <= this.rectF.width() && this.height <= this.rectF.height()) {
                    min = 1.0f;
                } else {
                    min = Math.min(this.rectF.width() / this.width, this.rectF.height() / this.height);
                }
                this.matrix.setScale(min, min);
                this.matrix.postTranslate((int) (((this.rectF.width() - (this.width * min)) * 0.5f) + 0.5f), (int) (((this.rectF.height() - (this.height * min)) * 0.5f) + 0.5f));
                this.rectF4.set(this.rectF3);
                this.matrix.mapRect(this.rectF4);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.setRectToRect(this.rectF3, this.rectF4, Matrix.ScaleToFit.FILL);
                break;
            case 4:
            default:
                this.rectF4.set(this.rectF3);
                this.matrix.setRectToRect(this.rectF3, this.rectF, Matrix.ScaleToFit.CENTER);
                this.matrix.mapRect(this.rectF4);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.setRectToRect(this.rectF3, this.rectF4, Matrix.ScaleToFit.FILL);
                break;
            case 5:
                this.rectF4.set(this.rectF3);
                this.matrix.setRectToRect(this.rectF3, this.rectF, Matrix.ScaleToFit.END);
                this.matrix.mapRect(this.rectF4);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.setRectToRect(this.rectF3, this.rectF4, Matrix.ScaleToFit.FILL);
                break;
            case 6:
                this.rectF4.set(this.rectF3);
                this.matrix.setRectToRect(this.rectF3, this.rectF, Matrix.ScaleToFit.START);
                this.matrix.mapRect(this.rectF4);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.setRectToRect(this.rectF3, this.rectF4, Matrix.ScaleToFit.FILL);
                break;
            case 7:
                this.rectF4.set(this.rectF);
                this.rectF4.inset(this.imageBorderWidth / 2.0f, this.imageBorderWidth / 2.0f);
                this.matrix.reset();
                this.matrix.setRectToRect(this.rectF3, this.rectF4, Matrix.ScaleToFit.FILL);
                break;
        }
        this.rectF2.set(this.rectF4);
        this.bitmapShader.setLocalMatrix(this.matrix);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.rectF.set(rect);
        performAction();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.oval) {
            if (this.imageBorderWidth > 0.0f) {
                canvas.drawOval(this.rectF2, this.paint);
                canvas.drawOval(this.rectF4, this.strokePaint);
                return;
            }
            canvas.drawOval(this.rectF2, this.paint);
        } else if (this.imageBorderWidth > 0.0f) {
            canvas.drawRoundRect(this.rectF2, Math.max(this.cornerRadius, 0.0f), Math.max(this.cornerRadius, 0.0f), this.paint);
            canvas.drawRoundRect(this.rectF4, this.cornerRadius, this.cornerRadius, this.strokePaint);
        } else {
            canvas.drawRoundRect(this.rectF2, this.cornerRadius, this.cornerRadius, this.paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.paint.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.paint.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.paint.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.width;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.height;
    }

    /* renamed from: a */
    public RoundedDrawable setCornerRadius(float cornerRadius) {
        this.cornerRadius = cornerRadius;
        return this;
    }

    /* renamed from: b */
    public RoundedDrawable setImageBorderWidth(float f) {
        this.imageBorderWidth = f;
        this.strokePaint.setStrokeWidth(this.imageBorderWidth);
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable setImageBorderColor(ColorStateList imageBorderColor) {
        if (imageBorderColor == null) {
            imageBorderColor = ColorStateList.valueOf(0);
        }
        this.imageBorderColor = imageBorderColor;
        this.strokePaint.setColor(this.imageBorderColor.getColorForState(getState(), 0xff000000));
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable setOval(boolean oval) {
        this.oval = oval;
        return this;
    }

    /* renamed from: a */
    public RoundedDrawable setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.scaleType != scaleType) {
            this.scaleType = scaleType;
            performAction();
        }
        return this;
    }

    /* renamed from: a */
    public Paint getPaint() {
        return this.paint;
    }
}
