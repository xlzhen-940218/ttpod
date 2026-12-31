package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ExpandableListView;
import com.sds.android.ttpod.widget.PullToRefreshHelper;

/* loaded from: classes.dex */
public class PullToRefreshExpandableListView extends ExpandableListView implements PullToRefreshHelper.ActionCallback27 {

    /* renamed from: a */
    private PullToRefreshHelper pullToRefreshHelper;

    /* renamed from: b */
    private View view;

    public PullToRefreshExpandableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        performAction();
    }

    /* renamed from: b */
    private void performAction() {
        this.pullToRefreshHelper = new PullToRefreshHelper(this, this);
    }

    public void setMaxHeaderHeight(int i) {
        this.pullToRefreshHelper.setStateValue25(i);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.pullToRefreshHelper.checkCondition14(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.pullToRefreshHelper.checkCondition13(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.sds.android.ttpod.widget.PullToRefreshHelper.InterfaceC2285b
    /* renamed from: a */
    public boolean checkCondition20() {
        View childAt;
        return getFirstVisiblePosition() == 0 && getChildCount() > 0 && (childAt = getChildAt(0)) != null && childAt.getTop() == getPaddingTop();
    }

    @Override // com.sds.android.ttpod.widget.PullToRefreshHelper.InterfaceC2285b
    public View getActionView() {
        return this.view;
    }

    public void setOnPullRefreshListener(PullToRefreshHelper.ActionCallback26 interfaceC2284a) {
        this.pullToRefreshHelper.setActionCallback26(interfaceC2284a);
    }
}
