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
    private static FollowManager followManager = new FollowManager();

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
        return followManager;
    }

    /* renamed from: a */
    public BaseResult followUser(long j) {
        syncFollowings((OnSyncFollowListener) null);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(FriendsAPI.addFriend(Preferences.getUserInfo().getAccessToken(), j));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.data) {
                this.longSparseArray.put(j, Long.valueOf(j));
            }
        }
        return executeSyncRequest;
    }

    /* renamed from: b */
    public BaseResult unfollowUser(long j) {
        syncFollowings((OnSyncFollowListener) null);
        BaseResult executeSyncRequest = MusicCircleModule.executeSyncRequest(FriendsAPI.deleteFriend(Preferences.getUserInfo().getAccessToken(), j));
        if (1 == executeSyncRequest.getCode()) {
            synchronized (this.data) {
                this.longSparseArray.remove(j);
            }
        }
        return executeSyncRequest;
    }

    /* renamed from: c */
    public boolean isFollowing(long j) {
        return this.longSparseArray.get(j) != null;
    }

    /* renamed from: a */
    public void syncFollowings(OnSyncFollowListener interfaceC1901a) {
        if (this.timeMs2 != this.timeMs) {
            this.timeMs2 = this.timeMs;
            this.longSparseArray.clear();
            this.isEnabled = false;
        }
        if (!this.isEnabled && System.currentTimeMillis() - this.timeMs3 > 10000) {
            synchronized (this.data) {
                if (!this.isEnabled) {
                    this.timeMs3 = System.currentTimeMillis();
                    IdListResult idListResult = (IdListResult) MusicCircleModule.executeSyncRequest(FriendsAPI.getFollowingIds(this.timeMs2));
                    if (idListResult.isSuccess()) {
                        this.isEnabled = true;
                        Iterator<Long> it = idListResult.getDataList().iterator();
                        while (it.hasNext()) {
                            long longValue = it.next().longValue();
                            this.longSparseArray.put(longValue, Long.valueOf(longValue));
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
        this.timeMs = j;
    }
}
