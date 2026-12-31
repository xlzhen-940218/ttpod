package com.sds.android.ttpod.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.sds.android.sdk.lib.util.BitmapUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.fragment.apshare.ApShareReceiveFragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class CropImageView extends View {

    /* renamed from: n */
    private static final int alpha100 = Color.argb(100, 0, 0, 0);

    /* renamed from: a */
    private Uri uri;

    /* renamed from: b */
    private Bitmap bitmap;

    /* renamed from: c */
    private Paint paint;

    /* renamed from: d */
    private Paint paint2;

    /* renamed from: e */
    private Paint paint3;

    /* renamed from: f */
    private RectF rectF;

    /* renamed from: g */
    private RectF rectF2;

    /* renamed from: h */
    private RectF imageSizeRectF;

    /* renamed from: i */
    private RectF rectF3;

    /* renamed from: j */
    private RectF rectF4;

    /* renamed from: k */
    private Matrix matrix;

    /* renamed from: l */
    private int stateValue;

    /* renamed from: m */
    private int stateValue2;

    /* renamed from: o */
    private float ratio;

    /* renamed from: p */
    private float ratio2;

    /* renamed from: q */
    private float ratio3;

    /* renamed from: r */
    private int stateValue3;

    /* renamed from: s */
    private float ratio4;

    /* renamed from: t */
    private PointF pointF;

    /* renamed from: u */
    private PointF pointF2;

    /* renamed from: v */
    private PointF pointF3;

    /* renamed from: w */
    private float[] floatArray;

    public CropImageView(Context context) {
        super(context);
        this.paint = new Paint();
        this.paint2 = new Paint();
        this.paint3 = new Paint();
        this.rectF = new RectF();
        this.rectF2 = new RectF();
        this.imageSizeRectF = new RectF();
        this.rectF3 = new RectF();
        this.rectF4 = new RectF();
        this.matrix = new Matrix();
        this.stateValue = 4;
        this.stateValue2 = 4;
        this.stateValue3 = 0;
        this.pointF = new PointF();
        this.pointF2 = new PointF();
        this.pointF3 = new PointF();
        this.floatArray = new float[9];
        handleContext(context);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paint = new Paint();
        this.paint2 = new Paint();
        this.paint3 = new Paint();
        this.rectF = new RectF();
        this.rectF2 = new RectF();
        this.imageSizeRectF = new RectF();
        this.rectF3 = new RectF();
        this.rectF4 = new RectF();
        this.matrix = new Matrix();
        this.stateValue = 4;
        this.stateValue2 = 4;
        this.stateValue3 = 0;
        this.pointF = new PointF();
        this.pointF2 = new PointF();
        this.pointF3 = new PointF();
        this.floatArray = new float[9];
        handleContext(context);
    }

    /* renamed from: a */
    public void updateContent(int i, int i2) {
        if (i <= 0) {
            i = 4;
        }
        this.stateValue = i;
        if (i2 <= 0) {
            i2 = 4;
        }
        this.stateValue2 = i2;
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        this.paint2.setColor(-1);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float applyDimension = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 2.0f, displayMetrics);
        this.ratio = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8.0f, displayMetrics);
        this.ratio2 = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 30.0f, displayMetrics);
        this.ratio3 = this.ratio2 * 4.0f;
        this.paint2.setStrokeWidth(applyDimension);
        this.paint2.setStyle(Paint.Style.STROKE);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(alpha100);
        this.paint3.setColor(-16711936);
        this.paint3.setStyle(Paint.Style.FILL);
        this.paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LogUtils.debug("CropImageView", "onSizeChanged onBitmapDecodeComplete w=" + i + " h=" + i2);
        this.imageSizeRectF.set(0.0f, 0.0f, i, i2);
        this.rectF3.set(this.imageSizeRectF);
        this.rectF3.inset(this.ratio, this.ratio);
        performAction3();
    }

    public void setImageURI(Uri uri) {
        this.uri = uri;
        performAction3();
    }

    /* renamed from: b */
    private Bitmap getBitmap(String str) throws Exception {
        Bitmap m8435b = BitmapUtils.decodeSampledBitmap(str, (int) this.imageSizeRectF.width(), (int) this.imageSizeRectF.height());
        if (new ExifInterface(str).getAttributeInt("Orientation", 0) == 6) {
            this.matrix.reset();
            this.matrix.postRotate(90.0f);
            Bitmap createBitmap = Bitmap.createBitmap(m8435b, 0, 0, m8435b.getWidth(), m8435b.getHeight(), this.matrix, true);
            m8435b.recycle();
            LogUtils.debug("CropImageView", "getSDcardPic Rotate_90 bitmap=%b bitmapRotated=%b", Boolean.valueOf(m8435b.isRecycled()), Boolean.valueOf(createBitmap.isRecycled()));
            return createBitmap;
        }
        return m8435b;
    }

    private Bitmap getContentPic() throws Exception {
        File tmpFile = new File(getContext().getCacheDir(), "crop_src_" + System.currentTimeMillis() + ".jpg");
        try (java.io.InputStream is = getContext().getContentResolver().openInputStream(this.uri);
             java.io.FileOutputStream fos = new java.io.FileOutputStream(tmpFile)) {
            if (is == null) {
                return null;
            }
            byte[] buf = new byte[8192];
            int n;
            while ((n = is.read(buf)) > 0) {
                fos.write(buf, 0, n);
            }
            fos.flush();
        }
        try {
            return getBitmap(tmpFile.getAbsolutePath());
        } finally {
            tmpFile.delete();
        }
    }

    /* renamed from: a */
    private void performAction3() {
        Bitmap bitmap;
        if (this.imageSizeRectF.width() > 0.0f && this.imageSizeRectF.height() > 0.0f && this.uri != null) {
            if (this.bitmap != null && !this.bitmap.isRecycled()) {
                this.bitmap.recycle();
                this.bitmap = null;
                LogUtils.error("CropImageView", "showNewImage recycle old image");
            }
            try {
                if (this.uri.getScheme().equals("content")) {
                    bitmap = getContentPic();
                } else {
                    bitmap = getBitmap(this.uri.getPath());
                }
            } catch (Exception e) {
                LogUtils.error("CropImageView", "show NewImage Exception e=" + e.toString());
                bitmap = null;
            } catch (OutOfMemoryError e2) {
                LogUtils.error("CropImageView", "show NewImage OutOfMemoryError: " + e2.toString());
                bitmap = null;
            }
            showActionPopup(bitmap, 0, null);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.bitmap != null) {
            try {
                canvas.drawBitmap(this.bitmap, this.matrix, null);
            }catch (Exception ex){
                ex.printStackTrace();
            }

            canvas.save();
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                canvas.clipOutRect(this.rectF4);
            } else {
                canvas.clipRect(this.rectF4, Region.Op.DIFFERENCE);
            }
            canvas.drawRect(this.imageSizeRectF, this.paint);
            canvas.restore();
            canvas.drawRect(this.rectF4, this.paint2);
        }
    }

    /* renamed from: a */
    private void showActionPopup(Bitmap bitmap, int i, Context context) {
        float f;
        this.bitmap = bitmap;
        if (bitmap == null) {
            PopupsUtils.updateContent((int) R.string.userinfo_can_not_open_image);
        } else {
            this.rectF.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            this.rectF2.set(this.rectF);
            float width = (this.rectF3.width() / 4.0f) * 3.0f;
            float height = (this.rectF3.height() / 4.0f) * 3.0f;
            if (this.stateValue2 >= this.stateValue) {
                f = (this.stateValue * height) / this.stateValue2;
                if (f > this.rectF3.width()) {
                    height = (this.stateValue2 * width) / this.stateValue;
                    f = width;
                }
            } else {
                float f2 = (this.stateValue2 * width) / this.stateValue;
                if (f2 > this.rectF3.height()) {
                    f = (this.stateValue * height) / this.stateValue2;
                } else {
                    height = f2;
                    f = width;
                }
            }
            float width2 = (this.imageSizeRectF.width() - f) / 2.0f;
            float height2 = (this.imageSizeRectF.height() - height) / 2.0f;
            this.rectF4.set(width2, height2, f + width2, height + height2);
            LogUtils.info("CropImageView", "onBitmapDecodeComplete view(" + this.imageSizeRectF.width() + ", " + this.imageSizeRectF.height() + ") bitamap(" + bitmap.getWidth() + ", " + bitmap.getHeight() + ") chooseFrame=" + this.rectF4.toString() + " outPutWidth=" + this.stateValue + " outputHeight=" + this.stateValue2);
            this.matrix.reset();
            if (this.rectF.width() > this.imageSizeRectF.width() && this.rectF.height() > this.imageSizeRectF.height()) {
                this.matrix.setRectToRect(this.rectF, this.imageSizeRectF, Matrix.ScaleToFit.CENTER);
                performAction2();
            }
            if (this.rectF2.width() < this.rectF4.width() || this.rectF2.height() < this.rectF4.height()) {
                float max = Math.max(this.rectF4.width() / this.rectF2.width(), this.rectF4.height() / this.rectF2.height());
                this.matrix.postScale(max, max);
                performAction2();
            }
            this.matrix.postTranslate(((this.imageSizeRectF.width() - this.rectF2.width()) / 2.0f) - this.rectF2.left, ((this.imageSizeRectF.height() - this.rectF2.height()) / 2.0f) - this.rectF2.top);
            performAction2();
        }
        invalidate();
    }

    /* renamed from: b */
    private void performAction2() {
        this.matrix.getValues(this.floatArray);
        this.rectF2.left = this.floatArray[2];
        this.rectF2.top = this.floatArray[5];
        this.rectF2.right = this.rectF2.left + (this.rectF.width() * this.floatArray[0]);
        this.rectF2.bottom = this.rectF2.top + (this.rectF.height() * this.floatArray[4]);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.bitmap == null) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.stateValue3 = 1;
                this.pointF.set(rawX, rawY);
                this.pointF2.set(this.pointF);
                break;
            case 1:
            case 6:
                this.stateValue3 = 0;
                break;
            case 2:
                if (this.stateValue3 == 1) {
                    handleRatio(rawX - this.pointF2.x, rawY - this.pointF2.y);
                    this.pointF2.set(rawX, rawY);
                    invalidate();
                    performAction2();
                    break;
                } else if (this.stateValue3 == 2) {
                    handleRatio3(rawX - this.pointF2.x, rawY - this.pointF2.y);
                    this.pointF2.set(rawX, rawY);
                    invalidate();
                    break;
                } else if (this.stateValue3 == 3) {
                    float computeValue4 = computeValue4(motionEvent);
                    if (computeValue4 > 10.0f && checkCondition(computeValue4)) {
                        performAction2();
                        performAction();
                        invalidate();
                        break;
                    }
                } else if (this.stateValue3 >= 101 && this.stateValue3 <= 108) {
                    handleRatio2(rawX - this.pointF2.x, rawY - this.pointF2.y);
                    this.pointF2.set(rawX, rawY);
                    invalidate();
                    break;
                }
                break;
            case 5:
                this.ratio4 = computeValue4(motionEvent);
                this.stateValue3 = 3;
                this.pointF3.set(this.rectF4.centerX(), this.rectF4.centerY());
                break;
        }
        return true;
    }

    /* renamed from: c */
    private void performAction() {
        if (this.rectF2.left > this.rectF4.left) {
            this.matrix.postTranslate(this.rectF4.left - this.rectF2.left, 0.0f);
        } else if (this.rectF2.right < this.rectF4.right) {
            this.matrix.postTranslate(this.rectF4.right - this.rectF2.right, 0.0f);
        }
        if (this.rectF2.top > this.rectF4.top) {
            this.matrix.postTranslate(0.0f, this.rectF4.top - this.rectF2.top);
        } else if (this.rectF2.bottom < this.rectF4.bottom) {
            this.matrix.postTranslate(0.0f, this.rectF4.bottom - this.rectF2.bottom);
        }
        performAction2();
    }

    /* renamed from: a */
    private void handleRatio3(float f, float f2) {
        if (this.rectF4.left + f < this.rectF3.left) {
            f = this.rectF3.left - this.rectF4.left;
        } else if (this.rectF4.right + f > this.rectF3.right) {
            f = this.rectF3.right - this.rectF4.right;
        }
        if (this.rectF4.top + f2 < this.rectF3.top) {
            f2 = this.rectF3.top - this.rectF4.top;
        } else if (this.rectF4.bottom + f2 > this.rectF3.bottom) {
            f2 = this.rectF3.bottom - this.rectF4.bottom;
        }
        this.rectF4.offset(f, f2);
    }

    /* renamed from: a */
    private float computeValue5(float f) {
        float f2 = this.rectF4.left + f;
        if (f2 < this.rectF3.left) {
            return this.rectF3.left - this.rectF4.left;
        }
        if (this.rectF4.right - f2 < this.ratio3) {
            return (this.rectF4.right - this.ratio3) - this.rectF4.left;
        }
        return f;
    }

    /* renamed from: b */
    private float computeValue3(float f) {
        float f2 = this.rectF4.top + f;
        if (f2 < this.rectF3.top) {
            return this.rectF3.top - this.rectF4.top;
        }
        if (this.rectF4.bottom - f2 < this.ratio3) {
            return (this.rectF4.bottom - this.ratio3) - this.rectF4.top;
        }
        return f;
    }

    /* renamed from: c */
    private float computeValue2(float f) {
        float f2 = this.rectF4.right + f;
        if (f2 > this.rectF3.right) {
            return this.rectF3.right - this.rectF4.right;
        }
        if (f2 - this.rectF4.left < this.ratio3) {
            return (this.rectF4.left + this.ratio3) - this.rectF4.right;
        }
        return f;
    }

    /* renamed from: d */
    private float computeValue(float f) {
        float f2 = this.rectF4.bottom + f;
        if (f2 > this.rectF3.bottom) {
            return this.rectF3.bottom - this.rectF4.bottom;
        }
        if (f2 - this.rectF4.top < this.ratio3) {
            return (this.rectF4.top + this.ratio3) - this.rectF4.bottom;
        }
        return f;
    }

    /* renamed from: b */
    private void handleRatio2(float f, float f2) {
        switch (this.stateValue3) {
            case ApShareReceiveFragment.WHAT_GET_SHARED_LIST_COMPLETE /* 101 */:
                this.rectF4.left += computeValue5(f);
                break;
            case ApShareReceiveFragment.WHAT_DOWNLOAD_CANCELED /* 102 */:
                this.rectF4.left += computeValue5(f);
                this.rectF4.top += computeValue3(f2);
                break;
            case 103:
                this.rectF4.top += computeValue3(f2);
                break;
            case 104:
                this.rectF4.right += computeValue2(f);
                this.rectF4.top += computeValue3(f2);
                break;
            case 105:
                this.rectF4.right += computeValue2(f);
                break;
            case 106:
                this.rectF4.right += computeValue2(f);
                this.rectF4.bottom += computeValue(f2);
                break;
            case 107:
                this.rectF4.bottom += computeValue(f2);
                break;
            case 108:
                this.rectF4.left += computeValue5(f);
                this.rectF4.bottom += computeValue(f2);
                break;
        }
        this.rectF4.intersect(this.rectF3);
    }

    /* renamed from: c */
    private void handleRatio(float f, float f2) {
        float f3 = (f <= 0.0f || this.rectF2.left + f < this.rectF4.left) ? f : this.rectF4.left - this.rectF2.left;
        float f4 = (f3 >= 0.0f || this.rectF2.right + f3 > this.rectF4.right) ? f3 : this.rectF4.right - this.rectF2.right;
        float f5 = (f2 <= 0.0f || this.rectF2.top + f2 < this.rectF4.top) ? f2 : this.rectF4.top - this.rectF2.top;
        if (f5 < 0.0f && this.rectF2.bottom + f5 <= this.rectF4.bottom) {
            f5 = this.rectF4.bottom - this.rectF2.bottom;
        }
        this.matrix.postTranslate(f4, f5);
    }

    /* renamed from: e */
    private boolean checkCondition(float f) {
        float f2;
        boolean z = true;
        boolean z2 = false;
        float f3 = f / this.ratio4;
        if (f > this.ratio4) {
            if (this.rectF2.width() < (((int) this.rectF.width()) << 2) || this.rectF2.width() < this.rectF4.width() || this.rectF2.height() < this.rectF4.height()) {
                z2 = true;
            }
            z = z2;
            f2 = f3;
        } else if (this.rectF2.width() <= this.rectF4.width() || this.rectF2.height() <= this.rectF4.height()) {
            z = false;
            f2 = f3;
        } else {
            f2 = (this.rectF2.width() * f3 < this.rectF4.width() || this.rectF2.height() * f3 < this.rectF4.height()) ? Math.max(this.rectF4.width() / this.rectF2.width(), this.rectF4.height() / this.rectF2.height()) : f3;
        }
        if (z) {
            this.matrix.postScale(f2, f2, this.pointF3.x, this.pointF3.y);
            this.ratio4 = f;
        }
        return z;
    }

    /* renamed from: a */
    private float computeValue4(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x022f: MOVE  (r7 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:83:0x022f */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0230: MOVE  (r8 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:83:0x022f */
    /* renamed from: a */
    public boolean checkCondition2(String str) {
        Bitmap bitmap = null;
        FileOutputStream fileOutputStream = null;
        Bitmap bitmap2;
        FileOutputStream fileOutputStream2 = null;
        if (this.bitmap == null || this.bitmap.isRecycled()) {
            return false;
        }
        FileOutputStream fileOutputStream3 = null;
        Bitmap bitmap3 = null;
        Throwable e;
        Throwable th;
        long m8398n = FileUtils.getLastModified(str);
        try {
            try {
                try {
                    float f = (this.rectF4.left - this.rectF2.left) / this.floatArray[0];
                    float f2 = (this.rectF4.top - this.rectF2.top) / this.floatArray[4];
                    float width = (this.bitmap.getWidth() * this.rectF4.width()) / this.rectF2.width();
                    float height = (this.bitmap.getHeight() * this.rectF4.height()) / this.rectF2.height();
                    LogUtils.debug("CropImageView", "saveImage (%.2f %.2f, %.2f %.2f) %.2f recycyle=%b path=%s", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(width), Float.valueOf(height), Float.valueOf(this.floatArray[0]), Boolean.valueOf(this.bitmap.isRecycled()), str);
                    Matrix matrix = null;
                    if (width > this.stateValue) {
                        float f3 = this.stateValue / width;
                        matrix = new Matrix();
                        matrix.setScale(f3, f3);
                    }
                    bitmap2 = Bitmap.createBitmap(this.bitmap, Math.round(f), Math.round(f2), Math.round(width), Math.round(height), matrix, matrix != null);
                    try {
                        fileOutputStream2 = new FileOutputStream(str);
                    } catch (IOException e1) {
                        e = e1;
                        bitmap3 = bitmap2;
                    } catch (Exception e2) {
                        e = e2;
                        bitmap3 = bitmap2;
                    } catch (OutOfMemoryError e3) {
                        e = e3;
                        fileOutputStream2 = null;
                    } catch (Throwable th1) {
                        th = th1;
                        bitmap3 = bitmap2;
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                            if (m8398n > 0) {
                                new File(str).setLastModified(1000 + m8398n);
                            }
                        }
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        this.bitmap.recycle();
                        throw th;
                    }
                    try {
                        LogUtils.info("CropImageView", "compressSuccess %b %d %d", Boolean.valueOf(bitmap2.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream2)), Integer.valueOf(bitmap2.getWidth()), Integer.valueOf(bitmap2.getHeight()));
                        fileOutputStream2.flush();
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                            if (m8398n > 0) {
                                new File(str).setLastModified(1000 + m8398n);
                            }
                        }
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.bitmap.recycle();
                        return true;
                    } catch (IOException e6) {
                        e = e6;
                        bitmap3 = bitmap2;
                        fileOutputStream3 = fileOutputStream2;
                        LogUtils.error("CropImageView", "saveImage IOException " + e.toString());
                        e.printStackTrace();
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                            if (m8398n > 0) {
                                new File(str).setLastModified(1000 + m8398n);
                            }
                        }
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        this.bitmap.recycle();
                        return false;
                    } catch (Exception e8) {
                        e = e8;
                        bitmap3 = bitmap2;
                        fileOutputStream3 = fileOutputStream2;
                        LogUtils.error("CropImageView", "saveImage Exception " + e.toString());
                        e.printStackTrace();
                        if (fileOutputStream3 != null) {
                            try {
                                fileOutputStream3.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                            if (m8398n > 0) {
                                new File(str).setLastModified(1000 + m8398n);
                            }
                        }
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                        }
                        this.bitmap.recycle();
                        return false;
                    } catch (OutOfMemoryError e10) {
                        e = e10;
                        LogUtils.error("CropImageView", "saveImage OutOfMemoryError:" + e.toString());
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            if (m8398n > 0) {
                                new File(str).setLastModified(1000 + m8398n);
                            }
                        }
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.bitmap.recycle();
                        return false;
                    }
                } catch (IOException e12) {
                    e = e12;
                } catch (Exception e13) {
                    e = e13;
                } catch (OutOfMemoryError e14) {
                    e = e14;
                    bitmap2 = null;
                    fileOutputStream2 = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap3 = bitmap;
            fileOutputStream3 = fileOutputStream;
        }
        return false;
    }
}
