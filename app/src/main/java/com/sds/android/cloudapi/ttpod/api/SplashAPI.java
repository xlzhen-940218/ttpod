package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.SplashDataResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.EnvironmentUtils;

/* renamed from: com.sds.android.cloudapi.ttpod.a.y */
/* loaded from: classes.dex */
public final class SplashAPI {

    /* renamed from: a */
    private static final String SPLASH_URL = UrlList.getHost() + "/splash/splashes";

    /* renamed from: a */
    public static Request<SplashDataResult> getSplashes(int i) {
        return new GetMethodRequest(SplashDataResult.class, SPLASH_URL).putParams("version", Integer.valueOf(i)).putParams("s", EnvironmentUtils.UUIDConfig.getS()).putParams("f", EnvironmentUtils.UUIDConfig.getF()).putParams("v", EnvironmentUtils.UUIDConfig.getV());
    }
}
