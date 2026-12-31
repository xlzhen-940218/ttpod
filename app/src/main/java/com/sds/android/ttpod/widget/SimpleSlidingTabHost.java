package com.sds.android.ttpod.widget;

import android.content.Context;
import androidx.viewpager.widget.PagerAdapter;
import android.util.AttributeSet;
import com.sds.android.sdk.lib.util.LogUtils;

/* loaded from: classes.dex */
public class SimpleSlidingTabHost extends SlidingTabHost {

    /* renamed from: c */
    private PagerAdapter pagerAdapter;

    /* renamed from: d */
    private int stateValue5;

    public SimpleSlidingTabHost(Context context) {
        super(context);
    }

    public SimpleSlidingTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SimpleSlidingTabHost(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost
    /* renamed from: a */
    public void performAction6() {
        handlePagerAdapter(this.pagerAdapter);
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost
    /* renamed from: a */
    public void updateContent12(int i) {
        LogUtils.debug("SimpleSlidingTabHost", "onTabClick tab=" + i);
        this.stateValue28 = i;
        updateContent11(i, 0);
        invalidate();
        if (this.onPageChangeListener != null) {
            this.onPageChangeListener.onPageSelected(i);
        }
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost
    protected int getCurrentItem() {
        return this.stateValue5;
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost
    protected void setCurrentItem(int i) {
        this.stateValue5 = i;
    }

    public void setPagerAdapter(PagerAdapter pagerAdapter) {
        this.pagerAdapter = pagerAdapter;
        performAction6();
    }
}
