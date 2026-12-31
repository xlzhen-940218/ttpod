package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemIdListResult;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.sds.android.cloudapi.ttpod.a.f */
/* loaded from: classes.dex */
public class FavoritesAPI {
    /* renamed from: a */
    public static Request<BaseResult> addFavorites(String str, Collection<Long> collection) {
        return new GetMethodRequest(BaseResult.class, "http://v1.ard.h.itlily.com/favorites", "create").addPathSegment(str).addPathSegment(collection).putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: b */
    public static Request<BaseResult> removeFavorites(String str, Collection<Long> collection) {
        return new GetMethodRequest(BaseResult.class, "http://v1.ard.h.itlily.com/favorites", "destroy").addPathSegment(str).addPathSegment(collection).putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemIdListResult> getFavoriteSongIds(long j) {
        return new GetMethodRequest(OnlineMediaItemIdListResult.class, "http://v1.ard.y.itlily.com/favorites", "song_ids/by_user").addPathSegment(Long.valueOf(j));
    }
}
