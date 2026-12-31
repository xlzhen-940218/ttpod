package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.FindSongCategoryResult;
import com.sds.android.cloudapi.ttpod.result.IntroductionResult;
import com.sds.android.cloudapi.ttpod.result.MVListResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMusicCategoryResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMusicSubCategoryResult;
import com.sds.android.cloudapi.ttpod.result.SingerCategoryResult;
import com.sds.android.cloudapi.ttpod.result.SingerListResult;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;


/* renamed from: com.sds.android.cloudapi.ttpod.a.h */
/* loaded from: classes.dex */
public class FindSongAPI {
    /* renamed from: a */
    public static Request<FindSongCategoryResult> getFindSongCategories() {
        return new GetMethodRequest(FindSongCategoryResult.class, "http://v1.ard.tj.itlily.com/indexchannel/list?sv=6.0");
    }

    /* renamed from: a */
    public static Request<OnlineMusicCategoryResult> getOnlineMusicCategories(int i, int i2) {
        return new GetMethodRequest(OnlineMusicCategoryResult.class, UrlList.moduleCategory).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: a */
    public static Request<OnlineMusicSubCategoryResult> getOnlineMusicSubCategories(long j, int i, int i2) {
        return new GetMethodRequest(OnlineMusicSubCategoryResult.class, UrlList.moduleSubCategory).putParams("id", Long.valueOf(j)).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: a */
    public static Request<SingerCategoryResult> getSingerCategories(int i) {
        return new GetMethodRequest(SingerCategoryResult.class, "http://v1.ard.tj.itlily.com/ttpod?a=getnewttpod").putParams("id", Integer.valueOf(i));
    }

    /* renamed from: b */
    public static Request<SingerListResult> getSingerList(int i, int i2) {
        return new GetMethodRequest(SingerListResult.class, "http://v1.ard.tj.itlily.com/ttpod?a=getnewttpod").putParams("id", Integer.valueOf(i)).putParams("page", Integer.valueOf(i2)).putParams("size", 1000);
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> searchSingerSongs(String str, int i) {
        return searchSingerSongs(str, i, 50);
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> searchSingerSongs(String str, int i, int i2) {
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://so.ard.iyyin.com/v2/songs/singersearch").putParams("q", str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: a */
    public static Request<OnlineMediaItemsResult> getPlazaSongs(int i, String str) {
        String str2;
        if (1 == i) {
            str2 = "newest/50";
        } else {
            str2 = str + "/" + i + "/" + 50;
        }
        return new GetMethodRequest(OnlineMediaItemsResult.class, "http://v1.ard.h.itlily.com/new/plaza").addPathSegment(str2);
    }

    /* renamed from: a */
    public static Request<IntroductionResult> getModuleDetail(long j) {
        return new GetMethodRequest(IntroductionResult.class, UrlList.getHost() + "/recomm/module_detail").putParams("id", Long.valueOf(j));
    }

    /* renamed from: c */
    public static Request<MVListResult> getMVList(int i, int i2) {
        return new GetMethodRequest(MVListResult.class, "http://v1.ard.tj.itlily.com/ttpod?a=getnewttpod").putParams("id", Integer.valueOf(i)).putParams("page", Integer.valueOf(i2)).putParams("size", 50);
    }
}
