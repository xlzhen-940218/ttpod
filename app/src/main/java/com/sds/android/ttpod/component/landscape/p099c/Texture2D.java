package com.sds.android.ttpod.component.landscape.p099c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.sds.android.ttpod.component.landscape.p100d.Size;
import com.sds.android.ttpod.component.landscape.p100d.SizeF;

/* renamed from: com.sds.android.ttpod.component.landscape.c.b */
/* loaded from: classes.dex */
public class Texture2D extends Texture {
    public Texture2D(String str) {
        super(str);
        this.stateValue = 0;
        this.sizeF = new SizeF();
        this.size = new Size();
        this.ratio = 0.0f;
        this.ratio2 = 0.0f;
    }

    /* renamed from: b */
    public void handleBitmap2(Bitmap bitmap, boolean z) {
        Bitmap createBitmap;
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int a = computeValue(width);
        int a2 = computeValue(height);
        if (width != a || height != a2) {
            try {
                try {
                    createBitmap = Bitmap.createBitmap(a, a2, Bitmap.Config.ARGB_8888);
                } catch (Exception e) {
                    if (z) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (z) {
                        bitmap.recycle();
                    }
                    throw th;
                }
            } catch (OutOfMemoryError e2) {
                try {
                    createBitmap = Bitmap.createBitmap(a, a2, Bitmap.Config.RGB_565);
                } catch (OutOfMemoryError e3) {
                    if (z) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                }
            }
            createBitmap.eraseColor(0);
            createBitmap.setDensity(0);
            Canvas canvas = new Canvas(createBitmap);
            canvas.setDensity(0);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            if (z) {
                bitmap.recycle();
            }
            z = true;
            bitmap = createBitmap;
        }
        handleBitmap3(bitmap, z);
        this.sizeF.setRatio(width);
        this.sizeF.setRatio2(height);
        this.size.setStateValue(a);
        this.size.setStateValue2(a2);
        this.ratio = width / a;
        this.ratio2 = height / a2;
    }
}
