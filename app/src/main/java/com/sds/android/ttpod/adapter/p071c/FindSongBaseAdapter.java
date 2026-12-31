package com.sds.android.ttpod.adapter.p071c;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import com.sds.android.cloudapi.ttpod.data.RecommendData;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.c.a */
/* loaded from: classes.dex */
public abstract class FindSongBaseAdapter extends BaseAdapter {

    /* renamed from: a */
    private LayoutInflater layoutInflater;

    /* renamed from: b */
    private List<RecommendData> recommendDataList = new ArrayList();

    public FindSongBaseAdapter(Context context, List<? extends RecommendData> list) {
        this.recommendDataList.addAll(list);
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.recommendDataList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.recommendDataList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* renamed from: a */
    public LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }
}
