package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.cloudapi.ttpod.result.RadioCategoryListResult;
import com.sds.android.cloudapi.ttpod.result.RadioChannelListResult;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;

/* renamed from: com.sds.android.cloudapi.ttpod.a.u */
/* loaded from: classes.dex */
public final class RadioAPI {
    /* renamed from: a */
    public static Request<RadioChannelListResult> getChannelList() {
        return new GetMethodRequest(RadioChannelListResult.class, "http://fm.api.ttpod.com").addPathSegment("channellist").putParams("image_type", "240_200");
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> getChannelSongs(int i, int i2) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://fm.api.ttpod.com").addPathSegment("channelsong").putParams("tagid", Integer.valueOf(i)).putParams("page", Integer.valueOf(i2)).putParams("size", "50");
    }

    /* renamed from: b */
    public static Request<RadioCategoryListResult> getRadioList() {
        return new GetMethodRequest(RadioCategoryListResult.class, "http://fm.api.ttpod.com").addPathSegment("radiolist").putParams("image_type", "240_200");
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> getRadioSongs(String str, int i) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://fm.api.ttpod.com").addPathSegment("radiosong").putParams("userid", str).putParams("tagid", Integer.valueOf(i)).putParams("num", "20");
    }
}
