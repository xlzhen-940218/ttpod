package com.sds.android.ttpod.framework.base;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;

import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;

import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.sdk.core.p058b.ExceptionReporter;

import com.sds.android.sdk.lib.p059a.FakeHttpServer;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.modules.ModuleManager;
import com.sds.android.ttpod.framework.modules.core.p113b.GlobalModule;
import com.sds.android.ttpod.framework.storage.database.SearchSqliteDb;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.audiofx.EffectDetect;

import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public class BaseApplication extends MultiDexApplication {

    /* renamed from: a */
    private static BaseApplication application = null;

    /* renamed from: b */
    private static String pid;
    private static FakeHttpServer fakeHttpServer;

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        pid = getCurrentPid();
        application = this;
        startFakeServer();
        if (isMainPid() && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            try {
                if (!Environment.isExternalStorageManager()) {
                    try {
                        Uri uri = Uri.parse("package:" + getPackageName());
                        Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION, uri);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                    } catch (Exception ex) {
                        Intent intent = new Intent();
                        intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        com.sds.android.ttpod.framework.p106a.NotificationUtils.initNotificationChannels(this);
        Preferences.setContext(this);
        BaseModule.setContext(this);
        DisplayUtils.init(this);
        TTPodConfig.initTTPodConfig(true);
        EnvironmentUtils.init(this);
        LogUtils.setEnableLog(EnvironmentUtils.AppConfig.getTestMode());
        EffectDetect.detectAudioPlus(this);
        ExceptionReporter.setDefaultUncaughtExceptionHandler(this, Action.EXCEPTION_REPORT);
        //UmengStatisticUtils.m4867a(this, EnvironmentUtils.C0602a.m8512b());
        //UTAnalyticsUtils.m4869a(this);
        if (isMainPid()) {
            initMain();
            initSupport();
        } else if (isSupport()) {
            initSupport();
        } else if (isPushService()) {
            initPushService();
        } else if (isAppwidget()) {
            initAppwidget();
        }


    }

    private void startFakeServer() {
        if (!isMainPid()) {
            return;
        }
        if (fakeHttpServer == null) {
            new Thread(() -> {
                try {
                    fakeHttpServer = new FakeHttpServer();
                    fakeHttpServer.start();
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }

    /* renamed from: c */
    public static BaseApplication getApplication() {
        return application;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void initMain() {
        try {
            updateUserAgentInfo();
            Preferences.setBackgroundState(true);
            ModuleManager.getInstance().init(this);
            initExtraComponents();
            //StartupStatistic.m4923a(f5694b);
            //AppRuntimeStatistic.m5273a();
            //StartupStatistic.m4920c();
            //AppRuntimeStatistic.m5272a(//AppRuntimeStatistic.EnumC1767a.STARTUP_STATE);
            //StartupStatistic.m4921b("com.sds.android.ttpod.main");
            //AudioEffectStatistic.m5271a();
            //new //SSystemEvent("SYS_SETTING", "audio_effect").append("status", Boolean.valueOf(Preferences.isCloudAudioEffectEnabled())).post();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    /* renamed from: l */
    private void initExtraComponents() {

    }

    /* renamed from: d */
    protected void initSupport() {
        updateUserAgentInfo();
        SearchSqliteDb.init(this);
        //AppRuntimeStatistic.m5273a();
        //AppRuntimeStatistic.m5272a(//AppRuntimeStatistic.EnumC1767a.STARTUP_STATE);
        //StartupStatistic.m4921b("com.sds.android.ttpod.support");
        initExtraComponents();
        //StartupStatistic.m4923a(f5694b);
        new Handler().postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.base.BaseApplication.1
            @Override // java.lang.Runnable
            public void run() {
                TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.base.BaseApplication.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GlobalModule.setContext(BaseApplication.this);
                        GlobalModule.loadGBKToUnicodeData();
                    }
                });
            }
        }, 1000L);
    }

    /* renamed from: e */
    protected void initAppwidget() {
        TTPodConfig.initTTPodConfig(false);
    }

    /* renamed from: f */
    protected void initPushService() {
    }

    /* renamed from: b */
    public void initOnMainProcess() {
        if (isMainPid()) {
            ModuleManager.getInstance().onAllPreDestroy();
            com.sds.android.ttpod.framework.base.ActivityManager.getInstance().stopAllActivity();
            //SEngine.instance();
            //SEngine.unbindFromService(this);
            new Handler().postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.base.BaseApplication.2
                @Override // java.lang.Runnable
                public void run() {
                    ModuleManager.getInstance().unInitModule();
                    //UmengStatisticUtils.m4864c(BaseApplication.getApplication());
                    Process.killProcess(Process.myPid());
                }
            }, 500L);
        }
    }

    /* renamed from: g */
    public boolean isMainPid() {
        return "com.sds.android.ttpod.main".equals(pid) || getPackageName().equals(pid) || pid == null;
    }

    /* renamed from: h */
    protected boolean isSupport() {
        return "com.sds.android.ttpod.support".equals(pid);
    }

    /* renamed from: i */
    protected boolean isAppwidget() {
        return "com.sds.android.ttpod.appwidget".equals(pid);
    }

    /* renamed from: j */
    protected boolean isPushService() {
        return "com.sds.android.ttpod.pushservice".equals(pid);
    }

    /* renamed from: m */
    private String getCurrentPid() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            try {
                String processName = android.app.Application.getProcessName();
                if (processName != null) {
                    return processName;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService(Context.ACTIVITY_SERVICE)).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (Process.myPid() == runningAppProcessInfo.pid) {
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "com.sds.android.ttpod.main";
    }

    /* renamed from: k */
    public boolean isAppInForeground() {
        return isTopActivityInApp() || isMiniLyricShowing();
    }

    /* renamed from: n */
    private boolean isTopActivityInApp() {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) getSystemService(Context.ACTIVITY_SERVICE)).getRunningTasks(1);
        return (runningTasks == null || runningTasks.size() <= 0 || getApplicationInfo().packageName.equals(runningTasks.get(0).topActivity.getPackageName())) ? false : true;
    }

    /* renamed from: o */
    private boolean isMiniLyricShowing() {
        return Preferences.isBackgroundState();
    }

    /* renamed from: p */
    private void updateUserAgentInfo() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        EnvironmentUtils.UUIDConfig.setTid(getUserInfo != null ? getUserInfo.getUserId() : 0L);
    }
}
