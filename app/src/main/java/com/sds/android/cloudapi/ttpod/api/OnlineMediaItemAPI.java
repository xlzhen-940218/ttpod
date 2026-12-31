package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.StringUtils;

import java.util.Collection;

/* renamed from: com.sds.android.cloudapi.ttpod.a.q */
/* loaded from: classes.dex */
public class OnlineMediaItemAPI {
    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> getDownloadSongs(Long... lArr) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://ting.hotchanson.com/v2/songs", "download").putParams("song_id", StringUtils.spliceStringAndArray(",", (Object) lArr));
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> getDownloadSongs(Collection<?> collection) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://ting.hotchanson.com/v2/songs", "download").putParams("song_id", StringUtils.arrayToString(",", collection));
    }

    /* renamed from: b */
    public static Request<OnlineMediaItemsResult> getDownWhiteSongs(Collection<?> collection) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://ting.hotchanson.com/songs", "downwhite").putParams("song_id", StringUtils.arrayToString(",", collection));
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> getSong(Long l) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://ting.hotchanson.com/songs", "downone").putParams("song_id", l);
    }

    /* renamed from: b */
    public static Request<OnlineMediaItemsResult> getSongByIp(Long l) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://ting.hotchanson.com/songs", "downone_by_ip").putParams("song_id", l);
    }
}
