package com.sds.android.ttpod.adapter.p069a;

import android.os.SystemClock;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.widget.CheckImageView;

/* renamed from: com.sds.android.ttpod.adapter.a.e */
/* loaded from: classes.dex */
public final class ShareItemViewHolder {

    /* renamed from: a */
    private final ImageView ivIcon;

    /* renamed from: b */
    private final CheckImageView ckChoose;

    /* renamed from: c */
    private final TextView tvTitle;

    /* renamed from: d */
    private final TextView tvSize;

    /* renamed from: e */
    private final TextView tvSpeed;

    /* renamed from: f */
    private final TextView tvReceiver;

    /* renamed from: g */
    private final TextView tvAction;

    /* renamed from: h */
    private final RelativeLayout mediaListItemLayout;

    /* renamed from: i */
    private final ProgressBar progressBar;

    /* renamed from: j */
    private TransmittableMediaItem transmittableMediaItem2;

    /* renamed from: k */
    private ActionCallback actionCallback;

    /* compiled from: ShareItemViewHolder.java */
    /* renamed from: com.sds.android.ttpod.adapter.a.e$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void executeDeleteMediaItem(TransmittableMediaItem transmittableMediaItem);

        /* renamed from: a */
        void updateContent45(boolean z, TransmittableMediaItem transmittableMediaItem);
    }

    public ShareItemViewHolder(View view, int i, ActionCallback interfaceC0961a) {
        this.actionCallback = interfaceC0961a;
        this.mediaListItemLayout = (RelativeLayout) view.findViewById(R.id.media_list_item_layout);
        this.ivIcon = (ImageView) view.findViewById(R.id.iv_icon);
        this.ckChoose = (CheckImageView) view.findViewById(R.id.ck_choose);
        this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
        this.tvSize = (TextView) view.findViewById(R.id.tv_size);
        this.tvSpeed = (TextView) view.findViewById(R.id.tv_speed);
        this.tvReceiver = (TextView) view.findViewById(R.id.tv_receiver);
        this.tvAction = (TextView) view.findViewById(R.id.tv_action);
        this.progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
        this.progressBar.setMax(100);
        if (i == 1) {
            this.progressBar.setVisibility(View.GONE);
            this.tvSpeed.setVisibility(View.GONE);
            this.tvReceiver.setVisibility(View.GONE);
            this.tvAction.setVisibility(View.GONE);
            this.ckChoose.setOnCheckedChangeListener(new CheckImageView.OnCheckedChangeListener() { // from class: com.sds.android.ttpod.adapter.a.e.1
                @Override // com.sds.android.ttpod.widget.CheckImageView.InterfaceC2165a
                /* renamed from: a */
                public void onChecked(CheckImageView checkImageView, boolean checked, boolean manual) {
                    if (ShareItemViewHolder.this.actionCallback != null) {
                        ShareItemViewHolder.this.actionCallback.updateContent45(checked, ShareItemViewHolder.this.transmittableMediaItem2);
                    }
                }
            });
        } else if (i == 2) {
            this.ckChoose.setVisibility(View.GONE);
            this.tvAction.setVisibility(View.GONE);
        } else if (i == 3) {
            this.ckChoose.setVisibility(View.GONE);
            this.tvReceiver.setVisibility(View.GONE);
            this.tvAction.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.a.e.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (ShareItemViewHolder.this.actionCallback != null) {
                        ShareItemViewHolder.this.actionCallback.executeDeleteMediaItem(ShareItemViewHolder.this.transmittableMediaItem2);
                        ShareItemViewHolder.this.handleTransmittableMediaItem2(ShareItemViewHolder.this.transmittableMediaItem2);
                    }
                }
            });
        }
        this.ckChoose.updateContent(R.drawable.img_checkbox_multiselect_unchecked, R.drawable.img_checkbox_multiselect_checked);
    }

    /* renamed from: a */
    public void performAction() {
        this.ckChoose.setEnabled(false);
    }

    /* renamed from: c */
    private void handleTransmittableMediaItem4(TransmittableMediaItem transmittableMediaItem) {
        this.transmittableMediaItem2 = transmittableMediaItem;
        MediaItem getMediaItem = transmittableMediaItem.getMediaItem();
        String localDataSource = getMediaItem.getLocalDataSource();
        this.tvTitle.setText(FileUtils.getFilename(localDataSource));
        long size = getMediaItem.getSize();
        if (size <= 0) {
            size = FileUtils.getFolderSize(localDataSource);
            getMediaItem.setSize(size);
        }
        this.tvSize.setText(Formatter.formatFileSize(this.mediaListItemLayout.getContext(), size));
    }

    /* renamed from: a */
    public void handleTransmittableMediaItem6(TransmittableMediaItem transmittableMediaItem, boolean z) {
        handleTransmittableMediaItem4(transmittableMediaItem);
        this.ckChoose.setChecked(z);
    }

    /* renamed from: a */
    public void handleTransmittableMediaItem7(TransmittableMediaItem transmittableMediaItem) {
        handleTransmittableMediaItem4(transmittableMediaItem);
        if (transmittableMediaItem.getVelocity() == null) {
            this.tvSpeed.setText("");
        } else {
            Velocity getVelocity = transmittableMediaItem.getVelocity();
            transmittableMediaItem.setTimeMs(SystemClock.currentThreadTimeMillis());
            this.tvSpeed.setText(getVelocity.buildText3());
        }
        this.progressBar.setProgress(transmittableMediaItem.getStateValue());
        if (transmittableMediaItem.getStateValue() == 100) {
            this.tvSpeed.setText(R.string.share_send_complete);
        }
        if (transmittableMediaItem.getStateType() == TransmittableMediaItem.StateType.TRANSMIT_CANCELLED) {
            this.tvSpeed.setText(R.string.share_receive_cancelled);
        }
        if (transmittableMediaItem.getStateType() == TransmittableMediaItem.StateType.TRANSMIT_FAILED) {
            this.tvSpeed.setText(R.string.share_send_failed);
        }
        this.tvReceiver.setText("接收者：" + transmittableMediaItem.getText2());
    }

    /* renamed from: b */
    public void handleTransmittableMediaItem5(TransmittableMediaItem transmittableMediaItem) {
        handleTransmittableMediaItem4(transmittableMediaItem);
        handleTransmittableMediaItem2(transmittableMediaItem);
        this.progressBar.setProgress(transmittableMediaItem.getStateValue());
    }

    /* renamed from: d */
    private void handleTransmittableMediaItem3(TransmittableMediaItem transmittableMediaItem) {
        Velocity getVelocity = transmittableMediaItem.getVelocity();
        if (getVelocity != null) {
            transmittableMediaItem.setTimeMs(SystemClock.currentThreadTimeMillis());
            this.tvSpeed.setText(getVelocity.buildText3());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void handleTransmittableMediaItem2(TransmittableMediaItem transmittableMediaItem) {
        switch (transmittableMediaItem.getStateType()) {
            case TRANSMIT_IDLE:
                this.tvSpeed.setText("");
                this.tvAction.setText(R.string.share_receive);
                this.tvAction.setBackgroundResource(R.drawable.xml_background_apshare_receive);
                return;
            case WAITING:
                this.tvSpeed.setText("");
                this.tvAction.setText(R.string.share_cancel);
                this.tvAction.setBackgroundResource(R.drawable.xml_background_apshare_cancel);
                return;
            case TRANSMITTING:
                handleTransmittableMediaItem3(transmittableMediaItem);
                this.tvAction.setText(R.string.share_cancel);
                this.tvAction.setBackgroundResource(R.drawable.xml_background_apshare_cancel);
                return;
            case TRANSMIT_FINISHED:
                this.tvSpeed.setText(R.string.share_receive_complete);
                this.progressBar.setProgress(100);
                this.tvAction.setText(R.string.delete);
                this.tvAction.setBackgroundResource(R.drawable.xml_background_apshare_delete);
                return;
            case TRANSMIT_FAILED:
                this.tvSpeed.setText(R.string.share_receive_failed);
                this.tvAction.setText(R.string.share_failed);
                this.tvAction.setBackgroundResource(R.drawable.xml_background_apshare_cancel);
                return;
            case TRANSMIT_CANCELLED:
                this.tvSpeed.setText(R.string.share_receive_cancelled);
                this.tvAction.setText(R.string.share_receive);
                this.tvAction.setBackgroundResource(R.drawable.xml_background_apshare_receive);
                transmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMIT_IDLE);
                return;
            default:
                return;
        }
    }
}
