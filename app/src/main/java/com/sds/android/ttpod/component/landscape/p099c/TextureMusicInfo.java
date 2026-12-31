package com.sds.android.ttpod.component.landscape.p099c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.core.internal.view.SupportMenu;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.sds.android.ttpod.component.landscape.LandscapeData;
import com.sds.android.ttpod.component.landscape.p100d.Size;
import com.sds.android.ttpod.component.landscape.p100d.SizeF;

/* renamed from: com.sds.android.ttpod.component.landscape.c.e */
/* loaded from: classes.dex */
public class TextureMusicInfo extends Texture {

    /* renamed from: g */
    private float ratio4;

    /* renamed from: h */
    private float ratio5;

    /* renamed from: i */
    private TextPaint textPaint2;

    /* renamed from: j */
    private TextPaint textPaint3;

    public TextureMusicInfo(String str) {
        super(str);
        this.textPaint2 = new TextPaint();
        this.textPaint2.setTextAlign(Paint.Align.LEFT);
        this.textPaint2.setAntiAlias(true);
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        this.textPaint2.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, LandscapeData.getStateValue4(), displayMetrics));
        this.textPaint2.setColor(-1);
        this.textPaint2.setShadowLayer(2.0f, 0.0f, 0.0f, SupportMenu.CATEGORY_MASK);
        this.textPaint2.setTypeface(Typeface.DEFAULT);
        Paint.FontMetrics fontMetrics = this.textPaint2.getFontMetrics();
        this.ratio4 = 0.0f - fontMetrics.top;
        float f = fontMetrics.bottom - fontMetrics.top;
        float getStateValue6 = LandscapeData.getStateValue6() * LandscapeData.getRatio();
        this.textPaint3 = new TextPaint();
        this.textPaint3.setTextAlign(Paint.Align.LEFT);
        this.textPaint3.setAntiAlias(true);
        this.textPaint3.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, LandscapeData.getStateValue5(), displayMetrics));
        this.textPaint3.setColor(-1);
        this.textPaint3.setShadowLayer(2.0f, 0.0f, 0.0f, SupportMenu.CATEGORY_MASK);
        this.textPaint3.setTypeface(Typeface.DEFAULT);
        Paint.FontMetrics fontMetrics2 = this.textPaint3.getFontMetrics();
        this.ratio5 = (0.0f - fontMetrics2.top) + getStateValue6 + f;
        float f2 = fontMetrics2.bottom - fontMetrics2.top;
        this.sizeF = new SizeF();
        this.sizeF.setRatio2(f2 + f + getStateValue6);
        this.size = new Size();
        this.size.setStateValue2(computeValue((int) this.sizeF.getRatio2()));
        this.ratio2 = this.sizeF.getRatio2() / this.size.getStateValue2();
        if (this.ratio2 > 1.0f) {
            this.ratio2 = 1.0f;
        }
        updateContent("", "");
    }

    /* renamed from: a */
    public void updateContent(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        float measureText = this.textPaint2.measureText(str);
        float measureText2 = this.textPaint3.measureText(str2);
        this.sizeF.setRatio(Math.max(measureText, measureText2));
        if (this.sizeF.getRatio() == 0.0f) {
            this.sizeF.setRatio(1.0f);
        }
        this.size.setStateValue(computeValue((int) this.sizeF.getRatio()));
        this.ratio = this.sizeF.getRatio() / this.size.getStateValue();
        if (this.ratio > 1.0f) {
            this.ratio = 1.0f;
        }
        Bitmap createBitmap = Bitmap.createBitmap(this.size.getStateValue(), this.size.getStateValue2(), Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(0);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawText(str, (this.sizeF.getRatio() - measureText) / 2.0f, this.ratio4, this.textPaint2);
        canvas.drawText(str2, (this.sizeF.getRatio() - measureText2) / 2.0f, this.ratio5, this.textPaint3);
        handleBitmap3(createBitmap, true);
    }
}
