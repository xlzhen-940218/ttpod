package com.sds.android.ttpod.adapter.p069a;

import android.content.Context;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.a.b */
/* loaded from: classes.dex */
public class ApShareChooseAdapter extends ApShareBaseAdapter {

    /* renamed from: b */
    private HashMap<String, MediaItem> mediaItemMap;

    /* renamed from: c */
    private ActionCallback12 actionCallback12;

    /* renamed from: d */
    private boolean isEnabled27;

    /* compiled from: ApShareChooseAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.a.b$a */
    /* loaded from: classes.dex */
    public interface ActionCallback12 {
        void onChooseAmountChanged();
    }

    public ApShareChooseAdapter(Context context, ActionCallback12 interfaceC0954a) {
        super(context);
        this.mediaItemMap = new HashMap<>();
        this.isEnabled27 = false;
        this.actionCallback12 = interfaceC0954a;
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: b */
    protected int computeValue25() {
        return 1;
    }

    /* renamed from: c */
    public boolean checkCondition19() {
        return this.transmittableMediaItemList.size() <= this.mediaItemMap.size();
    }

    /* renamed from: d */
    public int computeValue21() {
        return this.mediaItemMap.size();
    }

    /* renamed from: a */
    public void refreshListData9(boolean z) {
        if (z) {
            Iterator<TransmittableMediaItem> it = this.transmittableMediaItemList.iterator();
            while (it.hasNext()) {
                MediaItem getMediaItem = it.next().getMediaItem();
                if (!this.mediaItemMap.containsKey(getMediaItem.getID())) {
                    this.mediaItemMap.put(getMediaItem.getID(), getMediaItem);
                }
            }
        } else {
            this.mediaItemMap.clear();
        }
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public void refreshListData8(TransmittableMediaItem transmittableMediaItem) {
        MediaItem getMediaItem = transmittableMediaItem.getMediaItem();
        String id = getMediaItem.getID();
        if (this.mediaItemMap.containsKey(id)) {
            this.mediaItemMap.remove(id);
        } else {
            this.mediaItemMap.put(id, getMediaItem);
        }
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public ArrayList<MediaItem> getMediaItemList2() {
        ArrayList<MediaItem> arrayList = new ArrayList<>(this.mediaItemMap.size());
        Iterator<TransmittableMediaItem> it = this.transmittableMediaItemList.iterator();
        while (it.hasNext()) {
            MediaItem getMediaItem = it.next().getMediaItem();
            if (this.mediaItemMap.containsKey(getMediaItem.getID())) {
                arrayList.add(getMediaItem);
                if (getMediaItem.getSize() <= 0) {
                    getMediaItem.setSize(FileUtils.getFolderSize(getMediaItem.getLocalDataSource()));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public void refreshListData7() {
        this.isEnabled27 = true;
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: a */
    public void refreshListData13(List<TransmittableMediaItem> list) {
        super.refreshListData13(list);
        refreshListData9(true);
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: a */
    protected void handleShareItemViewHolder(ShareItemViewHolder shareItemViewHolder, TransmittableMediaItem transmittableMediaItem) {
        if (this.isEnabled27) {
            shareItemViewHolder.performAction();
        }
        shareItemViewHolder.handleTransmittableMediaItem6(transmittableMediaItem, this.mediaItemMap.containsKey(transmittableMediaItem.getMediaItem().getID()));
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter, com.sds.android.ttpod.adapter.p069a.ShareItemViewHolder.InterfaceC0961a
    /* renamed from: a */
    public void updateContent45(boolean z, TransmittableMediaItem transmittableMediaItem) {
        super.updateContent45(z, transmittableMediaItem);
        MediaItem getMediaItem = transmittableMediaItem.getMediaItem();
        if (z) {
            this.mediaItemMap.put(getMediaItem.getID(), getMediaItem);
        } else {
            this.mediaItemMap.remove(getMediaItem.getID());
        }
        this.actionCallback12.onChooseAmountChanged();
    }
}
