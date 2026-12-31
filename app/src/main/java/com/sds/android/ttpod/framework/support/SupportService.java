package com.sds.android.ttpod.framework.support;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.provider.Settings;
import android.widget.Toast;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;





import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.BitmapUtils;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseService;
import com.sds.android.ttpod.framework.modules.p126h.UnicomFlowUtil;
import com.sds.android.ttpod.framework.p106a.NotificationUtils;
import com.sds.android.ttpod.framework.storage.database.SqliteDbWrapper;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.support.appwidget.AppWidgetManager;
import com.sds.android.ttpod.framework.support.download.DownloadTaskFacade;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.framework.support.download.ManagerWrapper;
import com.sds.android.ttpod.framework.support.minilyric.MiniLyricManager;
import com.sds.android.ttpod.framework.support.monitor.AppInstallMonitor;
import com.sds.android.ttpod.framework.support.monitor.MediaButtonReceiver;
import com.sds.android.ttpod.framework.support.monitor.NetworkBroadcast;
import com.sds.android.ttpod.framework.support.p134a.Player;
import com.sds.android.ttpod.framework.support.search.SearchManager;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.media.text.TTTextUtils;
import java.util.List;

/* loaded from: classes.dex */
public class SupportService extends BaseService implements Player.OnPlayerTrafficListener, Player.OnMediaItemChangedListener, Player.OnPlayStatusChangedListener, SearchManager.OnSearchStateListener {

    /* renamed from: a */
    private static long baseNetworkTraffic;

    /* renamed from: b */
    private AppInstallMonitor appInstallMonitor;

    /* renamed from: c */
    private NetworkBroadcast networkBroadcast;

    /* renamed from: d */
    private SupportServiceStub serviceStub;

    /* renamed from: e */
    private boolean isSleepModeActive = false;

    /* renamed from: f */
    private DownloadTaskFacade downloadTaskFacade = new DownloadTaskFacade(new SqliteDbWrapper(), new ManagerWrapper());

    /* renamed from: g */
    private Preferences.OnPreferenceChangeListener preferenceChangeListener = new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.framework.support.SupportService.1
        @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
        /* renamed from: a */
        public void onPreferenceChanged(PreferencesID preferencesID) {
            if (preferencesID == PreferencesID.IS_HEADSET_CONTROL_ENABLED) {
                MediaButtonReceiver.registerMediaButtonEvent();
            } else if (preferencesID == PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED) {
                if (Preferences.isShowDesktopLyricEnabled()) {
                    MiniLyricManager.getInstance().startMiniLyric(Preferences.getCurrentLyricPath(Player.getInstance().getMediaItem()));
                } else {
                    MiniLyricManager.getInstance().stopMiniLyric();
                }
            } else if (preferencesID == PreferencesID.USER_INFO) {
                TTPodUser getUserInfo = Preferences.getUserInfo();
                EnvironmentUtils.UUIDConfig.setTid(getUserInfo != null ? getUserInfo.getUserId() : 0L);
            } else if (PreferencesID.NOTIFICATION_PRIORITY == preferencesID) {
                SupportService.this.cancelNotification(15121720);
                SupportService.this.updateNotification();
            } else {
                SupportService.this.updateNotification();
            }
        }
    };

    /* renamed from: h */
    private Runnable sleepRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.SupportService.2
        @Override // java.lang.Runnable
        public void run() {
            LogUtils.error("SupportService", "Sleep Runnable");
            handleSleep();
            SupportService.this.performExit();
        }

        /* renamed from: a */
        private void handleSleep() {
            try {
                LogUtils.error("SupportService", "handleSleep");
                if (Preferences.isAirplaneWhileSleepingEnabled()) {
                    Settings.System.putInt(BaseApplication.getApplication().getContentResolver(), "airplane_mode_on", 1);
                    BaseApplication.getApplication().sendBroadcast(new Intent("android.intent.action.AIRPLANE_MODE").putExtra("state", true));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            LogUtils.error("SupportService", "sleep goodbye");
            Toast.makeText(BaseApplication.getApplication(), R.string.sleep_goodbye, Toast.LENGTH_SHORT).show();
        }
    };

    /* renamed from: i */
    private Handler handler = new Handler();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (this.serviceStub == null) {
            this.serviceStub = new SupportServiceStub(this);
        }
        return this.serviceStub;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.downloadTaskFacade.init();
        //OnlineMediaStatistic.m5045a(Preferences.getOnlineOrigin());
        initComponents();
        MediaItem m2606g = Player.getInstance().getMediaItem();
        if (m2606g != null) {
            broadcastMediaItemChanged(m2606g);
        }
        sendBroadcast(new Intent(Action.LAUNCHER).setPackage(getPackageName()));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            handleNotificationClickStatistic(intent);
            dispatchCommandIntent(intent);
        }
        return super.onStartCommand(intent, i, i2);
    }

    /* renamed from: a */
    private void dispatchCommandIntent(Intent intent) {
        if (!handleExitCommand(intent) && !Player.getInstance().handleIntent(intent) && !AppWidgetManager.getInstance().handleIntent(intent) && !MiniLyricManager.getInstance().handleIntent(intent)) {
            SearchManager.getInstance().handleIntent(intent);
        }
    }

    /* renamed from: b */
    private boolean handleExitCommand(Intent intent) {
        if (StringUtils.equals(intent.getStringExtra("command"), "exit_command")) {
            performExit();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void performExit() {
        UnicomFlowUtil.cancelProxyNotification();
        LogUtils.error("SupportService", "handle intent exit");
        stopSleepMode();
        if (Player.getInstance().getPlayStatus() != PlayStatus.STATUS_STOPPED) {
            Player.getInstance().stop();
        }
        this.downloadTaskFacade.stopAll();
        sendBroadcast(new Intent(Action.EXIT).setPackage(getPackageName()));
        stopSelf();
    }

    /* renamed from: c */
    private void handleNotificationClickStatistic(Intent intent) {
        if (isFromNotification(intent)) {
            String stringExtra = intent.getStringExtra("command");
            if (StringUtils.equals(stringExtra, "play_pause_command")) {
                PlayStatus getPlayStatus = Player.getInstance().getPlayStatus();
                if (getPlayStatus == PlayStatus.STATUS_PLAYING) {
                    //LocalStatistic.m5095k();
                    //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_NOTIFY_PAUSE.getValue(), SPage.PAGE_SETTING_NOTIFICATION.getValue(), SPage.PAGE_NONE.getValue()).post();
                } else if (getPlayStatus == PlayStatus.STATUS_PAUSED || getPlayStatus == PlayStatus.STATUS_STOPPED) {
                    //LocalStatistic.m5096j();
                    //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_NOTIFY_START.getValue(), SPage.PAGE_SETTING_NOTIFICATION.getValue(), SPage.PAGE_NONE.getValue()).post();
                }
            } else if (StringUtils.equals(stringExtra, "previous_command")) {
                //LocalStatistic.m5098h();
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_NOTIFY_PREV.getValue(), SPage.PAGE_SETTING_NOTIFICATION.getValue(), SPage.PAGE_NONE.getValue()).post();
            } else if (StringUtils.equals(stringExtra, "next_command")) {
                //LocalStatistic.m5097i();
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_NOTIFY_NEXT.getValue(), SPage.PAGE_SETTING_NOTIFICATION.getValue(), SPage.PAGE_NONE.getValue()).post();
            } else if (StringUtils.equals(stringExtra, "exit_command")) {
                //LocalStatistic.m5086t();
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_NOTIFY_EXIT.getValue(), SPage.PAGE_SETTING_NOTIFICATION.getValue(), SPage.PAGE_NONE.getValue()).post();
            }
        }
    }

    /* renamed from: d */
    private boolean isFromNotification(Intent intent) {
        return StringUtils.equals(intent == null ? null : intent.getStringExtra("key_origin"), "notification");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();

        releaseComponents();
        cancelNotification(15121720);
        NotificationUtils.cancelPlayerNotification();
        //AppRuntimeStatistic.m5272a(//AppRuntimeStatistic.EnumC1767a.EXIT_STATE);
        //SSystemEvent //SSystemEvent = //new //SSystemEvent("SYS_STARTUP", "exit");
        //SSystemEvent.setPostStrategy(SPostStrategy.IMMEDIATELAY_WRITE_FILE);
        //SSystemEvent.post();
        //SEngine.unbindFromService(getApplicationContext());
        //StatisticUtils.m4918a();
        Process.killProcess(Process.myPid());
    }

    /* renamed from: p */
    private void initComponents() {
        Player.getInstance().init(getApplication());
        Player.getInstance().setOnMediaItemChangedListener((Player.OnMediaItemChangedListener) this);
        Player.getInstance().setOnPlayStatusChangedListener((Player.OnPlayStatusChangedListener) this);
        Player.getInstance().setOnPlayerTrafficListener((Player.OnPlayerTrafficListener) this);
        SearchManager.getInstance().setOnSearchStateListener(this);
        AppWidgetManager.getInstance().init();
        MiniLyricManager.getInstance().init();
        Preferences.registerPreferenceChangeListener(PreferencesID.IS_SHOW_NOTIFICATION_WHILE_PAUSED_ENABLED, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.IS_SHOW_PREVIOUS_IN_NOTIFICATION_ENABLED, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.IS_SHOW_CLOSE_IN_NOTIFICATION_ENABLED, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.IS_HEADSET_CONTROL_ENABLED, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.USER_INFO, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.NOTIFICATION_PRIORITY, this.preferenceChangeListener);
        this.appInstallMonitor = new AppInstallMonitor();
        this.networkBroadcast = new NetworkBroadcast(this);
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(this, this.appInstallMonitor, AppInstallMonitor.createIntentFilter());
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(this, this.networkBroadcast, NetworkBroadcast.createIntentFilter());
    }

    /* renamed from: q */
    private void releaseComponents() {
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(this, this.appInstallMonitor);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(this, this.networkBroadcast);
        this.appInstallMonitor = null;
        this.networkBroadcast = null;
        Preferences.unregisterPreferenceChangeListener(PreferencesID.IS_SHOW_NOTIFICATION_WHILE_PAUSED_ENABLED, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.IS_SHOW_PREVIOUS_IN_NOTIFICATION_ENABLED, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.IS_SHOW_CLOSE_IN_NOTIFICATION_ENABLED, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.IS_HEADSET_CONTROL_ENABLED, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.USER_INFO, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.NOTIFICATION_PRIORITY, this.preferenceChangeListener);
        SearchManager.getInstance().setOnSearchStateListener((SearchManager.OnSearchStateListener) null);
        SearchManager.getInstance().release();
        MiniLyricManager.getInstance().unInit();
        AppWidgetManager.getInstance().release();
        Player.getInstance().setOnPlayStatusChangedListener((Player.OnPlayStatusChangedListener) null);
        Player.getInstance().setOnMediaItemChangedListener((Player.OnMediaItemChangedListener) null);
        Player.getInstance().setOnPlayerTrafficListener((Player.OnPlayerTrafficListener) null);
        Player.getInstance().release();
    }

    @Override // com.sds.android.ttpod.framework.support.p134a.Player.OnMediaItemChangedListener
    /* renamed from: a */
    public void onMediaItemChanged(MediaItem mediaItem) {
        recordRecentlyPlayed(Preferences.getLocalGroupId(), mediaItem);
        broadcastMediaItemChanged(mediaItem);
        showPlayerNotification();
    }

    @Override // com.sds.android.ttpod.framework.support.p134a.Player.OnPlayerTrafficListener
    /* renamed from: a */
    public void onPlayerTrafficUpdated(long j) {
        if (HttpRequest.hasNetwork()) {
            baseNetworkTraffic += j;
            LogUtils.debug("SupportService", "unicom flow play flow changed: flowSize:" + j + "  totalSize:" + baseNetworkTraffic);
        }
    }

    /* renamed from: b */
    private void broadcastMediaItemChanged(MediaItem mediaItem) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("mediaItem", mediaItem);
        Intent intent = new Intent(Action.PLAY_MEDIA_CHANGED);
        intent.setPackage(getPackageName());
        intent.putExtra("song_title", mediaItem != null ? mediaItem.getTitle() : "");
        intent.putExtra("play_status", Player.getInstance().getPlayStatus().ordinal());
        intent.putExtras(bundle);
        sendBroadcast(intent);
    }

    @Override // com.sds.android.ttpod.framework.support.p134a.Player.OnPlayStatusChangedListener
    /* renamed from: a */
    public void onPlayStatusChanged() {
        LogUtils.debug("SupportService", "onPlayStatusChanged");
        MediaItem m2606g = Player.getInstance().getMediaItem();
        Intent intent = new Intent(Action.PLAY_STATUS_CHANGED);
        intent.setPackage(getPackageName());
        intent.putExtra("play_status", Player.getInstance().getPlayStatus().ordinal());
        intent.putExtra("song_title", m2606g != null ? m2606g.getTitle() : "");
        sendBroadcast(intent);
        updateNotification();
    }

    @Override // com.sds.android.ttpod.framework.support.search.SearchManager.OnSearchStateListener
    /* renamed from: b */
    public void onSearchResultUpdated() {
        updateNotification();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void stopPlay() {
        Player.getInstance().stop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int getPlayStatusOrdinal() {
        return Player.getInstance().getPlayStatus().ordinal();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int getPlayPosition() {
        return Player.getInstance().getPlayPosition();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public float getBufferPercent() {
        return Player.getInstance().getBufferPercent();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void seekTo(int i) {
        Player.getInstance().seekTo(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int getCurrentIndex() {
        return Player.getInstance().getCurrentIndex();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean getCurrentFreq(int[] iArr, int i) {
        return Player.getInstance().getCurrentFreq(iArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean getCurrentWave(short[] sArr, int i) {
        return Player.getInstance().getCurrentWave(sArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public String getEqualizerName() {
        return Player.getInstance().getEqualizerName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void loadAudioEffect() {
        Player.getInstance().loadAudioEffect();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void reloadAudioEffect() {
        Player.getInstance().reloadAudioEffectNow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setAudioEffectEnabled(boolean z) {
        Player.getInstance().setAudioEffectEnabled(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void applyAudioEffectItem(String str, boolean z) {
        Player.getInstance().applyAudioEffectItem(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void pauseDownloadGroup(String str) {
        this.downloadTaskFacade.pauseDownloadGroup(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void resumeDownloadGroup(String str) {
        this.downloadTaskFacade.resumeDownloadGroup(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void addDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        this.downloadTaskFacade.addDownloadTask(downloadTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public DownloadTaskInfo cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        return this.downloadTaskFacade.cancelDownloadTask(downloadTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public DownloadTaskInfo removeDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        return this.downloadTaskFacade.removeDownloadTask(downloadTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int getDownloadTaskProgress(DownloadTaskInfo downloadTaskInfo) {
        return this.downloadTaskFacade.getDownloadTaskProgress(downloadTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<DownloadTaskInfo> getDownloadTaskListByTypes(int[] iArr) {
        return this.downloadTaskFacade.getDownloadTaskListByTypes(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void startSleepMode(long j) {
        LogUtils.error("SupportService", "startSleepMode");
        this.handler.removeCallbacks(this.sleepRunnable);
        this.handler.postDelayed(this.sleepRunnable, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void stopSleepMode() {
        LogUtils.error("SupportService", "stopSleepMode");
        this.handler.removeCallbacks(this.sleepRunnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public String getAudioEffectParamJson() {
        return Player.getInstance().getAudioEffectParamJson();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public MediaItem getCurrentMediaItem() {
        return Player.getInstance().getMediaItem();
    }

    /* renamed from: a */
    public void bindProxyServer(String str, int i, int i2, String username, String password, boolean z) {
        LogUtils.debug("SupportService", "unicom flow Support Service bindProxy:" + z);
        this.isSleepModeActive = z;
        if (z) {
            HttpRequest.setData(str, i, username, password);
        }
        HttpRequest.setProxy(z);
        Player.getInstance().setProxyServerParameter(str, i2, UnicomFlowUtil.encryptParam(username, password), z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public long getNetworkTraffic() {
        long m8718a = baseNetworkTraffic + HttpRequest.getContentLength() ;
        LogUtils.debug("SupportService", "unicom flow support http proxy:" + HttpRequest.isProxy() + "  service proxy:" + this.isSleepModeActive);
        LogUtils.debug("SupportService", "unicom flow get flow size :" + m8718a);
        return m8718a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void setNetworkTraffic(long j) {
        baseNetworkTraffic = j;
        HttpRequest.setContentLength(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void updateNotification() {
        if (Player.getInstance().getPlayStatus() == PlayStatus.STATUS_PAUSED && !Preferences.isShowNotificationWhilePausedEnabled()) {
            cancelNotification(15121720);
            return;
        }
        MediaItem m2606g = Player.getInstance().getMediaItem();
        if (m2606g != null) {
            startForegroundNotification(15121720, buildPlayerNotification((String) null, m2606g));
        }
    }

    /* renamed from: s */
    private void showPlayerNotification() {
        MediaItem m2606g = Player.getInstance().getMediaItem();
        if (m2606g != null) {
            String title = m2606g.getTitle();
            String artist = m2606g.getArtist();
            if (TTTextUtils.isValidateMediaString(artist)) {
                title = artist + " - " + title;
            }
            startForegroundNotification(15121720, buildPlayerNotification(title, m2606g));
        }
    }

    /* renamed from: a */
    private Notification buildPlayerNotification(String str, MediaItem mediaItem) {
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        PendingIntent pendingIntent3;
        PendingIntent pendingIntent4;
        Bitmap bitmap;
        Throwable th;
        DebugUtils.assertNotNull(mediaItem, "mediaItem");
        if (SDKVersionUtils.sdkThan14()) {
            pendingIntent4 = PendingIntent.getService(BaseApplication.getApplication(), 0, new Intent(BaseApplication.getApplication(), SupportService.class).setAction("previous_command").putExtra("command", "previous_command").putExtra("key_origin", "notification"), PendingIntent.FLAG_IMMUTABLE);
            pendingIntent3 = PendingIntent.getService(BaseApplication.getApplication(), 0, new Intent(BaseApplication.getApplication(), SupportService.class).setAction("play_pause_command").putExtra("command", "play_pause_command").putExtra("key_origin", "notification"), PendingIntent.FLAG_IMMUTABLE);
            pendingIntent2 = PendingIntent.getService(BaseApplication.getApplication(), 0, new Intent(BaseApplication.getApplication(), SupportService.class).setAction("next_command").putExtra("command", "next_command").putExtra("key_origin", "notification"), PendingIntent.FLAG_IMMUTABLE);
            pendingIntent = PendingIntent.getService(BaseApplication.getApplication(), 0, new Intent(BaseApplication.getApplication(), SupportService.class).setAction("exit_command").putExtra("command", "exit_command").putExtra("key_origin", "notification"), PendingIntent.FLAG_IMMUTABLE);
        } else {
            pendingIntent = null;
            pendingIntent2 = null;
            pendingIntent3 = null;
            pendingIntent4 = null;
        }
        String substring = SearchManager.getInstance().getCurrentMediaId().startsWith(mediaItem.getID()) ? SearchManager.getInstance().getCurrentMediaId().substring(mediaItem.getID().length()) : null;
        try {
            Bitmap m8445a = StringUtils.isEmpty(substring) ? null : BitmapUtils.decodeSquareBitmap(substring, DisplayUtils.dp2px(128));
            if (m8445a == null) {
                try {
                    m8445a = BitmapFactory.decodeResource(getResources(), SDKVersionUtils.sdkThan11() ? R.drawable.img_notification_artist_default_hashoneycomb : R.drawable.img_notification_artist_default, null);
                } catch (Throwable th2) {
                    bitmap = m8445a;
                    th = th2;
                    th.printStackTrace();
                    Notification createPlayerNotification = NotificationUtils.createPlayerNotification(BaseApplication.getApplication()
                            , Player.getInstance().getPlayStatus(), mediaItem.getTitle()
                            , TTTextUtils.validateString(getApplicationContext(), mediaItem.getArtist())
                            , TTTextUtils.validateString(getApplicationContext(), mediaItem.getAlbum())
                            , bitmap, PendingIntent.getActivity(this, 0
                                    , new Intent(Action.START_ENTRY).setPackage(getPackageName()).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK), PendingIntent.FLAG_IMMUTABLE)
                            , pendingIntent4, pendingIntent3, pendingIntent2, pendingIntent);
                    createPlayerNotification.flags |= 32;
                    createPlayerNotification.tickerText = str;
                    return createPlayerNotification;
                }
            }
            bitmap = m8445a;
        } catch (Throwable th3) {
            bitmap = null;
            th = th3;
        }
        Notification notification = NotificationUtils.createPlayerNotification(BaseApplication.getApplication(), Player.getInstance().getPlayStatus(), mediaItem.getTitle(), TTTextUtils.validateString(getApplicationContext(), mediaItem.getArtist()), TTTextUtils.validateString(getApplicationContext(), mediaItem.getAlbum()), bitmap, PendingIntent.getActivity(this, 0, new Intent(Action.START_ENTRY).setPackage(getPackageName()).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                , PendingIntent.FLAG_IMMUTABLE), pendingIntent4, pendingIntent3, pendingIntent2, pendingIntent);
        notification.flags |= 32;
        notification.tickerText = str;
        return notification;
    }

    /* renamed from: b */
    private void recordRecentlyPlayed(String str, MediaItem mediaItem) {
        if (!StringUtils.equals(str, MediaStorage.GROUP_ID_RECENTLY_PLAY) && mediaItem != null) {
            List<String> queryMediaIDs = MediaStorage.queryMediaIDs(this, MediaStorage.GROUP_ID_RECENTLY_PLAY, MediaStorage.MEDIA_ORDER_BY_PLAY_TIME_DESC);
            if (queryMediaIDs.size() >= 100) {
                MediaStorage.deleteMediaItem(this, MediaStorage.GROUP_ID_RECENTLY_PLAY, queryMediaIDs.get(queryMediaIDs.size() - 1));
            }
            mediaItem.setDateLastPlayInMills(Long.valueOf(System.currentTimeMillis()));
            if (!StringUtils.equals(mediaItem.getGroupID(), MediaStorage.GROUP_ID_ONLINE_TEMPORARY)) {
                MediaStorage.updateMediaItem(this, mediaItem);
            }
            MediaStorage.deleteMediaItem(this, MediaStorage.GROUP_ID_RECENTLY_PLAY, mediaItem.getID());
            MediaStorage.insertMediaItem(this, MediaStorage.GROUP_ID_RECENTLY_PLAY, mediaItem);
        }
    }
}
