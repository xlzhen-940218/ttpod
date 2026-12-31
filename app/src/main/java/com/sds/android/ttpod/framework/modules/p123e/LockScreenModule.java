package com.sds.android.ttpod.framework.modules.p123e;

import android.content.Intent;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.e.a */
/* loaded from: classes.dex */
public class LockScreenModule extends BaseModule {

    /* renamed from: a */
    private static final String TAG3 = LockScreenModule.class.getSimpleName();

    /* renamed from: b */
    private boolean isEnabled8 = false;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.LOCK_SCREEN;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.START_LOCK_SCREEN, ReflectUtils.loadMethod(cls, "startLockScreen", new Class[0]));
        map.put(CommandID.STOP_LOCK_SCREEN, ReflectUtils.loadMethod(cls, "stopLockScreen", new Class[0]));
        map.put(CommandID.RECEIVED_LOCK_SCREEN_ACTION, ReflectUtils.loadMethod(cls, "onReceive", Intent.class));
    }

    public void startLockScreen() {
        if (Preferences.isShowLockScreenEnabled(isAllowDefaultLockScreen())) {
            if (PlayStatus.STATUS_PLAYING == SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus()) {
                sContext.startActivity(new Intent(Action.LOCK_SCREEN_ACTIVITY_ENTRY).setFlags(268697600));
                this.isEnabled8 = true;
            }
        }
    }

    public void stopLockScreen() {
        if (this.isEnabled8) {
            stopSystemLock();
            this.isEnabled8 = false;
            LogUtils.info(TAG3, "stopLockScreen looklockscreen statistic");
            //LocalStatistic.m5106b();
        }
    }

    public void stopSystemLock() {
        try {
            if (!SDKVersionUtils.sdkThan13()) {
                SystemLockManager.disableKeyguard();
                SystemLockManager.requestUnlock(new SystemLockManager.OnUnlockListener() { // from class: com.sds.android.ttpod.framework.modules.e.a.1
                    @Override // com.sds.android.ttpod.framework.modules.p123e.SystemLockManager.OnUnlockListener
                    /* renamed from: a */
                    public void onUnlocked() {
                        LogUtils.error(LockScreenModule.TAG3, "onReceive unlock success!");
                    }
                });
            }
        } catch (Throwable th) {
            LogUtils.error(TAG3, "onReceive Throwable = " + th.toString());
        }
    }

    public static boolean isAllowDefaultLockScreen() {
        String m8501j = EnvironmentUtils.AppConfig.getNoShortcutChannels();
        if (!StringUtils.isEmpty(m8501j)) {
            String[] split = m8501j.split("_");
            String m8512b = EnvironmentUtils.AppConfig.getChannelType();
            if (split != null && !StringUtils.isEmpty(m8512b)) {
                for (String str : split) {
                    if (str.equals(m8512b)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void onReceive(Intent intent) {
        String action = intent.getAction();
        if ("android.intent.action.SCREEN_OFF".equals(action)) {
            startLockScreen();
        } else if ("android.intent.action.SCREEN_ON".equals(action) && this.isEnabled8) {
            stopLockScreen();
            this.isEnabled8 = false;
        } else if (Action.START_ENTRY.equals(action) || Action.CALL_STATE_RINGING.equals(action) || Action.STOP_LOCK_SCREEN.equals(action)) {
            stopLockScreen();
        }
    }
}
