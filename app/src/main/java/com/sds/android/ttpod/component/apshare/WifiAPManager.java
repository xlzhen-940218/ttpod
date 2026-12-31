package com.sds.android.ttpod.component.apshare;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;

import androidx.core.app.ActivityCompat;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.TTPodApplication;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.apshare.j */
/* loaded from: classes.dex */
public final class WifiAPManager {

    /* renamed from: a */
    public static final String CONST_TEXT = "TTPODShare-" + Build.MODEL;

    /* renamed from: b */
    public static final int CONST_VALUE;

    /* renamed from: c */
    public static final int CONST_VALUE2;

    /* renamed from: d */
    public static final int CONST_VALUE3;

    /* renamed from: e */
    public static final int CONST_VALUE4;

    /* renamed from: f */
    public static final int CONST_VALUE5;

    /* renamed from: g */
    public static final String CONST_TEXT2;

    /* renamed from: h */
    public static final String CONST_TEXT3;

    /* renamed from: i */
    public static final String CONST_TEXT4;

    /* renamed from: j */
    private static int stateValue;

    /* renamed from: k */
    private static int stateValue2;

    /* renamed from: l */
    private static int stateValue3;

    /* renamed from: m */
    private static int stateValue4;

    /* renamed from: n */
    private static int stateValue5;

    /* renamed from: o */
    private static String text;

    /* renamed from: p */
    private static String text2;

    /* renamed from: q */
    private static String text3;

    /* renamed from: w */
    private static WifiAPManager wifiAPManager;

    /* renamed from: r */
    private WifiManager wifiManager;

    /* renamed from: s */
    private ConnectivityManager connectivityManager;

    /* renamed from: t */
    private ActionCallback2 actionCallback2;

    /* renamed from: u */
    private WifiManager.WifiLock wifiLock;

    /* renamed from: v */
    private Context context;

    /* renamed from: x */
    private BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.sds.android.ttpod.component.apshare.j.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.net.wifi.SCAN_RESULTS".equals(action)) {
                if (ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

                    return;
                }
                List<ScanResult> getScanResultList2 = WifiAPManager.this.getScanResultList2(WifiAPManager.this.wifiManager.getScanResults());
                if (WifiAPManager.this.actionCallback2 != null) {
                    WifiAPManager.this.actionCallback2.handleScanResultList(getScanResultList2);
                }
            } else if ("android.net.wifi.RSSI_CHANGED".equals(action)) {
                if (WifiAPManager.this.actionCallback2 != null) {
                    WifiAPManager.this.actionCallback2.updateContent8(intent.getIntExtra("newRssi", 0));
                }
            } else if ("android.net.wifi.STATE_CHANGE".equals(action)) {
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                WifiInfo wifiInfo = (WifiInfo) intent.getParcelableExtra("wifiInfo");
                if (WifiAPManager.this.actionCallback2 != null) {
                    if (!networkInfo.isAvailable() || !networkInfo.isConnected() || wifiInfo == null) {
                        WifiAPManager.this.actionCallback2.handleNetworkInfo2(networkInfo);
                    } else {
                        WifiAPManager.this.actionCallback2.handleNetworkInfo(networkInfo, wifiInfo);
                    }
                }
            } else if ("android.net.wifi.supplicant.CONNECTION_CHANGE".equals(action)) {
                if (WifiAPManager.this.actionCallback2 != null) {
                    WifiAPManager.this.actionCallback2.updateContent5(intent.getBooleanExtra("connected", false));
                }
            } else if ("android.net.wifi.supplicant.STATE_CHANGE".equals(action)) {
                if (WifiAPManager.this.actionCallback2 != null) {
                    WifiAPManager.this.actionCallback2.handleSupplicantState((SupplicantState) intent.getParcelableExtra("newState"), intent.getIntExtra("supplicantError", 1));
                }
            } else if ("android.net.wifi.WIFI_STATE_CHANGED".equals(action) && WifiAPManager.this.actionCallback2 != null) {
                WifiAPManager.this.actionCallback2.updateContent7(intent.getIntExtra("wifi_state", 4), intent.getIntExtra("previous_wifi_state", 4));
            }
            if (WifiAPManager.CONST_TEXT2.equals(action) && WifiAPManager.this.actionCallback2 != null) {
                WifiAPManager.this.actionCallback2.handleWifiAPManager(WifiAPManager.this, intent.getIntExtra(WifiAPManager.CONST_TEXT3, WifiAPManager.CONST_VALUE5));
            }
        }
    };

    /* compiled from: WifiAPManager.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.j$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void updateContent8(int i);

        /* renamed from: a */
        void updateContent7(int i, int i2);

        /* renamed from: a */
        void handleNetworkInfo2(NetworkInfo networkInfo);

        /* renamed from: a */
        void handleNetworkInfo(NetworkInfo networkInfo, WifiInfo wifiInfo);

        /* renamed from: a */
        void handleSupplicantState(SupplicantState supplicantState, int i);

        /* renamed from: a */
        void handleWifiAPManager(WifiAPManager wifiAPManager, int i);

        /* renamed from: a */
        void updateContent6(String str);

        /* renamed from: a */
        void handleScanResultList(List<ScanResult> list);

        /* renamed from: a */
        void updateContent5(boolean z);

        /* renamed from: a */
        void updateContent4(boolean z, String str);
    }

    static {
        try {
            stateValue = WifiManager.class.getField("WIFI_AP_STATE_DISABLED").getInt(WifiManager.class);
            stateValue2 = WifiManager.class.getField("WIFI_AP_STATE_DISABLING").getInt(WifiManager.class);
            stateValue3 = WifiManager.class.getField("WIFI_AP_STATE_ENABLED").getInt(WifiManager.class);
            stateValue4 = WifiManager.class.getField("WIFI_AP_STATE_ENABLING").getInt(WifiManager.class);
            stateValue5 = WifiManager.class.getField("WIFI_AP_STATE_FAILED").getInt(WifiManager.class);
            text = (String) WifiManager.class.getField("WIFI_AP_STATE_CHANGED_ACTION").get(WifiManager.class);
            text2 = (String) WifiManager.class.getField("EXTRA_WIFI_AP_STATE").get(WifiManager.class);
            text3 = (String) WifiManager.class.getField("EXTRA_PREVIOUS_WIFI_AP_STATE").get(WifiManager.class);
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
        }
        CONST_VALUE = stateValue;
        CONST_VALUE2 = stateValue2;
        CONST_VALUE3 = stateValue3;
        CONST_VALUE4 = stateValue4;
        CONST_VALUE5 = stateValue5;
        CONST_TEXT2 = text;
        CONST_TEXT3 = text2;
        CONST_TEXT4 = text3;
        wifiAPManager = null;
    }

    /* renamed from: a */
    public static synchronized WifiAPManager getWifiAPManager(Context context) {
        WifiAPManager instance;
        synchronized (WifiAPManager.class) {
            if (wifiAPManager == null) {
                if (context == null) {
                    throw new IllegalArgumentException("Create WifiAPManager instances. context can NOT be null");
                }
                wifiAPManager = new WifiAPManager(context, null);
            }
            instance = wifiAPManager;
        }
        return instance;
    }

    private WifiAPManager(Context context, ActionCallback2 interfaceC1132a) {
        this.wifiManager = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);
        this.connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        this.actionCallback2 = interfaceC1132a;
        this.wifiLock = this.wifiManager.createWifiLock(3, "TTPODShare-");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
        intentFilter.addAction("android.net.wifi.NETWORK_IDS_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.CONNECTION_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.PICK_WIFI_NETWORK");
        if (!TextUtils.isEmpty(CONST_TEXT2)) {
            intentFilter.addAction(CONST_TEXT2);
        }
        this.context = context;
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(context, this.broadcastReceiver, intentFilter);
    }

    /* renamed from: a */
    public void setActionCallback2(ActionCallback2 interfaceC1132a) {
        this.actionCallback2 = interfaceC1132a;
    }

    /* renamed from: a */
    public boolean checkCondition8() {
        try {
            return ((Boolean) this.connectivityManager.getClass().getMethod("getMobileDataEnabled", new Class[0]).invoke(this.connectivityManager, new Object[0])).booleanValue();
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
            return false;
        }
    }

    /* renamed from: a */
    public void updateContent2(boolean z) {
        try {
            if (z != checkCondition8()) {
                this.connectivityManager.getClass().getMethod("setMobileDataEnabled", Boolean.TYPE).invoke(this.connectivityManager, Boolean.valueOf(z));
            }
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public boolean checkCondition6(WifiConfiguration wifiConfiguration, boolean z) {
        if (z) {
            try {
                this.wifiManager.setWifiEnabled(false);
            } catch (Exception e) {
                LogUtils.error("WifiAPManager", e.getMessage(), e);
                return false;
            }
        }
        LogUtils.info("WifiAPManager", "set wifi ap configuration: " + checkCondition5(wifiConfiguration));
        try {
            return ((Boolean) this.wifiManager.getClass().getMethod("setWifiApEnabled", WifiConfiguration.class, Boolean.TYPE).invoke(this.wifiManager, wifiConfiguration, Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public WifiConfiguration getWifiConfiguration() {
        try {
            return (WifiConfiguration) this.wifiManager.getClass().getMethod("getWifiApConfiguration", new Class[0]).invoke(this.wifiManager, new Object[0]);
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
            return null;
        }
    }

    /* renamed from: b */
    private boolean checkCondition5(WifiConfiguration wifiConfiguration) {
        try {
            return ((Boolean) this.wifiManager.getClass().getMethod("setWifiApConfiguration", WifiConfiguration.class).invoke(this.wifiManager, wifiConfiguration)).booleanValue();
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
            return false;
        }
    }

    /* renamed from: c */
    public boolean checkCondition4() {
        try {
            return ((Boolean) this.wifiManager.getClass().getMethod("isWifiApEnabled", new Class[0]).invoke(this.wifiManager, new Object[0])).booleanValue();
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
            return false;
        }
    }

    /* renamed from: d */
    public boolean checkCondition3() {
        return this.wifiManager.getWifiState() == 3;
    }

    /* renamed from: e */
    public boolean checkCondition2() {
        return checkCondition();
    }

    /* renamed from: f */
    public void performAction4() {
        performAction();
        if (this.wifiLock.isHeld()) {
            this.wifiLock.release();
        }
    }

    /* renamed from: g */
    public void performAction3() {
        if (this.wifiManager.isWifiEnabled()) {
            this.wifiManager.setWifiEnabled(false);
        }
    }

    /* renamed from: h */
    public void performAction2() {
        if (!this.wifiManager.isWifiEnabled()) {
            this.wifiManager.setWifiEnabled(true);
        }
    }

    /* renamed from: l */
    private void performAction() {
        if (checkCondition4()) {
            checkCondition6(getWifiConfiguration(), false);
        }
    }

    /* renamed from: m */
    private boolean checkCondition() {
        performAction3();
        performAction();
        this.wifiLock.acquire();
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.SSID = CONST_TEXT;
        wifiConfiguration.preSharedKey = "ttpod_apshare";
        handleWifiConfiguration2(wifiConfiguration);
        return checkCondition6(wifiConfiguration, true);
    }

    /* renamed from: c */
    private void handleWifiConfiguration2(WifiConfiguration wifiConfiguration) {
        wifiConfiguration.hiddenSSID = false;
        wifiConfiguration.status = 2;
        wifiConfiguration.allowedAuthAlgorithms.set(0);
        wifiConfiguration.allowedGroupCiphers.set(2);
        wifiConfiguration.allowedGroupCiphers.set(3);
        wifiConfiguration.allowedPairwiseCiphers.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(2);
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.allowedProtocols.set(0);
        wifiConfiguration.allowedProtocols.set(1);
        handleWifiConfiguration(wifiConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public List<ScanResult> getScanResultList2(List<ScanResult> list) {
        return getScanResultList3(list);
    }

    /* renamed from: a */
    public List<ScanResult> getScanResultList3(List<ScanResult> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (ScanResult scanResult : list) {
                if (scanResult.SSID.contains("TTPODShare-")) {
                    arrayList.add(scanResult);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* renamed from: a */
    public boolean checkCondition7(ScanResult scanResult) {
        if (scanResult == null) {
            return false;
        }
        if (this.actionCallback2 != null) {
            this.actionCallback2.updateContent6(scanResult.SSID);
        }
        updateContent("TTPODShare-");
        if (!scanResult.SSID.equals(this.wifiManager.getConnectionInfo().getSSID())) {
            this.wifiManager.disconnect();
        }
        if (ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return false;
        }
        List<WifiConfiguration> configuredNetworks = this.wifiManager.getConfiguredNetworks();
        if (configuredNetworks != null) {
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                if (!wifiConfiguration.SSID.equals(scanResult.SSID)) {
                    wifiConfiguration.priority = 0;
                    this.wifiManager.updateNetwork(wifiConfiguration);
                }
            }
        }
        WifiConfiguration wifiConfiguration2 = new WifiConfiguration();
        wifiConfiguration2.SSID = "\"" + scanResult.SSID + "\"";
        wifiConfiguration2.preSharedKey = "\"ttpod_apshare\"";
        wifiConfiguration2.BSSID = scanResult.BSSID;
        handleWifiConfiguration2(wifiConfiguration2);
        try {
            Field field = wifiConfiguration2.getClass().getField("ipAssignment");
            field.set(wifiConfiguration2, Enum.valueOf( (Class<Enum>)field.getType().asSubclass(Enum.class), "DHCP"));
        } catch (Exception e) {
            LogUtils.error("WifiAPManager", e.getMessage(), e);
        }
        boolean enableNetwork = this.wifiManager.enableNetwork(this.wifiManager.addNetwork(wifiConfiguration2), true);
        this.wifiManager.saveConfiguration();
        this.wifiManager.reconnect();
        if (this.actionCallback2 != null) {
            this.actionCallback2.updateContent4(enableNetwork, scanResult.SSID);
            return enableNetwork;
        }
        return enableNetwork;
    }

    /* renamed from: a */
    public void updateContent3(String str) {
        if (ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return;
        }
        List<WifiConfiguration> configuredNetworks = this.wifiManager.getConfiguredNetworks();
        if (!StringUtils.isEmpty(str) && configuredNetworks != null) {
            String str2 = "\"" + str + "\"";
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                if (wifiConfiguration != null && wifiConfiguration.SSID.equals(str2)) {
                    this.wifiManager.enableNetwork(wifiConfiguration.networkId, false);
                    this.wifiManager.saveConfiguration();
                    this.wifiManager.reconnect();
                    this.wifiManager.reassociate();
                    return;
                }
            }
        }
    }

    /* renamed from: i */
    public List<ScanResult> getScanResultList() {
        performAction();
        performAction2();
        try {
            this.wifiLock.acquire();
            this.wifiManager.startScan();
            if (ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                return null;
            }
            return getScanResultList3(this.wifiManager.getScanResults());
        } finally {
            this.wifiLock.release();
        }
    }

    /* renamed from: d */
    private void handleWifiConfiguration(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration != null) {
            try {
                Field declaredField = WifiConfiguration.class.getDeclaredField("mWifiApProfile");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(wifiConfiguration);
                declaredField.setAccessible(false);
                if (obj != null) {
                    Field declaredField2 = obj.getClass().getDeclaredField("SSID");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, wifiConfiguration.SSID);
                    declaredField2.setAccessible(false);
                    Field declaredField3 = obj.getClass().getDeclaredField("BSSID");
                    declaredField3.setAccessible(true);
                    declaredField3.set(obj, wifiConfiguration.BSSID);
                    declaredField3.setAccessible(false);
                    Field declaredField4 = obj.getClass().getDeclaredField("secureType");
                    declaredField4.setAccessible(true);
                    if (TextUtils.isEmpty(wifiConfiguration.preSharedKey)) {
                        declaredField4.set(obj, "open");
                    } else {
                        declaredField4.set(obj, "wpa2-psk");
                    }
                    declaredField4.setAccessible(false);
                    Field declaredField5 = obj.getClass().getDeclaredField("dhcpEnable");
                    declaredField5.setAccessible(true);
                    declaredField5.set(obj, 1);
                    declaredField5.setAccessible(false);
                    Field declaredField6 = obj.getClass().getDeclaredField("key");
                    declaredField6.setAccessible(true);
                    declaredField6.set(obj, wifiConfiguration.preSharedKey);
                    declaredField6.setAccessible(false);
                }
            } catch (Exception e) {
                LogUtils.error("WifiAPManager", e.getMessage(), e);
            }
        }
    }

    /* renamed from: a */
    public void handleWifiConfiguration3(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration != null) {
            if (TextUtils.isEmpty(wifiConfiguration.SSID) || TextUtils.isEmpty(wifiConfiguration.BSSID)) {
                try {
                    Field declaredField = WifiConfiguration.class.getDeclaredField("mWifiApProfile");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(wifiConfiguration);
                    declaredField.setAccessible(false);
                    if (obj != null) {
                        Field declaredField2 = obj.getClass().getDeclaredField("SSID");
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(obj);
                        if (obj2 != null) {
                            wifiConfiguration.SSID = (String) obj2;
                        }
                        declaredField2.setAccessible(false);
                        Field declaredField3 = obj.getClass().getDeclaredField("BSSID");
                        declaredField3.setAccessible(true);
                        Object obj3 = declaredField3.get(obj);
                        if (obj3 != null) {
                            wifiConfiguration.BSSID = (String) obj3;
                        }
                        declaredField3.setAccessible(false);
                    }
                } catch (Exception e) {
                    LogUtils.error("WifiAPManager", e.getMessage(), e);
                }
            }
        }
    }

    /* renamed from: j */
    public WifiManager getWifiManager() {
        return this.wifiManager;
    }

    /* renamed from: k */
    public WifiInfo getWifiInfo() {
        return this.wifiManager.getConnectionInfo();
    }

    /* renamed from: b */
    public void updateContent(String str) {
        if (ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        List<WifiConfiguration> configuredNetworks = this.wifiManager.getConfiguredNetworks();
        if (configuredNetworks != null && str != null) {
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                if (wifiConfiguration != null && wifiConfiguration.SSID != null && wifiConfiguration.SSID.contains(str)) {
                    LogUtils.info("WifiAPManager", "disable: " + wifiConfiguration.SSID);
                    this.wifiManager.disableNetwork(wifiConfiguration.networkId);
                    this.wifiManager.removeNetwork(wifiConfiguration.networkId);
                }
            }
        }
        this.wifiManager.saveConfiguration();
    }
}
