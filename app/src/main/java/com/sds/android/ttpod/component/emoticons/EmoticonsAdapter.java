package com.sds.android.ttpod.component.emoticons;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.sds.android.ttpod.R;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.emoticons.c */
/* loaded from: classes.dex */
public class EmoticonsAdapter extends BaseAdapter {

    /* renamed from: a */
    private List<ChatEmoji> chatEmojiList;

    /* renamed from: b */
    private LayoutInflater layoutInflater;

    /* renamed from: c */
    private int stateValue;

    public EmoticonsAdapter(Context context, List<ChatEmoji> list) {
        this.stateValue = 0;
        this.layoutInflater = LayoutInflater.from(context);
        this.chatEmojiList = list;
        this.stateValue = list.size();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.stateValue;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.chatEmojiList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ImageView imageView;
        ChatEmoji chatEmoji = this.chatEmojiList.get(i);
        if (view == null) {
            view = this.layoutInflater.inflate(R.layout.musiccircle_emoticons_item, (ViewGroup) null);
            imageView = (ImageView) view.findViewById(R.id.item_iv_face);
            view.setTag(imageView);
        } else {
            imageView = (ImageView) view.getTag();
        }
        if (chatEmoji.getStateValue() == R.drawable.xml_musiccircle_emoticons_delete) {
            view.setBackground(null);
            imageView.setImageResource(chatEmoji.getStateValue());
        } else if (TextUtils.isEmpty(chatEmoji.getTextValue())) {
            view.setBackground(null);
            imageView.setImageDrawable(null);
        } else {
            imageView.setTag(chatEmoji);
            imageView.setImageResource(chatEmoji.getStateValue());
        }
        return view;
    }
}
