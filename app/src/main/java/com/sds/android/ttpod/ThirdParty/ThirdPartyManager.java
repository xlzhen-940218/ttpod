package com.sds.android.ttpod.ThirdParty;

import android.content.Context;
import com.sds.android.ttpod.ThirdParty.p066a.InstanceUtils;
import com.sds.android.ttpod.ThirdParty.update.DownloadProgressListener;
import com.sds.android.ttpod.ThirdParty.update.SmartUpdate;
import com.sds.android.ttpod.ThirdParty.update.UpdateCallback;
import com.sds.android.ttpod.ThirdParty.update.VersionUpdateData;

/* renamed from: com.sds.android.ttpod.ThirdParty.d */
/* loaded from: classes.dex */
public class ThirdPartyManager {
    /* renamed from: a */
    public static boolean checkCondition(Context context, VersionUpdateData versionUpdateData, UpdateCallback updateCallback) {
        return SmartUpdate.check(context, versionUpdateData, updateCallback);
    }

    /* renamed from: a */
    public static void updateContent(boolean z, UpdateCallback updateCallback) {
        SmartUpdate.update(z, updateCallback);
    }

    /* renamed from: a */
    public static void handleDownloadProgressListener(DownloadProgressListener downloadProgressListener) {
        SmartUpdate.setDownloadProgressListener(downloadProgressListener);
    }

    /* renamed from: a */
    public static void performAction3() {
        SmartUpdate.cancelUpdate();
    }

    /* renamed from: b */
    public static void performAction2() {
        SmartUpdate.onDestroy();
    }

    /* renamed from: c */
    public static void performAction() {
        SmartUpdate.onResume();
    }

    /* renamed from: a */
    public static void handleContext(Context context, App360Callback app360Callback) {
        App360Interface app360Interface = (App360Interface) InstanceUtils.getT("com.sds.android.ttpod.ThirdParty.liangdian.App360Manager");
        if (app360Interface != null) {
            app360Interface.handleContext(context, app360Callback);
        }
    }
}
