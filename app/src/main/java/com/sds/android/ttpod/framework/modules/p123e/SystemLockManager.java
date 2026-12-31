package com.sds.android.ttpod.framework.modules.p123e;

import android.app.KeyguardManager;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.p106a.RomRecognizer;

/* renamed from: com.sds.android.ttpod.framework.modules.e.b */
/* loaded from: classes.dex */
public class SystemLockManager {

    /* renamed from: a */
    private static final String TAG = SystemLockManager.class.getSimpleName();

    /* renamed from: b */
    private static KeyguardManager keyguardManager = null;

    /* renamed from: c */
    private static KeyguardManager.KeyguardLock keyguardLock = null;

    /* compiled from: SystemLockManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.e.b$a */
    /* loaded from: classes.dex */
    public interface OnUnlockListener {
        /* renamed from: a */
        void onUnlocked();
    }

    /* renamed from: f */
    private static synchronized void ensureKeyguardManager() {
        synchronized (SystemLockManager.class) {
            if (keyguardManager == null) {
                keyguardManager = (KeyguardManager) BaseApplication.getApplication().getSystemService("keyguard");
            }
        }
    }

    /* renamed from: a */
    public static synchronized void disableKeyguard() {
        synchronized (SystemLockManager.class) {
            ensureKeyguardManager();
            if (keyguardManager.inKeyguardRestrictedInputMode()) {
                keyguardLock = keyguardManager.newKeyguardLock(TAG);
                keyguardLock.disableKeyguard();
                LogUtils.debug(TAG, "--Keyguard disabled");
            } else {
                keyguardLock = null;
            }
        }
    }

    /* renamed from: b */
    public static synchronized void reenableKeyguard() {
        synchronized (SystemLockManager.class) {
            if (keyguardManager != null && keyguardLock != null) {
                keyguardLock.reenableKeyguard();
                keyguardLock = null;
            }
        }
    }

    /* renamed from: c */
    public static synchronized boolean isKeyguardLocked() {
        boolean inKeyguardRestrictedInputMode;
        synchronized (SystemLockManager.class) {
            inKeyguardRestrictedInputMode = keyguardManager != null ? keyguardManager.inKeyguardRestrictedInputMode() : false;
        }
        return inKeyguardRestrictedInputMode;
    }

    /* renamed from: a */
    public static synchronized void requestUnlock(final OnUnlockListener interfaceC1899a) {
        synchronized (SystemLockManager.class) {
            if (isKeyguardLocked()) {
                keyguardManager.exitKeyguardSecurely(new KeyguardManager.OnKeyguardExitResult() { // from class: com.sds.android.ttpod.framework.modules.e.b.1
                    @Override // android.app.KeyguardManager.OnKeyguardExitResult
                    public void onKeyguardExitResult(boolean z) {
                        SystemLockManager.exitKeyguardSecurely();
                        if (z) {
                            LogUtils.debug(SystemLockManager.TAG, "--Keyguard exited success");
                            interfaceC1899a.onUnlocked();
                            return;
                        }
                        LogUtils.debug(SystemLockManager.TAG, "--Keyguard exited failed");
                    }
                });
            } else {
                interfaceC1899a.onUnlocked();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void exitKeyguardSecurely() {
        if (!RomRecognizer.isXiaomiRom()) {
            LogUtils.debug(TAG, "reenable keyguard... ");
            reenableKeyguard();
        }
    }
}
