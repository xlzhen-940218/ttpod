package com.sds.android.ttpod.adapter;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.sds.android.ttpod.framework.base.BaseActivity;
import com.sds.android.ttpod.framework.base.BaseFragment;
import com.sds.android.ttpod.widget.SlidingTabHost;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.f */
/* loaded from: classes.dex */
public class SlidingTabFragmentPagerAdapter extends FragmentPagerAdapter implements SlidingTabHost.ActionCallback2 {

    /* renamed from: a */
    private List<ItemHolder> c0998aList;

    /* renamed from: b */
    private Context context;

    public SlidingTabFragmentPagerAdapter(Context context, FragmentManager fragmentManager, List<ItemHolder> list) {
        super(fragmentManager);
        this.context = context;
        this.c0998aList = list;
        if (this.c0998aList == null) {
            throw new IllegalArgumentException("FragmentBinders must not be null!");
        }
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.c0998aList.get(i).getFragment();
    }

    /* renamed from: a */
    public void performAction() {
        this.context = null;
    }

    /* renamed from: a */
    public void updateContent(int i) {
        if (this.context != null) {
            BaseFragment topFragment = ((BaseActivity) this.context).getTopFragment();
            BaseFragment baseFragment = (BaseFragment) getItem(i);
            if (topFragment != null) {
                topFragment.setPage(baseFragment.getPage());

                return;
            }
            ((BaseActivity) this.context).updatePage(baseFragment.getPage());
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.c0998aList.size();
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost.InterfaceC2244a
    /* renamed from: b */
    public int computeValue2(int i) {
        return this.c0998aList.get(i).getStateValue2();
    }

    @Override // com.sds.android.ttpod.widget.SlidingTabHost.InterfaceC2244a
    /* renamed from: c */
    public int computeValue(int i) {
        return this.c0998aList.get(i).getStateValue();
    }

    @Override // android.support.v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        CharSequence getTextValue = this.c0998aList.get(i).getTextValue();
        return getTextValue == null ? super.getPageTitle(i) : getTextValue.toString();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public long getItemId(int i) {
        return this.c0998aList.get(i).getTimeMs();
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        for (ItemHolder c0998a : this.c0998aList) {
            if (c0998a != null && obj.equals(c0998a.getFragment())) {
                return super.getItemPosition(obj);
            }
        }
        return -2;
    }

    /* compiled from: SlidingTabFragmentPagerAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.f$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* renamed from: a */
        private long timeMs;

        /* renamed from: b */
        private int stateValue;

        /* renamed from: c */
        private CharSequence text;

        /* renamed from: d */
        private int stateValue2;

        /* renamed from: e */
        private Fragment fragment;

        public ItemHolder(long j, int i, int i2, Fragment fragment) {
            this.timeMs = j;
            this.stateValue = i;
            this.stateValue2 = i2;
            this.fragment = fragment;
        }

        public ItemHolder(long j, CharSequence charSequence, int i, Fragment fragment) {
            this.timeMs = j;
            this.text = charSequence;
            this.stateValue2 = i;
            this.fragment = fragment;
        }

        /* renamed from: a */
        public CharSequence getTextValue() {
            return this.text;
        }

        /* renamed from: b */
        public int getStateValue() {
            return this.stateValue;
        }

        /* renamed from: c */
        public int getStateValue2() {
            return this.stateValue2;
        }

        /* renamed from: d */
        public long getTimeMs() {
            return this.timeMs;
        }

        /* renamed from: e */
        public Fragment getFragment() {
            return this.fragment;
        }
    }
}
