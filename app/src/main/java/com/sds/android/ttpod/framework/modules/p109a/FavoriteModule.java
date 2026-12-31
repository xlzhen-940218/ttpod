package com.sds.android.ttpod.framework.modules.p109a;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@ObserverCommandID(getCommandIDArray = {CommandID.NET_WORK_TYPE_CHANGED, CommandID.LOGIN_FINISHED, CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, CommandID.LOGOUT_FINISHED, CommandID.DO_VERSION_COMPACT_FINISHED})
/* renamed from: com.sds.android.ttpod.framework.modules.a.a */
/* loaded from: classes.dex */
public class FavoriteModule extends BaseModule {

    /* renamed from: a */
    private FavoriteServerManager.OnSyncListener onSyncListener = new FavoriteServerManager.OnSyncListener() { // from class: com.sds.android.ttpod.framework.modules.a.a.1
        @Override // com.sds.android.ttpod.framework.modules.p109a.FavoriteServerManager.OnSyncListener
        /* renamed from: a */
        public void onSyncComplete() {
            LogUtils.error("FavoriteModule", "PUSH_COMPLETE");
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PUSH_FAVORITE_ONLINE_MEDIA_LIST_COMPLETE, new Object[0]), ModuleID.FAVORITE);
        }

        @Override // com.sds.android.ttpod.framework.modules.p109a.FavoriteServerManager.OnSyncListener
        /* renamed from: b */
        public void onSyncError() {
            LogUtils.error("FavoriteModule", "PUSH_ERROR");
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PUSH_FAVORITE_ONLINE_MEDIA_LIST_ERROR, new Object[0]), ModuleID.FAVORITE);
        }

        @Override // com.sds.android.ttpod.framework.modules.p109a.FavoriteServerManager.OnSyncListener
        /* renamed from: c */
        public void onSyncInvalid() {
            LogUtils.error("FavoriteModule", "PUSH_INVALID");
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PUSH_FAVORITE_ONLINE_MEDIA_LIST_INVALID, new Object[0]), ModuleID.FAVORITE);
        }
    };

    /* renamed from: b */
    private FavoriteServerManager.OnSyncListener onSyncListener2 = new FavoriteServerManager.OnSyncListener() { // from class: com.sds.android.ttpod.framework.modules.a.a.2
        @Override // com.sds.android.ttpod.framework.modules.p109a.FavoriteServerManager.OnSyncListener
        /* renamed from: a */
        public void onSyncComplete() {
            LogUtils.error("FavoriteModule", "PULL_COMPLETE");
            List<MediaItem> queryMediaItemList = MediaStorage.queryMediaItemList(FavoriteModule.sContext, MediaStorage.buildOnlineFavGroupID(), Preferences.getSortOrderPrefix(MediaStorage.buildOnlineFavGroupID()));
            List<String> getOnlineFavMediaIdList = Cache.getInstance().getOnlineFavMediaIdList();
            for (MediaItem mediaItem : queryMediaItemList) {
                if (!getOnlineFavMediaIdList.contains(mediaItem.getID())) {
                    getOnlineFavMediaIdList.add(mediaItem.getID());
                }
            }
            Cache.getInstance().setOnlineFavMediaIdList(getOnlineFavMediaIdList);
            FavoriteModule.this.notifyFavoriteChanged();
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PULL_FAVORITE_ONLINE_MEDIA_LIST_COMPLETE, new Object[0]), ModuleID.FAVORITE);
        }

        @Override // com.sds.android.ttpod.framework.modules.p109a.FavoriteServerManager.OnSyncListener
        /* renamed from: b */
        public void onSyncError() {
            LogUtils.error("FavoriteModule", "PULL_ERROR");
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PULL_FAVORITE_ONLINE_MEDIA_LIST_ERROR, new Object[0]), ModuleID.FAVORITE);
        }

        @Override // com.sds.android.ttpod.framework.modules.p109a.FavoriteServerManager.OnSyncListener
        /* renamed from: c */
        public void onSyncInvalid() {
            LogUtils.error("FavoriteModule", "PULL_INVALID");
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PULL_FAVORITE_ONLINE_MEDIA_LIST_COMPLETE, new Object[0]), ModuleID.FAVORITE);
        }
    };

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.FAVORITE;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        initOnlineFavorite();
        asyncReloadOnlineFavMediaIDs();
        asyncReloadLocalFavMediaIDs();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        unInitOnlineFavorite();
        super.onDestroy();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.ADD_FAVORITE_MEDIA_ITEM, ReflectUtils.loadMethod(cls, "addFavoriteMediaItem", MediaItem.class));
        map.put(CommandID.DELETE_FAVORITE_MEDIA_ITEM, ReflectUtils.loadMethod(cls, "deleteFavoriteMediaItem", MediaItem.class, Boolean.class));
        map.put(CommandID.DELETE_FAVORITE_MEDIA_ITEM_LIST, ReflectUtils.loadMethod(cls, "deleteFavoriteMediaItemList", Collection.class, Boolean.class));
        map.put(CommandID.SYNC_FAVORITE_ONLINE_MEDIA_LIST, ReflectUtils.loadMethod(cls, "syncFavoriteOnlineMediaList", new Class[0]));
        map.put(CommandID.PUSH_FAVORITE_ONLINE_MEDIA_LIST, ReflectUtils.loadMethod(cls, "pushFavoriteOnlineMediaList", new Class[0]));
        map.put(CommandID.LOGIN_FINISHED, ReflectUtils.loadMethod(cls, "loginFinished", CommonResult.class));
        map.put(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, ReflectUtils.loadMethod(cls, "updateOnlineMediaItemList", String.class));
        map.put(CommandID.LOGOUT_FINISHED, ReflectUtils.loadMethod(cls, "logoutFinished", new Class[0]));
        map.put(CommandID.DO_VERSION_COMPACT_FINISHED, ReflectUtils.loadMethod(cls, "doVersionCompactFinished", new Class[0]));
    }

    public void logoutFinished() {
        LogUtils.error("FavoriteModule", "logoutFinished");
        unInitOnlineFavorite();
        asyncReloadLocalFavMediaIDs();
    }

    public void loginFinished(CommonResult commonResult) {
        LogUtils.error("FavoriteModule", "loginFinished");
        initOnlineFavorite();
        syncFavoriteOnlineMediaList();
        asyncReloadOnlineFavMediaIDs();
    }

    /* renamed from: d */
    private void initOnlineFavorite() {
        LogUtils.error("FavoriteModule", "initOnlineFavorite");
        FavoriteServerManager.getInstance().init();
        FavoriteServerManager.getInstance().addPullListener(this.onSyncListener2);
        FavoriteServerManager.getInstance().addPushListener(this.onSyncListener);
    }

    /* renamed from: e */
    private void unInitOnlineFavorite() {
        LogUtils.error("FavoriteModule", "unInitOnlineFavorite");
        FavoriteServerManager.getInstance().removePushListener(this.onSyncListener);
        FavoriteServerManager.getInstance().removePullListener(this.onSyncListener2);
        FavoriteServerManager.getInstance().stop();
        Cache.getInstance().removeOnlineFavMediaIdList();
        notifyFavoriteChanged();
    }

    /* renamed from: a */
    protected void syncOnlineFavoriteToLocal() {
        for (MediaItem mediaItem : MediaStorage.queryMediaItemList(sContext, MediaStorage.buildOnlineFavGroupID(), Preferences.getSortOrderPrefix(MediaStorage.buildOnlineFavGroupID()))) {
            if (!StringUtils.isEmpty(mediaItem.getLocalDataSource()) && !FileUtils.exists(mediaItem.getLocalDataSource())) {
                MediaItemUtils.updateLocalPath(mediaItem, mediaItem.getLocalDataSource());
                MediaStorage.updateMediaItem(sContext, mediaItem);
            }
        }
        notifyFavoriteChanged();
    }

    public void updateOnlineMediaItemList(String str) {
        if (Preferences.getUserInfo() == null || str == null || str.equals(MediaStorage.buildOnlineFavGroupID())) {
            return;
        }
        if (str.equals(MediaStorage.GROUP_ID_DOWNLOAD) || MediaStorage.GROUP_ID_ALL_LOCAL.equals(str)) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.a.a.3
                @Override // java.lang.Runnable
                public void run() {
                    FavoriteModule.this.syncOnlineFavoriteToLocal();
                }
            });
        }
    }

    public void addFavoriteMediaItem(MediaItem mediaItem) {
        LogUtils.error("FavoriteModule", "addFavoriteMediaItem");
        DebugUtils.assertNotNull(mediaItem, "mediaItem");
        if (mediaItem.isOnline()) {
            DebugUtils.assertNotNull(Preferences.getUserInfo(), "UserInfo");
            CommandCenter.getInstance().execute(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.buildOnlineFavGroupID(), mediaItem));
            FavoriteServerManager.getInstance().addFavoriteSongId(mediaItem.getSongID().longValue());
            bindLocalFilePath(MediaStorage.queryMediaItem(sContext, MediaStorage.buildOnlineFavGroupID(), mediaItem.getID()));
            List<String> getOnlineFavMediaIdList = Cache.getInstance().getOnlineFavMediaIdList();
            getOnlineFavMediaIdList.add(mediaItem.getID());
            Cache.getInstance().setOnlineFavMediaIdList(getOnlineFavMediaIdList);
        } else {
            CommandCenter.getInstance().execute(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_FAV_LOCAL, mediaItem));
            List<String> getLocalFavMediaIdList = Cache.getInstance().getLocalFavMediaIdList();
            getLocalFavMediaIdList.add(mediaItem.getID());
            Cache.getInstance().setLocalFavMediaIdList(getLocalFavMediaIdList);
        }
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.USER_ADDED_FAVORITE_MEDIA, mediaItem), ModuleID.FAVORITE);
        notifyFavoriteChanged();
    }

    private void bindLocalFilePath(MediaItem mediaItem) {
        if (mediaItem != null) {
            String findLocalDownloadedFile = OnlineMediaItemUtils.findLocalDownloadedFile((OnlineMediaItem) JSONUtils.fromJson(mediaItem.getExtra(), OnlineMediaItem.class));
            if (!StringUtils.isEmpty(findLocalDownloadedFile)) {
                MediaItemUtils.updateLocalPath(mediaItem, findLocalDownloadedFile);
                MediaStorage.updateMediaItem(sContext, mediaItem);
            }
        }
    }

    public void deleteFavoriteMediaItem(MediaItem mediaItem, Boolean bool) {
        LogUtils.error("FavoriteModule", "deleteFavoriteMediaItem");
        DebugUtils.assertNotNull(mediaItem, "mediaItem");
        if (mediaItem.getSongID() != null && mediaItem.getSongID().longValue() != 0) {
            if (!mediaItem.isOnline()) {
                MediaItem queryMediaItem = MediaStorage.queryMediaItem(sContext, MediaStorage.GROUP_ID_FAV, MediaItem.genIDWithSongID(mediaItem.getSongID()));
                if (queryMediaItem != null) {
                    deleteOnlineFavoriteMediaItem(queryMediaItem, bool);
                }
                deleteLocalFavoriteMediaItem(mediaItem, bool);
            } else {
                MediaItem queryMediaItemBySongID = MediaStorage.queryMediaItemBySongID(sContext, MediaStorage.GROUP_ID_FAV_LOCAL, mediaItem.getSongID());
                if (queryMediaItemBySongID != null && !queryMediaItemBySongID.isNull()) {
                    MediaStorage.deleteMediaItem(sContext, MediaStorage.GROUP_ID_FAV_LOCAL, queryMediaItemBySongID.getID());
                }
                deleteOnlineFavoriteMediaItem(mediaItem, bool);
            }
        } else {
            deleteLocalFavoriteMediaItem(mediaItem, bool);
        }
        notifyFavoriteChanged();
    }

    /* renamed from: a */
    private void deleteOnlineFavoriteMediaItem(final MediaItem mediaItem, final Boolean bool) {
        DebugUtils.assertNotNull(Preferences.getUserInfo(), "UserInfo");
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_MEDIA_ITEM, MediaStorage.buildOnlineFavGroupID(), mediaItem, false));
        FavoriteServerManager.getInstance().removeFavoriteSongId(mediaItem.getSongID().longValue());
        List<String> getOnlineFavMediaIdList = Cache.getInstance().getOnlineFavMediaIdList();
        getOnlineFavMediaIdList.remove(mediaItem.getID());
        Cache.getInstance().setOnlineFavMediaIdList(getOnlineFavMediaIdList);
        if (bool.booleanValue()) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.a.a.4
                @Override // java.lang.Runnable
                public void run() {
                    MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(mediaItem.getLocalDataSource());
                    if (fromLocalFile != null) {
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_MEDIA_ITEM, MediaStorage.GROUP_ID_ALL_LOCAL, MediaStorage.queryMediaItem(FavoriteModule.sContext, MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile.getID()), bool));
                    }
                }
            });
        }
    }

    /* renamed from: b */
    private void deleteLocalFavoriteMediaItem(MediaItem mediaItem, Boolean bool) {
        CommandCenter.getInstance().execute(new Command(CommandID.DELETE_MEDIA_ITEM, MediaStorage.GROUP_ID_FAV_LOCAL, mediaItem, bool));
        List<String> getLocalFavMediaIdList = Cache.getInstance().getLocalFavMediaIdList();
        getLocalFavMediaIdList.remove(mediaItem.getID());
        Cache.getInstance().setLocalFavMediaIdList(getLocalFavMediaIdList);
    }

    public void deleteFavoriteMediaItemList(Collection<MediaItem> collection, Boolean bool) {
        for (MediaItem mediaItem : collection) {
            deleteFavoriteMediaItem(mediaItem, bool);
        }
    }

    public void pushFavoriteOnlineMediaList() {
        LogUtils.error("FavoriteModule", "pushFavoriteOnlineMediaList");
        if (Preferences.getUserInfo() != null) {
            FavoriteServerManager.getInstance().requestPush();
        }
    }

    public void syncFavoriteOnlineMediaList() {
        LogUtils.error("FavoriteModule", "syncFavoriteOnlineMediaList");
        if (Preferences.getUserInfo() != null) {
            FavoriteServerManager.getInstance().requestPush();
            FavoriteServerManager.getInstance().requestPull();
        }
    }

    public void doVersionCompactFinished() {
        reloadLocalFavMediaIDs();
        reloadOnlineFavMediaIDs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void notifyFavoriteChanged() {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FAVORITE_CHANGED, new Object[0]), ModuleID.FAVORITE);
    }

    /* renamed from: g */
    private void asyncReloadOnlineFavMediaIDs() {
        LogUtils.error("FavoriteModule", "asynReloadOnlineFavMediaIDs");
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.a.a.5
            @Override // java.lang.Runnable
            public void run() {
                FavoriteModule.this.reloadOnlineFavMediaIDs();
            }
        }, new Runnable() { // from class: com.sds.android.ttpod.framework.modules.a.a.6
            @Override // java.lang.Runnable
            public void run() {
                FavoriteModule.this.notifyFavoriteChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void reloadOnlineFavMediaIDs() {
        try {
            if (Preferences.getUserInfo() != null) {
                String buildOnlineFavGroupID = MediaStorage.buildOnlineFavGroupID();
                Cache.getInstance().setOnlineFavMediaIdList(MediaStorage.queryMediaIDs(sContext, buildOnlineFavGroupID, Preferences.getSortOrderPrefix(buildOnlineFavGroupID)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    private void asyncReloadLocalFavMediaIDs() {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.a.a.7
            @Override // java.lang.Runnable
            public void run() {
                FavoriteModule.this.reloadLocalFavMediaIDs();
            }
        }, new Runnable() { // from class: com.sds.android.ttpod.framework.modules.a.a.8
            @Override // java.lang.Runnable
            public void run() {
                FavoriteModule.this.notifyFavoriteChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void reloadLocalFavMediaIDs() {
        Cache.getInstance().setLocalFavMediaIdList(MediaStorage.queryMediaIDs(sContext, MediaStorage.GROUP_ID_FAV_LOCAL, Preferences.getSortOrderPrefix(MediaStorage.GROUP_ID_FAV_LOCAL)));
    }
}
