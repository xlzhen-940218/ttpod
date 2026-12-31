package com.sds.android.ttpod.activities.ktv;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.activities.ktv.b */
/* loaded from: classes.dex */
public class KtvApi {
    /* renamed from: a */
    public static Request<KtvResult> getRequest2(String str) {
        return new GetMethodRequest(KtvResult.class, str, null);
    }

    /* renamed from: a */
    public static Request<KtvResult> getRequest(String str, Map<String, Object> map) {
        return new GetMethodRequest(KtvResult.class, str, "bind").putParams(map);
    }
}
