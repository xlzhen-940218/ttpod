package com.sds.android.ttpod.component.landscape;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.sds.android.ttpod.framework.modules.skin.view.LyricView;

/* loaded from: classes.dex */
public class LandscapeLyricShow extends LyricView {
    public LandscapeLyricShow(Context context) {
        super(context);
        performAction();
    }

    public LandscapeLyricShow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        performAction();
    }

    public LandscapeLyricShow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        performAction();
    }

    /* renamed from: j */
    private void performAction() {
        setColorNormal(-1);
        setColorHighlight(-14434053);
        setTextSizeHighlight(18.0f);
        setTextSizeNormal(18.0f);
        setAlign(Paint.Align.LEFT);
        setEnabled(true);
    }
}
