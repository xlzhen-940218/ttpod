package com.sds.android.ttpod.framework.modules.skin.p130c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.c.b */
/* loaded from: classes.dex */
public class ClipBitmapDrawable extends BitmapDrawable {

    /* renamed from: a */
    private final Rect rect;

    /* renamed from: b */
    private boolean isEnabled;

    public ClipBitmapDrawable(Resources resources, Bitmap bitmap, int i, int i2, int i3, int i4) {
        super(resources, bitmap);
        this.rect = new Rect();
        this.isEnabled = false;
        setClipBounds(i, i2, i3, i4);
    }

    public ClipBitmapDrawable(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
        this.rect = new Rect();
        this.isEnabled = false;
    }

    /* renamed from: a */
    public void setClipBounds(int i, int i2, int i3, int i4) {
        this.rect.set(i, i2, i3, i4);
        this.isEnabled = (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? false : true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (!this.isEnabled) {
            setClipScale(rect.width(), rect.height());
            this.isEnabled = false;
        }
    }

    /* renamed from: a */
    public void setClipScale(float f, float f2) {
        int i;
        int intrinsicWidth = getIntrinsicWidth();
        int intrinsicHeight = getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0 && f2 > 0.0f && f > 0.0f) {
            float f3 = intrinsicWidth / f;
            float f4 = intrinsicHeight / f2;
            if (f4 > f3) {
                intrinsicHeight = (int) Math.ceil(f2 * f3);
                i = 0;
            } else if (f4 < f3) {
                int i2 = (int) (f * f4);
                i = (intrinsicWidth - i2) >> 1;
                intrinsicWidth = i + i2;
            } else {
                i = 0;
            }
            setClipBounds(i, 0, intrinsicWidth, intrinsicHeight);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.rect.isEmpty()) {
            super.draw(canvas);
            return;
        }
        Bitmap bitmap = getBitmap();
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.rect, getBounds(), getPaint());
        }
    }
}
