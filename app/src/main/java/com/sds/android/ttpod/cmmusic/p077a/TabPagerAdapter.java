package com.sds.android.ttpod.cmmusic.p077a;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

/* compiled from: TabPagerAdapter.java */
/* renamed from: com.sds.android.ttpod.cmmusic.a.e */
/* loaded from: classes.dex */
public class TabPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    private List<Fragment> fragmentList;

    public TabPagerAdapter(FragmentManager fragmentManager, List<Fragment> list) {
        super(fragmentManager);
        this.fragmentList = list;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i) {
        return this.fragmentList.get(i);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.fragmentList.size();
    }
}
