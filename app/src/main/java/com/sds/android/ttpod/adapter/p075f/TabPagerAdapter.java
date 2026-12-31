package com.sds.android.ttpod.adapter.p075f;

import androidx.viewpager.widget.PagerAdapter;
import android.view.View;
import com.sds.android.ttpod.widget.SlidingTabHost;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.f.d */
/* loaded from: classes.dex */
public class TabPagerAdapter extends PagerAdapter implements SlidingTabHost.ActionCallback2 {

    /* renamed from: a */
    private List<ItemHolder2> c1004aList;

    public TabPagerAdapter(List<ItemHolder2> list) {
        this.c1004aList = list;
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost.InterfaceC2244a
    /* renamed from: b */
    public int computeValue2(int i) {
        return this.c1004aList.get(i).getStateValue4();
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost.InterfaceC2244a
    /* renamed from: c */
    public int computeValue(int i) {
        return this.c1004aList.get(i).getStateValue3();
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.c1004aList.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return false;
    }

    /* compiled from: TabPagerAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.f.d$a */
    /* loaded from: classes.dex */
    public static class ItemHolder2 {

        /* renamed from: a */
        private long timeMs2;

        /* renamed from: b */
        private int stateValue3;

        /* renamed from: c */
        private int stateValue4;

        public ItemHolder2(long j, int i, int i2) {
            this.timeMs2 = j;
            this.stateValue3 = i;
            this.stateValue4 = i2;
        }

        /* renamed from: a */
        public int getStateValue3() {
            return this.stateValue3;
        }

        /* renamed from: b */
        public int getStateValue4() {
            return this.stateValue4;
        }
    }
}
