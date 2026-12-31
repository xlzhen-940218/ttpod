package com.sds.android.ttpod.component.p086c;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;

import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.TTPodApplication;
import com.sds.android.ttpod.ThirdParty.update.VersionUpdateConst;
import com.sds.android.ttpod.component.OnlineMediaUrlWrapper;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.p106a.ListUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaItemUtils;
import com.sds.android.ttpod.framework.p106a.p107a.SAction;
import com.sds.android.ttpod.framework.p106a.p107a.SPage;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;


/* renamed from: com.sds.android.ttpod.component.c.b */
/* loaded from: classes.dex */
public final class DownloadMenuHandler {

    /* renamed from: a */
    private static final String TAG = DownloadMenuHandler.class.getSimpleName();

    /* renamed from: b */
    private static SparseArray<AudioQuality> audioQualityMap = new SparseArray<>();

    /* renamed from: c */
    private static final String[] CONST_STRING_ARRAY = TTPodApplication.getApplication().getResources().getStringArray(R.array.song_quality_list);

    /* renamed from: d */
    private Activity activity;

    /* renamed from: e */
    private List<MediaItem> mediaItemList;

    /* renamed from: f */
    private String text;

    /* renamed from: g */
    private SAction sAction = SAction.ACTION_NONE;

    static {
        audioQualityMap.put(0, AudioQuality.LOSSLESS);
        audioQualityMap.put(1, AudioQuality.SUPER);
        audioQualityMap.put(2, AudioQuality.STANDARD);
        audioQualityMap.put(3, AudioQuality.COMPRESSED);
    }

    public DownloadMenuHandler(Activity activity) {
        this.activity = activity;
    }

    /* renamed from: a */
    public void setSAction(SAction sAction) {
        this.sAction = sAction;
    }

    /* renamed from: a */
    public void showActionPopup(List<MediaItem> list) {
        if (ListUtils.isEmpty(list)) {
            if (EnvironmentUtils.AppConfig.getTestMode()) {
                throw new IllegalArgumentException("mediaItem should not be null");
            }
            LogUtils.error(TAG, "handleSongListDownload mediaItem should not be null");
            return;
        }
        this.mediaItemList = list;
        if (computeValue() <= 0) {
            PopupsUtils.showPopup2("已经下载?");
        } else if (!EnvironmentUtils.DeviceConfig.isConnected()) {
            PopupsUtils.updateContent((int) R.string.network_unavailable);
        } else {
            PopupsUtils.getListDialog3(this.activity, getActionItemList(), this.activity.getString(R.string.title_choose_download_playlist, new Object[]{Integer.valueOf(computeValue())}), requestAsynAddDownloadTaskList());
        }
    }

    /* renamed from: a */
    public void savePreferenceValue(MediaItem mediaItem, String str) {
        if (mediaItem == null) {
            if (EnvironmentUtils.AppConfig.getTestMode()) {
                throw new IllegalArgumentException("mediaItem should not be null");
            }
            LogUtils.error(TAG, "handleSingleSongDownload mediaItem should not be null");
            return;
        }
        this.mediaItemList = new ArrayList(1);
        this.mediaItemList.add(mediaItem);
        this.text = str;
        String extra = mediaItem.getExtra();
        if (extra != null && !this.activity.isFinishing()) {
            OnlineMediaItem onlineMediaItem = JSONUtils.fromJson(extra,  OnlineMediaItem.class);
            if (onlineMediaItem == null) {
                LogUtils.error(TAG, "cast to onlineMediaItem is null");
                return;
            }
            AudioQuality getAutoDownloadAudioQuality = Preferences.getAutoDownloadAudioQuality();
            if (getAutoDownloadAudioQuality != AudioQuality.UNDEFINED) {
                handleMediaItem(mediaItem, SPage.PAGE_NONE);
                executeAddDownloadTask(onlineMediaItem, mediaItem, getUrl(onlineMediaItem, getAutoDownloadAudioQuality));
                return;
            }
            handleMediaItem(mediaItem, SPage.PAGE_DIALOG_DOWNLOAD);
            initDialogListFooterRemember(mediaItem, onlineMediaItem);
        }
    }

    /* renamed from: a */
    private void handleMediaItem(MediaItem mediaItem, SPage sPage) {

    }

    /* renamed from: a */
    private ActionItem.ActionCallback requestAsynAddDownloadTaskList() {
        return new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.c.b.1
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i) {
                AudioQuality getAudioQuality = DownloadMenuHandler.this.getAudioQuality(actionItem.getStateValue());
                if (DownloadMenuHandler.this.sAction != SAction.ACTION_NONE) {

                }
                List getDownloadTaskInfoList = DownloadMenuHandler.this.getDownloadTaskInfoList(DownloadMenuHandler.this.mediaItemList, getAudioQuality);
                CommandCenter.getInstance().execute(new Command(CommandID.ASYN_ADD_DOWNLOAD_TASK_LIST, getDownloadTaskInfoList, false));
                PopupsUtils.showPopup2(DownloadMenuHandler.this.activity.getString(R.string.toast_download_songs, new Object[]{Integer.valueOf(getDownloadTaskInfoList.size())}));
            }
        };
    }

    /* renamed from: b */
    private int computeValue() {
        int i = 0;
        Iterator<MediaItem> it = this.mediaItemList.iterator();
        while (true) {
            int i2 = i;
            if (it.hasNext()) {
                i = StringUtils.isEmpty(it.next().getLocalDataSource()) ? i2 + 1 : i2;
            } else {
                return i2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AudioQuality getAudioQuality(int i) {
        return audioQualityMap.get(i);
    }

    /* renamed from: c */
    private List<ActionItem> getActionItemList() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < CONST_STRING_ARRAY.length; i++) {
            if (!checkCondition(i)) {
                ActionItem actionItem = new ActionItem(i, 0, requestGetTotalDownloadFileSize(i));
                handleActionItem(actionItem);
                arrayList.add(actionItem);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void handleActionItem(ActionItem actionItem) {
        switch (actionItem.getStateValue()) {
            case 0:
                actionItem.getT5(R.string.icon_text_wusun);
                actionItem.setStateType2(ActionItem.StateType2.TITLE_ICON);
                return;
            case 1:
                actionItem.getT5(R.string.icon_text_gaozhi);
                actionItem.setStateType2(ActionItem.StateType2.TITLE_ICON);
                return;
            default:
                actionItem.setStateType2(ActionItem.StateType2.NO_ICON);
                return;
        }
    }

    /* renamed from: b */
    private String requestGetTotalDownloadFileSize(int i) {
        return String.format(CONST_STRING_ARRAY[i], Float.valueOf(((float) ((Long) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_TOTAL_DOWNLOAD_FILE_SIZE, this.mediaItemList, getAudioQuality(i)), Long.class)).longValue()) / 1048576.0f));
    }

    /* renamed from: c */
    private boolean checkCondition(int i) {
        if (this.mediaItemList.size() > 1) {
            return false;
        }
        OnlineMediaItem onlineMediaItem = (OnlineMediaItem) JSONUtils.fromJson(this.mediaItemList.get(0).getExtra(), OnlineMediaItem.class);
        if (onlineMediaItem == null) {
            return true;
        }
        if (i == 0) {
            return onlineMediaItem.getLLUrls() == null || onlineMediaItem.getLLUrls().isEmpty();
        } else if (i == 1) {
            OnlineMediaItem.Url getDownloadUrl = OnlineMediaItemUtils.getDownloadUrl(onlineMediaItem, AudioQuality.SUPER);
            return getDownloadUrl == null || getDownloadUrl.getBitrate() < AudioQuality.bitrateRange(AudioQuality.SUPER)[0];
        } else {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<DownloadTaskInfo> getDownloadTaskInfoList(List<MediaItem> list, AudioQuality audioQuality) {
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!StringUtils.isEmpty(((MediaItem) arrayList.get(size)).getLocalDataSource())) {
                arrayList.remove(size);
            } else {
                DownloadTaskInfo createDownloadTaskInfo = DownloadUtils.createDownloadTaskInfo((MediaItem) arrayList.get(size), audioQuality);
                if (createDownloadTaskInfo != null) {
                    if (FileUtils.exists(createDownloadTaskInfo.getSavePath())) {
                        MediaItemUtils.updateLocalPath((MediaItem) arrayList.get(size), createDownloadTaskInfo.getSavePath());
                        MediaStorage.updateMediaItem(this.activity, (MediaItem) arrayList.get(size));
                        arrayList.remove(size);
                    } else {
                        arrayList2.add(createDownloadTaskInfo);
                    }
                }
            }
        }
        Collections.reverse(arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    public void initDialogListFooterRemember(final MediaItem mediaItem, final OnlineMediaItem onlineMediaItem) {
        List<ActionItem> getActionItemList2 = getActionItemList2(onlineMediaItem);
        final View inflate = this.activity.getLayoutInflater().inflate(R.layout.dialog_list_footer_remember, (ViewGroup) null, false);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.c.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.dialog_check_box);
                checkBox.setChecked(!checkBox.isChecked());
            }
        });
        PopupsUtils.getListDialog2(this.activity, getActionItemList2, this.activity.getString(R.string.choose_music_download_quality), new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.c.b.3
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i) {
                if (inflate != null && ((CheckBox) inflate.findViewById(R.id.dialog_check_box)).isChecked()) {
                    Preferences.setAutoDownloadAudioQuality(AudioQuality.quality(((OnlineMediaUrlWrapper) actionItem.getDataValue()).getUrl().getBitrate()));
                }
                OnlineMediaUrlWrapper onlineMediaUrlWrapper = (OnlineMediaUrlWrapper) actionItem.getDataValue();
                OnlineMediaItem.Url getUrl = onlineMediaUrlWrapper.getUrl();

                if (OnlineMediaUrlWrapper.StateType.MEDIA == onlineMediaUrlWrapper.getStateType()) {
                    DownloadMenuHandler.this.executeAddDownloadTask(onlineMediaItem, mediaItem, getUrl);
                }
            }
        }, inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void executeAddDownloadTask(OnlineMediaItem onlineMediaItem, MediaItem mediaItem, OnlineMediaItem.Url url) {
        if (url == null) {
            LogUtils.error(TAG, "downloadSingleSong url is null");
            return;
        }
        DownloadTaskInfo createDownloadTaskInfo = DownloadUtils.createDownloadTaskInfo(mediaItem.getGroupID(), url.getUrl(), OnlineMediaItemUtils.buildDownloadSavePath(onlineMediaItem, url), Long.valueOf(onlineMediaItem.getSongId()), onlineMediaItem.getTitle(), DownloadTaskInfo.TYPE_AUDIO, true, this.text);
        createDownloadTaskInfo.setAudioQuality(AudioQuality.quality(url.getBitrate()).toString());
        createDownloadTaskInfo.setTag(mediaItem);

        createDownloadTaskInfo.setSongType(computeValue2(url));
        CommandCenter.getInstance().execute(new Command(CommandID.ADD_DOWNLOAD_TASK, createDownloadTaskInfo));
    }

    /* renamed from: a */
    private OnlineMediaItem.Url getUrl(OnlineMediaItem onlineMediaItem, AudioQuality audioQuality) {
        List<OnlineMediaItem.Url> downloadUrls = onlineMediaItem.getDownloadUrls();
        List<OnlineMediaItem.Url> lLUrls = onlineMediaItem.getLLUrls();
        ArrayList<OnlineMediaItem.Url> arrayList = new ArrayList();
        if (downloadUrls != null) {
            arrayList.addAll(downloadUrls);
        }
        if (lLUrls != null) {
            arrayList.addAll(lLUrls);
        }
        if (arrayList.isEmpty()) {
            LogUtils.error(TAG, "mediaDownloadUrls is empty, the song may offline");
            return null;
        }
        int[] bitrateRange = AudioQuality.bitrateRange(audioQuality);
        for (OnlineMediaItem.Url url : arrayList) {
            if (url.getBitrate() > bitrateRange[0] && url.getBitrate() <= bitrateRange[1]) {
                return url;
            }
        }
        return (OnlineMediaItem.Url) arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: a */
    private List<ActionItem> getActionItemList2(OnlineMediaItem onlineMediaItem) {
        List<OnlineMediaItem.Url> downloadUrls = onlineMediaItem.getDownloadUrls();
        List<OnlineMediaItem.Url> lLUrls = onlineMediaItem.getLLUrls();
        ArrayList<OnlineMediaItem.Url> arrayList = new ArrayList();
        if (downloadUrls != null) {
            arrayList.addAll(downloadUrls);
        }
        if (lLUrls != null) {
            arrayList.addAll(lLUrls);
        }
        ArrayList arrayList2 = new ArrayList();
        for (OnlineMediaItem.Url url : arrayList) {
            ActionItem actionItem = new ActionItem(url.getUrl().hashCode(), 0, url.getTypeDescription() + " " + url.getSize().replaceAll(VersionUpdateConst.KEY_BAIDU_UPDATE_CATEGORY, ""));
            if (AudioQuality.quality(url.getBitrate()) == AudioQuality.LOSSLESS) {
                actionItem.getT5(R.string.icon_text_wusun);
                actionItem.setStateType2(ActionItem.StateType2.TITLE_ICON);
            } else if (AudioQuality.quality(url.getBitrate()) == AudioQuality.SUPER) {
                actionItem.setStateType2(ActionItem.StateType2.TITLE_ICON);
                actionItem.getT5(R.string.icon_text_gaozhi);
            } else {
                actionItem.setStateType2(ActionItem.StateType2.NO_ICON);
            }
            actionItem.getT3(new OnlineMediaUrlWrapper(OnlineMediaUrlWrapper.StateType.MEDIA, url));
            arrayList2.add(actionItem);
        }
        Collections.reverse(arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    private int computeValue2(OnlineMediaItem.Url url) {
        String[] strArr = {"压缩", "标准", "高品", "超高", "无损"};
        for (int length = strArr.length - 1; length >= 0; length--) {
            if (url.getTypeDescription().contains(strArr[length])) {
                if (length >= 2) {
                    return length + 1;
                } else {
                    if (length == 1) {
                        return !url.getFormat().equals("mp3") ? 1 : 2;
                    }
                    return 0;
                }
            }
        }
        return 0;
    }
}
