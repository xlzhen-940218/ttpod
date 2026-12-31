package com.sds.android.ttpod.framework.modules.skin.p130c;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.c.c */
/* loaded from: classes.dex */
public class ColorDrawableCreator extends DrawableCreator {

    /* renamed from: a */
    private int[] intArray;

    /* renamed from: b */
    private GradientDrawable.Orientation orientation;

    public ColorDrawableCreator(int[] iArr, int i) {
        this.intArray = iArr;
        setColor(i);
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.DrawableCreator
    /* renamed from: a */
    public Drawable getDrawable(Resources resources) {
        return (this.orientation == null || this.intArray.length <= 1) ? new ColorDrawable(this.intArray[0]) : new GradientDrawable(this.orientation, this.intArray);
    }

    /* renamed from: a */
    public void setColor(int i) {
        switch (i) {
            case 0:
                this.orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                return;
            case 1:
                this.orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                return;
            case 2:
                this.orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                return;
            case 3:
                this.orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                return;
            case 4:
                this.orientation = GradientDrawable.Orientation.TL_BR;
                return;
            case 5:
                this.orientation = GradientDrawable.Orientation.BL_TR;
                return;
            case 6:
                this.orientation = GradientDrawable.Orientation.TR_BL;
                return;
            case 7:
                this.orientation = GradientDrawable.Orientation.BR_TL;
                return;
            default:
                this.orientation = null;
                return;
        }
    }
}
