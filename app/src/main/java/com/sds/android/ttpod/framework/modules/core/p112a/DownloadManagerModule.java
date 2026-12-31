package com.sds.android.ttpod.framework.modules.core.p112a;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.sdk.core.download.Task;
import com.sds.android.sdk.core.download.TaskInfo;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.DownloadUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.NotificationUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaItemUtils;
import com.sds.android.ttpod.framework.storage.database.SqliteDb;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportCallback;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

@ObserverCommandID(getCommandIDArray = {CommandID.DOWNLOAD_STATE_CHANGED, CommandID.NET_WORK_TYPE_CHANGED})
/* renamed from: com.sds.android.ttpod.framework.modules.core.a.a */
/* loaded from: classes.dex */
public final class DownloadManagerModule extends BaseModule {
    public static final int ONLY_COMPLETED_TASKS = 0;
    public static final int ONLY_UNCOMPLETED_TASKS = 1;

    /* renamed from: d */
    private static final ReentrantLock CONST_REENTRANT_LOCK2 = new ReentrantLock();

    /* renamed from: f */
    private static int stateValue2 = -1;

    /* renamed from: c */
    private int stateValue3;

    /* renamed from: a */
    private final List<DownloadTaskInfo> downloadTaskInfoList = new ArrayList();

    /* renamed from: b */
    private ConcurrentHashMap<String, ConcurrentHashMap<MediaItem, DownloadTaskInfo>> downloadTaskInfoMap = new ConcurrentHashMap<>();

    /* renamed from: e */
    private SupportCallback supportCallback = new SupportCallback() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.1
        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: a */
        public void onServiceConnected() {
            DownloadManagerModule.CONST_REENTRANT_LOCK2.lock();
            DownloadManagerModule.this.downloadTaskInfoList.clear();
            DownloadManagerModule.this.downloadTaskInfoList.addAll(SupportFactory.getInstance(DownloadManagerModule.sContext).getDownloadTaskListByTypes(new int[]{DownloadTaskInfo.TYPE_AUDIO.intValue()}));
            for (DownloadTaskInfo downloadTaskInfo : DownloadManagerModule.this.downloadTaskInfoList) {
                if (!DownloadManagerModule.this.downloadTaskInfoMap.containsKey(downloadTaskInfo.getGroupId())) {
                    DownloadManagerModule.this.downloadTaskInfoMap.put(downloadTaskInfo.getGroupId(), new ConcurrentHashMap());
                }
                if (downloadTaskInfo.getTag() != null) {
                    ((ConcurrentHashMap) DownloadManagerModule.this.downloadTaskInfoMap.get(downloadTaskInfo.getGroupId())).put((MediaItem) downloadTaskInfo.getTag(), downloadTaskInfo);
                }
            }
            DownloadManagerModule.CONST_REENTRANT_LOCK2.unlock();
            DownloadManagerModule.this.refreshPendingTasksByNetwork();
        }
    };

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.DOWNLOAD_MANAGER;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        SupportFactory.getInstance(sContext).bindSupportService(this.supportCallback);
        refreshPendingTasksByNetwork();
        this.stateValue3 = 0;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.ADD_DOWNLOAD_TASK, ReflectUtils.loadMethod(cls, "addDownloadTask", DownloadTaskInfo.class));
        map.put(CommandID.ASYN_ADD_DOWNLOAD_TASK_LIST, ReflectUtils.loadMethod(cls, "asynAddDownloadTaskList", List.class, Boolean.class));
        map.put(CommandID.CANCEL_DOWNLOAD_TASK, ReflectUtils.loadMethod(cls, "cancelDownloadTask", DownloadTaskInfo.class));
        map.put(CommandID.ADD_DOWNLOAD_TASK_BY_GROUP, ReflectUtils.loadMethod(cls, "addDownloadTaskByGroup", String.class, Boolean.class));
        map.put(CommandID.QUERY_DOWNLOADING_INFO_BY_GROUP, ReflectUtils.loadMethod(cls, "queryDownloadTaskInfoByGroup", String.class));
        map.put(CommandID.DELETE_DOWNLOAD_TASK, ReflectUtils.loadMethod(cls, "deleteDownloadTask", DownloadTaskInfo.class, Boolean.class));
        map.put(CommandID.GET_TASK_LIST_WITH_STATE, ReflectUtils.loadMethod(cls, "getTaskListWithState", Integer.class));
        map.put(CommandID.GET_TASK_LIST_WITH_TYPE, ReflectUtils.loadMethod(cls, "getTaskList", Integer.class));
        map.put(CommandID.DELETE_ALL_FINISHED_DOWNLOAD_TASK, ReflectUtils.loadMethod(cls, "deleteAllFinishedTask", Integer.class, Boolean.class));
        map.put(CommandID.CLEAR_COMPLETE_TASK_COUNT, ReflectUtils.loadMethod(cls, "clearCompleteCount", new Class[0]));
        map.put(CommandID.GET_TASK_DOWNLOADED_LENGTH, ReflectUtils.loadMethod(cls, "getTaskDownloadedLength", DownloadTaskInfo.class));
        map.put(CommandID.GET_TOTAL_DOWNLOAD_FILE_SIZE, ReflectUtils.loadMethod(cls, "getTotalEvaluatedDownloadFileSizeInByte", List.class, AudioQuality.class));
        map.put(CommandID.DOWNLOAD_STATE_CHANGED, ReflectUtils.loadMethod(cls, "downloadStateChanged", DownloadTaskInfo.class, Task.ErrorCodeType.class));
        map.put(CommandID.NET_WORK_TYPE_CHANGED, ReflectUtils.loadMethod(cls, "netWorkTypeChanged", new Class[0]));
    }

    public void netWorkTypeChanged() {
        LogUtils.error("DownloadManagerModule", "netWorkTypeChanged");
        refreshPendingTasksByNetwork();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void refreshPendingTasksByNetwork() {
        final int m8476d = EnvironmentUtils.DeviceConfig.getNetworkType();
        LogUtils.error("DownloadManagerModule", "handleNetWorkState = " + m8476d);
        if (stateValue2 != m8476d) {
            stateValue2 = m8476d;
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.3
                @Override // java.lang.Runnable
                public void run() {
                    if (m8476d != 2) {
                        DownloadManagerModule.CONST_REENTRANT_LOCK2.lock();
                        for (int size = DownloadManagerModule.this.downloadTaskInfoList.size() - 1; size >= 0; size--) {
                            DownloadManagerModule.this.cancelDownloadTask((DownloadTaskInfo) DownloadManagerModule.this.downloadTaskInfoList.get(size));
                        }
                        DownloadManagerModule.CONST_REENTRANT_LOCK2.unlock();
                        return;
                    }
                    List<DownloadTaskInfo> taskListWithState = DownloadManagerModule.this.getTaskListWithState(1);
                    Collections.reverse(taskListWithState);
                    DownloadManagerModule.this.addDownloadTaskList(taskListWithState, (Boolean) false);
                }
            }, new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.4
                @Override // java.lang.Runnable
                public void run() {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DOWNLOAD_TASK_LIST_RELOADED, new Object[0]), ModuleID.DOWNLOAD_MANAGER);
                }
            });
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onPreDestroy() {
        super.onPreDestroy();
        SupportFactory.getInstance(sContext).unbindSupportService(this.supportCallback);
        this.downloadTaskInfoList.clear();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        super.onDestroy();
        this.stateValue3 = 0;
    }

    public Long getTotalEvaluatedDownloadFileSizeInByte(List<MediaItem> list, AudioQuality audioQuality) {
        int size = list.size();
        return 1 == size ? Long.valueOf(OnlineMediaItemUtils.getDownloadFileSize((OnlineMediaItem) JSONUtils.fromJson(list.get(0).getExtra(), OnlineMediaItem.class), audioQuality).intValue() - calculateTotalDownloadSize(list, audioQuality)) : Long.valueOf((estimateFileSizeByQuality(audioQuality) * size) - calculateTotalDownloadSize(list, audioQuality));
    }

    /* renamed from: a */
    private long estimateFileSizeByQuality(AudioQuality audioQuality) {
        if (AudioQuality.COMPRESSED == audioQuality) {
            return 1572864L;
        }
        if (AudioQuality.STANDARD == audioQuality) {
            return 5242880L;
        }
        if (AudioQuality.SUPER == audioQuality) {
            return 12582912L;
        }
        if (AudioQuality.LOSSLESS == audioQuality) {
            return 31457280L;
        }
        LogUtils.debug("DownloadManagerModule", "audioQuality is not available!");
        return 0L;
    }

    /* renamed from: a */
    private long calculateTotalDownloadSize(List<MediaItem> list, AudioQuality audioQuality) {
        long j = 0;
        if (1 == list.size()) {
            MediaItem mediaItem = list.get(0);
            if (!StringUtils.isEmpty(mediaItem.getLocalDataSource())) {
                return mediaItem.getSize();
            }
        } else {
            for (MediaItem mediaItem2 : list) {
                if (!StringUtils.isEmpty(mediaItem2.getLocalDataSource())) {
                    j += estimateFileSizeByQuality(audioQuality);
                }
            }
        }
        return j;
    }

    public void addDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        updateNotificationForType(downloadTaskInfo.getType());
        if (FileUtils.isFile(downloadTaskInfo.getSavePath())) {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ADD_DOWNLOAD_TASK_ERROR, downloadTaskInfo), ModuleID.DOWNLOAD_MANAGER);
            return;
        }
        addTaskToQueue(downloadTaskInfo);
        if (isTaskInDatabase(downloadTaskInfo)) {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ADD_DOWNLOAD_TASK_DATABASE, downloadTaskInfo), ModuleID.DOWNLOAD_MANAGER);
        }
    }

    /* renamed from: a */
    private boolean isTaskInDatabase(DownloadTaskInfo downloadTaskInfo) {
        List<DownloadTaskInfo> queryBySavePath = SqliteDb.queryBySavePath(sContext, downloadTaskInfo.getSavePath());
        return (queryBySavePath == null || queryBySavePath.isEmpty()) ? false : true;
    }

    /* renamed from: b */
    private void addTaskToQueue(DownloadTaskInfo downloadTaskInfo) {
        CONST_REENTRANT_LOCK2.lock();
        if (!this.downloadTaskInfoList.contains(downloadTaskInfo)) {
            downloadTaskInfo.setGroupId(downloadTaskInfo.getGroupId() != null ? downloadTaskInfo.getGroupId() : MediaStorage.GROUP_ID_DOWNLOAD);
            downloadTaskInfo.setState(0);
            this.downloadTaskInfoList.add(downloadTaskInfo);
            if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType())) {
                if (this.downloadTaskInfoMap.get(downloadTaskInfo.getGroupId()) == null) {
                    this.downloadTaskInfoMap.put(downloadTaskInfo.getGroupId(), new ConcurrentHashMap<>());
                }
                if (downloadTaskInfo.getTag() != null) {
                    this.downloadTaskInfoMap.get(downloadTaskInfo.getGroupId()).put((MediaItem) downloadTaskInfo.getTag(), downloadTaskInfo);
                }
            }
            SupportFactory.getInstance(sContext).addDownloadTask(downloadTaskInfo);
            LogUtils.error("DownloadManagerModule", "addTask");
            notifyTaskStateChanged(downloadTaskInfo);
        }
        CONST_REENTRANT_LOCK2.unlock();
    }

    public Map queryDownloadTaskInfoByGroup(String str) {
        return this.downloadTaskInfoMap.containsKey(str) ? new ConcurrentHashMap(this.downloadTaskInfoMap.get(str)) : new ConcurrentHashMap();
    }

    public void asynAddDownloadTaskList(final List<DownloadTaskInfo> list, final Boolean bool) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.5
            @Override // java.lang.Runnable
            public void run() {
                DownloadManagerModule.this.addDownloadTaskList(list, bool);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void addDownloadTaskList(List<DownloadTaskInfo> list, Boolean bool) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            boolean z2 = false;
            for (DownloadTaskInfo downloadTaskInfo : list) {
                if (FileUtils.isFile(downloadTaskInfo.getSavePath())) {
                    if (bool.booleanValue()) {
                        FileUtils.exists(downloadTaskInfo.getSavePath());
                    }
                    z = true;
                } else {
                    z = z2;
                }
                z2 = z;
            }
            if (!bool.booleanValue() && z2) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ADD_DOWNLOAD_TASK_LIST_ERROR, list), ModuleID.DOWNLOAD_MANAGER);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (DownloadTaskInfo downloadTaskInfo2 : list) {
                boolean isTaskInDatabase = isTaskInDatabase(downloadTaskInfo2);
                addTaskToQueue(downloadTaskInfo2);
                if (!isTaskInDatabase) {
                    arrayList.add(downloadTaskInfo2);
                }
            }
            if (!arrayList.isEmpty()) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ADD_DOWNLOAD_TASK_LIST_DATABASE, arrayList), ModuleID.DOWNLOAD_MANAGER);
            }
        }
    }

    public void addDownloadTaskByGroup(final String str, final Boolean bool) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.6
            @Override // java.lang.Runnable
            public void run() {
                List<MediaItem> queryMediaItemList = MediaStorage.queryMediaItemList(BaseApplication.getApplication(), str, Preferences.getSortOrderPrefix(str.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX) ? MediaStorage.GROUP_ID_FAV : str));
                ArrayList arrayList = new ArrayList(queryMediaItemList.size());
                for (MediaItem mediaItem : queryMediaItemList) {
                    DownloadTaskInfo createDownloadTaskInfo = DownloadUtils.createDownloadTaskInfo(mediaItem, Preferences.getAutoDownloadAudioQuality());
                    createDownloadTaskInfo.setGroupId(str);
                    arrayList.add(createDownloadTaskInfo);
                }
                DownloadManagerModule.this.asynAddDownloadTaskList(arrayList, bool);
            }
        });
    }

    public void cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        MediaItem mediaItem;
        CONST_REENTRANT_LOCK2.lock();
        LogUtils.error("DownloadManagerModule", "cancelDownloadTask");
        this.downloadTaskInfoList.remove(downloadTaskInfo);
        if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType()) && (mediaItem = (MediaItem) downloadTaskInfo.getTag()) != null && this.downloadTaskInfoMap.containsKey(mediaItem.getGroupID())) {
            this.downloadTaskInfoMap.get(mediaItem.getGroupID()).remove(mediaItem);
        }
        CONST_REENTRANT_LOCK2.unlock();
        DownloadTaskInfo cancelDownloadTask = SupportFactory.getInstance(sContext).cancelDownloadTask(downloadTaskInfo);
        if (cancelDownloadTask != null) {
            syncTaskState(cancelDownloadTask, downloadTaskInfo);
            notifyTaskStateChanged(downloadTaskInfo);
        }
    }

    public void deleteDownloadTask(final DownloadTaskInfo downloadTaskInfo, Boolean bool) {
        MediaItem mediaItem;
        if (downloadTaskInfo.getState() != null && 4 != downloadTaskInfo.getState().intValue()) {
            SupportFactory.getInstance(sContext).removeDownloadTask(downloadTaskInfo);
        }
        CONST_REENTRANT_LOCK2.lock();
        LogUtils.error("DownloadManagerModule", "cancelDownloadTask");
        this.downloadTaskInfoList.remove(downloadTaskInfo);
        if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType()) && (mediaItem = (MediaItem) downloadTaskInfo.getTag()) != null && this.downloadTaskInfoMap.containsKey(mediaItem.getGroupID())) {
            this.downloadTaskInfoMap.get(mediaItem.getGroupID()).remove(mediaItem);
        }
        CONST_REENTRANT_LOCK2.unlock();
        if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType())) {
            updateDownloadNotification((TaskInfo) downloadTaskInfo);
        }
        if (bool.booleanValue()) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.7
                @Override // java.lang.Runnable
                public void run() {
                    if (FileUtils.isFile(downloadTaskInfo.getSavePath())) {
                        if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType())) {
                            DownloadManagerModule.this.handleTaskFinished(downloadTaskInfo);
                        }
                        FileUtils.exists(downloadTaskInfo.getSavePath());
                    }
                }
            });
        }
    }

    public Integer getTaskDownloadedLength(DownloadTaskInfo downloadTaskInfo) {
        int getDownloadTaskProgress = SupportFactory.getInstance(sContext).getDownloadTaskProgress(downloadTaskInfo);
        if (getDownloadTaskProgress != 0) {
            downloadTaskInfo.setDownloadLength(getDownloadTaskProgress);
        }
        return Integer.valueOf(downloadTaskInfo.getDownloadLength());
    }

    public List<DownloadTaskInfo> getTaskListWithState(Integer num) {
        if (num == null) {
            num = 0;
        }
        return getDownloadTaskList((Integer) null, num.intValue());
    }

    public List<DownloadTaskInfo> getTaskList(Integer num) {
        updateNotificationForType(num);
        return getDownloadTaskList(num, 1);
    }

    public void deleteAllFinishedTask(final Integer num, final Boolean bool) {
        if (DownloadTaskInfo.TYPE_AUDIO.equals(num)) {
            CommandCenter.getInstance().execute(new Command(CommandID.DELETE_GROUP, MediaStorage.GROUP_ID_DOWNLOAD));
        }
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.8
            @Override // java.lang.Runnable
            public void run() {
                if (DownloadTaskInfo.TYPE_AUDIO.equals(num)) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.QUERY_ASYNCLOAD_MEDIA_ITEM_LIST, MediaStorage.GROUP_ID_DOWNLOAD, Preferences.getSortOrderPrefix(MediaStorage.GROUP_ID_DOWNLOAD)));
                }
                for (DownloadTaskInfo downloadTaskInfo : DownloadManagerModule.this.getDownloadTaskList(num, 0)) {
                    SqliteDb.deleteViaProvider(DownloadManagerModule.sContext, downloadTaskInfo.getSavePath());
                    if (bool.booleanValue()) {
                        if (DownloadTaskInfo.TYPE_AUDIO.equals(num)) {
                            DownloadManagerModule.this.handleTaskFinished(downloadTaskInfo);
                        }
                        FileUtils.exists(downloadTaskInfo.getSavePath());
                    }
                }
                NotificationUtils.cancel(15121730);
                DownloadManagerModule.this.stateValue3 = 0;
            }
        });
    }

    public void clearCompleteCount() {
        this.stateValue3 = 0;
    }

    public void downloadStateChanged(DownloadTaskInfo downloadTaskInfo, Task.ErrorCodeType enumC0579b) {
        DownloadTaskInfo findTaskBySavePath = findTaskBySavePath(downloadTaskInfo.getSavePath());
        if (findTaskBySavePath != null) {
            syncTaskState(downloadTaskInfo, findTaskBySavePath);
            CONST_REENTRANT_LOCK2.lock();
            if (4 == findTaskBySavePath.getState().intValue()) {
                this.downloadTaskInfoList.remove(findTaskBySavePath);
                if (findTaskBySavePath.getTag() != null && DownloadTaskInfo.TYPE_AUDIO == findTaskBySavePath.getType()) {
                    this.downloadTaskInfoMap.get(findTaskBySavePath.getGroupId()).remove(findTaskBySavePath.getTag());
                }
            } else if (findTaskBySavePath.getState().intValue() == 5 && enumC0579b != null) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.DOWNLOAD_TASK_FAILED, findTaskBySavePath, enumC0579b), ModuleID.DOWNLOAD_MANAGER);
                this.downloadTaskInfoList.remove(findTaskBySavePath);
                if (findTaskBySavePath.getTag() != null && DownloadTaskInfo.TYPE_AUDIO == findTaskBySavePath.getType()) {
                    this.downloadTaskInfoMap.get(findTaskBySavePath.getGroupId()).remove(findTaskBySavePath.getTag());
                }
                if (DownloadTaskInfo.TYPE_AUDIO.equals(findTaskBySavePath.getType()) && ((enumC0579b == Task.ErrorCodeType.URL_REQUEST_FAILED || enumC0579b == Task.ErrorCodeType.URL_RESPONED_FAILED) && !findTaskBySavePath.isUrlUpdated())) {
                    if (enumC0579b == Task.ErrorCodeType.URL_RESPONED_FAILED) {
                        SupportFactory.getInstance(sContext).removeDownloadTask(findTaskBySavePath);
                        findTaskBySavePath.setFileLength(0);
                        findTaskBySavePath.setDownloadLength(0);
                    }
                    findTaskBySavePath.setUrlUpdated(true);
                    findTaskBySavePath.setState(0);
                    refreshDownloadUrl(findTaskBySavePath);
                }
            }
            CONST_REENTRANT_LOCK2.unlock();
            notifyTaskStateChanged(findTaskBySavePath);
        }
        if (4 == downloadTaskInfo.getState().intValue()) {
            if (StringUtils.equals(MediaStorage.GROUP_ID_ALL_LOCAL, Preferences.getLocalGroupId()) || StringUtils.equals(DownloadUtils.getDownloadTaskKey(downloadTaskInfo), Preferences.getLocalGroupId())) {
                SupportFactory.getInstance(sContext).syncMediaSource(Preferences.getLocalGroupId(), null);
            }
        }
    }

    /* renamed from: a */
    private void syncTaskState(DownloadTaskInfo downloadTaskInfo, DownloadTaskInfo downloadTaskInfo2) {
        downloadTaskInfo2.setState(downloadTaskInfo.getState());
        downloadTaskInfo2.setFileLength(downloadTaskInfo.getFileLength());
        downloadTaskInfo2.setDownloadLength(downloadTaskInfo.getDownloadLength());
        downloadTaskInfo2.setUrlUpdated(downloadTaskInfo.isUrlUpdated());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<DownloadTaskInfo> getDownloadTaskList(Integer num, int i) {
        Comparator<DownloadTaskInfo> comparator;
        List<DownloadTaskInfo> queryByType = SqliteDb.queryByType(sContext, num);
        Iterator<DownloadTaskInfo> it = queryByType.iterator();
        CONST_REENTRANT_LOCK2.lock();
        while (it.hasNext()) {
            DownloadTaskInfo next = it.next();
            if (next.getState().intValue() == 4) {
                if (!FileUtils.isFile(next.getSavePath()) || i == 1) {
                    it.remove();
                } else if (next.getCompleteTime() == null) {
                    next.setCompleteTime(Long.valueOf(next.getAddTime().longValue()));
                }
            } else if (i == 0 || ((this.downloadTaskInfoList.contains(next) && num == null) || next.getType().equals(num))) {
                it.remove();
            } else if (next.getState().intValue() == 0 && i == 1) {
                next.setState(3);
                next.setDownloadTime(Long.valueOf(next.getDownloadTime().longValue() + (System.nanoTime() - next.getConnectTimeStamp().longValue())));
            }
        }
        if (i == 1) {
            if (num == null) {
                queryByType.addAll(this.downloadTaskInfoList);
            } else {
                for (DownloadTaskInfo downloadTaskInfo : this.downloadTaskInfoList) {
                    if (downloadTaskInfo.getType().equals(num)) {
                        queryByType.add(downloadTaskInfo);
                    }
                }
            }
            comparator = new Comparator<DownloadTaskInfo>() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.9
                @Override // java.util.Comparator
                /* renamed from: a */
                public int compare(DownloadTaskInfo downloadTaskInfo2, DownloadTaskInfo downloadTaskInfo3) {
                    return DownloadManagerModule.this.compareTimestamp(downloadTaskInfo2.getAddTime().longValue(), downloadTaskInfo3.getAddTime().longValue());
                }
            };
        } else {
            comparator = new Comparator<DownloadTaskInfo>() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.10
                @Override // java.util.Comparator
                /* renamed from: a */
                public int compare(DownloadTaskInfo downloadTaskInfo2, DownloadTaskInfo downloadTaskInfo3) {
                    return DownloadManagerModule.this.compareTimestamp(downloadTaskInfo3.getCompleteTime().longValue(), downloadTaskInfo2.getCompleteTime().longValue());
                }
            };
        }
        CONST_REENTRANT_LOCK2.unlock();
        Collections.sort(queryByType, comparator);
        return queryByType;
    }

    /* renamed from: c */
    private void refreshDownloadUrl(final DownloadTaskInfo downloadTaskInfo) {
        OnlineMediaItemAPI.getSong(downloadTaskInfo.getFileId()).executeAsync(new RequestCallback<OnlineMediaItemsResult>() { // from class: com.sds.android.ttpod.framework.modules.core.a.a.2
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(OnlineMediaItemsResult onlineMediaItemsResult) {
                if (!StringUtils.isEmpty(downloadTaskInfo.getAudioQuality()) && onlineMediaItemsResult.getDataList().size() > 0) {
                    OnlineMediaItem.Url getDownloadUrl = OnlineMediaItemUtils.getDownloadUrl(onlineMediaItemsResult.getDataList().get(0), AudioQuality.valueOf(downloadTaskInfo.getAudioQuality()));
                    if (getDownloadUrl != null && !getDownloadUrl.getUrl().equals(downloadTaskInfo.getSourceUrl())) {
                        downloadTaskInfo.setSourceUrl(getDownloadUrl.getUrl());
                    }
                } else {
                    LogUtils.error("DownloadManagerModule", "DownloadTaskInfo audioQuality is null");
                }
                DownloadManagerModule.this.addDownloadTask(downloadTaskInfo);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(OnlineMediaItemsResult onlineMediaItemsResult) {
                DownloadManagerModule.this.addDownloadTask(downloadTaskInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void handleTaskFinished(DownloadTaskInfo downloadTaskInfo) {
        MediaItem queryMediaItem;
        MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(downloadTaskInfo.getSavePath());
        if (fromLocalFile != null && (queryMediaItem = MediaStorage.queryMediaItem(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile.getID())) != null) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_MEDIA_ITEM, MediaStorage.GROUP_ID_ALL_LOCAL, queryMediaItem, Boolean.FALSE));
        }
    }

    /* renamed from: e */
    private void notifyTaskStateChanged(DownloadTaskInfo downloadTaskInfo) {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DOWNLOAD_TASK_STATE, downloadTaskInfo), ModuleID.DOWNLOAD_MANAGER);
        if (DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType())) {
            updateDownloadNotification((TaskInfo) downloadTaskInfo);
        }
    }

    /* renamed from: a */
    private DownloadTaskInfo findTaskBySavePath(String str) {
        for (DownloadTaskInfo downloadTaskInfo : this.downloadTaskInfoList) {
            if (str.equals(downloadTaskInfo.getSavePath())) {
                return downloadTaskInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    private void updateNotificationForType(Integer num) {
        if (num == null) {
            throw new IllegalArgumentException("type not be null!");
        }
        if (!DownloadTaskInfo.TYPE_AUDIO.equals(num) && !DownloadTaskInfo.TYPE_APP.equals(num) && !DownloadTaskInfo.TYPE_SKIN.equals(num) && !DownloadTaskInfo.TYPE_VIDEO.equals(num) && !DownloadTaskInfo.TYPE_PLUGIN.equals(num) && !DownloadTaskInfo.TYPE_BACKGROUND.equals(num)) {
            throw new IllegalArgumentException("type must be DownloadTaskInfo.TYPE_AUDIO, DownloadTaskInfo.TYPE_APP, DownloadTaskInfo.TYPE_VIDEO, DownloadTaskInfo.TYPE_SKIN, DownloadTaskInfo.TYPE_BACKGROUND!");
        }
    }

    /* renamed from: a */
    private void updateDownloadNotification(TaskInfo taskInfo) {
        Integer state = taskInfo.getState();
        if (state.intValue() == 3 || state.intValue() == 2 || state.intValue() == 0) {
            refreshOngoingNotification();
        } else if (state.intValue() == 4) {
            showAllTasksCompletedNotification();
            refreshOngoingNotification();
        } else if (state.intValue() == 5) {
            showTaskFailedNotification(FileUtils.getFilenameWithoutExtension(taskInfo.getSavePath()));
            refreshOngoingNotification();
        }
    }

    /* renamed from: e */
    private void refreshOngoingNotification() {
        int getDownloadingTaskCount = getDownloadingTaskCount();
        if (getDownloadingTaskCount == 0) {
            NotificationUtils.cancel(15121750);
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.DOWNLOADING_TASK_CLEAR, new Object[0]), ModuleID.DOWNLOAD_MANAGER);
            return;
        }
        Notification createDownloadNotification = createDownloadNotification(sContext.getString(R.string.notification_task_downloading, Integer.valueOf(getDownloadingTaskCount)), sContext.getString(R.string.notification_download_click_hint), 1);
        createDownloadNotification.flags |= 16;
        NotificationUtils.notify(15121750, createDownloadNotification);
    }

    /* renamed from: f */
    private void showAllTasksCompletedNotification() {
        Context context = sContext;
        int i = R.string.notification_task_completed;
        int i2 = this.stateValue3 + 1;
        this.stateValue3 = i2;
        Notification createDownloadNotification = createDownloadNotification(context.getString(i, Integer.valueOf(i2)), sContext.getString(R.string.notification_download_click_hint), System.currentTimeMillis(), 0);
        createDownloadNotification.flags |= 16;
        NotificationUtils.notify(15121730, createDownloadNotification);
    }

    /* renamed from: b */
    private void showTaskFailedNotification(String str) {
        Notification createDownloadNotification = createDownloadNotification(str, sContext.getString(R.string.notification_task_failed), 1);
        createDownloadNotification.flags |= 16;
        NotificationUtils.notify(15121740, createDownloadNotification);
    }

    /* renamed from: a */
    private Notification createDownloadNotification(String str, String str2, int i) {
        return createDownloadNotification(str, str2, 0L, i);
    }

    /* renamed from: a */
    private Notification createDownloadNotification(String str, String str2, long j, int i) {
        Intent intent = new Intent(Action.NOTIFICATION_START_DOWNLOAD_MANAGER);
        intent.setPackage(sContext.getPackageName());
        intent.putExtra("fragment_page_index", i);
        PendingIntent activity = PendingIntent.getActivity(sContext, 0, intent, PendingIntent.FLAG_IMMUTABLE);
        Bitmap bitmap = null;
        try {
            bitmap = ((BitmapDrawable) sContext.getResources().getDrawable(R.drawable.img_notification_artist_default)).getBitmap();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (bitmap == null) {
            bitmap = ((BitmapDrawable) sContext.getResources().getDrawable(R.drawable.img_notification_tickericon)).getBitmap();
        }
        return NotificationUtils.createNotification(sContext, R.drawable.img_notification_tickericon, str, str2, bitmap, j, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int compareTimestamp(long j, long j2) {
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return 1;
        }
        return -1;
    }

    /* renamed from: g */
    private int getDownloadingTaskCount() {
        CONST_REENTRANT_LOCK2.lock();
        int size = this.downloadTaskInfoList.size();
        Iterator<DownloadTaskInfo> it = this.downloadTaskInfoList.iterator();
        while (true) {
            int i = size;
            if (it.hasNext()) {
                DownloadTaskInfo next = it.next();
                size = i - ((DownloadTaskInfo.TYPE_SKIN == next.getType() || DownloadTaskInfo.TYPE_PLUGIN == next.getType()) ? 1 : 0);
            } else {
                CONST_REENTRANT_LOCK2.unlock();
                return i;
            }
        }
    }
}
