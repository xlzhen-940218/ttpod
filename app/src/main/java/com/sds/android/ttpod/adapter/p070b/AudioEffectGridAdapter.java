package com.sds.android.ttpod.adapter.p070b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.AudioEffectItem;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.b.b */
/* loaded from: classes.dex */
public class AudioEffectGridAdapter extends BaseAdapter {

    /* renamed from: a */
    private List<AudioEffectItem> audioEffectItemList;

    /* renamed from: b */
    private Context context;

    /* renamed from: c */
    private String text;

    public AudioEffectGridAdapter(Context context, List<AudioEffectItem> list, String str) {
        this.context = context;
        this.audioEffectItemList = list;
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
        return this.audioEffectItemList.size();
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
            view = LayoutInflater.from(this.context).inflate(R.layout.audio_effect_gridview_item, (ViewGroup) null, false);
            view.setTag(new ViewHolder(view));
        }
        handleView(view, i);
        return view;
    }

    /* renamed from: a */
    public void handleView(View view, int i) {
        ViewHolder c0965a = (ViewHolder) view.getTag();
        AudioEffectItem audioEffectItem = this.audioEffectItemList.get(i);
        c0965a.imageviewIcon.setImageResource(audioEffectItem.getStateValue());
        if (this.text == null || !this.text.equals(audioEffectItem.getText2())) {
            c0965a.audioEffectGridviewSelectorState.setImageResource(R.drawable.img_audio_effect_reverb_grivd_view_unselector);
        } else {
            c0965a.audioEffectGridviewSelectorState.setImageResource(R.drawable.img_audio_effect_reverb_grivd_view_selector);
        }
        c0965a.textviewTitle.setText(audioEffectItem.getTextValue());
        view.setTag(R.id.view_bind_data, audioEffectItem.getText2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AudioEffectGridAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.b.b$a */
    /* loaded from: classes.dex */
    public class ViewHolder {

        /* renamed from: b */
        private ImageView imageviewIcon;

        /* renamed from: c */
        private TextView textviewTitle;

        /* renamed from: d */
        private ImageView audioEffectGridviewSelectorState;

        public ViewHolder(View view) {
            this.imageviewIcon = (ImageView) view.findViewById(R.id.imageview_icon);
            this.textviewTitle = (TextView) view.findViewById(R.id.textview_title);
            this.audioEffectGridviewSelectorState = (ImageView) view.findViewById(R.id.audio_effect_gridview_selector_state);
        }
    }
}
