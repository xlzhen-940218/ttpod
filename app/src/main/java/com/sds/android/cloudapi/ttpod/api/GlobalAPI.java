package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.GlobalResult;
import com.sds.android.cloudapi.ttpod.result.OperatorPageResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import java.util.Map;

/* renamed from: com.sds.android.cloudapi.ttpod.a.k */
/* loaded from: classes.dex */
public class GlobalAPI {
    /* renamed from: a */
    public static Request<GlobalResult> getGlobalConfig() {
        GetMethodRequest getMethodRequest = new GetMethodRequest(GlobalResult.class, "http://client.api.ttpod.com/global");
        getMethodRequest.putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
        getMethodRequest.setResponsePreprocessor(new Request.ResponsePreprocessor() { // from class: com.sds.android.cloudapi.ttpod.a.k.1
            @Override // com.sds.android.sdk.lib.request.Request.ResponsePreprocessor
            /* renamed from: a */
            public String preprocess(String str) {
                if (str != null && str.startsWith("538ab")) {
                    return SecurityUtils.ItemHolder.decrypt(str);
                }
                return str;
            }
        });
        return getMethodRequest;
    }

    /* renamed from: a */
    public static Request<OperatorPageResult> getOperatorPage(String str, String str2) {
        return new GetMethodRequest(OperatorPageResult.class, "http://api.busdh.com/market-api").addPathSegment("appgame/global").putParams("f", str).putParams("v", str2);
    }
}
