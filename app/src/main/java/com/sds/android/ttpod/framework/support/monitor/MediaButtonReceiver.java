package com.sds.android.ttpod.framework.support.monitor;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

import android.telephony.TelephonyManager;
import android.view.KeyEvent;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportService;

/* loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static long lastClickTime = 0;

    /* renamed from: b */
    private static int clickCount = 0;

    /* renamed from: c */
    private static Handler clickHandler = new Handler() { // from class: com.sds.android.ttpod.framework.support.monitor.MediaButtonReceiver.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    MediaButtonReceiver.clickHandler.removeMessages(2);
                    MediaButtonReceiver.performLongPress();
                    return;
                case 2:
                    int i = message.arg1;
                    if (i == 1 && !MediaButtonReceiver.clickHandler.hasMessages(1)) {
                        MediaButtonReceiver.performSingleClick();
                        return;
                    } else if (i == 2) {
                        MediaButtonReceiver.performDoubleClick();
                        return;
                    } else {
                        return;
                    }
                default:
                    return;
            }
        }
    };

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        KeyEvent keyEvent;
        String str;
        if (intent != null) {
            LogUtils.debug("MediaButtonReceiver", "onReceive: " + intent.toString());
        }
        if (Preferences.isHeadsetControlEnabled() && "android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
            int keyCode = keyEvent.getKeyCode();
            int action = keyEvent.getAction();
            long eventTime = keyEvent.getEventTime();
            LogUtils.debug("Receiver", "keyCode: " + keyCode + " action: " + action + " eventTime: " + eventTime);
            switch (keyCode) {
                case 79:
                    int callState = 0;
                    try {
                        TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
                        if (tm != null) {
                            callState = tm.getCallState();
                        }
                    } catch (Throwable th) {
                        callState = 0;
                    }
                    if (callState != 1 && callState != 2) {
                        str = "play_pause_command";
                        break;
                    }
                    str = null;
                    break;
                case 85:
                    str = "play_pause_command";
                    break;
                case 86:
                    str = "stop_command";
                    break;
                case 87:
                    str = "next_command";
                    break;
                case 88:
                    str = "previous_command";
                    break;
                case 126 /* 126 */:
                    str = "play_pause_command";
                    break;
                case 127 /* 127 */:
                    str = "play_pause_command";
                    break;
                default:
                    str = null;
                    break;
            }
            isMediaKeyCode(keyCode);
            if (str != null) {
                if (action == 0) {
                    if (keyEvent.getRepeatCount() == 0) {
                        if (keyCode == 79) {
                            if (eventTime - lastClickTime < 500) {
                                if (clickCount == 1) {
                                    clickCount = 2;
                                    clickHandler.removeMessages(2);
                                    clickHandler.sendMessageDelayed(clickHandler.obtainMessage(2, 2, 0), 500L);
                                    lastClickTime = eventTime;
                                } else {
                                    clickHandler.removeMessages(2);
                                    lastClickTime = 0L;
                                    clickCount = 0;
                                    performThreeClick();
                                }
                            } else {
                                lastClickTime = eventTime;
                                clickCount = 1;
                                clickHandler.sendMessageDelayed(clickHandler.obtainMessage(2, 1, 0), 500L);
                                clickHandler.sendMessageDelayed(clickHandler.obtainMessage(1), 500L);
                            }
                        } else {
                            BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", str));
                        }
                    }
                } else {
                    clickHandler.removeMessages(1);
                }
                if (isOrderedBroadcast()) {
                    abortBroadcast();
                }
            }
        }
    }

    /* renamed from: a */
    private void isMediaKeyCode(int i) {
        if (i == 86 || i == 79 || i == 87 || i == 88 || i == 126 || i == 127 || i == 85) {
            //new //SSystemEvent("SYS_HEADSET", String.valueOf(i)).post();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void performSingleClick() {
        LogUtils.error("MediaButtonReceiver", "performSingleClick");
        BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", "play_pause_command"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void performDoubleClick() {
        LogUtils.error("MediaButtonReceiver", "performDoubleClick");
        BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", Preferences.isHeadsetExchangeLongClickDoubleClickEnabled() ? "previous_command" : "next_command"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void performLongPress() {
        LogUtils.error("MediaButtonReceiver", "performLongPress");
        BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", Preferences.isHeadsetExchangeLongClickDoubleClickEnabled() ? "next_command" : "previous_command"));
    }

    /* renamed from: j */
    private static void performThreeClick() {
        LogUtils.error("MediaButtonReceiver", "performThreeClick");
        BaseApplication.getApplication().startService(new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", Preferences.isHeadsetExchangeLongClickDoubleClickEnabled() ? "next_command" : "previous_command"));
    }

    /* renamed from: a */
    public static void reloadMediaButtonMonitorDelay() {
        LogUtils.debug("MediaButtonReceiver", "reloadMediaButtonMonitorDelay");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.support.monitor.MediaButtonReceiver.2
            @Override // java.lang.Runnable
            public void run() {
                MediaButtonReceiver.registerMediaButtonEvent();
            }
        }, 500L);
    }

    /* renamed from: b */
    public static void registerMediaButtonEvent() {
        LogUtils.debug("MediaButtonReceiver", "registerMediaButtonEvent");
        try {
            BaseApplication m4635c = BaseApplication.getApplication();
            AudioManager audioManager = (AudioManager) m4635c.getSystemService(Context.AUDIO_SERVICE);
            ComponentName componentName = new ComponentName(m4635c, MediaButtonReceiver.class);
            audioManager.unregisterMediaButtonEventReceiver(new ComponentName(m4635c, "com.sds.android.ttpod.core.playback.MediaButtonIntentReceiver"));
            audioManager.unregisterMediaButtonEventReceiver(new ComponentName(m4635c, "com.sds.android.ttpod.app.support.monitor.MediaButtonReceiver"));
            boolean isHeadsetControlEnabled = Preferences.isHeadsetControlEnabled();
            if (isHeadsetControlEnabled) {
                audioManager.registerMediaButtonEventReceiver(componentName);
                LogUtils.debug("MediaButtonReceiver", "registerMediaButtonEvent...");
            } else {
                audioManager.unregisterMediaButtonEventReceiver(componentName);
                LogUtils.debug("MediaButtonReceiver", "unregisterMediaButtonEvent...");
            }
            BaseApplication.getApplication().getPackageManager().setComponentEnabledSetting(componentName
                    , isHeadsetControlEnabled ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED : PackageManager.COMPONENT_ENABLED_STATE_DISABLED
                    , PackageManager.DONT_KILL_APP);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
