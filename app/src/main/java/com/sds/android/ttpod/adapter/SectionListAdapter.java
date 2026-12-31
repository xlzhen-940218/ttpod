package com.sds.android.ttpod.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.BaseApplication;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.adapter.e */
/* loaded from: classes.dex */
public abstract class SectionListAdapter extends BaseAdapter {

    /* renamed from: b */
    private ArrayList<Integer> sectionIndexList = new ArrayList<>();

    /* renamed from: c */
    private int stateValue2 = 0;

    /* renamed from: a */
    protected LayoutInflater layoutInflater = LayoutInflater.from(BaseApplication.getApplication());

    /* renamed from: a */
    protected abstract int computeValue24();

    /* renamed from: a */
    protected abstract int computeValue23(int i);

    /* renamed from: a */
    protected abstract View getSectionConvertView(ViewGroup viewGroup);

    /* renamed from: a */
    protected abstract Object getFirstPublishAlbumData(int i, int i2);

    /* renamed from: a */
    protected abstract void applyThemeStyle8(int i, int i2, View view);

    /* renamed from: a */
    protected abstract void bindViews7(int i, View view);

    /* renamed from: b */
    protected abstract View getSubConvertView(ViewGroup viewGroup);

    /* renamed from: c */
    protected abstract Object resolveResult2(int i);

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.stateValue2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        if (isSectionIndex(i)) {
            return resolveResult2(findSectionFormSubIndex(i));
        }
        int m7568e = findSectionFormSubIndex(i);
        return getFirstPublishAlbumData(m7568e, computeValue2(i, m7568e));
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int position, View view, ViewGroup viewGroup) {
        return isSectionIndex(position) ? getSectionView(position, view, viewGroup) : getViewValue(position, view, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void performAction() {
        int computeValue24 = computeValue24();
        this.sectionIndexList.clear();
        int i = 0;
        for (int i2 = 0; i2 < computeValue24; i2++) {
            this.sectionIndexList.add(Integer.valueOf(i));
            i = i + 1 + computeValue23(i2);
        }
        this.stateValue2 = i;
    }

    /* renamed from: a */
    protected final View getSectionView(int position, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = getSectionConvertView(viewGroup);
            view.setTag(R.id.tag_view_key, "section");
        } else if ("section" != view.getTag(R.id.tag_view_key)) {
            view = getSectionConvertView(viewGroup);
            view.setTag(R.id.tag_view_key, "section");
        }
        bindViews7(findSectionFormSubIndex(position), view);
        return view;
    }

    /* renamed from: b */
    protected final View getViewValue(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = getSubConvertView(viewGroup);
            view.setTag(R.id.tag_view_key, "subItem");
        } else if ("subItem" != view.getTag(R.id.tag_view_key)) {
            view = getSubConvertView(viewGroup);
            view.setTag(R.id.tag_view_key, "subItem");
        }
        int sectionIndex = findSectionFormSubIndex(i);
        applyThemeStyle8(sectionIndex, computeValue2(i, sectionIndex), view);
        return view;
    }

    /* renamed from: d */
    protected boolean isSectionIndex(int i) {
        return this.sectionIndexList.contains(Integer.valueOf(i));
    }

    /* renamed from: e */
    protected int findSectionFormSubIndex(int i) {
        int size = this.sectionIndexList.size();
        int i2 = 0;
        while (i2 < size - 1) {
            if (i >= this.sectionIndexList.get(i2).intValue() && i < this.sectionIndexList.get(i2 + 1).intValue()) {
                return i2;
            }
            i2++;
        }
        return i2;
    }

    /* renamed from: b */
    protected int computeValue2(int i, int i2) {
        return (i - this.sectionIndexList.get(i2).intValue()) - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public int computeValue(int i) {
        if (i < this.sectionIndexList.size()) {
            return this.sectionIndexList.get(i).intValue();
        }
        return -1;
    }
}
