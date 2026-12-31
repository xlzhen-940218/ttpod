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
    private static FavoritePostManager f6120a = new FavoritePostManager();

    /* renamed from: c */
    private long f6122c;

    /* renamed from: d */
    private long f6123d;

    /* renamed from: e */
    private boolean f6124e;

    /* renamed from: b */
    private LongSparseArray<Long> f6121b = new LongSparseArray<>();

    /* renamed from: f */
    private Object f6125f = new Object();

    /* renamed from: g */
    private long f6126g = 0;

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
        return f6120a;
    }

    /* renamed from: a */
    public BaseResult addFavoritePosts(List<Long> list, String str) {
        if (str == null) {
            throw new IllegalArgumentException("accesstoken should not be null");
        }
        syncFavoritePosts((OnSyncFavoritePostListener) null, str);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(MessageCollectAPI.addCollectMessages(str, list));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.f6125f) {
                for (Long l : list) {
                    this.f6121b.put(l.longValue(), l);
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
            synchronized (this.f6125f) {
                for (Long l : list) {
                    this.f6121b.remove(l.longValue());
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
        this.f6122c = j;
    }

    /* renamed from: b */
    public boolean isPostFavorited(long j) {
        return this.f6121b.get(j) != null;
    }

    /* renamed from: a */
    public void syncFavoritePosts(OnSyncFavoritePostListener interfaceC1900a, String str) {
        if (str == null) {
            throw new IllegalArgumentException("accesstoken should not be null");
        }
        if (this.f6123d != this.f6122c) {
            this.f6123d = this.f6122c;
            this.f6121b.clear();
            this.f6124e = false;
        }
        if (!this.f6124e && System.currentTimeMillis() - this.f6126g > 10000) {
            synchronized (this.f6125f) {
                if (!this.f6124e) {
                    this.f6126g = System.currentTimeMillis();
                    MessageCollectListResult messageCollectListResult = (MessageCollectListResult) MusicCircleModule.executeSyncRequest(MessageCollectAPI.getCollectMessageIds(str));
                    if (messageCollectListResult.isSuccess()) {
                        this.f6124e = true;
                        Iterator<MessageCollectItem> it = messageCollectListResult.getDataList().iterator();
                        while (it.hasNext()) {
                            MessageCollectItem next = it.next();
                            this.f6121b.put(next.getId(), Long.valueOf(next.getId()));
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
