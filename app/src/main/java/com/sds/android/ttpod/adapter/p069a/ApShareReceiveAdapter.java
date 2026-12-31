package com.sds.android.ttpod.adapter.p069a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.apshare.ApShareUtils;
import com.sds.android.ttpod.component.apshare.DataTransferListener;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.fragment.apshare.ApShareReceiveFragment;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.a.c */
/* loaded from: classes.dex */
public class ApShareReceiveAdapter extends ApShareBaseAdapter implements ShareItemViewHolder.ActionCallback, DataTransferListener {

    /* renamed from: b */
    private Handler handler;

    /* renamed from: c */
    private TransmittableMediaItem.StateType enumC1381a;

    /* renamed from: d */
    private List<TransmittableMediaItem> transmittableMediaItemList2;

    /* renamed from: e */
    private TransmittableMediaItem transmittableMediaItem;

    /* renamed from: f */
    private long timeMs;

    public ApShareReceiveAdapter(Context context, Handler handler) {
        super(context);
        this.enumC1381a = TransmittableMediaItem.StateType.TRANSMIT_IDLE;
        this.transmittableMediaItemList2 = new ArrayList();
        this.handler = handler;
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: a */
    protected void handleShareItemViewHolder(ShareItemViewHolder shareItemViewHolder, TransmittableMediaItem transmittableMediaItem) {
        shareItemViewHolder.handleTransmittableMediaItem5(transmittableMediaItem);
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter
    /* renamed from: b */
    protected int computeValue25() {
        return 3;
    }

    @Override // com.sds.android.ttpod.adapter.p069a.ApShareBaseAdapter, com.sds.android.ttpod.adapter.p069a.ShareItemViewHolder.InterfaceC0961a
    /* renamed from: a */
    public void executeDeleteMediaItem(final TransmittableMediaItem transmittableMediaItem) {
        LogUtils.info("ApShareReceiveAdapter", "onActionClicked size=%d title=%s state=%s", Integer.valueOf(this.transmittableMediaItemList2.size()), transmittableMediaItem.getMediaItem().getTitle(), transmittableMediaItem.getStateType().toString());
        switch (transmittableMediaItem.getStateType()) {
            case TRANSMIT_IDLE:
                this.transmittableMediaItemList2.add(transmittableMediaItem);
                transmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMITTING);
                break;
            case TRANSMITTING:
            case WAITING:
                transmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_IDLE);
                if (this.transmittableMediaItem == transmittableMediaItem) {
                    handleTransmittableMediaItem8(transmittableMediaItem);
                    this.transmittableMediaItem = null;
                    this.enumC1381a = TransmittableMediaItem.StateType.TRANSMIT_IDLE;
                }
                FileUtils.exists(transmittableMediaItem.getMediaItem().getLocalDataSource());
                break;
            case TRANSMIT_FINISHED:
                MessageDialog messageDialog = new MessageDialog(getContextValue(), getContextValue().getString(R.string.remove_confirm, FileUtils.getFilename(transmittableMediaItem.getMediaItem().getLocalDataSource())), new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.adapter.a.c.1
                    @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void onClick(MessageDialog messageDialog2) {
                        transmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_IDLE);
                        FileUtils.exists(transmittableMediaItem.getMediaItem().getLocalDataSource());
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_MEDIA_ITEM, MediaStorage.GROUP_ID_RECENTLY_ADD, transmittableMediaItem.getMediaItem(), true));
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_MEDIA_ITEM, MediaStorage.GROUP_ID_ALL_LOCAL, transmittableMediaItem.getMediaItem(), true));
                        transmittableMediaItem.setStateValue(0);
                        ApShareReceiveAdapter.this.notifyDataSetChanged();
                    }
                }, (BaseDialog.OnClickListener<MessageDialog>) null);
                messageDialog.setTitle(R.string.prompt_title);
                messageDialog.show();
                break;
            case TRANSMIT_FAILED:
                this.transmittableMediaItemList2.add(transmittableMediaItem);
                transmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMITTING);
                break;
        }
        performAction2();
    }

    /* renamed from: h */
    private void handleTransmittableMediaItem8(TransmittableMediaItem transmittableMediaItem) {
        this.handler.sendMessage(this.handler.obtainMessage(ApShareReceiveFragment.WHAT_DOWNLOAD_CANCELED));
        this.enumC1381a = TransmittableMediaItem.StateType.TRANSMIT_IDLE;
    }

    /* renamed from: e */
    private void performAction2() {
        LogUtils.info("ApShareReceiveAdapter", "state = " + this.enumC1381a + ", size =" + this.transmittableMediaItemList2.size());
        if (this.handler != null && this.enumC1381a == TransmittableMediaItem.StateType.TRANSMIT_IDLE && this.transmittableMediaItemList2.size() > 0) {
            this.transmittableMediaItem = this.transmittableMediaItemList2.remove(0);
            this.handler.sendMessage(getMessage(100, this.transmittableMediaItem));
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: d */
    public void handleTransmittableMediaItem(TransmittableMediaItem transmittableMediaItem) {
        if (transmittableMediaItem != null && transmittableMediaItem.getMediaItem() != null) {
            transmittableMediaItem.setText4(transmittableMediaItem.getMediaItem().getID());
            transmittableMediaItem.setTimeMs(SystemClock.currentThreadTimeMillis());
            refreshListData11(transmittableMediaItem);
        }
        this.timeMs = SystemClock.elapsedRealtime();
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: a */
    public void refreshListData6(TransmittableMediaItem transmittableMediaItem, long j) {
        this.enumC1381a = TransmittableMediaItem.StateType.TRANSMITTING;
        ApShareUtils.handleTransmittableMediaItemList(this.transmittableMediaItemList, transmittableMediaItem, j);
        if (SystemClock.elapsedRealtime() - this.timeMs > 400) {
            notifyDataSetChanged();
            this.timeMs = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: e */
    public void refreshListData5(TransmittableMediaItem transmittableMediaItem) {
        TransmittableMediaItem getTransmittableMediaItem = ApShareUtils.getTransmittableMediaItem(this.transmittableMediaItemList, transmittableMediaItem.getMediaItem().getID());
        if (getTransmittableMediaItem != null) {
            getTransmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_FINISHED);
            getTransmittableMediaItem.setStateValue(100);
            notifyDataSetChanged();
            getTransmittableMediaItem.setVelocity((Velocity) null);
        }
        this.enumC1381a = TransmittableMediaItem.StateType.TRANSMIT_IDLE;
        performAction2();
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: f */
    public void refreshListData4(TransmittableMediaItem transmittableMediaItem) {
    }

    @Override // com.sds.android.ttpod.component.apshare.DataTransferListener
    /* renamed from: g */
    public void refreshListData3(TransmittableMediaItem transmittableMediaItem) {
        TransmittableMediaItem getTransmittableMediaItem = ApShareUtils.getTransmittableMediaItem(this.transmittableMediaItemList, transmittableMediaItem.getMediaItem().getID());
        if (getTransmittableMediaItem != null) {
            getTransmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_CANCELLED);
            getTransmittableMediaItem.setStateValue(0);
            notifyDataSetChanged();
            getTransmittableMediaItem.setVelocity((Velocity) null);
        }
        this.enumC1381a = TransmittableMediaItem.StateType.TRANSMIT_IDLE;
        performAction2();
    }

    /* renamed from: a */
    private Message getMessage(int i, Object obj) {
        if (this.handler != null) {
            Message obtainMessage = this.handler.obtainMessage();
            obtainMessage.what = i;
            obtainMessage.obj = obj;
            return obtainMessage;
        }
        return null;
    }

    /* renamed from: c */
    public void refreshListData2() {
        for (TransmittableMediaItem transmittableMediaItem : this.transmittableMediaItemList2) {
            transmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_IDLE);
        }
        this.transmittableMediaItemList2.clear();
        if (this.transmittableMediaItem != null) {
            handleTransmittableMediaItem8(this.transmittableMediaItem);
            this.transmittableMediaItem = null;
        }
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public void refreshListData() {
        Iterator<TransmittableMediaItem> it = this.transmittableMediaItemList.iterator();
        while (it.hasNext()) {
            TransmittableMediaItem next = it.next();
            TransmittableMediaItem.StateType getStateType = next.getStateType();
            if (getStateType == TransmittableMediaItem.StateType.TRANSMIT_IDLE || getStateType == TransmittableMediaItem.StateType.TRANSMIT_FAILED) {
                this.transmittableMediaItemList2.add(next);
                next.setStateType(TransmittableMediaItem.StateType.WAITING);
            }
        }
        notifyDataSetChanged();
        performAction2();
    }
}
