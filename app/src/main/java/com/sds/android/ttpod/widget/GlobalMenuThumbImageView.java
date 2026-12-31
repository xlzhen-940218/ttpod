package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

import android.widget.ImageView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;
import com.sds.android.ttpod.utils.ThemeUtils;

/* loaded from: classes.dex */
public class GlobalMenuThumbImageView extends ImageView {

    /* renamed from: a */
    private Bitmap bitmap;

    /* renamed from: b */
    private float ratio;

    /* renamed from: c */
    private PorterDuffXfermode porterDuffXfermode;

    /* renamed from: d */
    private Paint paint;

    /* renamed from: e */
    private Drawable drawable;

    public GlobalMenuThumbImageView(Context context) {
        super(context);
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.paint = new Paint(1);
    }

    public GlobalMenuThumbImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.paint = new Paint(1);
    }

    public GlobalMenuThumbImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.paint = new Paint(1);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.bitmap = null;
    }

    public void setThumbDrawable(Drawable drawable) {
        this.drawable = drawable;
        this.bitmap = null;
        invalidate();
    }

    /* renamed from: b */
    private void performAction() {
        int intrinsicHeight = this.drawable.getIntrinsicHeight();
        int height = getHeight();
        if (intrinsicHeight == height && (this.drawable instanceof BitmapDrawable)) {
            this.bitmap = ((BitmapDrawable) this.drawable).getBitmap();
        } else {
            float f = (height * 1.0f) / intrinsicHeight;
            this.bitmap = BitmapUtils.drawableToBitmap(this.drawable, (int) (this.drawable.getIntrinsicWidth() * f), (int) (intrinsicHeight * f));
        }
        this.paint.setShader(new BitmapShader(this.bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.bitmap == null) {
            performAction();
        }
        int height = getHeight();
        int saveLayer = canvas.saveLayer(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), height - getPaddingBottom(), null, Canvas.ALL_SAVE_FLAG);
        super.onDraw(canvas);
        int width = this.bitmap.getWidth();
        int width2 = getWidth() >> 1;
        int i = (((int) (width2 * (1.0f - this.ratio))) + (width2 >> 1)) - (width >> 1);
        this.paint.setXfermode(this.porterDuffXfermode);
        canvas.translate(i, 0.0f);
        canvas.drawRect(0.0f, 0.0f, width, height, this.paint);
        this.paint.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    public void setThumbOffset(float f) {
        this.ratio = f;
        invalidate();
    }

    /* renamed from: a */
    public void performAction2() {
        setImageDrawable(ThemeUtils.getThemeDrawableOrDefault(ThemeElement.SETTING_MENU_INDICATOR_BACKGROUND_IMAGE, (int) R.drawable.img_menu_indicator_background));
        setThumbDrawable(getResources().getDrawable(R.drawable.img_menu_indicator_thumb));
    }
}
