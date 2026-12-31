package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.util.AttributeSet;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;

/* loaded from: classes.dex */
public class SmallRotatePic extends RotatePic {
    public SmallRotatePic(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.sds.android.ttpod.widget.audioeffect.RotatePic
    /* renamed from: a */
    protected void performAction() {
        this.sizePx = DisplayUtils.dp2px(15) / 3;
        this.sizePx2 = DisplayUtils.dp2px(6) / 3;
        this.resId = R.drawable.effect_circle_green_small;
        this.stateValue = 5;
    }
}
