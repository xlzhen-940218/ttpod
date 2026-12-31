package com.sds.android.ttpod.widget.online;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.sds.android.ttpod.widget.RectangleImageView;

/* loaded from: classes.dex */
public class MovementImage extends RectangleImageView {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private Bitmap bitmap;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private int stateValue3;

    /* renamed from: e */
    private int width;

    /* renamed from: f */
    private int height;

    /* renamed from: g */
    private int stateValue4;

    /* renamed from: h */
    private int stateValue5;

    /* renamed from: i */
    private int stateValue6;

    /* renamed from: j */
    private Direction direction;

    /* renamed from: k */
    private Matrix matrix;

    /* renamed from: l */
    private boolean isEnabled;

    /* renamed from: m */
    private Paint paint;

    /* renamed from: n */
    private Handler handler;

    /* renamed from: com.sds.android.ttpod.widget.online.MovementImage$a */
    /* loaded from: classes.dex */
    private enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }

    /* renamed from: b */
    static /* synthetic */ int computeValue(MovementImage movementImage, int i) {
        int i2 = movementImage.stateValue4 + i;
        movementImage.stateValue4 = i2;
        return i2;
    }

    /* renamed from: com.sds.android.ttpod.widget.online.MovementImage$2 */
    /* loaded from: classes.dex */
    static /* synthetic */ class ItemHolder {

        /* renamed from: a */
        static final /* synthetic */ int[] CONST_INT_ARRAY = new int[Direction.values().length];

        static {
            try {
                CONST_INT_ARRAY[Direction.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                CONST_INT_ARRAY[Direction.UP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                CONST_INT_ARRAY[Direction.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                CONST_INT_ARRAY[Direction.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public void setMoveSpeed(int i) {
        this.stateValue = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int computeValue2(int i, int i2) {
        if (i2 <= 0) {
            return 0;
        }
        if (this.stateValue + i >= i2) {
            return i2 - i;
        }
        return this.stateValue;
    }

    public MovementImage(Context context) {
        this(context, null);
    }

    public MovementImage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MovementImage(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue = 3;
        this.stateValue4 = 0;
        this.direction = Direction.UP;
        this.handler = new Handler() { // from class: com.sds.android.ttpod.widget.online.MovementImage.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i2;
                int i3;
                switch (ItemHolder.CONST_INT_ARRAY[MovementImage.this.direction.ordinal()]) {
                    case 1:
                        i3 = MovementImage.this.computeValue2(MovementImage.this.stateValue4, MovementImage.this.stateValue5);
                        if (MovementImage.this.stateValue4 >= MovementImage.this.stateValue5) {
                            MovementImage.this.direction = Direction.RIGHT;
                            MovementImage.this.stateValue4 = 0;
                        }
                        MovementImage.computeValue(MovementImage.this, i3);
                        i2 = 0;
                        break;
                    case 2:
                        int computeValue2 = MovementImage.this.computeValue2(MovementImage.this.stateValue4, MovementImage.this.stateValue5);
                        if (MovementImage.this.stateValue4 >= MovementImage.this.stateValue5) {
                            MovementImage.this.direction = Direction.LEFT;
                            MovementImage.this.stateValue4 = 0;
                        }
                        MovementImage.computeValue(MovementImage.this, computeValue2);
                        i3 = -computeValue2;
                        i2 = 0;
                        break;
                    case 3:
                        int m1210b2 = MovementImage.this.computeValue2(MovementImage.this.stateValue4, MovementImage.this.stateValue6);
                        if (MovementImage.this.stateValue4 >= MovementImage.this.stateValue6) {
                            MovementImage.this.direction = Direction.DOWN;
                            MovementImage.this.stateValue4 = 0;
                        }
                        MovementImage.computeValue(MovementImage.this, m1210b2);
                        i2 = -m1210b2;
                        i3 = 0;
                        break;
                    case 4:
                        int m1210b3 = MovementImage.this.computeValue2(MovementImage.this.stateValue4, MovementImage.this.stateValue6);
                        if (MovementImage.this.stateValue4 >= MovementImage.this.stateValue6) {
                            MovementImage.this.direction = Direction.UP;
                            MovementImage.this.stateValue4 = 0;
                        }
                        MovementImage.computeValue(MovementImage.this, m1210b3);
                        i2 = m1210b3;
                        i3 = 0;
                        break;
                    default:
                        i3 = 0;
                        i2 = 0;
                        break;
                }
                MovementImage.this.matrix.postTranslate(i2, i3);
                MovementImage.this.invalidate();
                MovementImage.this.handler.sendEmptyMessageDelayed(0, 50L);
            }
        };
        this.matrix = new Matrix();
        this.paint = new Paint();
    }

    @Override // android.widget.ImageView
    public void setAlpha(int i) {
        this.paint.setAlpha(i);
    }

    public void setMoveMentBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
        if (bitmap != null) {
            this.width = bitmap.getWidth();
            this.height = bitmap.getHeight();
        }
    }

    /* renamed from: a */
    public void updateContent(int i, int i2) {
        this.stateValue2 = i;
        this.stateValue3 = i2;
        this.stateValue5 = this.height > i2 ? this.height - i2 : 0;
        this.stateValue6 = this.width > i ? this.width - i : 0;
        if (i > this.width && this.width > 0) {
            float f = i / this.width;
            this.matrix.setScale(f, f);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.bitmap != null) {
            canvas.drawBitmap(this.bitmap, this.matrix, this.paint);
        }
    }

    /* renamed from: c */
    private boolean checkCondition() {
        return this.stateValue2 < this.width || this.stateValue3 < this.height;
    }

    /* renamed from: a */
    public void performAction2() {
        if (checkCondition() && !this.isEnabled) {
            this.isEnabled = true;
            this.handler.sendEmptyMessage(0);
        }
    }

    /* renamed from: b */
    public void performAction() {
        if (this.isEnabled) {
            this.isEnabled = false;
            this.handler.removeMessages(0);
        }
    }
}
