package com.sds.android.ttpod.utils;

import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.HeaderViewListAdapter;
import android.widget.ImageView;
import com.sds.android.ttpod.widget.expandablelist.ActionExpandableListView;

/* renamed from: com.sds.android.ttpod.a.m */
/* loaded from: classes.dex */
public class ListViewUtils {

    /* renamed from: a */
    private static boolean isScrolling = false;

    /* renamed from: a */
    public static int getDataPosition(int i, int i2, int i3) {
        if (i < 0 || i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("headCount,srcPosition,total must be >= 0");
        }
        int i4 = i2 - i;
        if (i4 < 0 || i4 >= i3) {
            return -1;
        }
        return i4;
    }

    /* renamed from: b */
    public static boolean isNearBottom(int i, int i2, int i3) {
        return i3 >= i2 && i3 - i <= i2;
    }

    /* renamed from: a */
    public static void setScrolling(boolean z, BaseAdapter baseAdapter) {
        isScrolling = z;
        if (!isScrolling) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    /* compiled from: ListViewUtils.java */
    /* renamed from: com.sds.android.ttpod.a.m$a */
    /* loaded from: classes.dex */
    public static class ScrollStateListener implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            Object adapter = absListView.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            if (adapter != null) {
                ListViewUtils.setScrolling(i != 0, (BaseAdapter) adapter);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }
    }

    /* renamed from: a */
    public static boolean setPlaceholderIfScrolling(ImageView imageView, int i) {
        if (isScrolling) {
            if (i > 0) {
                imageView.setImageResource(i);
            }
            imageView.setTag(" ");
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static boolean collapseActionViewDelayed(final ActionExpandableListView actionExpandableListView) {
        return actionExpandableListView != null && actionExpandableListView.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.a.m.1
            @Override // java.lang.Runnable
            public void run() {
                actionExpandableListView.checkCondition6();
            }
        }, 200L);
    }
}
