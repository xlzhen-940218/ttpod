package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.LabeledTTPodUserListResult;
import com.sds.android.cloudapi.ttpod.result.StarCategoryResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;

/* renamed from: com.sds.android.cloudapi.ttpod.a.d */
/* loaded from: classes.dex */
public class CelebriteAPI {
    /* renamed from: a */
    public static Request<StarCategoryResult> getStarCategories() {
        return new GetMethodRequest(StarCategoryResult.class, "http://v2.ttus.ttpod.com", "categories");
    }

    /* renamed from: a */
    public static Request<LabeledTTPodUserListResult> getCategoryUsers(int i, int i2, int i3) {
        return new GetMethodRequest(LabeledTTPodUserListResult.class, "http://v2.ttus.ttpod.com", "category").addPathSegment(Integer.valueOf(i)).addPathSegment(Integer.valueOf(i2)).addPathSegment(Integer.valueOf(i3));
    }

    /* renamed from: b */
    public static Request<LabeledTTPodUserListResult> getCelebrities(int i, int i2, int i3) {
        return new GetMethodRequest(LabeledTTPodUserListResult.class, "http://v2.ttus.ttpod.com", "celebrities").addPathSegment(Integer.valueOf(i)).addPathSegment(Integer.valueOf(i2)).addPathSegment(Integer.valueOf(i3));
    }
}
