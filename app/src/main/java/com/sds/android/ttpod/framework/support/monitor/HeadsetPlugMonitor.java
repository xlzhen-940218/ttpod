package com.sds.android.ttpod.framework.support.monitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.sds.android.cloudapi.ttpod.data.VIPPolicy;


/* loaded from: classes.dex */
public class HeadsetPlugMonitor extends BroadcastReceiver {

    /* renamed from: a */
    private static final long INIT_TIME = System.currentTimeMillis();

    /* renamed from: b */
    private OnHeadsetPlugListener headsetPlugListener;

    /* renamed from: com.sds.android.ttpod.framework.support.monitor.HeadsetPlugMonitor$a */
    /* loaded from: classes.dex */
    public interface OnHeadsetPlugListener {
        /* renamed from: c */
        void onHeadsetUnplugged();

        /* renamed from: d */
        void onHeadsetPlugged();
    }

    /* renamed from: a */
    public static IntentFilter createIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.setPriority(VIPPolicy.Entry.MAX_LIMIT);
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        return intentFilter;
    }

    /* renamed from: a */
    public void setOnHeadsetPlugListener(OnHeadsetPlugListener interfaceC2081a) {
        this.headsetPlugListener = interfaceC2081a;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (this.headsetPlugListener != null) {
            if ("android.intent.action.HEADSET_PLUG".equals(action)) {
                if (System.currentTimeMillis() - INIT_TIME > 1500) {
                    if (intent.getIntExtra("state", -1) == 1) {
                        this.headsetPlugListener.onHeadsetPlugged();
                        reportHeadsetEvent("headset_plugged");
                        return;
                    }
                    this.headsetPlugListener.onHeadsetUnplugged();
                    reportHeadsetEvent("headset_unplugged");
                }
            } else if ("android.media.AUDIO_BECOMING_NOISY".equals(action)) {
                this.headsetPlugListener.onHeadsetUnplugged();
                reportHeadsetEvent("headset_unplugged");
            }
        }
    }

    /* renamed from: a */
    private void reportHeadsetEvent(String str) {
        //new //SSystemEvent("SYS_HEADSET", str).post();
    }
}
