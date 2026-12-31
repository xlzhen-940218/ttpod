package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.UserListResult;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.IdListResult;
import com.sds.android.sdk.lib.request.Request;
import java.util.Collection;

/* renamed from: com.sds.android.cloudapi.ttpod.a.j */
/* loaded from: classes.dex */
public class FriendsAPI {
    /* renamed from: a */
    public static Request<BaseResult> addFriend(String str, long j) {
        return new GetMethodRequest(BaseResult.class, "http://v1.ard.y.itlily.com/friends", "add").addPathSegment(str).addPathSegment(Long.valueOf(j));
    }

    /* renamed from: b */
    public static Request<BaseResult> deleteFriend(String str, long j) {
        return new GetMethodRequest(BaseResult.class, "http://v1.ard.y.itlily.com/friends", "del").addPathSegment(str).addPathSegment(Long.valueOf(j));
    }

    /* renamed from: a */
    public static Request<IdListResult> getFollowingIds(long j) {
        return new GetMethodRequest(IdListResult.class, "http://v1.ard.y.itlily.com/friends", "followings/by_ids").addPathSegment(Long.valueOf(j));
    }

    /* renamed from: a */
    public static Request<UserListResult> getFollowings(long j, int i, int i2, long j2) {
        return new GetMethodRequest(UserListResult.class, "http://v1.ard.y.itlily.com/friends", "followings/tuid").addPathSegment(Long.valueOf(j)).addPathSegment(Integer.valueOf(i)).addPathSegment(Integer.valueOf(i2)).addPathSegment(Long.valueOf(j2));
    }

    /* renamed from: b */
    public static Request<UserListResult> getFollowers(long j, int i, int i2, long j2) {
        return new GetMethodRequest(UserListResult.class, "http://v1.ard.y.itlily.com/friends", "followers/tuid").addPathSegment(Long.valueOf(j)).addPathSegment(Integer.valueOf(i)).addPathSegment(Integer.valueOf(i2)).addPathSegment(Long.valueOf(j2));
    }

    /* renamed from: a */
    public static Request<UserListResult> getFriendsInfo(Collection<Long> collection) {
        return new GetMethodRequest(UserListResult.class, "http://v1.ard.y.itlily.com/friends", "info").addPathSegment(collection);
    }
}
