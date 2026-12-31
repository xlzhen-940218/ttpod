package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;

/* loaded from: classes.dex */
public class RotateButton extends View {

    /* renamed from: a */
    static final /* synthetic */ boolean CONST_ENABLED;

    /* renamed from: l */
    private static final double[] CONST_DOUBLE_ARRAY;

    /* renamed from: m */
    private static final float[] CONST_FLOAT_ARRAY;

    /* renamed from: b */
    private Bitmap bitmap;

    /* renamed from: c */
    private Bitmap bitmap2;

    /* renamed from: d */
    private Bitmap bitmap3;

    /* renamed from: e */
    private Bitmap bitmap4;

    /* renamed from: f */
    private Bitmap bitmap5;

    /* renamed from: g */
    private Bitmap bitmap6;

    /* renamed from: h */
    private Bitmap bitmap7;

    /* renamed from: i */
    private Bitmap bitmap8;

    /* renamed from: j */
    private Bitmap bitmap9;

    /* renamed from: k */
    private Paint paint;

    /* renamed from: n */
    private Point[] pointArray;

    /* renamed from: o */
    private int stateValue;

    /* renamed from: p */
    private ActionCallback actionCallback;

    /* renamed from: q */
    private float ratio;

    /* renamed from: r */
    private boolean isEnabled;

    /* renamed from: s */
    private Point point;

    /* renamed from: t */
    private String text;

    /* renamed from: u */
    private String text2;

    /* renamed from: v */
    private float ratio2;

    /* renamed from: w */
    private boolean isEnabled2;

    /* renamed from: x */
    private Bitmap bitmap10;

    /* renamed from: y */
    private int stateValue2;

    /* renamed from: com.sds.android.ttpod.widget.audioeffect.RotateButton$b */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleRotateButton(RotateButton rotateButton, int i, int i2);
    }

    static {
        CONST_ENABLED = !RotateButton.class.desiredAssertionStatus();
        CONST_DOUBLE_ARRAY = new double[]{225.0d, 198.0d, 171.0d, 144.0d, 117.0d, 90.0d, 63.0d, 36.0d, 9.0d, 342.0d, 315.0d, 288.0d, 261.0d, 234.0d, 207.0d};
        CONST_FLOAT_ARRAY = new float[]{225.0f, 252.0f, 279.0f, 306.0f, 333.0f, 360.0f, 27.0f, 54.0f, 81.0f, 108.0f, 135.0f};
    }

    public void setLeftText(String str) {
        this.text = str;
    }

    public void setRightText(String str) {
        this.text2 = str;
    }

    public void setOnRotateChangeListener(ActionCallback interfaceC2261b) {
        this.actionCallback = interfaceC2261b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent(int i, int i2) {
        float computeValue2 = ItemHolder.computeValue2(new Point(i, i2));
        if (computeValue2 <= CONST_FLOAT_ARRAY[CONST_FLOAT_ARRAY.length - 1] || computeValue2 >= 210.0f) {
            this.ratio = computeValue2;
        }
    }

    /* renamed from: a */
    public void handleBitmap3(Bitmap bitmap, Bitmap bitmap2) {
        this.bitmap = bitmap;
        this.bitmap2 = bitmap2;
        invalidate();
    }

    /* renamed from: b */
    public void handleBitmap2(Bitmap bitmap, Bitmap bitmap2) {
        this.bitmap3 = bitmap;
        this.bitmap4 = bitmap2;
        if (this.bitmap3 != null) {
            handleRatio(Math.min(this.bitmap3.getWidth() / 2, this.bitmap3.getHeight() / 2) - (this.stateValue2 * this.ratio2));
        }
        invalidate();
    }

    public void setHalfReference(Bitmap bitmap) {
        this.bitmap10 = bitmap;
    }

    /* renamed from: c */
    public void handleBitmap(Bitmap bitmap, Bitmap bitmap2) {
        this.bitmap5 = bitmap;
        this.bitmap6 = bitmap2;
        invalidate();
    }

    public void setLeftRightBalance(boolean z) {
        this.isEnabled2 = z;
    }

    public int getNumberOfCalibration() {
        return 11;
    }

    public void setCalibration(int i) {
        if (!CONST_ENABLED && CONST_FLOAT_ARRAY.length != 11) {
            throw new AssertionError();
        }
        if (i >= 0 && i < 11) {
            this.ratio = CONST_FLOAT_ARRAY[i];
            this.stateValue = i;
            postInvalidate();
        }
    }

    public RotateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.bitmap = null;
        this.bitmap2 = null;
        this.bitmap3 = null;
        this.bitmap4 = null;
        this.bitmap5 = null;
        this.bitmap6 = null;
        this.bitmap7 = null;
        this.bitmap8 = null;
        this.bitmap9 = null;
        this.paint = null;
        this.pointArray = new Point[14];
        this.stateValue = 5;
        this.actionCallback = null;
        this.ratio = 360.0f;
        this.isEnabled = false;
        this.point = new Point();
        this.text = null;
        this.text2 = null;
        this.ratio2 = getResources().getDisplayMetrics().density;
        this.bitmap10 = null;
        setOnTouchListener(new View.OnTouchListener() { // from class: com.sds.android.ttpod.widget.audioeffect.RotateButton.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        ViewParent parent = RotateButton.this.getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        RotateButton.this.isEnabled = true;
                        RotateButton.this.postInvalidate();
                        ((Vibrator) RotateButton.this.getContext().getSystemService("vibrator")).vibrate(50L);
                        break;
                    case 1:
                        if (RotateButton.this.actionCallback != null) {
                            RotateButton.this.actionCallback.handleRotateButton(RotateButton.this, RotateButton.this.stateValue, 10);
                        }
                        RotateButton.this.isEnabled = false;
                        RotateButton.this.postInvalidate();
                        RotateButton.this.setCalibration(RotateButton.this.stateValue);
                        break;
                    case 2:
                        RotateButton.this.updateContent((int) (motionEvent.getX() - RotateButton.this.point.x), (int) (-(motionEvent.getY() - RotateButton.this.point.y)));
                        RotateButton.this.stateValue = RotateButton.this.computeValue3();
                        RotateButton.this.postInvalidate();
                        RotateButton.this.setCalibration(RotateButton.this.stateValue);
                        break;
                    case 3:
                        RotateButton.this.isEnabled = false;
                        RotateButton.this.postInvalidate();
                        RotateButton.this.setCalibration(RotateButton.this.stateValue);
                        break;
                }
                return true;
            }
        });
        setLongClickable(true);
        BitmapUtils c1780b = new BitmapUtils();
        c1780b.setNewSDK(false);
        Resources resources = getResources();
        handleBitmap2(c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_normal), c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_pressed));
        handleBitmap3(c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_indicator_normal), c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_indicator_pressed));
        handleBitmap(c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_graduation_normal), c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_graduation_pressed));
        this.text = "-";
        this.text2 = "+";
        this.stateValue2 = 2;
        this.bitmap7 = c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_up);
        this.bitmap8 = c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_down);
        this.bitmap9 = c1780b.decodeResource(resources, R.drawable.img_background_effect_rotatebutton_ring);
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setStrokeWidth(4.0f);
        this.paint.setColor(Color.parseColor("#1f2223"));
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
        if (this.bitmap3 != null) {
            handleRatio(Math.min(this.bitmap3.getWidth() / 2, this.bitmap3.getHeight() / 2) - (this.stateValue2 * this.ratio2));
        }
    }

    public void setRadiusOffset(int i) {
        this.stateValue2 = i;
    }

    /* renamed from: a */
    private void handleCanvas5(Canvas canvas) {
        if (this.bitmap3 != null && this.bitmap4 != null) {
            canvas.save();
            if (this.isEnabled) {
                canvas.drawBitmap(this.bitmap4, this.point.x - (this.bitmap4.getWidth() / 2), this.point.y - (this.bitmap4.getHeight() / 2), (Paint) null);
            } else {
                canvas.drawBitmap(this.bitmap3, this.point.x - (this.bitmap3.getWidth() / 2), this.point.y - (this.bitmap3.getHeight() / 2), (Paint) null);
            }
            canvas.restore();
        }
    }

    /* renamed from: b */
    private void handleCanvas4(Canvas canvas) {
        if (this.bitmap9 != null) {
            canvas.save();
            int width = this.point.x - (this.bitmap9.getWidth() / 2);
            int height = this.point.y - (this.bitmap9.getHeight() / 2);
            canvas.drawBitmap(this.bitmap9, width, height, (Paint) null);
            canvas.drawArc(new RectF(width - 2, height - 2, width + this.bitmap9.getWidth() + 4, height + this.bitmap9.getHeight() + 4), 30.0f, (this.stateValue * 24) - 240, true, this.paint);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int computeValue3() {
        int i = 0;
        while (true) {
            if (i >= 14) {
                i = 0;
                break;
            } else if (Math.abs(this.ratio - (360.0d - CONST_DOUBLE_ARRAY[i])) < 13.5d || 360.0d - Math.abs(this.ratio - (360.0d - CONST_DOUBLE_ARRAY[i])) < 13.5d) {
                break;
            } else {
                i++;
            }
        }
        if (i == 0) {
            return 10;
        }
        int i2 = i - 3;
        if (i2 >= 0) {
            return i2;
        }
        return 0;
    }

    /* renamed from: c */
    private void handleCanvas3(Canvas canvas) {
        if (this.bitmap10 != null) {
            canvas.save();
            canvas.drawBitmap(this.bitmap10, this.point.x - (this.bitmap10.getWidth() / 2), 0, (Paint) null);
            canvas.restore();
        }
    }

    /* renamed from: d */
    private void handleCanvas2(Canvas canvas) {
        if (this.bitmap != null && this.bitmap2 != null) {
            canvas.save();
            canvas.rotate(this.ratio, this.point.x, this.point.y);
            Bitmap bitmap = this.isEnabled ? this.bitmap2 : this.bitmap;
            int width = this.point.x - ((bitmap.getWidth() + 1) / 2);
            int height = this.point.y - ((bitmap.getHeight() + 1) / 2);
            Paint paint = new Paint();
            paint.setFilterBitmap(true);
            canvas.drawBitmap(bitmap, width, height, paint);
            canvas.restore();
        }
    }

    /* renamed from: e */
    private void handleCanvas(Canvas canvas) {
        if (this.bitmap7 != null || this.bitmap8 != null) {
            canvas.save();
            float left = getLeft();
            float bottom = (getBottom() - this.bitmap8.getHeight()) - (10.0f * this.ratio2);
            canvas.drawBitmap(this.bitmap8, left, bottom, (Paint) null);
            canvas.drawBitmap(this.bitmap7, (getWidth() - this.bitmap7.getWidth()) - left, bottom, (Paint) null);
            canvas.restore();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        handleCanvas4(canvas);
        handleCanvas5(canvas);
        handleCanvas3(canvas);
        handleCanvas2(canvas);
        handleCanvas(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.audioeffect.RotateButton$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.sds.android.ttpod.widget.audioeffect.RotateButton$a$a */
        /* loaded from: classes.dex */
        public enum StateType {
            QUAD_NONE,
            QUAD_ONE,
            QUAD_TWO,
            QUAD_THREE,
            QUAD_FOUR
        }

        /* renamed from: a */
        public static StateType getStateType(Point point) {
            if (point.x == 0 || point.y == 0) {
                return StateType.QUAD_NONE;
            }
            if (point.x > 0) {
                if (point.y > 0) {
                    return StateType.QUAD_ONE;
                }
                return StateType.QUAD_TWO;
            } else if (point.y < 0) {
                return StateType.QUAD_THREE;
            } else {
                return StateType.QUAD_FOUR;
            }
        }

        /* renamed from: b */
        public static int computeValue2(Point point) {
            return (int) (computeValue(point) * 57.295780490442965d);
        }

        /* renamed from: c */
        private static double computeValue(Point point) {
            if (point.x == 0 && point.y == 0) {
                return 0.0d;
            }
            double asin = Math.asin(point.x / Math.sqrt((point.x * point.x) + (point.y * point.y)));
            switch (getStateType(point)) {
                case QUAD_ONE:
                    return asin;
                case QUAD_TWO:
                    return 3.1415926d - asin;
                case QUAD_THREE:
                    return 3.1415926d - asin;
                case QUAD_FOUR:
                    return asin + 6.2831852d;
                default:
                    if (point.x == 0 && point.y == 0) {
                        return 0.0d;
                    }
                    if (point.x == 0) {
                        return point.y > 0 ? 0.0d : 3.1415926d;
                    } else if (point.y == 0) {
                        if (point.x > 0) {
                            return 1.5707963d;
                        }
                        return 4.71238899230957d;
                    } else {
                        return asin;
                    }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.bitmap3 != null) {
            size = this.bitmap3.getWidth();
            size2 = this.bitmap3.getHeight();
        }
        setMeasuredDimension((int) (size + (this.ratio2 * 20.0f)), (int) (size2 + (this.ratio2 * 20.0f)));
    }
}
