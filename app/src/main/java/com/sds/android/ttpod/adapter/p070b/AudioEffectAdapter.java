package com.sds.android.ttpod.adapter.p070b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.b.a */
/* loaded from: classes.dex */
public class AudioEffectAdapter extends BaseAdapter {

    /* renamed from: a */
    private List<String> stringList;

    /* renamed from: b */
    private Context context;

    /* renamed from: c */
    private String text;

    public AudioEffectAdapter(Context context, List<String> list, String str) {
        this.stringList = list;
        this.context = context;
        this.text = str;
    }

    /* renamed from: a */
    public void refreshListData(String str) {
        if (!this.text.equals(str)) {
            this.text = str;
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.stringList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.audio_effect_listview_item, (ViewGroup) null, false);
            view.setTag(new ViewHolder(view));
        }
        handleView(view, i);
        return view;
    }

    /* renamed from: a */
    private void handleView(View view, int i) {
        ViewHolder c0964a = (ViewHolder) view.getTag();
        String str = this.stringList.get(i);
        boolean equals = this.text.equals(str);
        c0964a.textviewTitle.setText(str);
        c0964a.imageviewState.setVisibility(equals ? View.VISIBLE : View.GONE);
        view.setEnabled(equals);
        c0964a.textviewTitle.setEnabled(equals);
        c0964a.viewStateEffect.setVisibility(equals ? View.VISIBLE : View.GONE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioEffectAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.b.a$a */
    /* loaded from: classes.dex */
    public class ViewHolder {

        /* renamed from: b */
        private TextView textviewTitle;

        /* renamed from: c */
        private ImageView imageviewState;

        /* renamed from: d */
        private View viewStateEffect;

        public ViewHolder(View view) {
            this.textviewTitle = (TextView) view.findViewById(R.id.textview_title);
            this.imageviewState = (ImageView) view.findViewById(R.id.imageview_state);
            this.viewStateEffect = view.findViewById(R.id.view_state_effect);
        }
    }
}
