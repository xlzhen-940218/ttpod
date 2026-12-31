package com.sds.android.ttpod.framework.p106a;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.a.e */
/* loaded from: classes.dex */
public class DownloadUtils {

    /* renamed from: a */
    static final /* synthetic */ boolean CONST_ENABLED;

    static {
        CONST_ENABLED = !DownloadUtils.class.desiredAssertionStatus();
    }

    /* renamed from: a */
    public static DownloadTaskInfo createDownloadTaskInfo(String str, String str2, Long l, String str3, Integer num, Boolean bool, String str4) {
        return createDownloadTaskInfo(MediaStorage.GROUP_ID_DOWNLOAD, str, str2, l, str3, num, bool, str4);
    }

    /* renamed from: a */
    public static DownloadTaskInfo createDownloadTaskInfo(String str, String str2, String str3, Long l, String str4, Integer num, Boolean bool, String str5) {
        DownloadTaskInfo downloadTaskInfo = new DownloadTaskInfo(StringUtils.isEmpty(str) ? MediaStorage.GROUP_ID_DOWNLOAD : str, str2, str3, num, bool);
        downloadTaskInfo.setFileId(l);
        downloadTaskInfo.setFileName(str4);
        downloadTaskInfo.setOrigin(str5);
        downloadTaskInfo.setCutOffTimes(0);
        downloadTaskInfo.setDownloadTime(0L);
        downloadTaskInfo.setConnectTimeStamp(0L);
        downloadTaskInfo.setRespondTime(0L);
        return downloadTaskInfo;
    }

    /* renamed from: a */
    public static DownloadTaskInfo createDownloadTaskInfo(MediaItem mediaItem, AudioQuality audioQuality) {
        OnlineMediaItem.Url getDownloadUrl;
        OnlineMediaItem onlineMediaItem = (OnlineMediaItem) JSONUtils.fromJson(mediaItem.getExtra(), OnlineMediaItem.class);
        if (onlineMediaItem == null || (getDownloadUrl = OnlineMediaItemUtils.getDownloadUrl(onlineMediaItem, audioQuality)) == null) {
            return null;
        }
        DownloadTaskInfo createDownloadTaskInfo = createDownloadTaskInfo(getDownloadUrl.getUrl(), OnlineMediaItemUtils.buildDownloadSavePath(onlineMediaItem, getDownloadUrl), Long.valueOf(onlineMediaItem.getSongId()), onlineMediaItem.getTitle(), DownloadTaskInfo.TYPE_AUDIO, true, "专辑下载");
        createDownloadTaskInfo.setAudioQuality(AudioQuality.quality(getDownloadUrl.getBitrate()).toString());
        createDownloadTaskInfo.setTag(mediaItem);
        if (!StringUtils.isEmpty(mediaItem.getGroupID())) {
            createDownloadTaskInfo.setGroupId(mediaItem.getGroupID());
            return createDownloadTaskInfo;
        }
        return createDownloadTaskInfo;
    }

    /* renamed from: a */
    public static List<DownloadTaskInfo> createDownloadTaskInfoList(List<MediaItem> list, AudioQuality audioQuality) {
        ArrayList arrayList = new ArrayList(list.size());
        for (MediaItem mediaItem : list) {
            DownloadTaskInfo createDownloadTaskInfo = createDownloadTaskInfo(mediaItem, audioQuality);
            if (createDownloadTaskInfo != null) {
                createDownloadTaskInfo.setGroupId(mediaItem.getGroupID());
                arrayList.add(createDownloadTaskInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String getDownloadTaskKey(DownloadTaskInfo downloadTaskInfo) {
        if (CONST_ENABLED || downloadTaskInfo == null) {
            String groupId = downloadTaskInfo.getGroupId();
            if (StringUtils.isEmpty(groupId)) {
                return groupId;
            }
            if (StringUtils.equals(MediaStorage.GROUP_ID_FAV_LOCAL, groupId) || groupId.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX)) {
                return MediaStorage.GROUP_ID_FAV;
            }
            return groupId;
        }
        throw new AssertionError("taskInfo is null!");
    }
}
