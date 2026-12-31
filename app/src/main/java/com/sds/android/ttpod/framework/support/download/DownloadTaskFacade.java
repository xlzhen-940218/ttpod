package com.sds.android.ttpod.framework.support.download;

import android.content.Intent;
import androidx.core.os.EnvironmentCompat;

import com.sds.android.cloudapi.ttpod.data.MVOnlineData;
import com.sds.android.sdk.core.download.Manager;
import com.sds.android.sdk.core.download.Task;
import com.sds.android.sdk.core.download.TaskInfo;

import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.database.SqliteDb;
import com.sds.android.ttpod.framework.storage.database.SqliteDbWrapper;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.p134a.Player;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sds.android.ttpod.framework.support.download.a */
/* loaded from: classes.dex */
public final class DownloadTaskFacade {

    /* renamed from: c */
    private static ManagerWrapper managerWrapper;

    /* renamed from: a */
    private final Map<String, DownloadGroupQueue> downloadQueues = new ConcurrentHashMap();

    /* renamed from: b */
    private SqliteDbWrapper sqliteDbWrapper;

    /* renamed from: d */


    public DownloadTaskFacade(SqliteDbWrapper sqliteDbWrapper, ManagerWrapper managerWrapper) {
        this.downloadQueues.put("download_normal", new DownloadGroupQueue(1, new Task.TaskCallback() { // from class: com.sds.android.ttpod.framework.support.download.a.1
            @Override // com.sds.android.sdk.core.download.Task.AbstractC0578a
            /* renamed from: a */
            public void connecting(TaskInfo taskInfo) {
                DownloadTaskFacade.this.onConnecting(taskInfo);
            }

            @Override // com.sds.android.sdk.core.download.Task.AbstractC0578a
            /* renamed from: b */
            public void start(TaskInfo taskInfo) {
                DownloadTaskFacade.this.onStarted(taskInfo);
            }

            @Override // com.sds.android.sdk.core.download.Task.AbstractC0578a
            /* renamed from: c */
            public void downloaded(TaskInfo taskInfo) {
                DownloadTaskFacade.this.onFinished(taskInfo);
            }

            @Override // com.sds.android.sdk.core.download.Task.AbstractC0578a
            /* renamed from: a */
            public void error(TaskInfo taskInfo, Task.ErrorCodeType errorCodeType) {
                DownloadTaskFacade.this.onError(taskInfo, errorCodeType);
            }

            @Override
            public void retryError(TaskInfo taskInfo, Task.ErrorCodeType errorCodeType) {
                //DownloadTaskFacade.this.m2422b(taskInfo, errorCodeType);
            }
        }, sqliteDbWrapper));
        this.sqliteDbWrapper = sqliteDbWrapper;
        managerWrapper = managerWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void onConnecting(TaskInfo taskInfo) {
        LogUtils.debug("DownloadTaskFacade", taskInfo.getSavePath() + " onConnecting");
        DownloadTaskInfo downloadTaskInfo = (DownloadTaskInfo) taskInfo;
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (c2067a != null && c2067a.containsTask(downloadTaskInfo)) {
            DownloadTaskInfo getTask = c2067a.getTask(downloadTaskInfo);
            getTask.setState(taskInfo.getState());
            getTask.setConnectTimeStamp(Long.valueOf(System.nanoTime()));
            broadcastTaskStateChanged(getTask, (Task.ErrorCodeType) null);
            //m2427a("connection", getTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void onStarted(TaskInfo taskInfo) {
        LogUtils.debug("DownloadTaskFacade", taskInfo.getSavePath() + " onStarted");
        DownloadTaskInfo downloadTaskInfo = (DownloadTaskInfo) taskInfo;
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (c2067a != null && c2067a.containsTask(downloadTaskInfo)) {
            DownloadTaskInfo getTask = c2067a.getTask(downloadTaskInfo);
            getTask.setRespondTime(Long.valueOf(System.nanoTime() - getTask.getConnectTimeStamp().longValue()));
            getTask.setState(taskInfo.getState());
            broadcastTaskStateChanged(getTask, (Task.ErrorCodeType) null);
            //m2427a("start_download", getTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void onFinished(TaskInfo taskInfo) {
        MediaItem mediaItem;
        LogUtils.debug("DownloadTaskFacade", taskInfo.getSavePath() + " onFinished");
        DownloadTaskInfo downloadTaskInfo = (DownloadTaskInfo) taskInfo;
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (c2067a != null && c2067a.containsTask(downloadTaskInfo)) {
            DownloadTaskInfo getTask = c2067a.getTask(downloadTaskInfo);
            getTask.setState(taskInfo.getState());
            getTask.setDownloadTime(Long.valueOf(getTask.getDownloadTime().longValue() + (System.nanoTime() - getTask.getConnectTimeStamp().longValue())));
            getTask.setCompleteTime(Long.valueOf(System.currentTimeMillis()));
            if (getTask.getStatisticRequest()) {
                getTask.setResponseCode(getTask.getResponseCode());
                getTask.statisticConnectFailedIPs(getTask.getStatisticConnectFailedIP());
                getTask.setConnectedIP(getTask.getConnectedIP());
            }
            if (getTask.resumeBrokenTransferSupported()) {
                SqliteDb.update(getTask, new DownloadTaskInfo(getTask.getSavePath()));
                if (DownloadTaskInfo.TYPE_AUDIO.equals(getTask.getType()) && (mediaItem = MediaItemUtils.fromLocalFile(getTask.getSavePath())) != null) {
                    mediaItem.setSongID(getTask.getFileId());
                    saveDownloadedMediaToStore(mediaItem);
                    if (StringUtils.equals(MediaStorage.GROUP_ID_ALL_LOCAL, Preferences.getLocalGroupId()) || StringUtils.equals(DownloadUtils.getDownloadTaskKey(getTask), Preferences.getLocalGroupId())) {
                        Player.getInstance().playMedia(Preferences.getLocalGroupId(), (String) null);
                    }
                }
            }
            reportDownloadEvent(getTask, false);
            //m2427a("finish", getTask);
            c2067a.addOrUpdateTask(getTask);
            if (c2067a.getGroupTasks(getTask.getGroupId()) == null) {
                this.downloadQueues.remove(getTask.getGroupId());
            }
            broadcastTaskStateChanged(getTask, (Task.ErrorCodeType) null);
        }
    }

    /* renamed from: a */
    private void saveDownloadedMediaToStore(MediaItem mediaItem) {
        MediaItem queryMediaItemBySongID;
        if (!MediaStorage.isGroupExisted(BaseApplication.getApplication(), MediaStorage.GROUP_ID_DOWNLOAD)) {
            MediaStorage.insertGroup(BaseApplication.getApplication(), MediaStorage.GROUP_NAME_DOWNLOADED_SONG, MediaStorage.GROUP_ID_DOWNLOAD, GroupType.CUSTOM_LOCAL);
        }
        if (Preferences.getUserInfo() != null && (queryMediaItemBySongID = MediaStorage.queryMediaItemBySongID(BaseApplication.getApplication(), MediaStorage.buildOnlineFavGroupID(), mediaItem.getSongID())) != null) {
            MediaItemUtils.updateLocalPath(queryMediaItemBySongID, mediaItem.getLocalDataSource());
            MediaStorage.updateMediaItem(BaseApplication.getApplication(), queryMediaItemBySongID);
        }
        MediaStorage.deleteMediaItem(BaseApplication.getApplication(), MediaStorage.GROUP_ID_ALL_LOCAL, mediaItem.getID());
        MediaStorage.insertMediaItem(BaseApplication.getApplication(), MediaStorage.GROUP_ID_DOWNLOAD, mediaItem);
        MediaStorage.insertMediaItem(BaseApplication.getApplication(), MediaStorage.GROUP_ID_ALL_LOCAL, mediaItem);
        MediaStorage.insertMediaItem(BaseApplication.getApplication(), MediaStorage.GROUP_ID_RECENTLY_ADD, mediaItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void onError(TaskInfo taskInfo, Task.ErrorCodeType enumC0579b) {
        LogUtils.debug("DownloadTaskFacade", taskInfo.getSavePath() + " onError:" + enumC0579b.name());
        DownloadTaskInfo downloadTaskInfo = (DownloadTaskInfo) taskInfo;
        downloadTaskInfo.setRespondTime(Long.valueOf(System.nanoTime() - downloadTaskInfo.getConnectTimeStamp().longValue()));
        downloadTaskInfo.setDownloadTime(Long.valueOf((downloadTaskInfo.getConnectTimeStamp() == null ? 0L : System.nanoTime() - downloadTaskInfo.getConnectTimeStamp().longValue()) + downloadTaskInfo.getDownloadTime().longValue()));
        downloadTaskInfo.setCutOffTimes(Integer.valueOf(downloadTaskInfo.getCutOffTimes().intValue() + 1));
        if (downloadTaskInfo.getStatisticRequest()) {
            downloadTaskInfo.setResponseCode(downloadTaskInfo.getResponseCode());
            downloadTaskInfo.statisticConnectFailedIPs(downloadTaskInfo.getStatisticConnectFailedIP());
            downloadTaskInfo.setConnectedIP(downloadTaskInfo.getConnectedIP());
        }
        if (enumC0579b != Task.ErrorCodeType.URL_REQUEST_FAILED || downloadTaskInfo.isUrlUpdated()) {
            reportDownloadEvent(downloadTaskInfo, false);
        }
        if (downloadTaskInfo.resumeBrokenTransferSupported()) {
            SqliteDb.update(downloadTaskInfo, new DownloadTaskInfo(downloadTaskInfo.getSavePath()));
        }
        if (this.downloadQueues.containsKey(downloadTaskInfo.getGroupId())) {
            DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
            c2067a.addOrUpdateTask(downloadTaskInfo);
            if (c2067a.getGroupTasks(downloadTaskInfo.getGroupId()) == null) {
                this.downloadQueues.remove(downloadTaskInfo.getGroupId());
            }
        }
        broadcastTaskStateChanged(downloadTaskInfo, enumC0579b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
   

    /* renamed from: a */
 

    /* renamed from: a */
    public void init() {
        int i = 0;
        Iterator<DownloadGroupQueue> it = this.downloadQueues.values().iterator();
        while (true) {
            int i2 = i;
            if (it.hasNext()) {
                i = it.next().getMaxConcurrentCount() + i2;
            } else {
                this.sqliteDbWrapper.init(BaseApplication.getApplication());
                DownloadGroupQueue.updateContent(i2);
                return;
            }
        }
    }

    /* renamed from: b */
    public void stopAll() {
        for (DownloadGroupQueue c2067a : this.downloadQueues.values()) {
            loadPendingTasks(c2067a);
        }
        this.downloadQueues.clear();
        DownloadGroupQueue.performAction();
    }

    /* renamed from: a */
    private void loadPendingTasks(DownloadGroupQueue c2067a) {
        List<DownloadTaskInfo> query;
        for (DownloadTaskInfo downloadTaskInfo : c2067a.getAllTasks()) {
            validateTaskInfo(downloadTaskInfo);
            if (!downloadTaskInfo.resumeBrokenTransferSupported() && ((query = SqliteDb.query(new DownloadTaskInfo(downloadTaskInfo.getSavePath()))) == null || query.isEmpty())) {
                FileUtils.exists(downloadTaskInfo.getSavePath() + ".tmp");
            }
        }
    }

    /* renamed from: e */
    private void validateTaskInfo(DownloadTaskInfo downloadTaskInfo) {
        assertCondition(downloadTaskInfo == null, "taskInfo is null!");
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (c2067a != null && c2067a.containsTask(downloadTaskInfo)) {
            //m2427a("cancel", downloadTaskInfo);
            downloadTaskInfo.setDownloadTime(Long.valueOf((downloadTaskInfo.getConnectTimeStamp() == null ? 0L : System.nanoTime() - downloadTaskInfo.getConnectTimeStamp().longValue()) + downloadTaskInfo.getDownloadTime().longValue()));
            downloadTaskInfo.setState(3);
            c2067a.addOrUpdateTask(downloadTaskInfo);
            if (c2067a.getGroupTasks(downloadTaskInfo.getGroupId()) == null) {
                this.downloadQueues.remove(downloadTaskInfo.getGroupId());
            }
        }
    }

    /* renamed from: a */
    private static void broadcastTaskStateChanged(DownloadTaskInfo downloadTaskInfo, Task.ErrorCodeType enumC0579b) {
        Intent intent = new Intent(Action.DOWNLOAD_TASK_STATE_CHANGED);
        intent.putExtra("download_task", downloadTaskInfo);
        if (enumC0579b != null) {
            intent.putExtra("download_error", enumC0579b.getErrorCode());
        }
        ReceiverUtils.sendBroadcast(BaseApplication.getApplication(), intent);
    }

    /* renamed from: a */
    private static void assertCondition(boolean z, String str) {
        if (EnvironmentUtils.AppConfig.getTestMode() && z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public void addDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        LogUtils.debug("DownloadTaskFacade", "addDownloadTask");
        DownloadGroupQueue c2067a = this.downloadQueues.get("download_normal");
        if (!c2067a.containsTask(downloadTaskInfo)) {
            if (!this.downloadQueues.containsKey(downloadTaskInfo.getGroupId())) {
                this.downloadQueues.put(downloadTaskInfo.getGroupId(), c2067a);
            }
            //m2427a("start", downloadTaskInfo);
            if (downloadTaskInfo.resumeBrokenTransferSupported()) {
                if (this.sqliteDbWrapper.query(new DownloadTaskInfo(downloadTaskInfo.getSavePath())).isEmpty()) {
                    this.sqliteDbWrapper.insert(downloadTaskInfo);
                } else {
                    this.sqliteDbWrapper.update(downloadTaskInfo, new DownloadTaskInfo(downloadTaskInfo.getSavePath()));
                }
            }
            c2067a.removeTask(downloadTaskInfo);
        }
    }

    /* renamed from: b */
    public DownloadTaskInfo cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        LogUtils.debug("DownloadTaskFacade", "cancelDownloadTask");
        DownloadTaskInfo findExistingTask = findExistingTask(downloadTaskInfo);
        if (findExistingTask != null) {
            validateTaskInfo(findExistingTask);
        }
        return findExistingTask;
    }

    /* renamed from: c */
    public DownloadTaskInfo removeDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        LogUtils.debug("DownloadTaskFacade", "removeDownloadTask");
        assertCondition(downloadTaskInfo == null, "remoteTaskInfo is null!");
        DownloadTaskInfo findExistingTask = findExistingTask(downloadTaskInfo);
        if (findExistingTask != null) {
            validateTaskInfo(findExistingTask);
        }
        List<DownloadTaskInfo> query = this.sqliteDbWrapper.query(new DownloadTaskInfo(downloadTaskInfo.getSavePath()));
        if (downloadTaskInfo.resumeBrokenTransferSupported() && query != null && !query.isEmpty()) {
            DownloadTaskInfo downloadTaskInfo2 = query.get(0);
            this.sqliteDbWrapper.delete(new DownloadTaskInfo(downloadTaskInfo.getSavePath()));
            downloadTaskInfo2.setDownloadTime(Long.valueOf((downloadTaskInfo2.getConnectTimeStamp() == null ? 0L : System.nanoTime() - downloadTaskInfo2.getConnectTimeStamp().longValue()) + downloadTaskInfo2.getDownloadTime().longValue()));
            reportDownloadEvent(downloadTaskInfo2, true);
            //m2427a("remove", downloadTaskInfo2);
        }
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (query == null || query.isEmpty() || c2067a == null || c2067a.getTask(downloadTaskInfo) == null) {
            FileUtils.exists(downloadTaskInfo.getSavePath() + ".tmp");
        }
        return findExistingTask != null ? findExistingTask : downloadTaskInfo;
    }

    /* renamed from: f */
    private DownloadTaskInfo findExistingTask(DownloadTaskInfo downloadTaskInfo) {
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (c2067a == null || !c2067a.containsTask(downloadTaskInfo)) {
            return null;
        }
        return c2067a.getTask(downloadTaskInfo);
    }

    /* renamed from: a */
    public void resumeDownloadGroup(String str) {
        Map<String, DownloadTaskInfo> getGroupTasks;
        LogUtils.debug("DownloadTaskFacade", "removeDownloadList.....");
        if (this.downloadQueues.containsKey(str) && (getGroupTasks = this.downloadQueues.get(str).getGroupTasks(str)) != null) {
            Object[] array = getGroupTasks.values().toArray();
            for (int length = array.length - 1; length >= 0; length--) {
                removeDownloadTask((DownloadTaskInfo) array[length]);
            }
        }
    }

    /* renamed from: b */
    public void pauseDownloadGroup(String str) {
        Map<String, DownloadTaskInfo> getGroupTasks;
        LogUtils.debug("DownloadTaskFacade", "cancelDownloadList.....");
        if (this.downloadQueues.containsKey(str) && (getGroupTasks = this.downloadQueues.get(str).getGroupTasks(str)) != null) {
            Object[] array = getGroupTasks.values().toArray();
            for (int length = array.length - 1; length >= 0; length--) {
                cancelDownloadTask((DownloadTaskInfo) array[length]);
            }
        }
    }

    /* renamed from: d */
    public int getDownloadTaskProgress(DownloadTaskInfo downloadTaskInfo) {
        DownloadTaskInfo getTask;
        DownloadGroupQueue c2067a = this.downloadQueues.get(downloadTaskInfo.getGroupId());
        if (c2067a == null || (getTask = c2067a.getTask(downloadTaskInfo)) == null) {
            return 0;
        }
        return getTask.getDownloadLength();
    }

    /* renamed from: a */
    public List<DownloadTaskInfo> getDownloadTaskListByTypes(int[] iArr) {
        LogUtils.debug("DownloadTaskFacade", "getDownloadTaskListByTypes...");
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.addAll(getDownloadTaskListByType(i));
        }
        return arrayList;
    }

    /* renamed from: a */
    private List<DownloadTaskInfo> getDownloadTaskListByType(int i) {
        ArrayList arrayList = new ArrayList();
        Iterator<DownloadTaskInfo> it = this.downloadQueues.get("download_normal").getAllTasks().iterator();
        while (it.hasNext()) {
            DownloadTaskInfo next = it.next();
            if (i == next.getType().intValue()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadTaskFacade.java */
    /* renamed from: com.sds.android.ttpod.framework.support.download.a$a */
    /* loaded from: classes.dex */
    public static class DownloadGroupQueue {

        /* renamed from: a */
        private int maxConcurrentCount;

        /* renamed from: c */
        private Task.TaskCallback taskCallback;

        /* renamed from: d */
        private SqliteDbWrapper sqliteDbWrapper;

        /* renamed from: e */
        private final LinkedHashMap<String, LinkedHashMap<String, DownloadTaskInfo>> groupTaskMap = new LinkedHashMap<>();

        /* renamed from: b */
        private int runningCount = 0;

        /* renamed from: a */
        static void updateContent(int i) {
            if (!Manager.getInstance().threadPoolExist("download_manger")) {
                Manager.getInstance().addThreadPool("download_manger", i);
            }
        }

        /* renamed from: a */
        static void performAction() {
            if (Manager.getInstance().threadPoolExist("download_manger")) {
                Manager.getInstance().removeThreadPoolByName("download_manger");
            }
        }

        public DownloadGroupQueue(int i, Task.TaskCallback abstractC0578a, SqliteDbWrapper sqliteDbWrapper) {
            this.taskCallback = abstractC0578a;
            this.maxConcurrentCount = i;
            this.sqliteDbWrapper = sqliteDbWrapper;
        }

        /* renamed from: a */
        public synchronized void addOrUpdateTask(DownloadTaskInfo downloadTaskInfo) {
            DownloadTaskInfo downloadTaskInfo2;
            String groupId = downloadTaskInfo.getGroupId();
            if (groupId != null && this.groupTaskMap.get(groupId) != null && (downloadTaskInfo2 = this.groupTaskMap.get(groupId).get(downloadTaskInfo.getSavePath())) != null) {
                if (downloadTaskInfo.getState().intValue() == 3) {
                    Manager.getInstance().closeTaskInfo("download_manger", downloadTaskInfo);
                }
                this.groupTaskMap.get(groupId).remove(downloadTaskInfo.getSavePath());
                if (downloadTaskInfo2.resumeBrokenTransferSupported()) {
                    downloadTaskInfo.setDownloadLength(downloadTaskInfo2.getDownloadLength());
                    this.sqliteDbWrapper.update(downloadTaskInfo, new DownloadTaskInfo(downloadTaskInfo.getSavePath()));
                }
                if (this.groupTaskMap.get(groupId).isEmpty()) {
                    this.groupTaskMap.remove(groupId);
                }
            }
            if (this.runningCount >= 1) {
                this.runningCount--;
                ArrayList<DownloadTaskInfo> getAllTasks = getAllTasks();
                if (getAllTasks.size() >= this.maxConcurrentCount && this.runningCount < this.maxConcurrentCount) {
                    removeTask(getAllTasks.get(this.runningCount));
                }
            }
        }

        /* renamed from: b */
        public synchronized void removeTask(DownloadTaskInfo downloadTaskInfo) {
            String groupId = downloadTaskInfo.getGroupId();
            if (!this.groupTaskMap.containsKey(groupId)) {
                this.groupTaskMap.put(groupId, new LinkedHashMap<>());
            }
            this.groupTaskMap.get(groupId).put(downloadTaskInfo.getSavePath(), downloadTaskInfo);
            if (this.runningCount < this.maxConcurrentCount) {
                int intValue = downloadTaskInfo.getType().intValue();
                if (DownloadTaskInfo.TYPE_AUDIO.equals(Integer.valueOf(intValue)) || DownloadTaskInfo.TYPE_VIDEO.equals(Integer.valueOf(intValue))) {
                    downloadTaskInfo.setStatisticRequest(true);
                }
                DownloadTaskFacade.managerWrapper.startTask("download_manger", downloadTaskInfo, this.taskCallback);
                this.runningCount++;
            }
        }

        /* renamed from: c */
        public synchronized boolean containsTask(DownloadTaskInfo downloadTaskInfo) {
            boolean z = false;
            if (this.groupTaskMap.containsKey(downloadTaskInfo.getGroupId())) {
                z = this.groupTaskMap.get(downloadTaskInfo.getGroupId()).containsKey(downloadTaskInfo.getSavePath());
            }
            return z;
        }

        /* renamed from: d */
        public synchronized DownloadTaskInfo getTask(DownloadTaskInfo downloadTaskInfo) {
            return this.groupTaskMap.containsKey(downloadTaskInfo.getGroupId()) ? this.groupTaskMap.get(downloadTaskInfo.getGroupId()).get(downloadTaskInfo.getSavePath()) : null;
        }

        /* renamed from: a */
        public synchronized Map<String, DownloadTaskInfo> getGroupTasks(String str) {
            return this.groupTaskMap.containsKey(str) ? this.groupTaskMap.get(str) : null;
        }

        /* renamed from: b */
        public synchronized ArrayList<DownloadTaskInfo> getAllTasks() {
            ArrayList<DownloadTaskInfo> arrayList;
            arrayList = new ArrayList<>();
            for (LinkedHashMap<String, DownloadTaskInfo> linkedHashMap : this.groupTaskMap.values()) {
                arrayList.addAll(linkedHashMap.values());
            }
            return arrayList;
        }

        /* renamed from: c */
        public int getMaxConcurrentCount() {
            return this.maxConcurrentCount;
        }
    }

    /* renamed from: a */
    private static void reportDownloadEvent(DownloadTaskInfo downloadTaskInfo, boolean z) {
        String str;
        long j;
        String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
        int intValue = downloadTaskInfo.getType().intValue();
        if (DownloadTaskInfo.TYPE_APP.equals(Integer.valueOf(intValue))) {
            str2 = "app";
        } else if (DownloadTaskInfo.TYPE_AUDIO.equals(Integer.valueOf(intValue))) {
            str2 = "song";
        } else if (DownloadTaskInfo.TYPE_VIDEO.equals(Integer.valueOf(intValue))) {
            str2 = "mv";
        } else if (DownloadTaskInfo.TYPE_SKIN.equals(Integer.valueOf(intValue))) {
            str2 = "theme";
        } else if (DownloadTaskInfo.TYPE_PLUGIN.equals(Integer.valueOf(intValue))) {
            str2 = "app";
        }
        //SessionStatisticEvent m4903b = //StatisticUtils.m4903b("download", str2, downloadTaskInfo.getOrigin(), downloadTaskInfo.hashCode());
        if (z) {
            str = "deleted";
        } else {
            str = downloadTaskInfo.getState().intValue() == 4 ? "success" : "failed";
        }
       
        LogUtils.debug("Statistic_DownloadTaskManager", "put Download info origin=%s downstatus=%s fileid=%s filename=%s filesize=%s down_file_size=%s response_time=%s download_time=%s cutoff_count=%s position=%s quality=%s", downloadTaskInfo.getOrigin(), str, downloadTaskInfo.getFileId(), downloadTaskInfo.getFileName(), downloadTaskInfo.getFileLength(), Integer.valueOf(downloadTaskInfo.getDownloadLength()), String.valueOf(TimeUnit.NANOSECONDS.toMillis(downloadTaskInfo.getRespondTime().longValue())), String.valueOf(TimeUnit.NANOSECONDS.toMillis(downloadTaskInfo.getDownloadTime().longValue())), String.valueOf(downloadTaskInfo.getCutOffTimes()), String.valueOf(String.valueOf(downloadTaskInfo.getPosition())), String.valueOf(downloadTaskInfo.getSongType()));
        //StatisticUtils.m4912a(m4903b);
        if (DownloadTaskInfo.TYPE_AUDIO.equals(Integer.valueOf(intValue)) || DownloadTaskInfo.TYPE_VIDEO.equals(Integer.valueOf(intValue))) {
            Object tag = downloadTaskInfo.getTag();
            if (tag instanceof MediaItem) {
                j = ((MediaItem) tag).getSongID().longValue();
            } else {
                j = tag instanceof MVOnlineData ? ((MVOnlineData) tag).getId() : -1L;
            }
            if (j != -1) {
               // //ListStatistic.m5208a(downloadTaskInfo.getListType(), downloadTaskInfo.getListId(), j, downloadTaskInfo.getPosition().intValue());
            }
        }
    }
}
