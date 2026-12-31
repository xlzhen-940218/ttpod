package com.sds.android.ttpod.widget.p141b;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;

/* renamed from: com.sds.android.ttpod.widget.b.b */
/* loaded from: classes.dex */
public class SimpleFoldShading implements FoldShading {

    /* renamed from: a */
    private final Paint paint = new Paint();

    public SimpleFoldShading() {
        this.paint.setColor(0xff000000);
    }

    @Override // com.sds.android.ttpod.widget.p141b.FoldShading
    /* renamed from: a */
    public void handleCanvas2(Canvas canvas, Rect rect, float f, int i) {
    }

    @Override // com.sds.android.ttpod.widget.p141b.FoldShading
    /* renamed from: b */
    public void handleCanvas(Canvas canvas, Rect rect, float f, int i) {
        float computeValue = computeValue(f, i);
        if (computeValue > 0.0f) {
            this.paint.setAlpha((int) (computeValue * 192.0f));
            canvas.drawRect(rect, this.paint);
        }
    }

    /* renamed from: a */
    private float computeValue(float f, int i) {
        if (i == 48) {
            if (f <= -90.0f || f >= 0.0f) {
                return 0.0f;
            }
            return (-f) / 90.0f;
        } else if (f <= 0.0f || f >= 90.0f) {
            return 0.0f;
        } else {
            return f / 90.0f;
        }
    }
}
