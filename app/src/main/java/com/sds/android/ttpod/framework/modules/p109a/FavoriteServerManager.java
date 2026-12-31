package com.sds.android.ttpod.framework.modules.p109a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.api.FavoritesAPI;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemIdListResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.modules.a.b */
/* loaded from: classes.dex */
class FavoriteServerManager {

    /* renamed from: a */
    private static FavoriteServerManager f5747a = null;

    /* renamed from: b */
    private Handler f5748b = null;

    /* renamed from: c */
    private Handler f5749c = null;

    /* renamed from: d */
    private final Object f5750d = new Object();

    /* renamed from: e */
    private LinkedList<OnSyncListener> f5751e = new LinkedList<>();

    /* renamed from: f */
    private LinkedList<OnSyncListener> f5752f = new LinkedList<>();

    /* renamed from: g */
    private LinkedList<Long> f5753g = null;

    /* renamed from: h */
    private LinkedList<Long> f5754h = null;

    /* renamed from: i */
    private LinkedList<Long> f5755i;

    /* compiled from: FavoriteServerManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.a.b$a */
    /* loaded from: classes.dex */
    public interface OnSyncListener {
        /* renamed from: a */
        void onSyncComplete();

        /* renamed from: b */
        void onSyncError();

        /* renamed from: c */
        void onSyncInvalid();
    }

    FavoriteServerManager() {
    }

    /* renamed from: a */
    public static FavoriteServerManager getInstance() {
        synchronized (FavoriteServerManager.class) {
            if (f5747a == null) {
                f5747a = new FavoriteServerManager();
            }
        }
        return f5747a;
    }

    /* renamed from: a */
    public void addFavoriteSongId(long j) {
        synchronized (this.f5750d) {
            if (this.f5754h.contains(Long.valueOf(j))) {
                this.f5754h.remove(Long.valueOf(j));
            } else {
                this.f5753g.add(Long.valueOf(j));
            }
        }
        if (this.f5748b != null) {
            this.f5748b.removeMessages(1);
            this.f5748b.sendEmptyMessageDelayed(1, 10000L);
        }
    }

    /* renamed from: b */
    public void removeFavoriteSongId(long j) {
        synchronized (this.f5750d) {
            if (this.f5753g.contains(Long.valueOf(j))) {
                this.f5753g.remove(Long.valueOf(j));
            } else {
                this.f5754h.add(Long.valueOf(j));
            }
        }
        if (this.f5748b != null) {
            this.f5748b.removeMessages(1);
            this.f5748b.sendEmptyMessageDelayed(1, 10000L);
        }
    }

    /* renamed from: b */
    public void requestPull() {
        if (this.f5749c != null) {
            this.f5749c.removeMessages(1);
            this.f5749c.sendEmptyMessageDelayed(1, 2000L);
        }
    }

    /* renamed from: c */
    public void requestPush() {
        if (this.f5748b != null) {
            this.f5748b.removeMessages(1);
            this.f5748b.sendEmptyMessage(1);
        }
    }

    /* renamed from: d */
    public void init() {
        loadPendingCache();
        HandlerThread handlerThread = new HandlerThread("favorites_push_work_thread");
        HandlerThread handlerThread2 = new HandlerThread("favorites_pull_work_thread");
        handlerThread.start();
        handlerThread2.start();
        this.f5748b = new Handler(handlerThread.getLooper()) { // from class: com.sds.android.ttpod.framework.modules.a.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    FavoriteServerManager.this.schedulePush();
                }
            }
        };
        this.f5749c = new Handler(handlerThread2.getLooper()) { // from class: com.sds.android.ttpod.framework.modules.a.b.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    FavoriteServerManager.this.doPull();
                }
            }
        };
    }

    /* renamed from: e */
    public void stop() {
        if (this.f5748b != null) {
            this.f5748b.getLooper().quit();
        }
        pushIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void schedulePush() {
        if (!hasPendingChanges()) {
            if (this.f5755i != null) {
                this.f5755i.clear();
            }
            Iterator<OnSyncListener> it = this.f5751e.iterator();
            while (it.hasNext()) {
                it.next().onSyncComplete();
            }
            return;
        }
        if (this.f5753g.size() > 0) {
            mergePendingIds(this.f5753g);
            doPush(1);
        }
        if (this.f5754h.size() > 0) {
            mergePendingIds(this.f5754h);
            doPush(0);
        }
    }

    /* renamed from: a */
    private void mergePendingIds(LinkedList<Long> linkedList) {
        synchronized (this.f5750d) {
            this.f5755i = new LinkedList<>();
            this.f5755i.addAll(linkedList);
        }
        linkedList.clear();
    }

    /* renamed from: a */
    private void doPush(int i) {
        LogUtils.error("FavoriteServerManager", "doPush");
        String accessToken = Preferences.getUserInfo().getAccessToken();
        BaseResult m8531f = i == 1 ? FavoritesAPI.addFavorites(accessToken, this.f5755i).execute() : FavoritesAPI.removeFavorites(accessToken, this.f5755i).execute();
        if (m8531f.isSuccess()) {
            Iterator<OnSyncListener> it = this.f5751e.iterator();
            while (it.hasNext()) {
                it.next().onSyncComplete();
            }
        } else if (m8531f.getCode() == 30305) {
            notifySyncResult(i);
            Iterator<OnSyncListener> it2 = this.f5751e.iterator();
            while (it2.hasNext()) {
                it2.next().onSyncInvalid();
            }
        } else {
            notifySyncResult(i);
            Iterator<OnSyncListener> it3 = this.f5751e.iterator();
            while (it3.hasNext()) {
                it3.next().onSyncError();
            }
        }
    }

    /* renamed from: f */
    public void pushIfNeeded() {
        if (hasPendingChanges()) {
            Cache.getInstance().setFavoriteAddedRequestCache(this.f5753g);
            Cache.getInstance().removeFavoriteRemovedRequestCache(this.f5754h);
        }
    }

    /* renamed from: g */
    public void loadPendingCache() {
        this.f5753g = Cache.getInstance().getFavoriteAddedRequestCache();
        this.f5754h = Cache.getInstance().getFavoriteRemovedRequestCache();
    }

    /* renamed from: b */
    private void notifySyncResult(int i) {
        LinkedList<Long> linkedList = null;
        if (i == 1) {
            linkedList = this.f5753g;
        }
        if (i == 0) {
            linkedList = this.f5754h;
        }
        if (linkedList != null) {
            synchronized (this.f5750d) {
                linkedList.addAll(this.f5755i);
                this.f5755i.clear();
                savePendingCache();
            }
        }
    }

    /* renamed from: j */
    private void savePendingCache() {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f5753g);
        if (linkedList.retainAll(this.f5754h)) {
            this.f5753g.removeAll(linkedList);
            this.f5754h.removeAll(linkedList);
        }
    }

    /* renamed from: h */
    public boolean hasPendingChanges() {
        return this.f5753g.size() > 0 || this.f5754h.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public synchronized void doPull() {
        synchronized (this) {
            if (Preferences.getUserInfo() != null) {
                OnlineMediaItemIdListResult m8531f = FavoritesAPI.getFavoriteSongIds(Preferences.getUserInfo().getUserId()).execute();
                if (m8531f != null && 1 == m8531f.getCode() && m8531f.getDataList() != null && m8531f.getDataList().size() > 0) {
                    List<Long> filterValidSongIds = filterValidSongIds(m8531f.getDataList().get(0).getOnlineMediaItemIdList());
                    int size = filterValidSongIds.size();
                    if (size > 0) {
                        try {
                            String buildOnlineFavGroupID = MediaStorage.buildOnlineFavGroupID();
                            List<String> queryMediaIDs = MediaStorage.queryMediaIDs(BaseApplication.getApplication(), buildOnlineFavGroupID, Preferences.getSortOrderPrefix(buildOnlineFavGroupID));
                            for (int i = 0; i < size; i += 100) {
                                List<MediaItem> fetchOnlineMediaItems = fetchOnlineMediaItems(filterValidSongIds.subList(i, Math.min(i + 100, size)));
                                if (!queryMediaIDs.isEmpty()) {
                                    Iterator<MediaItem> it = fetchOnlineMediaItems.iterator();
                                    while (it.hasNext()) {
                                        String id = it.next().getID();
                                        if (queryMediaIDs.contains(id)) {
                                            queryMediaIDs.remove(id);
                                            it.remove();
                                        }
                                    }
                                }
                                if (fetchOnlineMediaItems.size() > 0) {
                                    MediaStorage.insertMediaItems(BaseApplication.getApplication(), buildOnlineFavGroupID, fetchOnlineMediaItems);
                                }
                            }
                            for (String str : queryMediaIDs) {
                                MediaStorage.deleteMediaItem(BaseApplication.getApplication(), buildOnlineFavGroupID, str);
                            }
                            Iterator<OnSyncListener> it2 = this.f5752f.iterator();
                            while (it2.hasNext()) {
                                it2.next().onSyncComplete();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            Iterator<OnSyncListener> it3 = this.f5752f.iterator();
                            while (it3.hasNext()) {
                                it3.next().onSyncError();
                            }
                        }
                    } else {
                        Iterator<OnSyncListener> it4 = this.f5752f.iterator();
                        while (it4.hasNext()) {
                            it4.next().onSyncComplete();
                        }
                    }
                } else {
                    Iterator<OnSyncListener> it5 = this.f5752f.iterator();
                    while (it5.hasNext()) {
                        it5.next().onSyncError();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private List<MediaItem> fetchOnlineMediaItems(List<Long> list) throws Exception {
        OnlineMediaItemsResult m8531f = OnlineMediaItemAPI.getDownloadSongs(list).execute();
        if (m8531f == null || 1 != m8531f.getCode() || m8531f.getDataList() == null || m8531f.getDataList().size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(m8531f.getDataList().size());
        Iterator<OnlineMediaItem> it = m8531f.getDataList().iterator();
        while (it.hasNext()) {
            OnlineMediaItem next = it.next();
            MediaItem fromOnlineMediaItem = MediaItemUtils.fromOnlineMediaItem(next);
            MediaItemUtils.updateLocalPath(fromOnlineMediaItem, OnlineMediaItemUtils.findLocalDownloadedFile(next));
            arrayList.add(fromOnlineMediaItem);
            String localDataSource = fromOnlineMediaItem.getLocalDataSource();
            if (!StringUtils.isEmpty(localDataSource)) {
                MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(localDataSource);
                fromLocalFile.setGroupID(MediaStorage.GROUP_ID_ALL_LOCAL);
                fromLocalFile.setSongID(Long.valueOf(next.getSongId()));
                MediaStorage.updateMediaItem(BaseApplication.getApplication(), fromLocalFile);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private List<Long> filterValidSongIds(List<Long> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 1; i < size; i++) {
                list.add(0, Long.valueOf(list.remove(i).longValue()));
            }
        }
        return list;
    }

    /* renamed from: a */
    public void addPushListener(OnSyncListener interfaceC1815a) {
        if (!this.f5751e.contains(interfaceC1815a)) {
            this.f5751e.add(interfaceC1815a);
        }
    }

    /* renamed from: b */
    public void removePushListener(OnSyncListener interfaceC1815a) {
        this.f5751e.remove(interfaceC1815a);
    }

    /* renamed from: c */
    public void addPullListener(OnSyncListener interfaceC1815a) {
        if (!this.f5752f.contains(interfaceC1815a)) {
            this.f5752f.add(interfaceC1815a);
        }
    }

    /* renamed from: d */
    public void removePullListener(OnSyncListener interfaceC1815a) {
        this.f5752f.remove(interfaceC1815a);
    }
}
