package com.sds.android.ttpod.framework.modules.p124f;

import android.util.LongSparseArray;
import com.sds.android.cloudapi.ttpod.api.FriendsAPI;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.IdListResult;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.framework.modules.f.b */
/* loaded from: classes.dex */
public final class FollowManager {

    /* renamed from: a */
    private static FollowManager f6127a = new FollowManager();

    /* renamed from: c */
    private long f6129c;

    /* renamed from: d */
    private long f6130d;

    /* renamed from: e */
    private boolean f6131e;

    /* renamed from: b */
    private LongSparseArray<Long> f6128b = new LongSparseArray<>();

    /* renamed from: f */
    private Object f6132f = new Object();

    /* renamed from: g */
    private long f6133g = 0;

    /* compiled from: FollowManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.f.b$a */
    /* loaded from: classes.dex */
    public interface OnSyncFollowListener {
        /* renamed from: a */
        void onSyncFollowFinished();
    }

    private FollowManager() {
    }

    /* renamed from: a */
    public static FollowManager getInstance() {
        return f6127a;
    }

    /* renamed from: a */
    public BaseResult followUser(long j) {
        syncFollowings((OnSyncFollowListener) null);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(FriendsAPI.addFriend(Preferences.getUserInfo().getAccessToken(), j));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.f6132f) {
                this.f6128b.put(j, Long.valueOf(j));
            }
        }
        return executeSyncRequest;
    }

    /* renamed from: b */
    public BaseResult unfollowUser(long j) {
        syncFollowings((OnSyncFollowListener) null);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(FriendsAPI.deleteFriend(Preferences.getUserInfo().getAccessToken(), j));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.f6132f) {
                this.f6128b.remove(j);
            }
        }
        return executeSyncRequest;
    }

    /* renamed from: c */
    public boolean isFollowing(long j) {
        return this.f6128b.get(j) != null;
    }

    /* renamed from: a */
    public void syncFollowings(OnSyncFollowListener interfaceC1901a) {
        if (this.f6130d != this.f6129c) {
            this.f6130d = this.f6129c;
            this.f6128b.clear();
            this.f6131e = false;
        }
        if (!this.f6131e && System.currentTimeMillis() - this.f6133g > 10000) {
            synchronized (this.f6132f) {
                if (!this.f6131e) {
                    this.f6133g = System.currentTimeMillis();
                    IdListResult idListResult = (IdListResult) MusicCircleModule.executeSyncRequest(FriendsAPI.getFollowingIds(this.f6130d));
                    if (idListResult.isSuccess()) {
                        this.f6131e = true;
                        Iterator<Long> it = idListResult.getDataList().iterator();
                        while (it.hasNext()) {
                            long longValue = it.next().longValue();
                            this.f6128b.put(longValue, Long.valueOf(longValue));
                        }
                        if (interfaceC1901a != null) {
                            interfaceC1901a.onSyncFollowFinished();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public void setCurrentUserId(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("invalid loginUid");
        }
        this.f6129c = j;
    }
}
