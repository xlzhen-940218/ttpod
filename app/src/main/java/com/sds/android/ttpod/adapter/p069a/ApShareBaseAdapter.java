package com.sds.android.ttpod.adapter.p069a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p069a.ShareItemViewHolder;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.a.a */
/* loaded from: classes.dex */
public abstract class ApShareBaseAdapter extends BaseAdapter implements ShareItemViewHolder.ActionCallback {

    /* renamed from: a */
    protected ArrayList<TransmittableMediaItem> transmittableMediaItemList = new ArrayList<>();

    /* renamed from: b */
    private Context context;

    /* renamed from: a */
    protected abstract void handleShareItemViewHolder(ShareItemViewHolder shareItemViewHolder, TransmittableMediaItem transmittableMediaItem);

    /* renamed from: b */
    protected abstract int computeValue25();

    public ApShareBaseAdapter(Context context) {
        this.context = context;
    }

    /* renamed from: a */
    public Context getContextValue() {
        return this.context;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public TransmittableMediaItem getItem(int i) {
        return this.transmittableMediaItemList.get(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.transmittableMediaItemList.size();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ShareItemViewHolder shareItemViewHolder;
        if (view == null) {
            view = LayoutInflater.from(this.context).inflate(R.layout.apshare_media_list_item, (ViewGroup) null);
            shareItemViewHolder = new ShareItemViewHolder(view, computeValue25(), this);
            view.setTag(shareItemViewHolder);
        } else {
            shareItemViewHolder = (ShareItemViewHolder) view.getTag();
        }
        handleShareItemViewHolder(shareItemViewHolder, getItem(i));
        return view;
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ShareItemViewHolder.InterfaceC0961a
    /* renamed from: a */
    public void updateContent45(boolean z, TransmittableMediaItem transmittableMediaItem) {
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ShareItemViewHolder.InterfaceC0961a
    /* renamed from: a */
    public void executeDeleteMediaItem(TransmittableMediaItem transmittableMediaItem) {
    }

    /* renamed from: b */
    public void refreshListData11(TransmittableMediaItem transmittableMediaItem) {
        if (transmittableMediaItem != null) {
            Iterator<TransmittableMediaItem> it = this.transmittableMediaItemList.iterator();
            while (it.hasNext()) {
                if (transmittableMediaItem.getText4().equals(it.next().getText4())) {
                    return;
                }
            }
            this.transmittableMediaItemList.add(transmittableMediaItem);
            notifyDataSetChanged();
        }
    }

    /* renamed from: c */
    public void refreshListData10(TransmittableMediaItem transmittableMediaItem) {
        if (transmittableMediaItem != null) {
            Iterator<TransmittableMediaItem> it = this.transmittableMediaItemList.iterator();
            while (it.hasNext()) {
                if (transmittableMediaItem.getText4().equals(it.next().getText4())) {
                    return;
                }
            }
            this.transmittableMediaItemList.add(0, transmittableMediaItem);
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void refreshListData13(List<TransmittableMediaItem> list) {
        this.transmittableMediaItemList.clear();
        if (list != null) {
            for (TransmittableMediaItem transmittableMediaItem : list) {
                this.transmittableMediaItemList.add(transmittableMediaItem);
            }
        }
        notifyDataSetChanged();
    }
}
