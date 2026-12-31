package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.result.FindSongHandpickResult;
import com.sds.android.cloudapi.ttpod.result.FindSongHotListResultNew;
import com.sds.android.cloudapi.ttpod.result.FindSongHotModuleResult;
import com.sds.android.cloudapi.ttpod.result.FindSongModuleResult;
import com.sds.android.cloudapi.ttpod.result.HotSongOnlineMediaItemsResultNew;
import com.sds.android.cloudapi.ttpod.result.OperationZoneResult;
import com.sds.android.cloudapi.ttpod.result.SingerListResult;

import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.sds.android.cloudapi.ttpod.a.i */
/* loaded from: classes.dex */
public class FindSongHotModuleAPI {

    /* renamed from: a */
    private static final String HOST = UrlList.getHost();

    /* renamed from: a */
    public static Request<FindSongModuleResult> getRecommendModules(long j) {
        return new GetMethodRequest(FindSongModuleResult.class, UrlList.recommend + "/recomm_modules").putParams("version", Long.valueOf(j)).putParams("s", EnvironmentUtils.UUIDConfig.getS()).putParams("v", EnvironmentUtils.UUIDConfig.getV()).putParams("f", "f" + EnvironmentUtils.AppConfig.getChannelType()).putParams("rom", EnvironmentUtils.UUIDConfig.getUuidMaps().get("rom")).putParams("userId", EnvironmentUtils.UUIDConfig.getUuidMaps().get("tid")).putParams("deviceId", EnvironmentUtils.UUIDConfig.getUuidMaps().get("uid"));
    }

    /* renamed from: a */
    public static Request<FindSongHotModuleResult> getHotModuleNew() {
        return new GetMethodRequest(FindSongHotModuleResult.class, "http://star.dongting.com", "recommend/modulenew").putParams("v", EnvironmentUtils.UUIDConfig.getV());
    }

    /* renamed from: a */
    public static Request<HotSongOnlineMediaItemsResultNew> getHotSongs(String str, int i, int i2) {
        return new GetMethodRequest(HotSongOnlineMediaItemsResultNew.class, str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: b */
    public static Request<FindSongHotListResultNew> getHotList(String str, int i, int i2) {
        return new GetMethodRequest(FindSongHotListResultNew.class, str).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: a */
    public static Request<SingerListResult> getSingerList(String str, int i, int i2, String str2, Collection collection) {
        return new GetMethodRequest(SingerListResult.class, str).putParams("v", EnvironmentUtils.UUIDConfig.getV()).putParams("singer_name", str2).putParams("singer_id", collection).putParams("page", Integer.valueOf(i)).putParams("size", Integer.valueOf(i2));
    }

    /* renamed from: b */
    public static Request<FindSongHandpickResult> getHandpick() {
        return new GetMethodRequest(FindSongHandpickResult.class, "http://star.dongting.com", "recommend/selection");
    }

    /* renamed from: c */
    public static Request<OperationZoneResult> getOperationZone() {
        return new GetMethodRequest(OperationZoneResult.class, HOST, "module/operationzone").putParams((Map<String, Object>) EnvironmentUtils.UUIDConfig.getUuidMaps());
    }
}
