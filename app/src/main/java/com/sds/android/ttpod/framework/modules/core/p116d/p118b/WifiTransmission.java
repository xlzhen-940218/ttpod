package com.sds.android.ttpod.framework.modules.core.p116d.p118b;

import com.sds.android.sdk.lib.util.NetUtils;
import com.sds.android.sdk.lib.util.ZIPUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ErrCode;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;

import java.io.File;
import java.io.IOException;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.b.e */
/* loaded from: classes.dex */
public final class WifiTransmission implements HttpServer.OnTransmissionCompleteListener {

    /* renamed from: a */
    private static WifiTransmission wifiTransmission;

    /* renamed from: b */
    private HttpServer httpServer;

    /* renamed from: b */
    public void start() {
        if (this.httpServer == null) {
            String m8376a = NetUtils.getIp(BaseApplication.getApplication());
            if (m8376a != null) {
                String extractWebAssets = extractWebAssets();
                if (extractWebAssets != null) {
                    try {
                        this.httpServer = new HttpServer(m8376a, 8888, extractWebAssets, TTPodConfig.getMyMusicsPath(), this);
                        this.httpServer.startServer();
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_WIFI_TRANSMISSION_STATE, new CommonResult(ErrCode.ErrNone, "ok", "http://" + m8376a + ":8888")), ModuleID.MEDIA_SCAN);
                        return;
                    } catch (IOException e) {
                        e.printStackTrace();
                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_WIFI_TRANSMISSION_STATE, new CommonResult(ErrCode.ErrPathNotFound, e.getMessage())), ModuleID.MEDIA_SCAN);
                        return;
                    }
                }
                return;
            }
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_WIFI_TRANSMISSION_STATE, new CommonResult(ErrCode.ErrNotReady, "getLocalWiFiIPAddress Error")), ModuleID.MEDIA_SCAN);
        }
    }

    /* renamed from: c */
    public void stop() {
        if (this.httpServer != null) {
            this.httpServer.stopServer();
            this.httpServer = null;
        }
        wifiTransmission = null;
    }

    /* renamed from: d */
    private String extractWebAssets() {
        File file = new File(BaseApplication.getApplication().getFilesDir() + "/www_700/");
        if (!file.exists()) {
            try {
                file.mkdirs();
                ZIPUtils.unzip(BaseApplication.getApplication().getAssets().open("www.zip"), file.getPath());
            } catch (Exception e) {
                e.printStackTrace();
                file.delete();
                return null;
            }
        }
        return file.getPath();
    }

    @Override // com.sds.android.ttpod.framework.modules.core.p116d.p118b.HttpServer.OnTransmissionCompleteListener
    /* renamed from: a */
    public void onTransmissionComplete() {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_WIFI_TRANSMISSION_STATE, new CommonResult(ErrCode.ErrCompletion, "transmission completion")), ModuleID.MEDIA_SCAN);
    }
}
