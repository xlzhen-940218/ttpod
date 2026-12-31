package com.sds.android.ttpod.framework.support.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.ThirdParty.ThirdPartyApp;
import com.sds.android.ttpod.ThirdParty.update.VersionUpdateConst;
import com.sds.android.ttpod.framework.storage.environment.Preferences;

/* loaded from: classes.dex */
public class AppInstallMonitor extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "android.intent.action.PACKAGE_ADDED".equals(intent.getAction()) && intent.getData() != null) {
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            if (!isTrackedPackage(schemeSpecificPart)) {
                if (VersionUpdateConst.PACKAGENAME_360.equals(schemeSpecificPart)) {
                   // UpdateStatistic.m4796d();
                } else if (VersionUpdateConst.PACKAGENAME_WANDOUJIA.equals(schemeSpecificPart)) {
                   // UpdateStatistic.m4794f();
                } else if (VersionUpdateConst.PACKAGENAME_BAIDU.equals(schemeSpecificPart)) {
                   // UpdateStatistic.m4795e();
                } else if (VersionUpdateConst.PACKAGENAME_HIAPK.equals(schemeSpecificPart)) {
                   // UpdateStatistic.m4793g();
                }
            }
        }
    }

    /* renamed from: a */
    private boolean isTrackedPackage(String str) {
        String getInstallInfo = Preferences.getInstallInfo();
        if (StringUtils.isEmpty(getInstallInfo)) {
            return false;
        }
        ThirdPartyApp thirdPartyApp = (ThirdPartyApp) JSONUtils.fromJson(getInstallInfo, ThirdPartyApp.class);
        if (thirdPartyApp != null && matchesPackage(thirdPartyApp.getTextValue(), str) && isWithinTrackWindow(thirdPartyApp.getTimeMs2()) && thirdPartyApp.checkCondition()) {
            //StatisticUtils.m4908a(thirdPartyApp.m8325b(), thirdPartyApp.m8324c(), thirdPartyApp.m8323d(), 1L, thirdPartyApp.m8319h());
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean matchesPackage(String str, String str2) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        for (String str3 : str.split(",")) {
            if (str3.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean isWithinTrackWindow(long j) {
        return ((double) (System.currentTimeMillis() - j)) < 300000.0d;
    }

    /* renamed from: a */
    public static IntentFilter createIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        return intentFilter;
    }
}
