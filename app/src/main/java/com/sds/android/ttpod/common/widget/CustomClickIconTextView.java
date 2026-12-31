package com.sds.android.ttpod.common.widget;

import android.content.Context;
import android.util.AttributeSet;

public class CustomClickIconTextView extends IconTextView {

    private boolean onClickEventCustomized;

    public CustomClickIconTextView(Context context) {
        super(context);
        this.onClickEventCustomized = false;
    }

    public CustomClickIconTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.onClickEventCustomized = false;
    }

    public CustomClickIconTextView(Context context, AttributeSet attributeSet, int defStyle) {
        super(context, attributeSet, defStyle);
        this.onClickEventCustomized = false;
    }

    public boolean isOnClickEventCustomized() {
        return this.onClickEventCustomized;
    }

    public void setOnClickEventCustomized(boolean customized) {
        this.onClickEventCustomized = customized;
    }
}
