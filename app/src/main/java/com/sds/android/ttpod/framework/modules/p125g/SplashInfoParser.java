package com.sds.android.ttpod.framework.modules.p125g;

import com.sds.android.cloudapi.ttpod.data.SplashItem;
import com.sds.android.cloudapi.ttpod.result.SplashDataResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sds.android.ttpod.framework.modules.g.c */
/* loaded from: classes.dex */
final class SplashInfoParser {

    /* renamed from: a */
    private SplashDataResult splashDataResult;

    private SplashInfoParser(SplashDataResult splashDataResult) {
        this.splashDataResult = splashDataResult;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SplashInfoParser parse(SplashDataResult splashDataResult) {
        if (splashDataResult == null) {
            return null;
        }
        return new SplashInfoParser(splashDataResult);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int getVersion() {
        if (this.splashDataResult != null) {
            return this.splashDataResult.getVersion();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public SplashItem getActiveSplashItem() {
        List<SplashItem> getSplashItems = getSplashItems();
        if (getSplashItems != null) {
            int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            for (SplashItem splashItem : getSplashItems) {
                if (splashItem.isContain(seconds)) {
                    return splashItem;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<SplashItem> getSplashItems() {
        if (this.splashDataResult == null || !this.splashDataResult.isSuccess() || this.splashDataResult.isDataListEmpty()) {
            return null;
        }
        int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        ArrayList<SplashItem> dataList = this.splashDataResult.getDataList();
        ArrayList arrayList = new ArrayList();
        for (SplashItem splashItem : dataList) {
            if (splashItem.isValid(seconds)) {
                arrayList.add(splashItem);
            }
        }
        return arrayList;
    }
}
