package com.sds.android.ttpod.adapter.p069a;

import android.content.Context;
import android.os.SystemClock;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.component.apshare.ApShareUtils;
import com.sds.android.ttpod.component.apshare.DataTransferListener;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.adapter.a.d */
/* loaded from: classes.dex */
public class ApSharingAdapter extends ApShareBaseAdapter implements DataTransferListener {

    /* renamed from: b */
    private HashMap<Long, Velocity> velocityMap;

    /* renamed from: c */
    private ActionCallback13 actionCallback13;

    /* compiled from: ApSharingAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.a.d$a */
    /* loaded from: classes.dex */
    public interface ActionCallback13 {
        void onTransmitBegin(TransmittableMediaItem transmittableMediaItem);

        void onTransmitComplete(TransmittableMediaItem transmittableMediaItem);
    }

    public ApSharingAdapter(Context context) {
        super(context);
        this.velocityMap = new HashMap<>();
        this.transmittableMediaItemList = new ArrayList<>();
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: a */
    protected void handleShareItemViewHolder(ShareItemViewHolder shareItemViewHolder, TransmittableMediaItem transmittableMediaItem) {
        shareItemViewHolder.handleTransmittableMediaItem7(transmittableMediaItem);
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: b */
    protected int computeValue25() {
        return 2;
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: d */
    public void handleTransmittableMediaItem(TransmittableMediaItem transmittableMediaItem) {
        if (transmittableMediaItem != null && transmittableMediaItem.getMediaItem() != null) {
            transmittableMediaItem.setText4(transmittableMediaItem.getMediaItem().getID() + SystemClock.currentThreadTimeMillis());
            refreshListData10(transmittableMediaItem);
            this.actionCallback13.onTransmitBegin(transmittableMediaItem);
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: a */
    public void refreshListData6(TransmittableMediaItem transmittableMediaItem, long j) {
        ApShareUtils.handleTransmittableMediaItemList(this.transmittableMediaItemList, transmittableMediaItem, j);
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: e */
    public void refreshListData5(TransmittableMediaItem transmittableMediaItem) {
        TransmittableMediaItem getTransmittableMediaItem = ApShareUtils.getTransmittableMediaItem(this.transmittableMediaItemList, transmittableMediaItem.getMediaItem().getID());
        if (getTransmittableMediaItem != null) {
            getTransmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_FINISHED);
            getTransmittableMediaItem.setStateValue(100);
            notifyDataSetChanged();
            this.actionCallback13.onTransmitComplete(getTransmittableMediaItem);
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: f */
    public void refreshListData4(TransmittableMediaItem transmittableMediaItem) {
        TransmittableMediaItem getTransmittableMediaItem = ApShareUtils.getTransmittableMediaItem(this.transmittableMediaItemList, transmittableMediaItem.getMediaItem().getID());
        LogUtils.info("ApSharingAdapter", "[apshare]-transfer failed");
        if (getTransmittableMediaItem != null) {
            getTransmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_FAILED);
            notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: g */
    public void refreshListData3(TransmittableMediaItem transmittableMediaItem) {
        TransmittableMediaItem getTransmittableMediaItem = ApShareUtils.getTransmittableMediaItem(this.transmittableMediaItemList, transmittableMediaItem.getMediaItem().getID());
        LogUtils.info("ApSharingAdapter", "[apshare]-transfer cancelled");
        if (getTransmittableMediaItem != null) {
            getTransmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_CANCELLED);
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void setActionCallback13(ActionCallback13 interfaceC0957a) {
        this.actionCallback13 = interfaceC0957a;
    }
}
