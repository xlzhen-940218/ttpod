package com.sds.android.ttpod.framework.modules.core.p115c;

import android.content.Intent;
import android.os.Parcelable;
import com.sds.android.sdk.core.download.Task;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.p065e.ThreadPool;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.framework.support.SupportService;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.MediaTag;
import com.sds.android.ttpod.media.mediastore.AsyncLoadMediaItemList;
import com.sds.android.ttpod.media.mediastore.ExchangeOrderEntity;
import com.sds.android.ttpod.media.mediastore.GroupItem;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ObserverCommandID(getCommandIDArray = {CommandID.DO_VERSION_COMPACT_FINISHED, CommandID.LOGIN_FINISHED, CommandID.LOGOUT_FINISHED, CommandID.PULL_FAVORITE_ONLINE_MEDIA_LIST_COMPLETE, CommandID.DOWNLOAD_STATE_CHANGED, CommandID.SCAN_FINISHED})
/* renamed from: com.sds.android.ttpod.framework.modules.core.c.a */
/* loaded from: classes.dex */
public class MediaAccessModule extends BaseModule {

    /* renamed from: a */
    private List<String> stringList3;

    /* renamed from: b */
    private ThreadPool threadPool;

    /* renamed from: c */
    private Map<String, AsyncLoadMediaItemList> asyncLoadMediaItemListMap = new ConcurrentHashMap();

    /* renamed from: d */
    private Map<GroupType, List<GroupItem>> listGroupItemMap = new ConcurrentHashMap();

    /* renamed from: e */
    private List<Long> longList = new ArrayList();

    /* renamed from: f */
    private List<String> stringList4 = new ArrayList();

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.MEDIA_ACCESS;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        this.threadPool = new ThreadPool("MediaAccess", 10, 15L);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.QUERY_GROUP_ITEM_LIST, ReflectUtils.loadMethod(cls, "queryGroupItemList", GroupType.class));
        map.put(CommandID.QUERY_LOCAL_AND_ONLINE_GROUP_LIST, ReflectUtils.loadMethod(cls, "queryGroupItemList", new Class[0]));
        map.put(CommandID.QUERY_GROUP_ITEM_LIST_BY_AMOUNT_ORDER, ReflectUtils.loadMethod(cls, "queryGroupItemListByAmountOrder", GroupType.class));
        map.put(CommandID.SEARCH_GROUP_ITEM_LIST, ReflectUtils.loadMethod(cls, "searchGroupItemList", GroupType.class, String.class));
        map.put(CommandID.QUERY_MEDIA_ITEM_LIST, ReflectUtils.loadMethod(cls, "queryMediaItemList", String.class, String.class));
        map.put(CommandID.QUERY_MEDIA_COUNT, ReflectUtils.loadMethod(cls, "queryMediaCount", String.class));
        map.put(CommandID.QUERY_MEDIA_ITEM, ReflectUtils.loadMethod(cls, "queryMediaItem", String.class, String.class));
        map.put(CommandID.QUERY_ASYNCLOAD_MEDIA_ITEM_LIST, ReflectUtils.loadMethod(cls, "queryAsyncLoadMediaItemList", String.class, String.class));
        map.put(CommandID.PRELOAD_ASYNCLOAD_MEDIA_ITEM_LIST, ReflectUtils.loadMethod(cls, "preLoadAsyncLoadMediaItemList", String.class, String.class));
        map.put(CommandID.SEARCH_MEDIA_LIST, ReflectUtils.loadMethod(cls, "searchMediaList", String.class, String.class));
        map.put(CommandID.ADD_GROUP, ReflectUtils.loadMethod(cls, "addGroup", String.class));
        map.put(CommandID.DELETE_GROUP, ReflectUtils.loadMethod(cls, "deleteGroup", String.class));
        map.put(CommandID.ADD_MEDIA_ITEM, ReflectUtils.loadMethod(cls, "addMediaItem", String.class, MediaItem.class));
        map.put(CommandID.DELETE_MEDIA_ITEM, ReflectUtils.loadMethod(cls, "deleteMediaItem", String.class, MediaItem.class, Boolean.class));
        map.put(CommandID.ADD_MEDIA_ITEM_LIST, ReflectUtils.loadMethod(cls, "addMediaItemList", String.class, Collection.class));
        map.put(CommandID.DELETE_MEDIA_ITEM_LIST, ReflectUtils.loadMethod(cls, "deleteMediaItemList", String.class, Collection.class, Boolean.class));
        map.put(CommandID.UPDATE_GROUP_ITEM, ReflectUtils.loadMethod(cls, "updateGroupItem", GroupItem.class));
        map.put(CommandID.UPDATE_MEDIA_ITEM, ReflectUtils.loadMethod(cls, "updateMediaItem", MediaItem.class));
        map.put(CommandID.SYNC_NET_TEMPORARY_GROUP, ReflectUtils.loadMethod(cls, "syncNetTemporaryGroup", List.class));
        map.put(CommandID.SYNC_NET_TEMPORARY_GROUP_WITH_NAME, ReflectUtils.loadMethod(cls, "syncNetTemporaryGroupWithName", List.class, String.class));
        map.put(CommandID.APPEND_NET_TEMPORARY_MEDIA_ITEMS, ReflectUtils.loadMethod(cls, "appendNetTemporaryMediaItems", List.class));
        map.put(CommandID.COMMIT_EXCHANGE_ORDER, ReflectUtils.loadMethod(cls, "commitExchangeOrder", String.class, List.class));
        map.put(CommandID.ADD_GROUP_ITEM_EXCHANGE_ORDER_EVENT, ReflectUtils.loadMethod(cls, "addGroupItemExchangeOrderEvent", GroupType.class, String.class, String.class));
        map.put(CommandID.COMMIT_GROUP_ITEM_EXCHANGE_ORDER, ReflectUtils.loadMethod(cls, "commitGroupItemExchangeOrder", GroupType.class));
        map.put(CommandID.DELETE_PICTURE, ReflectUtils.loadMethod(cls, "deletePicture", Collection.class));
        map.put(CommandID.DELETE_LYRIC, ReflectUtils.loadMethod(cls, "deleteLyric", Collection.class));
        map.put(CommandID.DO_VERSION_COMPACT_FINISHED, ReflectUtils.loadMethod(cls, "doVersionCompactFinished", new Class[0]));
        map.put(CommandID.LOGOUT_FINISHED, ReflectUtils.loadMethod(cls, "logoutFinished", new Class[0]));
        map.put(CommandID.LOGIN_FINISHED, ReflectUtils.loadMethod(cls, "loginFinished", CommonResult.class));
        map.put(CommandID.PULL_FAVORITE_ONLINE_MEDIA_LIST_COMPLETE, ReflectUtils.loadMethod(cls, "pullFavoriteOnlineMediaListComplete", new Class[0]));
        map.put(CommandID.SCAN_FINISHED, ReflectUtils.loadMethod(cls, "scanFinished", Integer.class));
        map.put(CommandID.DOWNLOAD_STATE_CHANGED, ReflectUtils.loadMethod(cls, "downloadStateChanged", DownloadTaskInfo.class, Task.ErrorCodeType.class));
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        super.onDestroy();
        try {
            this.threadPool.getThreadPoolList();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void downloadStateChanged(DownloadTaskInfo downloadTaskInfo, Task.ErrorCodeType enumC0579b) {
        if (4 == downloadTaskInfo.getState().intValue()) {
            if ((DownloadTaskInfo.TYPE_AUDIO.equals(downloadTaskInfo.getType()) || DownloadTaskInfo.TYPE_FAVORITE_SONG.equals(downloadTaskInfo.getType()) || DownloadTaskInfo.TYPE_FAVORITE_SONG_LIST.equals(downloadTaskInfo.getType())) && MediaStorage.queryMediaItemBySongID(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, downloadTaskInfo.getFileId()) != null) {
                clearAsyncLists();
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, MediaStorage.GROUP_ID_ALL_LOCAL), ModuleID.MEDIA_ACCESS);
            }
        }
    }

    public void queryGroupItemList(GroupType groupType) {
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_GROUP_LIST, groupType, getCachedGroupList(groupType)), ModuleID.MEDIA_ACCESS);
    }

    public void queryGroupItemList() {
        List<GroupItem> getCachedGroupList = getCachedGroupList(GroupType.CUSTOM_LOCAL);
        getCachedGroupList.addAll(getCachedGroupList(GroupType.CUSTOM_ONLINE));
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_LOCAL_AND_ONLINE_GROUP_LIST, getCachedGroupList), ModuleID.MEDIA_ACCESS);
    }

    public void queryGroupItemListByAmountOrder(GroupType groupType) {
        List<GroupItem> getCachedGroupList = getCachedGroupList(groupType);
        Collections.sort(getCachedGroupList, new Comparator<GroupItem>() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.1
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(GroupItem groupItem, GroupItem groupItem2) {
                return groupItem2.getCount().intValue() - groupItem.getCount().intValue();
            }
        });
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_GROUP_LIST, groupType, getCachedGroupList), ModuleID.MEDIA_ACCESS);
    }

    /* renamed from: a */
    private List<GroupItem> getCachedGroupList(GroupType groupType) {
        List<GroupItem> list = this.listGroupItemMap.get(groupType);
        if (list == null) {
            List<GroupItem> queryGroupItems = MediaStorage.queryGroupItems(sContext, groupType);
            if (groupType == GroupType.CUSTOM_LOCAL) {
                if (!queryGroupItems.isEmpty()) {
                    Iterator<GroupItem> it = queryGroupItems.iterator();
                    while (it.hasNext()) {
                        String groupID = it.next().getGroupID();
                        if (groupID.equals(MediaStorage.GROUP_ID_ALL_LOCAL) || groupID.equals(MediaStorage.GROUP_ID_FAV_LOCAL) || groupID.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX) || groupID.equals(MediaStorage.GROUP_ID_EFFECT_LOCAL) || groupID.equals(MediaStorage.GROUP_ID_RECENTLY_ADD) || groupID.equals(MediaStorage.GROUP_ID_RECENTLY_PLAY) || groupID.startsWith(MediaStorage.GROUP_ID_EFFECT_ONLINE) || groupID.equals(MediaStorage.GROUP_ID_DOWNLOAD) || groupID.equals(MediaStorage.GROUP_ID_KTV)) {
                            it.remove();
                        }
                    }
                }
                Cache.getInstance().setCustomGroupItems(queryGroupItems);
            } else if (groupType == GroupType.CUSTOM_ONLINE) {
                Iterator<GroupItem> it2 = queryGroupItems.iterator();
                String buildMusicCircleFavGroupIDPrefix = MediaStorage.buildMusicCircleFavGroupIDPrefix();
                while (it2.hasNext()) {
                    String groupID2 = it2.next().getGroupID();
                    if (groupID2.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX) || groupID2.equals(MediaStorage.GROUP_ID_EFFECT_ONLINE) || (groupID2.startsWith(MediaStorage.GROUP_ID_MUSICCIRCLE_PREFIX) && !groupID2.startsWith(buildMusicCircleFavGroupIDPrefix))) {
                        it2.remove();
                    }
                }
            }
            List<GroupItem> sortGroupItems = groupType == GroupType.CUSTOM_LOCAL ? sortGroupItems(groupType, queryGroupItems) : queryGroupItems;
            if (groupType == GroupType.DEFAULT_ARTIST || groupType == GroupType.DEFAULT_ALBUM || groupType == GroupType.DEFAULT_FOLDER || groupType == GroupType.DEFAULT_GENRE) {
                Collections.sort(sortGroupItems, new Comparator<GroupItem>() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.3
                    @Override // java.util.Comparator
                    /* renamed from: a */
                    public int compare(GroupItem groupItem, GroupItem groupItem2) {
                        return groupItem.getNameIndexKey() - groupItem2.getNameIndexKey();
                    }
                });
                this.listGroupItemMap.put(groupType, sortGroupItems);
                return sortGroupItems;
            }
            return sortGroupItems;
        }
        return new ArrayList(list);
    }

    /* renamed from: a */
    private List<GroupItem> sortGroupItems(GroupType groupType, List<GroupItem> list) {
        List<String> getGroupTypeOrderPrefix = Cache.getInstance().getGroupTypeOrderPrefix(groupType);
        if (getGroupTypeOrderPrefix != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : getGroupTypeOrderPrefix) {
                GroupItem findGroupById = findGroupById(list, str);
                if (findGroupById != null) {
                    arrayList.add(findGroupById);
                }
            }
            int i = 0;
            for (GroupItem groupItem : list) {
                arrayList.add(i, groupItem);
                i++;
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        for (GroupItem groupItem2 : list) {
            arrayList2.add(groupItem2.getGroupID());
        }
        Cache.getInstance().setGroupTypeOrderPrefix(groupType, arrayList2);
        return list;
    }

    /* renamed from: a */
    private GroupItem findGroupById(List<GroupItem> list, String str) {
        for (GroupItem groupItem : list) {
            if (str.equals(groupItem.getGroupID())) {
                list.remove(groupItem);
                return groupItem;
            }
        }
        return null;
    }

    public void searchGroupItemList(GroupType groupType, String str) {
    }

    public void queryMediaItemList(final String str, final String str2) {
        this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.4
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIST, str, MediaStorage.queryMediaItemList(MediaAccessModule.sContext, str, str2)), ModuleID.MEDIA_ACCESS);
                if (!str2.equals(Preferences.getSortOrderPrefix(str))) {
                    Preferences.setSortOrderPrefix(str, str2);
                    MediaAccessModule.this.syncCurrentGroupIfNeeded(str);
                }
            }
        });
    }

    public Integer queryMediaCount(String str) {
        return Integer.valueOf(MediaStorage.queryMediaCount(sContext, str, Preferences.getSortOrderPrefix(str)));
    }

    public MediaItem queryMediaItem(String str, String str2) {
        return MediaStorage.queryMediaItem(sContext, str, str2);
    }

    public void preLoadAsyncLoadMediaItemList(String str, String str2) {
        loadMediaItemList(str, str2).preLoad();
    }

    public void queryAsyncLoadMediaItemList(String str, String str2) {
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_ASYNCLOAD_MEDIA_ITEM_LIST, str, loadMediaItemList(str, str2)), ModuleID.MEDIA_ACCESS);
    }

    /* renamed from: a */
    private AsyncLoadMediaItemList loadMediaItemList(String str, String str2) {
        AsyncLoadMediaItemList getOrCreateAsyncList = getOrCreateAsyncList(str, str2);
        if (getOrCreateAsyncList == null) {
            getOrCreateAsyncList = MediaStorage.queryAsyncLoadMediaItemList(sContext, str, str2);
            if (!str2.equals(Preferences.getSortOrderPrefix(str))) {
                Preferences.setSortOrderPrefix(str, str2);
                syncCurrentGroupIfNeeded(str);
            }
            if (getOrCreateAsyncList.size() <= 400 && !StringUtils.equals(MediaStorage.GROUP_ID_RECENTLY_PLAY, str) && !StringUtils.equals(MediaStorage.GROUP_ID_FAV, str) && !StringUtils.equals(MediaStorage.GROUP_ID_FAV_LOCAL, str) && !str.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX)) {
                this.asyncLoadMediaItemListMap.put(str, getOrCreateAsyncList);
            }
        }
        return getOrCreateAsyncList;
    }

    /* renamed from: b */
    private AsyncLoadMediaItemList getOrCreateAsyncList(String str, String str2) {
        AsyncLoadMediaItemList asyncLoadMediaItemList = this.asyncLoadMediaItemListMap.get(str);
        if (asyncLoadMediaItemList != null && !StringUtils.equals(asyncLoadMediaItemList.getOrderBy(), str2)) {
            this.asyncLoadMediaItemListMap.remove(str);
            asyncLoadMediaItemList.clear();
            return null;
        }
        return asyncLoadMediaItemList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void clearAsyncLists() {
        for (AsyncLoadMediaItemList asyncLoadMediaItemList : this.asyncLoadMediaItemListMap.values()) {
            asyncLoadMediaItemList.clear();
        }
        this.asyncLoadMediaItemListMap.clear();
        this.listGroupItemMap.clear();
    }

    /* renamed from: a */
    private void notifyGroupListChanged(String str) {
        AsyncLoadMediaItemList asyncLoadMediaItemList = this.asyncLoadMediaItemListMap.get(str);
        if (asyncLoadMediaItemList != null) {
            asyncLoadMediaItemList.clear();
        }
        this.asyncLoadMediaItemListMap.remove(str);
        this.listGroupItemMap.clear();
    }

    public void searchMediaList(String str, String str2) {
    }

    public String addGroup(String str) {
        String buildGroupID = MediaStorage.buildGroupID();
        MediaStorage.insertGroup(sContext, str, buildGroupID, GroupType.CUSTOM_LOCAL);
        queryGroupItemList(GroupType.CUSTOM_LOCAL);
        return buildGroupID;
    }

    public void deleteGroup(String str) {
        clearAsyncLists();
        MediaStorage.deleteGroup(sContext, str);
        if (StringUtils.equals(str, Preferences.getLocalGroupId())) {
            stopPlayback();
        }
        queryGroupItemList(str.startsWith(MediaStorage.GROUP_ID_MUSICCIRCLE_PREFIX) ? GroupType.CUSTOM_ONLINE : GroupType.CUSTOM_LOCAL);
    }

    public void addMediaItem(String str, MediaItem mediaItem) {
        MediaStorage.insertMediaItem(sContext, str, mediaItem);
        syncCurrentGroupIfNeeded(str);
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, normalizeGroupId(str)), ModuleID.MEDIA_ACCESS);
        clearAsyncLists();
    }

    public void deleteMediaItem(String str, MediaItem mediaItem, Boolean bool) {
        DebugUtils.assertNotNull(mediaItem, "mediaItem");
        DebugUtils.assertNotNull(bool, "deleteFile");
        ArrayList arrayList = new ArrayList();
        arrayList.add(mediaItem);
        deleteMediaItems(str, arrayList, bool);
    }

    public void addMediaItemList(final String str, Collection<MediaItem> collection) {
        final ArrayList<MediaItem> arrayList = new ArrayList<>(collection);
        this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.5
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList2 = new ArrayList();
                List<String> queryMediaIDs = MediaStorage.queryMediaIDs(MediaAccessModule.sContext, str, Preferences.getSortOrderPrefix(str));
                for (MediaItem mediaItem : arrayList) {
                    if (!queryMediaIDs.contains(mediaItem.getID())) {
                        LogUtils.error("Favorite", "title" + mediaItem.getTitle());
                        arrayList2.add(mediaItem);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    MediaStorage.insertMediaItems(MediaAccessModule.sContext, str, arrayList2);
                }
                MediaAccessModule.this.clearAsyncLists();
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, str), ModuleID.MEDIA_ACCESS);
                MediaAccessModule.this.syncCurrentGroupIfNeeded(str);
            }
        });
    }

    public void deleteMediaItemList(final String str, Collection<MediaItem> collection, final Boolean bool) {
        DebugUtils.assertNotNull((Object) collection, "mediaItems");
        DebugUtils.assertNotNull(bool, "deleteFile");
        final ArrayList arrayList = new ArrayList(collection);
        this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.6
            @Override // java.lang.Runnable
            public void run() {
                MediaAccessModule.this.deleteMediaItems(str, arrayList, bool);
            }
        });
    }

    public void commitExchangeOrder(final String str, List<ExchangeOrderEntity> list) {
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList(list);
            this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.7
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (MediaAccessModule.this) {
                        MediaStorage.exchangeMediaItemOrder(MediaAccessModule.sContext, str, arrayList);
                        arrayList.clear();
                    }
                    Preferences.setSortOrderPrefix(str, MediaStorage.MEDIA_ORDER_BY_CUSTOM);
                    MediaAccessModule.this.syncCurrentGroupIfNeeded(str);
                }
            });
        }
    }

    public void addGroupItemExchangeOrderEvent(GroupType groupType, String str, String str2) {
        if (this.stringList3 == null) {
            this.stringList3 = Cache.getInstance().getGroupTypeOrderPrefix(groupType);
        }
        int indexOf = this.stringList3.indexOf(str);
        int indexOf2 = this.stringList3.indexOf(str2);
        if (indexOf >= 0 && indexOf2 >= 0) {
            this.stringList3.set(indexOf, str2);
            this.stringList3.set(indexOf2, str);
        }
    }

    public void commitGroupItemExchangeOrder(GroupType groupType) {
        if (this.stringList3 != null && this.stringList3.size() > 0) {
            Cache.getInstance().setGroupTypeOrderPrefix(groupType, this.stringList3);
            this.stringList3 = null;
        }
    }

    public void updateGroupItem(GroupItem groupItem) {
        MediaStorage.updateGroupItem(sContext, groupItem);
        queryGroupItemList(GroupType.CUSTOM_LOCAL);
    }

    public void updateMediaItem(final MediaItem mediaItem) {
        clearAsyncLists();
        MediaStorage.updateMediaItem(sContext, mediaItem);
        final boolean equals = mediaItem.equals(Cache.getInstance().getCurrentPlayMediaItem());
        final PlayStatus getPlayStatus = SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus();
        if (equals) {
            Cache.getInstance().setCurrentPlayingMediaitem(mediaItem);
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_ITEM_STARTED, mediaItem), ModuleID.MEDIA_ACCESS);
            CommandCenter.getInstance().execute(new Command(CommandID.PAUSE, new Object[0]));
            Preferences.getPositionInfo(Preferences.getMediaId() + File.pathSeparator + SupportFactory.getInstance(sContext).getPlayPosition());
        }
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.8
            @Override // java.lang.Runnable
            public void run() {
                MediaTag createMediaTag = MediaTag.createMediaTag(mediaItem.getLocalDataSource(), false);
                if (createMediaTag != null) {
                    createMediaTag.setTitle(mediaItem.getTitle());
                    createMediaTag.setArtist(mediaItem.getArtist());
                    createMediaTag.setAlbum(mediaItem.getAlbum());
                    createMediaTag.setGenre(mediaItem.getGenre());
                    createMediaTag.setComment(mediaItem.getComment());
                    createMediaTag.setTrack(mediaItem.getTrack().intValue());
                    createMediaTag.setYear(mediaItem.getYear().intValue());
                    createMediaTag.save();
                    createMediaTag.close();
                    CommandCenter.getInstance().executeDelayed(new Command(CommandID.UPDATE_MEDIA_ITEM_FINISHED, mediaItem), ModuleID.MEDIA_ACCESS, 500);
                    CommandCenter.getInstance().executeDelayed(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, mediaItem.getGroupID()), ModuleID.MEDIA_ACCESS, 500);
                    if (equals && getPlayStatus == PlayStatus.STATUS_PLAYING) {
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.START, new Object[0]), 1000);
                    }
                }
                if (equals) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SYNC_CUR_MEDIA_INFO, new Object[0]));
                }
            }
        });
    }

    /* renamed from: a */
    private boolean isSameOnlineList(List<MediaItem> list) {
        if (this.longList.isEmpty()) {
            updateCachedOnlineIds(list);
            return true;
        }
        int size = this.longList.size();
        if (size != list.size()) {
            return true;
        }
        for (int i = 0; i < size; i++) {
            if ((this.longList.get(i) != null && !this.longList.get(i).equals(list.get(i).getSongID())) || !StringUtils.equals(this.stringList4.get(i), list.get(i).getExtra())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private void updateCachedOnlineIds(List<MediaItem> list) {
        this.longList.clear();
        this.stringList4.clear();
        for (MediaItem mediaItem : list) {
            this.longList.add(mediaItem.getSongID());
            this.stringList4.add(mediaItem.getExtra());
        }
    }

    public void syncNetTemporaryGroup(List<MediaItem> list) {
        if (isSameOnlineList(list)) {
            syncNetTemporaryGroupWithName(list, "");
            updateCachedOnlineIds(list);
        }
    }

    public void syncNetTemporaryGroupWithName(List<MediaItem> list, String str) {
        ArrayList arrayList = new ArrayList(list);
        notifyGroupListChanged(MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
        MediaStorage.clearGroup(sContext, MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
        int size = arrayList.size();
        Preferences.setOnlineMediaListGroupName(str);
        for (int i = 0; i < size; i += 50) {
            MediaStorage.insertMediaItems(sContext, MediaStorage.GROUP_ID_ONLINE_TEMPORARY, arrayList.subList(i, Math.min(i + 50, size)));
        }
    }

    public void appendNetTemporaryMediaItems(List<MediaItem> list) {
        notifyGroupListChanged(MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
        MediaStorage.insertMediaItems(sContext, MediaStorage.GROUP_ID_ONLINE_TEMPORARY, list);
        syncCurrentGroupIfNeeded(MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
    }

    public void deletePicture(final Collection<MediaItem> collection) {
        this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.9
            @Override // java.lang.Runnable
            public void run() {
                MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
                for (MediaItem mediaItem : collection) {
                    if (m3225N.equals(mediaItem)) {
                        Cache.getInstance().removeCurrentArtistBitmapPath();
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PICTURE_DELETED, mediaItem), ModuleID.MEDIA_ACCESS);
                    }
                    MediaAccessModule.this.removeLyricOrPicture(mediaItem, "picture_type");
                }
            }
        });
    }

    public void deleteLyric(final Collection<MediaItem> collection) {
        this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.10
            @Override // java.lang.Runnable
            public void run() {
                MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
                for (MediaItem mediaItem : collection) {
                    if (!m3225N.equals(mediaItem)) {
                        MediaAccessModule.this.removeLyricOrPicture(mediaItem, "lyric_type");
                    } else {
                        FileUtils.exists(Cache.getInstance().getCurrentLyricPath());
                        Cache.getInstance().removeCurrentLyricPath();
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_LYRIC_DELETED, mediaItem), ModuleID.MEDIA_ACCESS);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void removeLyricOrPicture(MediaItem mediaItem, String str) {
        sContext.startService(new Intent(sContext, SupportService.class).putExtra("command", "remove_lyric_pic_command").putExtra("media", (Parcelable) mediaItem).putExtra("type", str));
    }

    public void doVersionCompactFinished() {
        queryAsyncLoadMediaItemList(MediaStorage.GROUP_ID_ALL_LOCAL, Preferences.getSortOrderPrefix(MediaStorage.GROUP_ID_ALL_LOCAL));
        queryGroupItemList(GroupType.CUSTOM_LOCAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void syncCurrentGroupIfNeeded(String str) {
        if (StringUtils.equals(normalizeGroupId(str), Preferences.getLocalGroupId())) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SYNC_PLAYING_GROUP, new Object[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void deleteMediaItems(String str, final Collection<MediaItem> collection, final Boolean bool) {
        List<String> queryMediaIDs;
        int size;
        final ArrayList arrayList = new ArrayList(collection.size());
        for (MediaItem mediaItem : collection) {
            if (mediaItem != null) {
                arrayList.add(mediaItem.getID());
            }
        }
        String m2858m = Preferences.getLocalGroupId();
        String m2854n = Preferences.getMediaId();
        String str2 = null;
        if (arrayList.contains(m2854n) && (size = (queryMediaIDs = MediaStorage.queryMediaIDs(sContext, m2858m, Preferences.getSortOrderPrefix(m2858m))).size()) > 0) {
            if (normalizeGroupId(str).equals(m2858m) && size == arrayList.size()) {
                stopPlayback();
            } else if (str.equals(m2858m) || ((MediaStorage.GROUP_ID_FAV.equals(m2858m) && (str.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX) || str.equals(MediaStorage.GROUP_ID_FAV_LOCAL))) || bool.booleanValue() || !str.startsWith(MediaStorage.GROUP_ID_CUSTOM_PREFIX) || str.equals(MediaStorage.GROUP_ID_ALL_LOCAL))) {
                int indexOf = queryMediaIDs.indexOf(m2854n);
                int i = 0;
                while (true) {
                    if (i < size) {
                        indexOf = (indexOf + 1) % size;
                        i++;
                        if (!arrayList.contains(queryMediaIDs.get(indexOf))) {
                            str2 = queryMediaIDs.get(indexOf);
                            break;
                        }
                    } else {
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.STOP, new Object[0]));
                        break;
                    }
                }
            }
        }
        MediaStorage.deleteMediaItemList(sContext, str, arrayList);
        if (str2 != null) {
            MediaItem queryMediaItem = MediaStorage.queryMediaItem(sContext, m2858m, str2);
            if (SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus() == PlayStatus.STATUS_PLAYING) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.PLAY_GROUP, m2858m, queryMediaItem));
            } else {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.STOP, new Object[0]));
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SYNC_GROUP, m2858m, queryMediaItem));
            }
        }
        syncCurrentGroupIfNeeded(str);
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.DELETE_MEDIA_ITEMS_FINISHED, str), ModuleID.MEDIA_ACCESS);
        clearAsyncLists();
        if (bool.booleanValue() || !str.startsWith(MediaStorage.GROUP_ID_CUSTOM_PREFIX)) {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, normalizeGroupId(str)), ModuleID.MEDIA_ACCESS);
        } else {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, normalizeGroupId(str)), ModuleID.MEDIA_ACCESS);
        }
        this.threadPool.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (bool.booleanValue()) {
                    MediaStorage.deleteMediaItemList(MediaAccessModule.sContext, MediaStorage.GROUP_ID_ALL_LOCAL, arrayList);
                    for (MediaItem mediaItem2 : collection) {
                        if (mediaItem2 != null) {
                            FileUtils.exists(mediaItem2.getLocalDataSource());
                        }
                    }
                }
            }
        });
    }

    /* renamed from: g */
    private void stopPlayback() {
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.STOP, new Object[0]));
        Preferences.setPlayingGroupid(MediaStorage.GROUP_ID_ALL_LOCAL);
        Preferences.getMediaId("");
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SYNC_PLAYING_GROUP, new Object[0]));
    }

    public void logoutFinished() {
        syncCurrentGroupIfNeeded(MediaStorage.GROUP_ID_FAV);
        if (StringUtils.equals(Preferences.getLocalGroupId(), MediaStorage.GROUP_ID_FAV) && Cache.getInstance().getCurrentPlayMediaItem().isOnline()) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.NEXT, new Object[0]));
        }
        clearAsyncLists();
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, normalizeGroupId(MediaStorage.GROUP_ID_FAV)), ModuleID.MEDIA_ACCESS);
    }

    public void loginFinished(CommonResult commonResult) {
        clearAsyncLists();
        syncCurrentGroupIfNeeded(MediaStorage.GROUP_ID_FAV);
    }

    public void pullFavoriteOnlineMediaListComplete() {
        clearAsyncLists();
        syncCurrentGroupIfNeeded(MediaStorage.GROUP_ID_FAV);
    }

    public void scanFinished(Integer num) {
        clearAsyncLists();
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_MEDIA_LIBRARY_CHANGED, normalizeGroupId(MediaStorage.GROUP_ID_ALL_LOCAL)), ModuleID.MEDIA_ACCESS);
    }

    /* renamed from: c */
    private String normalizeGroupId(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        if (StringUtils.equals(MediaStorage.GROUP_ID_FAV_LOCAL, str) || str.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX)) {
            return MediaStorage.GROUP_ID_FAV;
        }
        return str;
    }
}
