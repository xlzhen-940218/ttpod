package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
public class DynamicSizeTextView extends TextView implements DynamicSize {

    /* renamed from: a */
    private float ratio;

    /* renamed from: a */
    private void handleContext(Context context) {
        this.ratio = getTextSize();
    }

    public DynamicSizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        handleContext(context);
    }

    public DynamicSizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        handleContext(context);
    }

    @Override // com.sds.android.ttpod.widget.DynamicSize
    /* renamed from: a */
    public void handleRatio(float f) {
        setTextSize(0, this.ratio * f);
    }
}
