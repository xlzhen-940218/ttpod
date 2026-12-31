package com.sds.android.ttpod.framework.modules.skin.p130c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.c.a */
/* loaded from: classes.dex */
public class BitmapDrawableCreator extends DrawableCreator {

    /* renamed from: a */
    private Bitmap bitmap;

    /* renamed from: b */
    private int stateValue = -1;

    /* renamed from: c */
    private int stateValue2 = -1;

    public BitmapDrawableCreator(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.DrawableCreator
    /* renamed from: a */
    public Drawable getDrawable(Resources resources) {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            byte[] ninePatchChunk = bitmap.getNinePatchChunk();
            if (ninePatchChunk != null && NinePatch.isNinePatchChunk(ninePatchChunk)) {
                return new NinePatchDrawable(resources, bitmap, ninePatchChunk, NinePatchChunk.deserialize(ninePatchChunk).getPadding(), null);
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
            bitmapDrawable.setTileModeXY(getTileMode(this.stateValue), getTileMode(this.stateValue2));
            return bitmapDrawable;
        }
        return null;
    }

    /* renamed from: a */
    public Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: a */
    public void setTargetSize(int i, int i2) {
        this.stateValue = i;
        this.stateValue2 = i2;
    }

    /* renamed from: a */
    private static Shader.TileMode getTileMode(int i) {
        switch (i) {
            case 1:
                return Shader.TileMode.CLAMP;
            case 2:
                return Shader.TileMode.REPEAT;
            case 3:
                return Shader.TileMode.MIRROR;
            default:
                return null;
        }
    }
}
