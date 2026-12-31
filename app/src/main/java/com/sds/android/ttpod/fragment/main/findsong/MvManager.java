package com.sds.android.ttpod.fragment.main.findsong;

import android.content.Context;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.ttpod.R;


import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.p126h.UnicomFlowUtil;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.io.File;
import java.util.List;

/* renamed from: com.sds.android.ttpod.fragment.main.findsong.a */
/* loaded from: classes.dex */
public class MvManager {

    /* renamed from: a */
    private static boolean isEnabled;

    /* renamed from: a */
    public static void handleContext2(final Context context, final MvPopupDialogCallBack mvPopupDialogCallBack, final int i) {
        if (isEnabled) {
            handleContext(context, mvPopupDialogCallBack, i);
            return;
        }
        int i2 = i == 0 ? R.string.play_mv_warning : R.string.download_mv_warning;
        int i3 = i == 0 ? R.string.continue_play : R.string.continue_download;
        MessageDialog messageDialog = new MessageDialog(context, i2, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.fragment.main.findsong.a.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MessageDialog messageDialog2) {
                boolean unused = MvManager.isEnabled = true;
                messageDialog2.dismiss();
                MvManager.handleContext(context, mvPopupDialogCallBack, i);
            }
        }, (BaseDialog.OnClickListener<MessageDialog>) null);
        messageDialog.setOKButtonText(i3);
        messageDialog.setTitle(R.string.prompt_title);
        messageDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void handleContext(Context context, MvPopupDialogCallBack mvPopupDialogCallBack, int i) {
        if (1 == i && UnicomFlowUtil.isUnicomSimCard()) {
            savePreferenceValue2(context, mvPopupDialogCallBack);
        } else {
            mvPopupDialogCallBack.onSuccess();
        }
    }

    /* renamed from: a */
    private static void savePreferenceValue2(final Context context, final MvPopupDialogCallBack mvPopupDialogCallBack) {
        if (!Preferences.isUnicomFlow2g3gMvDialog()) {
            mvPopupDialogCallBack.onSuccess();
        }
    }

    /* renamed from: e */
    private static void savePreferenceValue(Context context, final MvPopupDialogCallBack mvPopupDialogCallBack, final int i) {
        if (i == 2 ? !Preferences.isUnicomFlowSongMvDialog() : !Preferences.isUnicomFlowProxyMvDialog()) {
            mvPopupDialogCallBack.onSuccess();
            return;
        }
    }

    /* renamed from: b */
    public static void showMv(Context context, MvPopupDialogCallBack mvPopupDialogCallBack, int i) {
        showActionPopup(context, mvPopupDialogCallBack, i, 2);
    }

    /* renamed from: a */
    public static void showActionPopup(Context context, MvPopupDialogCallBack mvPopupDialogCallBack, int i, int i2) {
        if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            PopupsUtils.showPopup2(context.getString(R.string.cannot_play_for_network_error));
        } else if (2 == EnvironmentUtils.DeviceConfig.getNetworkType()) {
            mvPopupDialogCallBack.onSuccess();
        } else if (UnicomFlowUtil.isUnicomSimCard() && HttpRequest.isProxy()) {
            if (i == 0) {
                savePreferenceValue(context, mvPopupDialogCallBack, i2);
            } else {
                mvPopupDialogCallBack.onSuccess();
            }
        } else {
            handleContext2(context, mvPopupDialogCallBack, i);
        }
    }

    /* renamed from: a */
    public static void executeAddDownloadTask(MediaItem mediaItem) {
        String buildText = buildText(mediaItem);
        DownloadTaskInfo createDownloadTaskInfo = DownloadUtils.createDownloadTaskInfo(buildText, TTPodConfig.getMvPath() + File.separator + (mediaItem.getArtist() + " - " + mediaItem.getTitle()) + ("." + FileUtils.getSuffix(FileUtils.getFilename(buildText))), 0L, mediaItem.getTitle(), DownloadTaskInfo.TYPE_VIDEO, true, "mv_channel");
        createDownloadTaskInfo.setTag(buildText);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_DOWNLOAD_TASK, createDownloadTaskInfo));
    }

    /* renamed from: b */
    public static String buildText(MediaItem mediaItem) {
        OnlineMediaItem onlineMediaItem;
        List<OnlineMediaItem.Url> mVUrls;
        if (mediaItem == null || (onlineMediaItem = (OnlineMediaItem) JSONUtils.fromJson(mediaItem.getExtra(), OnlineMediaItem.class)) == null || (mVUrls = onlineMediaItem.getMVUrls()) == null || mVUrls.isEmpty()) {
            return "";
        }
        return mVUrls.get(0).getUrl();
    }
}
