package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.HotwordsResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;

/* renamed from: com.sds.android.cloudapi.ttpod.a.m */
/* loaded from: classes.dex */
public class HotWordsAPI {
    /* renamed from: a */
    public static Request<HotwordsResult> getHotWords() {
        return new GetMethodRequest(HotwordsResult.class, "http://ayyc.ttpod.com").addPathSegment("search_words");
    }
}
