package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.util.AttributeSet;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;

/* loaded from: classes.dex */
public class MiddleRotatePic extends RotatePic {
    public MiddleRotatePic(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.sds.android.ttpod.widget.audioeffect.RotatePic
    /* renamed from: a */
    protected void performAction() {
        this.sizePx = DisplayUtils.dp2px(10);
        this.sizePx2 = DisplayUtils.dp2px(4);
        this.resId = R.drawable.effect_circle_green_middle;
        this.stateValue = 5;
    }
}
