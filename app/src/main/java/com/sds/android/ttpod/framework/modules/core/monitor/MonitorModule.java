package com.sds.android.ttpod.framework.modules.core.monitor;

import android.content.Intent;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.core.monitor.b */
/* loaded from: classes.dex */
public final class MonitorModule extends BaseModule {

    /* renamed from: a */
    private SDCardMountReceiver sdCardMountReceiver;

    /* renamed from: b */
    private SystemMediaScanStartedReceiver systemMediaScanStartedReceiver;

    /* renamed from: c */
    private NetworkTypeChangeReceiver networkTypeChangeReceiver;

    /* renamed from: d */
    private PushClientIdReceiver pushClientIdReceiver;

    /* renamed from: e */
    private CallStateReceiver callStateReceiver;

    /* renamed from: f */
    private LockScreenReceiver lockScreenReceiver;

    /* renamed from: g */
    private SearchEventReceiver searchEventReceiver;

    /* renamed from: h */
    private DownloadStateReceiver downloadStateReceiver;

    /* renamed from: i */
    private HeadsetPlugReceiver headsetPlugReceiver;

    /* renamed from: j */
    private AudioEffectChangedReceiver audioEffectChangedReceiver;

    /* renamed from: k */
    private PhoneStateListener phoneStateListener = new PhoneStateListener() { // from class: com.sds.android.ttpod.framework.modules.core.monitor.b.1

        /* renamed from: b */
        private int stateValue = -1;

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) {
            super.onCallStateChanged(i, str);
            if (i != this.stateValue) {
                LogUtils.debug("MonitorModule", "onCallStateChanged");
                this.stateValue = i;
                switch (i) {
                    case 1:
                        ReceiverUtils.sendBroadcast(MonitorModule.sContext, new Intent(Action.CALL_STATE_RINGING));
                        return;
                    default:
                        return;
                }
            }
        }
    };

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.MONITOR;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        this.sdCardMountReceiver = new SDCardMountReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.sdCardMountReceiver, SDCardMountReceiver.createIntentFilter());
        this.systemMediaScanStartedReceiver = new SystemMediaScanStartedReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.systemMediaScanStartedReceiver, SystemMediaScanStartedReceiver.createIntentFilter());
        this.networkTypeChangeReceiver = new NetworkTypeChangeReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.networkTypeChangeReceiver, NetworkTypeChangeReceiver.createIntentFilter());
        this.pushClientIdReceiver = new PushClientIdReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.pushClientIdReceiver, PushClientIdReceiver.createIntentFilter());
        this.callStateReceiver = new CallStateReceiver(this.phoneStateListener);
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.callStateReceiver, CallStateReceiver.createIntentFilter());
        this.lockScreenReceiver = new LockScreenReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.lockScreenReceiver, LockScreenReceiver.createIntentFilter());
        this.searchEventReceiver = new SearchEventReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.searchEventReceiver, SearchEventReceiver.createIntentFilter());
        this.downloadStateReceiver = new DownloadStateReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.downloadStateReceiver, DownloadStateReceiver.createIntentFilter());
        this.headsetPlugReceiver = new HeadsetPlugReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.headsetPlugReceiver, HeadsetPlugReceiver.createIntentFilter());
        this.audioEffectChangedReceiver = new AudioEffectChangedReceiver();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(sContext, this.audioEffectChangedReceiver, AudioEffectChangedReceiver.createIntentFilter());
        registerReceivers();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        super.onDestroy();
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.systemMediaScanStartedReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.sdCardMountReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.networkTypeChangeReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.pushClientIdReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.callStateReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.lockScreenReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.searchEventReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.downloadStateReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.headsetPlugReceiver);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(sContext, this.audioEffectChangedReceiver);
        unregisterReceivers();
    }

    /* renamed from: b */
    private void registerReceivers() {
        try {
            ((TelephonyManager) sContext.getSystemService("phone")).listen(this.phoneStateListener, 32);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: c */
    private void unregisterReceivers() {
        try {
            ((TelephonyManager) sContext.getSystemService("phone")).listen(this.phoneStateListener, 0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
