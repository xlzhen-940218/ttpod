package com.sds.android.ttpod.cmmusic.p077a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.sds.android.ttpod.R;

import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.cmmusic.a.d */
/* loaded from: classes.dex */
public class SearchRecommendAdapter extends BaseAdapter {

    /* renamed from: b */
    private static LayoutInflater layoutInflater = null;

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> stringList;

    /* renamed from: c */
    private TextView textRecommendSearchkey;

    public SearchRecommendAdapter(ArrayList<HashMap<String, String>> arrayList, Context context) {
        this.stringList = arrayList;
        layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.stringList == null) {
            return 0;
        }
        return this.stringList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (this.stringList == null) {
            return null;
        }
        return this.stringList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = layoutInflater.inflate(R.layout.cmmusic_recommend_search_key_list_row, (ViewGroup) null);
        }
        this.textRecommendSearchkey = (TextView) view.findViewById(R.id.text_recommend_searchkey);
        this.textRecommendSearchkey.setText(this.stringList.get(i).get("recommendKey"));
        return view;
    }
}
