package com.sds.android.ttpod.component.landscape.p099c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.core.internal.view.SupportMenu;
import android.text.TextPaint;
import android.util.TypedValue;
import com.sds.android.ttpod.component.landscape.LandscapeData;
import com.sds.android.ttpod.component.landscape.p100d.Size;
import com.sds.android.ttpod.component.landscape.p100d.SizeF;

/* renamed from: com.sds.android.ttpod.component.landscape.c.d */
/* loaded from: classes.dex */
public class TextureLyric extends Texture {

    /* renamed from: g */
    private float ratio3;

    /* renamed from: h */
    private TextPaint textPaint;

    public TextureLyric(String str) {
        super(str);
        this.textPaint = new TextPaint();
        this.textPaint.setTextAlign(Paint.Align.LEFT);
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, LandscapeData.getStateValue3(), Resources.getSystem().getDisplayMetrics()));
        this.textPaint.setColor(-1);
        this.textPaint.setShadowLayer(3.0f, 0.0f, 0.0f, SupportMenu.CATEGORY_MASK);
        this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        this.size = new Size(1024, computeValue((int) f));
        this.sizeF = new SizeF(0.0f, f);
        this.ratio2 = this.sizeF.getRatio2() / this.size.getStateValue2();
        this.ratio3 = -fontMetrics.top;
    }

    /* renamed from: a */
    public void updateContent2(String str) {
        Bitmap createBitmap = Bitmap.createBitmap(this.size.getStateValue(), this.size.getStateValue2(), Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(0);
        Canvas canvas = new Canvas(createBitmap);
        this.sizeF.setRatio(this.textPaint.measureText(str));
        this.ratio = this.sizeF.getRatio() / this.size.getStateValue();
        createBitmap.eraseColor(0);
        canvas.drawText(str, 0.0f, this.ratio3, this.textPaint);
        handleBitmap3(createBitmap, true);
    }
}
