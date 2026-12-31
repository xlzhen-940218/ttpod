package com.sds.android.ttpod.framework.support.minilyric;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.modules.skin.lyric.LyricParser;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.p134a.Player;
import com.sds.android.ttpod.media.player.PlayStatus;

/* loaded from: classes.dex */
public final class MiniLyricManager {

    /* renamed from: a */
    private static MiniLyric miniLyric;

    /* renamed from: b */
    private static MiniLyricManager instance;

    /* renamed from: c */
    private static MiniLyricMonitor monitor;

    /* renamed from: d */
    private static volatile boolean isScreenOn = true;

    /* renamed from: e */
    private static volatile boolean isStarted = false;

    /* renamed from: f */
    private static volatile boolean isShowing = false;

    /* renamed from: g */
    private Runnable refreshRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.MiniLyricManager.1
        @Override // java.lang.Runnable
        public void run() {
            LogUtils.debug("MiniLyricManager", "mRefreshRunnable");
            while (!MiniLyricManager.isScreenOn) {
                if (!MiniLyricManager.isShowing) {
                    MiniLyricManager.instance.updatePlayStatus();
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    boolean unused = MiniLyricManager.isScreenOn = true;
                }
            }
        }
    };

    private MiniLyricManager() {
        LogUtils.error("MiniLyricManager", "stopMiniLyric");
        miniLyric = new MiniLyric(BaseApplication.getApplication());
        miniLyric.initViews();
    }

    /* renamed from: j */
    private void registerMonitor() {
        monitor = new MiniLyricMonitor(new MiniLyricMonitor.OnLockStateChangeListener() { // from class: com.sds.android.ttpod.framework.support.minilyric.MiniLyricManager.2
            @Override // com.sds.android.ttpod.framework.support.minilyric.MiniLyricManager.MiniLyricMonitor.OnLockStateChangeListener
            /* renamed from: a */
            public void onLockStateChanged(boolean z) {
                MiniLyricManager.this.setLocked(z);
            }
        });
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(BaseApplication.getApplication(), monitor, MiniLyricMonitor.createIntentFilter());
    }

    /* renamed from: k */
    private void unregisterMonitor() {
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(BaseApplication.getApplication(), monitor);
        monitor = null;
    }

    /* renamed from: a */
    public static MiniLyricManager getInstance() {
        MiniLyricManager miniLyricManager;
        synchronized (MiniLyricManager.class) {
            if (instance == null) {
                instance = new MiniLyricManager();
            }
            miniLyricManager = instance;
        }
        return miniLyricManager;
    }

    /* renamed from: a */
    public boolean handleIntent(Intent intent) {
        if (intent == null) {
            throw new NullPointerException("intent should not be null!");
        }
        String stringExtra = intent.getStringExtra("command");
        if ("start_mini_lyric_command".equals(stringExtra)) {
            startMiniLyric(Preferences.getCurrentLyricPath(Player.getInstance().getMediaItem()));
        } else if ("stop_mini_lyric_command".equals(stringExtra)) {
            stopMiniLyric();
        } else {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public void updatePlayStatus() {
        if (miniLyric != null) {
            miniLyric.updatePlayTime(Player.getInstance().getPlayPosition());
        }
    }

    /* renamed from: b */
    private void tryStart(String str) {
        LogUtils.debug("MiniLyricManager", "tryStart");
        if (!isStarted) {
            Lyric parseFile = LyricParser.parseFile(str);
            Object[] objArr = new Object[2];
            objArr[0] = str;
            objArr[1] = Boolean.valueOf(parseFile != null);
            LogUtils.debug("MiniLyricManager", "tryStart parseLyric lyricPath=%s lyric!=null_%b", objArr);
            if (!miniLyric.isUnlocked() && parseFile == null) {
                setScreenOn(true);
            } else {
                handleLyric(parseFile);
            }
        }
    }

    /* renamed from: a */
    public void startMiniLyric(String str) {
        if (PlayStatus.STATUS_PLAYING == Player.getInstance().getPlayStatus() && Preferences.isShowDesktopLyricEnabled() && BaseApplication.getApplication().isAppInForeground()) {
            LogUtils.error("MiniLyricManager", "lyricPath = " + str);
            tryStart(str);
        }
    }

    /* renamed from: c */
    public void stopMiniLyric() {
        LogUtils.debug("MiniLyricManager", "stopMiniLyric");
        setScreenOn(true);
    }

    /* renamed from: a */
    void handleLyric(Lyric lyric) {
        LogUtils.debug("MiniLyricManager", "entry Start");
        miniLyric.setLyric(lyric);
        if (isScreenOn) {
            LogUtils.debug("MiniLyricManager", "start");
            isScreenOn = false;
            miniLyric.show();
            new Thread(this.refreshRunnable).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setScreenOn(boolean z) {
        isScreenOn = true;
        miniLyric.hide(z);
    }

    /* renamed from: d */
    public void init() {
        registerMonitor();
    }

    /* renamed from: e */
    public void unInit() {
        LogUtils.debug("MiniLyricManager", "unInit");
        unregisterMonitor();
        isStarted = true;
        miniLyric.hide(true);
        miniLyric.destroy();
        isScreenOn = true;
        this.refreshRunnable = null;
        instance = null;
    }

    /* renamed from: b */
    public void setLocked(boolean z) {
        miniLyric.lockStateNotification(z, true);
        if (!miniLyric.hasLyric()) {
            if (z) {
                setScreenOn(false);
            } else {
                handleLyric((Lyric) null);
            }
        }
    }

    /* renamed from: f */
    public void refreshPlayStatus() {
        LogUtils.debug("MiniLyricManager", "PlayStatus = " + Player.getInstance().getPlayStatus());
        if (PlayStatus.STATUS_PLAYING == Player.getInstance().getPlayStatus()) {
            instance.startMiniLyric(Preferences.getCurrentLyricPath(Player.getInstance().getMediaItem()));
        } else {
            instance.stopMiniLyric();
        }
    }

    /* loaded from: classes.dex */
    public static class MiniLyricMonitor extends BroadcastReceiver {

        /* renamed from: a */
        private OnLockStateChangeListener lockStateListener;

        /* renamed from: com.sds.android.ttpod.framework.support.minilyric.MiniLyricManager$MiniLyricMonitor$a */
        /* loaded from: classes.dex */
        public interface OnLockStateChangeListener {
            /* renamed from: a */
            void onLockStateChanged(boolean z);
        }

        public MiniLyricMonitor(OnLockStateChangeListener interfaceC2074a) {
            this.lockStateListener = null;
            this.lockStateListener = interfaceC2074a;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            LogUtils.error("MiniLyricManager", "onReceive action=" + action);
            if (Action.MINI_LYRIC_LOCK_STATUS_CHANGED.equals(action)) {
                boolean booleanExtra = intent.getBooleanExtra("is_locked", false);
                Preferences.setMiniLyricLockedEnabled(booleanExtra);
                this.lockStateListener.onLockStateChanged(booleanExtra);
            } else if (Action.PLAY_STATUS_CHANGED.equals(action)) {
                MiniLyricManager.getInstance().refreshPlayStatus();
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                boolean unused = MiniLyricManager.isShowing = true;
            } else if ("android.intent.action.SCREEN_ON".equals(action)) {
                boolean unused2 = MiniLyricManager.isShowing = false;
            }
        }

        /* renamed from: a */
        public static IntentFilter createIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(Action.MINI_LYRIC_LOCK_STATUS_CHANGED);
            intentFilter.addAction(Action.PLAY_STATUS_CHANGED);
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            return intentFilter;
        }
    }
}
