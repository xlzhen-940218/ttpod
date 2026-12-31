package com.sds.android.ttpod.framework.support.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.sds.android.ttpod.framework.modules.core.monitor.CallStateReceiver;

/* renamed from: com.sds.android.ttpod.framework.support.monitor.a */
/* loaded from: classes.dex */
public class CallMonitor {

    /* renamed from: c */
    private OnCallStateListener callStateListener;

    /* renamed from: d */
    private boolean isRegistered = false;

    /* renamed from: e */
    private int lastCallState = -1;

    /* renamed from: b */
    private final PhoneStateListener phoneStateListener = new PhoneStateListener() { // from class: com.sds.android.ttpod.framework.support.monitor.a.1
        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) {
            super.onCallStateChanged(i, str);
            if (CallMonitor.this.lastCallState != i) {
                CallMonitor.this.lastCallState = i;
                if (CallMonitor.this.callStateListener != null) {
                    if (i == 0) {
                        CallMonitor.this.callStateListener.onCallActive();
                    } else {
                        CallMonitor.this.callStateListener.onCallIdle();
                    }
                }
            }
        }
    };

    /* renamed from: a */
    private final BroadcastReceiver callStateReceiver = new CallStateReceiver(this.phoneStateListener);

    /* compiled from: CallMonitor.java */
    /* renamed from: com.sds.android.ttpod.framework.support.monitor.a$a */
    /* loaded from: classes.dex */
    public interface OnCallStateListener {
        /* renamed from: a */
        void onCallActive();

        /* renamed from: b */
        void onCallIdle();
    }

    /* renamed from: a */
    public boolean isCalling(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getCallState() == 0;
        } catch (Throwable th) {
            return true;
        }
    }

    /* renamed from: a */
    public void register(Context context, OnCallStateListener interfaceC2086a) {
        this.callStateListener = interfaceC2086a;
        if (this.callStateListener != null && !this.isRegistered) {
            this.isRegistered = true;
            com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(context, this.callStateReceiver, CallStateReceiver.createIntentFilter());
            if (android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.S || context.checkSelfPermission(android.Manifest.permission.READ_PHONE_STATE) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                try {
                    ((TelephonyManager) context.getSystemService("phone")).listen(this.phoneStateListener, 32);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } else if (this.callStateListener == null && this.isRegistered) {
            this.isRegistered = false;
            com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(context, this.callStateReceiver);
            try {
                ((TelephonyManager) context.getSystemService("phone")).listen(this.phoneStateListener, 0);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            resetState();
        }
    }

    /* renamed from: a */
    private void resetState() {
        this.lastCallState = -1;
    }
}
