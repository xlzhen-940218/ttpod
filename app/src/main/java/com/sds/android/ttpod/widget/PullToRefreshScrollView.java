package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.sds.android.ttpod.common.p083b.DisplayUtils;

/* loaded from: classes.dex */
public class PullToRefreshScrollView extends ScrollView implements PullToRefreshHelper.ActionCallback27 {

    /* renamed from: a */
    private PullToRefreshHelper pullToRefreshHelper3;

    public PullToRefreshScrollView(Context context) {
        super(context);
        handleContext(context);
    }

    public PullToRefreshScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        handleContext(context);
    }

    public PullToRefreshScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        handleContext(context);
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        this.pullToRefreshHelper3 = new PullToRefreshHelper(this, this);
        this.pullToRefreshHelper3.setStateValue25(DisplayUtils.getWidth());
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setMinTrigerRefreshHeight(int i) {
        this.pullToRefreshHelper3.setStateValue25(i);
    }

    /* renamed from: b */
    private boolean checkCondition() {
        return getChildCount() > 0 && (getChildAt(0) instanceof ViewGroup) && ((ViewGroup) getChildAt(0)).getChildCount() > 0;
    }

    private View getHeaderView() {
        return ((ViewGroup) getChildAt(0)).getChildAt(0);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.pullToRefreshHelper3.checkCondition14(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.pullToRefreshHelper3.checkCondition13(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.sds.android.ttpod.widget.PullToRefreshHelper.InterfaceC2285b
    /* renamed from: a */
    public boolean checkCondition20() {
        return getScrollY() == 0;
    }

    @Override // com.sds.android.ttpod.widget.PullToRefreshHelper.InterfaceC2285b
    public View getActionView() {
        if (checkCondition()) {
            return ((ViewGroup) getChildAt(0)).getChildAt(0);
        }
        return null;
    }

    public void setOnPullRefreshListener(PullToRefreshHelper.ActionCallback26 interfaceC2284a) {
        this.pullToRefreshHelper3.setActionCallback26(interfaceC2284a);
    }
}
