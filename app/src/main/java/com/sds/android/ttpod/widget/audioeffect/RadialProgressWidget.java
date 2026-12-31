package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.core.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;

/* loaded from: classes.dex */
public class RadialProgressWidget extends View {

    /* renamed from: W */
    private static int stateValue9 = 50;

    /* renamed from: A */
    private boolean isEnabled4;

    /* renamed from: B */
    private boolean isEnabled5;

    /* renamed from: C */
    private float ratio2;

    /* renamed from: D */
    private float ratio3;

    /* renamed from: E */
    private int stateValue10;

    /* renamed from: F */
    private int stateValue11;

    /* renamed from: G */
    private int stateValue12;

    /* renamed from: H */
    private String text;

    /* renamed from: I */
    private ActionCallback2 actionCallback2;

    /* renamed from: J */
    private Bitmap bitmap;

    /* renamed from: K */
    private int stateValue13;

    /* renamed from: L */
    private int stateValue14;

    /* renamed from: M */
    private int stateValue15;

    /* renamed from: N */
    private Bitmap bitmap2;

    /* renamed from: O */
    private int ringDoubleColor;

    /* renamed from: P */
    private float ringDoubleWidth;

    /* renamed from: Q */
    private int ringDoubleOutsideExtendValue;

    /* renamed from: R */
    private int ringDoubleInsideExtendValue;

    /* renamed from: S */
    private int radialTextBackground;

    /* renamed from: T */
    private Bitmap bitmap3;

    /* renamed from: U */
    private float ratio4;

    /* renamed from: V */
    private float ratio5;

    /* renamed from: Z */
    private int stateValue16;

    /* renamed from: a */
    protected int width;

    /* renamed from: b */
    protected int height;

    /* renamed from: c */
    protected int stateValue17;

    /* renamed from: d */
    protected boolean isEnabled6;

    /* renamed from: e */
    protected ActionCallback actionCallback;

    /* renamed from: f */
    protected float ratio6;

    /* renamed from: g */
    protected float ratio7;

    /* renamed from: h */
    protected float ratio8;

    /* renamed from: i */
    protected float ratio9;

    /* renamed from: j */
    protected float ratio10;

    /* renamed from: k */
    protected float ratio11;

    /* renamed from: l */
    private RectF rectF;

    /* renamed from: m */
    private RectF rectF2;

    /* renamed from: n */
    private RectF rectF3;

    /* renamed from: o */
    private float ratio12;

    /* renamed from: p */
    private int stateValue18;

    /* renamed from: q */
    private int stateValue19;

    /* renamed from: r */
    private Paint paint;

    /* renamed from: s */
    private int color;

    /* renamed from: t */
    private int borderColor;

    /* renamed from: u */
    private int stateValue20;

    /* renamed from: v */
    private int stateValue21;

    /* renamed from: w */
    private int ringShadowColor;

    /* renamed from: x */
    private float borderWidth;

    /* renamed from: y */
    private float ratio13;

    /* renamed from: z */
    private String text2;

    /* renamed from: com.sds.android.ttpod.widget.audioeffect.RadialProgressWidget$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void performAction3();

        /* renamed from: b */
        void performAction2();

        /* renamed from: c */
        void performAction();
    }

    /* renamed from: com.sds.android.ttpod.widget.audioeffect.RadialProgressWidget$b */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleRadialProgressWidget(RadialProgressWidget radialProgressWidget, int i);
    }

    public RadialProgressWidget(Context context) {
        this(context, null);
    }

    public RadialProgressWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialProgressWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled6 = true;
        this.actionCallback = null;
        this.ratio6 = 0.0f;
        this.ratio7 = 0.0f;
        this.ratio8 = 0.0f;
        this.ratio9 = 0.0f;
        this.ratio10 = 0.0f;
        this.ratio11 = 0.0f;
        this.rectF = null;
        this.rectF2 = null;
        this.rectF3 = null;
        this.ratio12 = 0.0f;
        this.stateValue19 = 240;
        this.paint = new Paint(1);
        this.color = Color.parseColor("#FF636363");
        this.borderColor = 0xff000000;
        this.stateValue20 = -1;
        this.stateValue21 = -1;
        this.ringShadowColor = 0xff000000;
        this.borderWidth = 5.0f;
        this.ratio13 = 2.0f;
        this.text2 = null;
        this.isEnabled4 = false;
        this.isEnabled5 = false;
        this.ratio2 = 0.0f;
        this.ratio3 = 0.0f;
        this.stateValue10 = 0;
        this.stateValue11 = 0;
        this.stateValue12 = stateValue9;
        this.text = null;
        this.bitmap = null;
        this.stateValue13 = 0;
        this.stateValue14 = 0;
        this.ringDoubleColor = Color.parseColor("#222222");
        this.ringDoubleWidth = 2.0f;
        this.ringDoubleOutsideExtendValue = 2;
        this.ringDoubleInsideExtendValue = 4;
        this.ratio4 = 1.0f;
        this.ratio5 = 1.0f;
        this.stateValue16 = 0;
        int pointerResource = R.drawable.img_radial_progress_pointer;
        int backgroundResource = R.drawable.img_radial_progress_bg;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RadialProgressWidget, i, 0);
            pointerResource = obtainStyledAttributes.getResourceId(R.styleable.RadialProgressWidget_pointerResource, R.drawable.img_radial_progress_pointer);
            backgroundResource = obtainStyledAttributes.getResourceId(R.styleable.RadialProgressWidget_backgroundResource, R.drawable.img_radial_progress_bg);
            this.ringShadowColor = obtainStyledAttributes.getColor(R.styleable.RadialProgressWidget_ringShadowColor, 0xff000000);
            this.ringDoubleColor = obtainStyledAttributes.getColor(R.styleable.RadialProgressWidget_ringDoubleColor, Color.parseColor("#222222"));
            this.ringDoubleWidth = obtainStyledAttributes.getFloat(R.styleable.RadialProgressWidget_ringDoubleWidth, 2.0f);
            this.borderWidth = obtainStyledAttributes.getFloat(R.styleable.RadialProgressWidget_radialBorderWidth, 5.0f);
            this.borderColor = obtainStyledAttributes.getColor(R.styleable.RadialProgressWidget_borderColor, 0xff000000);
            this.ringDoubleInsideExtendValue = obtainStyledAttributes.getInteger(R.styleable.RadialProgressWidget_ringDoubleInsideExtendValue, 4);
            this.ringDoubleOutsideExtendValue = obtainStyledAttributes.getInteger(R.styleable.RadialProgressWidget_ringDoubleOutsideExtendValue, 2);
            this.radialTextBackground = obtainStyledAttributes.getResourceId(R.styleable.RadialProgressWidget_radialTextBackground, 0);
        }
        this.bitmap = getBitmap(pointerResource);
        this.bitmap2 = getBitmap(backgroundResource);
        if (this.radialTextBackground != 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(getResources(), this.radialTextBackground, options);
            options.inSampleSize = options.outWidth / options.outHeight;
            options.outWidth = (int) (options.outWidth * 0.8f);
            options.outHeight = (int) (options.outHeight * 0.8f);
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inInputShareable = true;
            options.inPurgeable = true;
            this.bitmap3 = BitmapFactory.decodeResource(getResources(), this.radialTextBackground, options);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.borderWidth * getResources().getDisplayMetrics().density);
        this.paint.setColor(this.borderColor);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        if (this.bitmap2 != null) {
            canvas.save();
            canvas.scale(this.ratio4, this.ratio4);
            canvas.drawBitmap(this.bitmap2, (int) ((this.width / 2) - ((this.bitmap2.getWidth() * this.ratio4) / 2.0f)), (int) ((this.height / 2) - ((this.bitmap2.getHeight() * this.ratio4) / 2.0f)), paint);
            canvas.restore();
        }
        if (this.stateValue17 <= stateValue9) {
            f = ((this.stateValue17 * this.stateValue19) / stateValue9) + 0.01f;
            canvas.drawArc(this.rectF, 30.0f, f - this.stateValue19, false, this.paint);
        } else {
            f = 0.0f;
        }
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setColor(this.ringDoubleColor);
        this.paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        this.paint.setStrokeWidth(this.ringDoubleWidth * getResources().getDisplayMetrics().density);
        if (this.rectF2 != null) {
            canvas.drawArc(this.rectF2, 153.0f, 234.0f, false, this.paint);
        }
        if (this.rectF3 != null) {
            canvas.drawArc(this.rectF3, 153.0f, 234.0f, false, this.paint);
        }
        if (this.isEnabled4 || this.isEnabled5) {
            this.paint.setColor(this.stateValue20);
            this.paint.setTextSize(this.ratio2);
            if (this.text != null) {
                this.paint.setTypeface(Typeface.createFromAsset(getContext().getAssets(), this.text));
            }
        }
        if (this.isEnabled4) {
            canvas.drawText(String.valueOf(this.stateValue10) + "%", (this.width / 2) - (this.paint.measureText(String.valueOf(this.stateValue10) + "%") / 2.0f), (this.height / 2) + (this.ratio12 / 8.0f), this.paint);
        } else if (this.isEnabled5) {
            this.paint.setStrokeWidth(getResources().getDisplayMetrics().density * 3.0f);
            canvas.drawText(String.valueOf(this.stateValue17), (this.width / 2) - (this.paint.measureText(String.valueOf(this.stateValue17)) / 2.0f), (this.height / 2) + (this.ratio12 / 8.0f), this.paint);
        }
        if (this.text2 != null) {
            this.paint.setColor(this.stateValue21);
            float measureText = this.paint.measureText(this.text2);
            this.paint.setTextSize(this.ratio3);
            canvas.drawText(this.text2, (this.width / 2) - (measureText / 5.0f), (this.height / 2) + (this.ratio12 / 3.0f), this.paint);
        }
        if (this.bitmap3 != null) {
            canvas.drawBitmap(this.bitmap3, ((this.width / 2) - (this.bitmap3.getWidth() / 2)) - 1, ((this.height / 2) - (this.bitmap3.getHeight() / 2)) + 1, this.paint);
        }
        if (this.bitmap != null) {
            canvas.save();
            canvas.rotate((239.0f + f) % 360.0f, this.width / 2, this.width / 2);
            canvas.scale(this.ratio5, this.ratio5);
            canvas.drawBitmap(this.bitmap, (int) ((this.width / 2) - (((this.bitmap.getWidth() * this.ratio5) - 4.0f) / 2.0f)), (int) ((this.width / 2) - (((this.bitmap.getHeight() * this.ratio5) + 10.0f) / 2.0f)), paint);
            canvas.restore();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > i2) {
            this.stateValue18 = i2;
            this.ratio12 = (this.stateValue18 / 2) - (getPaddingTop() + getPaddingBottom());
        } else {
            this.stateValue18 = i;
            this.ratio12 = (this.stateValue18 / 2) - (getPaddingLeft() + getPaddingRight());
        }
        this.width = getWidth();
        this.height = getHeight();
        int width = this.bitmap2.getWidth();
        int height = this.bitmap2.getHeight();
        if (this.width < width || this.height < height) {
            float min = Math.min((this.width + 0.01f) / width, (this.height + 0.01f) / height);
            Matrix matrix = new Matrix();
            matrix.postScale(min, min);
            Bitmap createBitmap = Bitmap.createBitmap(this.bitmap2, 0, 0, width, height, matrix, true);
            this.bitmap2.recycle();
            this.bitmap2 = createBitmap;
        } else {
            this.ratio4 = (this.width + 0.01f) / width;
        }
        int width2 = this.bitmap.getWidth();
        int height2 = this.bitmap.getHeight();
        if (this.width < width2 || this.height < height2) {
            float min2 = Math.min((this.width + 0.01f) / width2, (this.height + 0.01f) / height2);
            Matrix matrix2 = new Matrix();
            matrix2.postScale(min2, min2);
            Bitmap createBitmap2 = Bitmap.createBitmap(this.bitmap, 0, 0, width2, height2, matrix2, true);
            this.bitmap.recycle();
            this.bitmap = createBitmap2;
        } else {
            this.ratio5 = (this.width + 0.01f) / width2;
        }
        int width3 = (int) (((this.width / 2) - ((this.bitmap2.getWidth() * this.ratio4) / 2.0f)) + getPaddingLeft());
        int width4 = (int) (((this.width / 2) + ((this.bitmap2.getWidth() * this.ratio4) / 2.0f)) - getPaddingRight());
        int width5 = (int) (((this.height / 2) - ((this.bitmap2.getWidth() * this.ratio4) / 2.0f)) + getPaddingTop());
        int width6 = (int) (((this.height / 2) + ((this.bitmap2.getWidth() * this.ratio4) / 2.0f)) - getPaddingBottom());
        this.rectF = new RectF(new Rect(width3, width5, width4, width6));
        if (this.ringDoubleOutsideExtendValue != 0) {
            this.rectF2 = new RectF(new Rect(width3 - this.ringDoubleOutsideExtendValue, width5 - this.ringDoubleOutsideExtendValue, this.ringDoubleOutsideExtendValue + width4, this.ringDoubleOutsideExtendValue + width6));
        }
        if (this.ringDoubleInsideExtendValue != 0) {
            this.rectF3 = new RectF(new Rect(width3 + this.ringDoubleInsideExtendValue, width5 + this.ringDoubleInsideExtendValue, width4 - this.ringDoubleInsideExtendValue, width6 - this.ringDoubleInsideExtendValue));
        }
        this.ratio2 = this.ratio12 / 2.0f;
        this.ratio3 = this.ratio12 / 5.0f;
        this.stateValue14 = (int) (this.ratio12 * 0.5f);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.bitmap != null) {
            this.bitmap.recycle();
            this.bitmap = null;
        }
        if (this.bitmap2 != null) {
            this.bitmap2.recycle();
            this.bitmap2 = null;
        }
        if (this.bitmap3 != null) {
            this.bitmap3.recycle();
            this.bitmap3 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void updateContent(int i) {
        if (i > stateValue9 - 1) {
            i = stateValue9;
        } else if (i < 1) {
            i = 0;
        }
        if (this.stateValue15 != i) {
            this.stateValue15 = i;
            setCurrentValue(i);
            if (this.actionCallback2 != null) {
                this.actionCallback2.handleRadialProgressWidget(this, i);
            }
            invalidate();
        }
    }

    /* renamed from: d */
    private Bitmap getBitmap(int i) {
        try {
            return BitmapFactory.decodeResource(getResources(), i);
        } catch (OutOfMemoryError e) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 4;
            return BitmapFactory.decodeResource(getResources(), i, options);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean checkCondition2(int i, int i2) {
        return Math.pow((double) (i - (this.width / 2)), 2.0d) + Math.pow((double) (i2 - (this.width / 2)), 2.0d) > Math.pow((double) ((int) (this.rectF.width() * 0.5f)), 2.0d);
    }

    /* renamed from: b */
    protected final boolean checkCondition(int i, int i2) {
        return Math.pow((double) (i - (this.width / 2)), 2.0d) + Math.pow((double) (i2 - (this.width / 2)), 2.0d) < Math.pow((double) ((int) (this.rectF.width() * 0.5f)), 2.0d);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.isEnabled6) {
            switch (motionEvent.getAction()) {
                case 0:
                    this.ratio6 = motionEvent.getX();
                    this.ratio7 = motionEvent.getY();
                    if (this.actionCallback != null) {
                        this.actionCallback.performAction3();
                    }
                    if (!checkCondition2((int) this.ratio6, (int) this.ratio7)) {
                        this.stateValue13 = ((int) (this.width * (Math.cos(Math.toRadians(30.0d)) + 1.0d))) / 2;
                        this.stateValue16 = ((int) (this.width * (1.0d - Math.sin(Math.toRadians(30.0d))))) / 2;
                        break;
                    }
                    break;
                case 1:
                    if (this.actionCallback != null) {
                        this.actionCallback.performAction();
                    }
                    this.ratio10 = 0.0f;
                    this.ratio11 = 0.0f;
                    break;
                case 2:
                    if (this.actionCallback != null) {
                        this.actionCallback.performAction2();
                    }
                    int abs = Math.abs(((int) motionEvent.getX()) - ((int) this.ratio6));
                    int abs2 = Math.abs(((int) motionEvent.getY()) - ((int) this.ratio7));
                    if (Math.sqrt((abs * abs) + (abs2 * abs2)) >= 20.0d) {
                        if (this.ratio10 == 0.0f && this.ratio11 == 0.0f) {
                            this.ratio10 = this.ratio6;
                            this.ratio11 = this.ratio7;
                        }
                        this.ratio8 = motionEvent.getX() - this.ratio10;
                        this.ratio9 = motionEvent.getY() - this.ratio11;
                        this.ratio10 = motionEvent.getX();
                        this.ratio11 = motionEvent.getY();
                        if (!checkCondition2((int) this.ratio6, (int) this.ratio7) && checkCondition((int) this.ratio10, (int) this.ratio11)) {
                            int computeValue3 = computeValue3(new Point(this.stateValue13, this.stateValue16), new Point(this.width / 2, this.height / 2), new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
                            if (computeValue3 > this.stateValue19) {
                                if (this.stateValue17 < 15) {
                                    computeValue3 = 0;
                                } else if (this.stateValue17 > 35) {
                                    computeValue3 = this.stateValue19;
                                }
                            }
                            int i = (stateValue9 * computeValue3) / this.stateValue19;
                            if (i > stateValue9) {
                                i = stateValue9;
                            }
                            int i2 = i >= 0 ? i : 0;
                            LogUtils.debug("zz:", "tempValue= " + i2 + "   getCurrentValue= " + this.stateValue17 + "   angle=  " + computeValue3);
                            if (Math.abs(i2 - this.stateValue17) > 50) {
                                if (this.stateValue17 == 0 || this.stateValue17 == stateValue9) {
                                    updateContent(this.stateValue17);
                                    break;
                                } else if (!checkCondition2((int) this.ratio10, (int) this.ratio11)) {
                                    if (this.ratio8 < 0.0f) {
                                        updateContent(getCurrentValue() - (((int) Math.abs(this.ratio8)) % 2));
                                        break;
                                    } else {
                                        updateContent(getCurrentValue() + (((int) Math.abs(this.ratio8)) % 2));
                                        break;
                                    }
                                }
                            } else {
                                updateContent(i2);
                                break;
                            }
                        }
                    }
                    break;
            }
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private int computeValue3(Point point, Point point2, Point point3) {
        Point point4 = new Point(point2.x - point.x, point2.y - point.y);
        Point point5 = new Point(point2.x - point3.x, point2.y - point3.y);
        float atan2 = (float) Math.atan2((point4.x * point5.y) - (point4.y * point5.x), (point4.x * point5.x) + (point4.y * point5.y));
        return ((int) Math.toDegrees((double) atan2)) < 0 ? ((int) Math.toDegrees(atan2)) + 360 : (int) Math.toDegrees(atan2);
    }

    public int getCurrentValue() {
        return this.stateValue17;
    }

    public void setOnRadialViewValueChanged(ActionCallback2 interfaceC2256b) {
        this.actionCallback2 = interfaceC2256b;
    }

    public void setCurrentValue(int i) {
        if (this.stateValue17 != i) {
            this.stateValue17 = i;
            invalidate();
        }
    }

    public static int getMaxValue() {
        return stateValue9;
    }

    /* renamed from: b */
    public static int computeValue2(int i) {
        return Math.min((stateValue9 * i) / 1000, stateValue9);
    }

    /* renamed from: c */
    public static int computeValue(int i) {
        return Math.min((i * 1000) / stateValue9, 1000);
    }

    public void setMaxValue(int i) {
        stateValue9 = i;
    }

    public int getBaseColor() {
        return this.color;
    }

    public void setBaseColor(int i) {
        this.color = i;
    }

    public int getBorderColor() {
        return this.borderColor;
    }

    public void setBorderColor(int i) {
        this.borderColor = i;
    }

    public int getCenterTextColor() {
        return this.stateValue20;
    }

    public void setCenterTextColor(int i) {
        this.stateValue20 = i;
    }

    public int getSecondaryTextColor() {
        return this.stateValue21;
    }

    public void setSecondaryTextColor(int i) {
        this.stateValue21 = i;
    }

    public int getShadowColor() {
        return this.ringShadowColor;
    }

    public void setShadowColor(int i) {
        this.ringShadowColor = i;
    }

    public float getBorderStrokeThickness() {
        return this.borderWidth;
    }

    public void setBorderStrokeThickness(float f) {
        this.borderWidth = f;
    }

    public float getShadowRadius() {
        return this.ratio13;
    }

    public void setShadowRadius(float f) {
        this.ratio13 = f;
    }

    public String getSecondaryText() {
        return this.text2;
    }

    public void setSecondaryText(String str) {
        this.text2 = str;
    }

    public void setShowPercentText(boolean z) {
        this.isEnabled4 = z;
    }

    public float getCenterTextSize() {
        return this.ratio2;
    }

    public void setCenterTextSize(float f) {
        this.ratio2 = f;
    }

    public float getSecondaryTextSize() {
        return this.ratio3;
    }

    public void setSecondaryTextSize(float f) {
        this.ratio3 = f;
    }

    public void setTouchEnabled(boolean z) {
        this.isEnabled6 = z;
    }

    public int getMinChangeValue() {
        return this.stateValue11;
    }

    public void setMinChangeValue(int i) {
        this.stateValue11 = i;
    }

    public int getMaxChangeValue() {
        return this.stateValue12;
    }

    public void setMaxChangeValue(int i) {
        this.stateValue12 = i;
    }

    public void setCircleBackgroundBitmap(Bitmap bitmap) {
        this.bitmap2 = bitmap;
    }

    public void setFontName(String str) {
        this.text = str;
    }

    public void setMotionListener(ActionCallback interfaceC2255a) {
        this.actionCallback = interfaceC2255a;
    }
}
