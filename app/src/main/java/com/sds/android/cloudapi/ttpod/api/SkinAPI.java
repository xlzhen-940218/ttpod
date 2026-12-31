package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.BackgroundCheckResult;
import com.sds.android.cloudapi.ttpod.result.BackgroundMoreCheckResult;
import com.sds.android.cloudapi.ttpod.result.OnlinePagedSkinListResult;
import com.sds.android.cloudapi.ttpod.result.SkinListCheckResult;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;

/* renamed from: com.sds.android.cloudapi.ttpod.a.x */
/* loaded from: classes.dex */
public class SkinAPI {
    /* renamed from: a */
    public static Request<SkinListCheckResult> checkRecommendSkinTimestamp() {
        return new GetMethodRequest(SkinListCheckResult.class, "http://api.skin.ttpod.com/skin/recommend_skin/timestamp.json");
    }

    /* renamed from: b */
    public static Request<SkinListCheckResult> checkHotSkinTimestamp() {
        return new GetMethodRequest(SkinListCheckResult.class, "http://api.skin.ttpod.com/skin/hot_skin/timestamp.json");
    }

    /* renamed from: c */
    public static Request<BackgroundCheckResult> checkRecommendBackgroundTimestamp() {
        return new GetMethodRequest(BackgroundCheckResult.class, "http://api.skin.ttpod.com/skin/recommend_background/timestamp.json");
    }

    /* renamed from: a */
    public static Request<OnlinePagedSkinListResult> getSkinList(int i, int i2, int i3) {
        return new GetMethodRequest(OnlinePagedSkinListResult.class, "http://api.skin.ttpod.com/skin", "apiSkinType/info").putParams("_id", Integer.valueOf(i)).putParams("page", Integer.valueOf(i2)).putParams("size", Integer.valueOf(i3));
    }

    /* renamed from: d */
    public static Request<BackgroundMoreCheckResult> checkBackgroundMore() {
        return new GetMethodRequest(BackgroundMoreCheckResult.class, "http://api.skin.ttpod.com/skin/apiMore/info");
    }

    /* renamed from: b */
    public static Request<OnlinePagedSkinListResult> getTopitSkinList(int i, int i2, int i3) {
        return new GetMethodRequest(OnlinePagedSkinListResult.class, "http://log.topit.me/ttpod/apiSkinTypeInfo.php").putParams("_id", Integer.valueOf(i)).putParams("page", Integer.valueOf(i2)).putParams("size", Integer.valueOf(i3));
    }
}
