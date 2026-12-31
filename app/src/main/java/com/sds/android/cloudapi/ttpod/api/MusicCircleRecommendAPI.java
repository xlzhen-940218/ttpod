package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.CircleFirstPublishListResult;
import com.sds.android.cloudapi.ttpod.result.CirclePosterListResultLegacy;
import com.sds.android.cloudapi.ttpod.result.FirstPublishNewAlbumResult;
import com.sds.android.cloudapi.ttpod.result.FirstPublishNewSongCategoryResult;
import com.sds.android.cloudapi.ttpod.result.FirstPublishNewSongMoreResult;
import com.sds.android.cloudapi.ttpod.result.RecommendPostResult;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import java.util.Map;

/* renamed from: com.sds.android.cloudapi.ttpod.a.o */
/* loaded from: classes.dex */
public final class MusicCircleRecommendAPI {

    /* renamed from: a */
    private static final String RECOMMEND_HOST = UrlList.recommend;

    /* renamed from: a */
    public static Request<CirclePosterListResultLegacy> getPosters() {
        return new GetMethodRequest(CirclePosterListResultLegacy.class, "http://v1.ard.tj.itlily.com/recommend", "poster").putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: a */
    public static Request<RecommendPostResult> getMoreRecommends(int i, int i2) {
        return new GetMethodRequest(RecommendPostResult.class, RECOMMEND_HOST, "more_recomm").putParams("userId", EnvironmentUtils.UUIDConfig.getUuidMaps().get("tid")).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: b */
    public static Request<CircleFirstPublishListResult> getFirstPublishNewSongs() {
        return new GetMethodRequest(CircleFirstPublishListResult.class, "http://v1.ard.tj.itlily.com/recommend", "new_songs");
    }

    /* renamed from: b */
    public static Request<FirstPublishNewSongMoreResult> getFirstPublishNewSongsMore(int i, int i2) {
        return new GetMethodRequest(FirstPublishNewSongMoreResult.class, RECOMMEND_HOST, "new_songs_more").putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: c */
    public static Request<FirstPublishNewSongCategoryResult> getFirstPublishNewSongCategories() {
        return new GetMethodRequest(FirstPublishNewSongCategoryResult.class, RECOMMEND_HOST, "new_songlists");
    }

    /* renamed from: c */
    public static Request<FirstPublishNewAlbumResult> getFirstPublishNewAlbums(int i, int i2) {
        return new GetMethodRequest(FirstPublishNewAlbumResult.class, RECOMMEND_HOST, "new_albums").putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }
}
