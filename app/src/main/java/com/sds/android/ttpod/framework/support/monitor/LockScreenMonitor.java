package com.sds.android.ttpod.framework.support.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.sds.android.sdk.lib.util.DebugUtils;

/* loaded from: classes.dex */
public class LockScreenMonitor extends BroadcastReceiver {

    /* renamed from: a */
    private OnLockScreenListener lockScreenListener;

    /* renamed from: com.sds.android.ttpod.framework.support.monitor.LockScreenMonitor$a */
    /* loaded from: classes.dex */
    public interface OnLockScreenListener {
        /* renamed from: a */
        void onScreenStateChanged(int i);
    }

    public LockScreenMonitor(OnLockScreenListener interfaceC2082a) {
        DebugUtils.assertNotNull(interfaceC2082a, "screenStateChangeListener");
        this.lockScreenListener = interfaceC2082a;
    }

    /* renamed from: a */
    public static IntentFilter createIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.intent.action.SCREEN_OFF".equals(action)) {
            this.lockScreenListener.onScreenStateChanged(0);
        } else if ("android.intent.action.SCREEN_ON".equals(action)) {
            this.lockScreenListener.onScreenStateChanged(1);
        }
    }
}
