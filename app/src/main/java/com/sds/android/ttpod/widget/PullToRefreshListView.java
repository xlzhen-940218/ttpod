package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import com.sds.android.ttpod.widget.PullToRefreshHelper;

/* loaded from: classes.dex */
public class PullToRefreshListView extends ListView implements PullToRefreshHelper.ActionCallback27 {

    /* renamed from: a */
    private PullToRefreshHelper pullToRefreshHelper2;

    /* renamed from: b */
    private View view2;

    public PullToRefreshListView(Context context) {
        super(context);
        handleContext2(context);
    }

    public PullToRefreshListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        handleContext2(context);
    }

    public PullToRefreshListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        handleContext2(context);
    }

    /* renamed from: a */
    private void handleContext2(Context context) {
        this.pullToRefreshHelper2 = new PullToRefreshHelper(this, this);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.pullToRefreshHelper2.setStateValue25(i);
    }

    @Override // android.widget.ListView
    public void addHeaderView(View view, Object obj, boolean z) {
        super.addHeaderView(view, obj, z);
        if (view != null && this.view2 == null) {
            setView2(view);
        }
    }

    /* renamed from: a */
    public void setView2(View view) {
        this.view2 = view;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (isEnabled() && getChildCount() > 0 && this.pullToRefreshHelper2.checkCondition14(motionEvent)) || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return (isEnabled() && getChildCount() > 0 && this.pullToRefreshHelper2.checkCondition13(motionEvent)) || super.onTouchEvent(motionEvent);
    }

    @Override // com.sds.android.ttpod.widget.PullToRefreshHelper.InterfaceC2285b
    /* renamed from: a */
    public boolean checkCondition20() {
        View childAt;
        return getFirstVisiblePosition() == 0 && getChildCount() > 0 && (childAt = getChildAt(0)) != null && childAt.getTop() == getPaddingTop();
    }

    @Override // com.sds.android.ttpod.widget.PullToRefreshHelper.InterfaceC2285b
    public View getActionView() {
        return this.view2;
    }

    public void setOnPullRefreshListener(PullToRefreshHelper.ActionCallback26 interfaceC2284a) {
        this.pullToRefreshHelper2.setActionCallback26(interfaceC2284a);
    }

    public void setMaxHeaderHeight(int i) {
        this.pullToRefreshHelper2.setStateValue25(i);
    }
}
