package com.sds.android.ttpod.widget;

import android.content.Context;
import androidx.viewpager.widget.ViewPager;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class FreezableViewPager extends ViewPager {

    /* renamed from: a */
    private boolean isEnabled;

    public FreezableViewPager(Context context) {
        super(context);
        this.isEnabled = true;
    }

    public FreezableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled = true;
    }

    public void setCanScroll(boolean z) {
        this.isEnabled = z;
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (this.isEnabled) {
            super.scrollTo(i, i2);
        }
    }
}
