package com.sds.android.ttpod.framework.modules.skin.p130c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.c.g */
/* loaded from: classes.dex */
public class MovableBitmapDrawable extends BitmapDrawable {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    /* renamed from: c */
    private final Rect rect2;

    /* renamed from: d */
    private int height;

    /* renamed from: e */
    private int width;

    /* renamed from: f */
    private boolean isEnabled2;

    public MovableBitmapDrawable(Resources resources, Bitmap bitmap) {
        this(resources, bitmap, false);
    }

    public MovableBitmapDrawable(Resources resources, Bitmap bitmap, boolean z) {
        super(resources, bitmap);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.rect2 = new Rect();
        this.isEnabled2 = false;
        this.height = super.getIntrinsicHeight();
        this.width = super.getIntrinsicWidth();
        this.isEnabled2 = z;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int intrinsicWidth = super.getIntrinsicWidth();
        int intrinsicHeight = super.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            float max = Math.max((float) rect.width() / intrinsicWidth, (float) rect.height() / intrinsicHeight);
            this.width = (int) (intrinsicWidth * max);
            this.height = (int) (intrinsicHeight * max);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.width;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.height;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = getBitmap();
        if (bitmap != null) {
            this.rect2.set(0, 0, this.width, this.height);
            Rect bounds = getBounds();
            if (this.isEnabled2) {
                int width = bounds.width() - this.rect2.width();
                this.rect2.offset(width > 0 ? width / 2 : 0, this.stateValue2);
            } else {
                this.rect2.offset(this.stateValue, 0);
            }
            canvas.drawBitmap(bitmap, (Rect) null, this.rect2, getPaint());
        }
    }

    /* renamed from: a */
    public void setOffsetX(int i) {
        this.stateValue = i;
    }

    /* renamed from: a */
    public int getOffsetX() {
        return this.stateValue;
    }
}
