package com.sds.android.ttpod.framework.modules.core.p116d;

import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.ModuleManager;
import com.sds.android.ttpod.framework.modules.core.p116d.p118b.WifiTransmission;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.a */
/* loaded from: classes.dex */
public final class MediaScanModule extends BaseModule implements MediaScanner.ScanCallback {

    /* renamed from: a */
    private MediaScanner mediaScanner = new MediaScanner();

    /* renamed from: b */
    private WifiTransmission wifiTransmission;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.MEDIA_SCAN;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.START_SCAN, ReflectUtils.loadMethod(cls, "startScan", Collection.class, String.class));
        map.put(CommandID.STOP_SCAN, ReflectUtils.loadMethod(cls, "stopScan", new Class[0]));
        map.put(CommandID.SCAN_PROGRESS, ReflectUtils.loadMethod(cls, "progress", new Class[0]));
        map.put(CommandID.SCANNED_FILE_COUNT, ReflectUtils.loadMethod(cls, "scannedFileCount", new Class[0]));
        map.put(CommandID.SCANNING_FILE_PATH, ReflectUtils.loadMethod(cls, "scanningFilePath", new Class[0]));
        map.put(CommandID.START_WIFI_TRANSMISSION, ReflectUtils.loadMethod(cls, "startWifiTransmission", new Class[0]));
        map.put(CommandID.STOP_WIFI_TRANSMISSION, ReflectUtils.loadMethod(cls, "stopWifiTransmission", new Class[0]));
    }

    public MediaScanModule() {
        this.mediaScanner.setScanCallback(this);
    }

    public void startScan(Collection<String> collection, String str) {
        DebugUtils.assertNotNull(str, "groupID");
        if (!str.startsWith(MediaStorage.GROUP_ID_CUSTOM_PREFIX)) {
            throw new IllegalArgumentException("groupID " + str + " can not be scan into!");
        }
        this.mediaScanner.startScan(collection, str);
    }

    public void stopScan() {
        this.mediaScanner.cancelScan();
    }

    public Integer progress() {
        return this.mediaScanner.getScanProgress();
    }

    public Integer scannedFileCount() {
        return this.mediaScanner.getScannedFileCount();
    }

    public String scanningFilePath() {
        return this.mediaScanner.getCurrentScanPath();
    }

    public void startWifiTransmission() {
        stopWifiTransmission();
        this.wifiTransmission = new WifiTransmission();
        this.wifiTransmission.start();
    }

    public void stopWifiTransmission() {
        try {
            if (this.wifiTransmission != null) {
                this.wifiTransmission.stop();
                this.wifiTransmission = null;
                checkIdleState();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.core.p116d.MediaScanner.InterfaceC1870a
    public void onScanFinished() {
        this.mediaScanner = null;
        checkIdleState();
    }

    /* renamed from: a */
    private void checkIdleState() {
        if (this.wifiTransmission == null && this.mediaScanner == null) {
            ModuleManager.getInstance().loadModule(id());
        }
    }
}
