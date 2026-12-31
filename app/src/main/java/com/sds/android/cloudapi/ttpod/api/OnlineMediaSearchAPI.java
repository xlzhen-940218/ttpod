package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.data.PlaylistResult;
import com.sds.android.cloudapi.ttpod.result.AlbumItemsResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.cloudapi.ttpod.result.SearchTypeResult;

import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.EnvironmentUtils;

import java.util.Map;

/* renamed from: com.sds.android.cloudapi.ttpod.a.r */
/* loaded from: classes.dex */
public class OnlineMediaSearchAPI {
    /* renamed from: a */
    public static Request<BaseResult> reportSearchError(String str) {
        return new GetMethodRequest(BaseResult.class, "http://collect.log.ttpod.com/error/searchsong/index.html").putParams("q", str).putParams(EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> searchSongs(String str, int i, int i2) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://so.ard.iyyin.com/v2", "songs/search").putParams("q", str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2)).putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> searchSongsWithClientId(String str, int i, int i2, String str2) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://so.ard.iyyin.com/s/song_with_out").putParams("q", str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2)).putParams("client_id", str2).putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: b */
    public static Request<AlbumItemsResult> searchAlbums(String str, int i, int i2) {
        return new GetMethodRequest(AlbumItemsResult.class, "http://so.ard.iyyin.com/albums", "search").putParams("q", str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2)).putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: b */
    public static Request<AlbumItemsResult> searchAlbums(String str, int i, int i2, String str2) {
        return searchAlbums(str, i, i2).putParams("sugg", str2);
    }

    /* renamed from: c */
    public static Request<PlaylistResult> searchPlaylists(String str, int i, int i2, String str2) {
        return new GetMethodRequest(PlaylistResult.class, "http://so.ard.iyyin.com/s/playlist").putParams("q", str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2)).putParams("sugg", str2).putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }

    /* renamed from: a */
    public static Request<SearchTypeResult> getSearchTabs() {
        return new GetMethodRequest(SearchTypeResult.class, "http://so.ard.iyyin.com", "meta/query_tab");
    }
}
