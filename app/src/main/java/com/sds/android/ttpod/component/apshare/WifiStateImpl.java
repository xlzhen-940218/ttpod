package com.sds.android.ttpod.component.apshare;

import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.os.Handler;
import android.os.Message;
import com.sds.android.sdk.lib.util.LogUtils;

import java.util.List;

/* renamed from: com.sds.android.ttpod.component.apshare.k */
/* loaded from: classes.dex */
public class WifiStateImpl implements WifiAPManager.ActionCallback2 {

    /* renamed from: a */
    private Handler handler;

    public WifiStateImpl(Handler handler) {
        this.handler = handler;
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void handleScanResultList(List<ScanResult> list) {
        if (this.handler != null) {
            this.handler.sendMessage(getMessage(5, list));
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void handleSupplicantState(SupplicantState supplicantState, int i) {
        if (supplicantState != null) {
            if (supplicantState.equals(SupplicantState.SCANNING)) {
                if (this.handler != null) {
                    this.handler.sendEmptyMessage(4);
                }
            } else if (supplicantState.equals(SupplicantState.DISCONNECTED) && this.handler != null) {
                this.handler.sendEmptyMessage(8);
            }
            LogUtils.info("WifiStateImpl", "supplicant state: " + supplicantState.toString());
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void updateContent5(boolean z) {
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void updateContent7(int i, int i2) {
        LogUtils.info("WifiStateImpl", "wifiStateChanged: " + i);
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void handleWifiAPManager(WifiAPManager wifiAPManager, int i) {
        if (wifiAPManager != null) {
            WifiConfiguration getWifiConfiguration = wifiAPManager.getWifiConfiguration();
            if (i == WifiAPManager.CONST_VALUE3 && this.handler != null) {
                if (getWifiConfiguration != null) {
                    wifiAPManager.handleWifiConfiguration3(getWifiConfiguration);
                    this.handler.sendMessage(getMessage(14, getWifiConfiguration.SSID));
                }
            } else if (this.handler != null && i == WifiAPManager.CONST_VALUE4) {
                this.handler.sendEmptyMessage(13);
            } else if (this.handler != null && i == WifiAPManager.CONST_VALUE5) {
                this.handler.sendEmptyMessage(15);
            } else if (this.handler != null && i == WifiAPManager.CONST_VALUE2) {
                this.handler.sendEmptyMessage(11);
            } else if (this.handler != null && i == WifiAPManager.CONST_VALUE) {
                this.handler.sendEmptyMessage(12);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void updateContent8(int i) {
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void updateContent6(String str) {
        if (this.handler != null) {
            this.handler.sendMessage(getMessage(6, str));
        }
        LogUtils.info("WifiStateImpl", "connection preparing: " + str);
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void updateContent4(boolean z, String str) {
        if (this.handler != null) {
            this.handler.sendMessage(getMessage(6, z ? "正在连接热点" + str : "热点" + str + "不能连接"));
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void handleNetworkInfo(NetworkInfo networkInfo, WifiInfo wifiInfo) {
        if (wifiInfo.getSSID().contains("TTPODShare-")) {
            LogUtils.info("WifiStateImpl", "Connect Network Succeeded");
            if (this.handler != null) {
                this.handler.sendMessage(getMessage(7, wifiInfo.getSSID()));
            }
        }
    }

    @Override // com.sds.android.ttpod.component.apshare.WifiAPManager.InterfaceC1132a
    /* renamed from: a */
    public void handleNetworkInfo2(NetworkInfo networkInfo) {
        if (this.handler != null) {
            this.handler.sendEmptyMessage(9);
        }
        LogUtils.info("WifiStateImpl", "Connect Network Failed");
    }

    /* renamed from: a */
    private Message getMessage(int i, Object obj) {
        if (this.handler == null) {
            return null;
        }
        Message obtainMessage = this.handler.obtainMessage();
        obtainMessage.what = i;
        obtainMessage.obj = obj;
        return obtainMessage;
    }
}
