package com.sds.android.ttpod.framework.modules.p124f;

import android.util.LongSparseArray;
import com.sds.android.cloudapi.ttpod.data.MessageCollectItem;
import com.sds.android.cloudapi.ttpod.api.MessageCollectAPI;
import com.sds.android.cloudapi.ttpod.result.MessageCollectListResult;
import com.sds.android.sdk.lib.request.BaseResult;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.modules.f.a */
/* loaded from: classes.dex */
public final class FavoritePostManager {

    /* renamed from: a */
    private static FavoritePostManager favoritePostManager = new FavoritePostManager();

    /* renamed from: c */
    private long timeMs;

    /* renamed from: d */
    private long timeMs2;

    /* renamed from: e */
    private boolean isEnabled;

    /* renamed from: b */
    private LongSparseArray<Long> longSparseArray = new LongSparseArray<>();

    /* renamed from: f */
    private Object data = new Object();

    /* renamed from: g */
    private long timeMs3 = 0;

    /* compiled from: FavoritePostManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.f.a$a */
    /* loaded from: classes.dex */
    public interface OnSyncFavoritePostListener {
        /* renamed from: a */
        void onSyncFavoritePostFinished();
    }

    private FavoritePostManager() {
    }

    /* renamed from: a */
    public static FavoritePostManager getInstance() {
        return favoritePostManager;
    }

    /* renamed from: a */
    public BaseResult addFavoritePosts(List<Long> list, String str) {
        if (str == null) {
            throw new IllegalArgumentException("accesstoken should not be null");
        }
        syncFavoritePosts((OnSyncFavoritePostListener) null, str);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(MessageCollectAPI.addCollectMessages(str, list));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.data) {
                for (Long l : list) {
                    this.longSparseArray.put(l.longValue(), l);
                }
            }
        }
        return executeSyncRequest;
    }

    /* renamed from: b */
    public BaseResult cancelFavoritePosts(List<Long> list, String str) {
        if (str == null) {
            throw new IllegalArgumentException("accesstoken should not be null");
        }
        syncFavoritePosts((OnSyncFavoritePostListener) null, str);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(MessageCollectAPI.cancelCollectMessages(str, list));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.data) {
                for (Long l : list) {
                    this.longSparseArray.remove(l.longValue());
                }
            }
        }
        return executeSyncRequest;
    }

    /* renamed from: a */
    public void setCurrentUserId(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("loginUid should be > 0");
        }
        this.timeMs = j;
    }

    /* renamed from: b */
    public boolean isPostFavorited(long j) {
        return this.longSparseArray.get(j) != null;
    }

    /* renamed from: a */
    public void syncFavoritePosts(OnSyncFavoritePostListener interfaceC1900a, String str) {
        if (str == null) {
            throw new IllegalArgumentException("accesstoken should not be null");
        }
        if (this.timeMs2 != this.timeMs) {
            this.timeMs2 = this.timeMs;
            this.longSparseArray.clear();
            this.isEnabled = false;
        }
        if (!this.isEnabled && System.currentTimeMillis() - this.timeMs3 > 10000) {
            synchronized (this.data) {
                if (!this.isEnabled) {
                    this.timeMs3 = System.currentTimeMillis();
                    MessageCollectListResult messageCollectListResult = (MessageCollectListResult) MusicCircleModule.executeSyncRequest(MessageCollectAPI.getCollectMessageIds(str));
                    if (messageCollectListResult.isSuccess()) {
                        this.isEnabled = true;
                        Iterator<MessageCollectItem> it = messageCollectListResult.getDataList().iterator();
                        while (it.hasNext()) {
                            MessageCollectItem next = it.next();
                            this.longSparseArray.put(next.getId(), Long.valueOf(next.getId()));
                        }
                        if (interfaceC1900a != null) {
                            interfaceC1900a.onSyncFavoritePostFinished();
                        }
                    }
                }
            }
        }
    }
}
