package com.sds.android.ttpod.framework.modules;

import com.sds.android.sdk.lib.request.BaseResult;

/* renamed from: com.sds.android.ttpod.framework.modules.f */
/* loaded from: classes.dex */
public interface ResultConvert<Result extends BaseResult, TargetResult extends BaseResult> {
    /* renamed from: a */
    TargetResult convertResult(Result result);
}
