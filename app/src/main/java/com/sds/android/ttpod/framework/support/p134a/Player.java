package com.sds.android.ttpod.framework.support.p134a;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

import com.sds.android.cloudapi.ttpod.data.AudioEffectItem;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;

import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.modules.skin.p130c.DateTimeUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportService;
import com.sds.android.ttpod.framework.support.monitor.CallMonitor;
import com.sds.android.ttpod.framework.support.monitor.HeadsetPlugMonitor;
import com.sds.android.ttpod.framework.support.monitor.LockScreenMonitor;
import com.sds.android.ttpod.framework.support.monitor.MediaButtonReceiver;
import com.sds.android.ttpod.media.audiofx.EffectDetect;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.MediaPlayerNotificationInfo;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.media.player.TTAudioTrack;
import java.io.File;

/* renamed from: com.sds.android.ttpod.framework.support.a.f */
/* loaded from: classes.dex */
public final class Player implements HeadsetPlugMonitor.OnHeadsetPlugListener, LockScreenMonitor.OnLockScreenListener, CallMonitor.OnCallStateListener {

    /* renamed from: e */
    private static final String CACHE_MEDIA_PATH = TTPodConfig.getCacheMediaPath();

    /* renamed from: s */
    private static Player instance = null;

    /* renamed from: a */
    private OnMediaItemChangedListener mediaItemChangedListener;

    /* renamed from: b */
    private OnPlayStatusChangedListener playStatusChangedListener;

    /* renamed from: c */
    private OnPlayerTrafficListener trafficListener;

    /* renamed from: d */
    private long currentTimeMillis;

    /* renamed from: i */
    private HeadsetPlugMonitor headsetPlugMonitor;

    /* renamed from: j */
    private CallMonitor callMonitor;

    /* renamed from: k */
    private LockScreenMonitor lockScreenMonitor;

    /* renamed from: l */
    private PlayStatus playStatus;

    /* renamed from: m */
    private MediaPlayerProxy mediaPlayerProxy;

    /* renamed from: n */
    private PowerManager.WakeLock wakeLock;

    /* renamed from: o */
    private MediaSelector mediaSelector;

    /* renamed from: p */
    private AudioEffectLoader audioEffectLoader;

    /* renamed from: q */
    private int retryCount;

    /* renamed from: r */
    private int audioSessionId;

    /* renamed from: f */
    private String onlineMediaUrl = null;

    /* renamed from: g */
    private String cacheDirPath = null;

    /* renamed from: h */
    private String cacheMediaPath = "";

    /* renamed from: t */
    private boolean hasAudioFocus = false;

    /* renamed from: u */
    private boolean isPausedByCall = false;

    /* renamed from: v */
    private Context context = null;

    /* renamed from: w */
    private MediaPlayerProxy.OnTrafficListener onTrafficListener = new MediaPlayerProxy.OnTrafficListener() { // from class: com.sds.android.ttpod.framework.support.a.f.2
        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnTrafficListener
        /* renamed from: a */
        public void onTrafficUpdated(long j) {
            if (Player.this.trafficListener != null) {
                Player.this.trafficListener.onPlayerTrafficUpdated(j);
            }
        }
    };

    /* renamed from: x */
    private MediaPlayerProxy.OnPlayerEventListener onPlayerEventListener = new MediaPlayerProxy.OnPlayerEventListener() { // from class: com.sds.android.ttpod.framework.support.a.f.3

        /* renamed from: b */
        private RequestCallback<OnlineMediaItemsResult> retryRequestCallback = new RequestCallback<OnlineMediaItemsResult>() { // from class: com.sds.android.ttpod.framework.support.a.f.3.1
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(OnlineMediaItemsResult onlineMediaItemsResult) {
                if (onlineMediaItemsResult.getDataList().size() > 0) {
                    OnlineMediaItem onlineMediaItem = onlineMediaItemsResult.getDataList().get(0);
                    MediaItem fromOnlineMediaItem = MediaItemUtils.fromOnlineMediaItem(onlineMediaItem);
                    playDataSource(fromOnlineMediaItem.getExtra());
                    OnlineMediaItem.Url getAuditionUrlByNetwork = OnlineMediaItemUtils.getAuditionUrlByNetwork(onlineMediaItem, EnvironmentUtils.DeviceConfig.getNetworkType());
                    if (getAuditionUrlByNetwork != null) {
                        try {
                            Player.this.mediaPlayerProxy.stop();
                            Player.this.mediaPlayerProxy.setDataSource(getAuditionUrlByNetwork.getUrl(), TTPodConfig.getAudioTmp(), fromOnlineMediaItem.getSongID());
                        } catch (Exception e) {
                            Player.this.processPlayError(-100);
                        }
                    }
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(OnlineMediaItemsResult onlineMediaItemsResult) {
                Player.this.processPlayError(-100);
            }
        };

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: a */
        public void onPrepared() {
            Player.this.retryCount = 0;
            MediaItem m2606g = Player.this.getMediaItem();
            if (m2606g != null && m2606g.getStartTime().intValue() != 0) {
                Player.this.mediaPlayerProxy.setPlayRange(m2606g.getStartTime().intValue(), m2606g.getStartTime().intValue() + m2606g.getDuration().intValue());
            }
            int m2640H = Player.this.getMediaItemId();
            if (m2640H != 0) {
                Player.this.mediaPlayerProxy.seekTo(m2640H);
            }
            if (!EffectDetect.usingAudioPlus()) {
                boolean isAudioEffectEnabled = Player.this.audioEffectLoader.isAudioEffectEnabled();
                Player.this.audioEffectLoader.setBoostLimitEnabled(false);
                Player.this.audioEffectLoader.setAudioEffectEnabled((Boolean) false);
                Player.this.audioEffectLoader.setUseCloudEffect((Boolean) false);
                Player.this.audioEffectLoader.loadAudioEffect(m2606g, 0);
                Player.this.audioEffectLoader.setAudioEffectEnabled(Boolean.valueOf(isAudioEffectEnabled));
            } else {
                int audioSessionId = TTAudioTrack.audioSessionId();
                Preferences.setAudioSessionId(audioSessionId);
                Intent intent = new Intent("android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION");
                intent.putExtra("android.media.extra.AUDIO_SESSION", audioSessionId);
                intent.putExtra("android.media.extra.PACKAGE_NAME", Player.this.context.getPackageName());
                Player.this.context.sendBroadcast(intent);
            }
            if (Player.this.callMonitor.isCalling(Player.this.context)) {
                Player.this.mediaPlayerProxy.play();
                return;
            }
            Player.this.playStatus = PlayStatus.STATUS_PLAYING;
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: b */
        public void onPlayStarted() {
            Preferences.getPositionInfo("");
            Player.this.notifyPlayStatusChanged();
            Player.this.acquireWakeLock();
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: c */
        public void onPlayStatusChanged() {
            Player.this.notifyPlayStatusChanged();
            Player.this.releaseWakeLock();
            Player.this.savePlayPosition();
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: d */
        public void onCompleted() {
            //new //SSystemEvent("SYS_PLAY", "next").append("type", "system").post();
            Player.this.notifyPlayStatusChanged();
            Player.this.mediaSelector.selectAutoNext();
            Player.this.notifyMediaItemChanged();
            Player.this.startPlayCurrentMedia();
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: a */
        public void onError(int i, int i2, MediaPlayerNotificationInfo mediaPlayerNotificationInfo) {
            LogUtils.error("Player", "onError:" + i);
            MediaItem m2606g = Player.this.getMediaItem();
            DebugUtils.assertNotNull(m2606g, "playingMediaItem");
            if (m2606g != null) {
                if (!m2606g.isOnline() || !StringUtils.isEmpty(m2606g.getLocalDataSource())) {
                    Player.this.processPlayError(i);
                    //ErrorStatistic.m5244a(i);
                } else if (EnvironmentUtils.DeviceConfig.getNetworkType() == -1) {
                    Player.this.processPlayError(-34);
                } else if (!isRecoverableNetworkError(i) || Player.this.audioSessionId >= 5) {
                    String str = "";
                    String str2 = "";
                    if (mediaPlayerNotificationInfo != null) {
                        str = mediaPlayerNotificationInfo.getURL();
                        str2 = mediaPlayerNotificationInfo.getIP();
                    }
                    if (-12 == i) {
                        Player.this.processPlayError(i);
                        long m8469a = EnvironmentUtils.StorageConfig.getUsableSpace(new File(Player.CACHE_MEDIA_PATH));
                        //ErrorStatistic.m5240a(str, m8469a, getStorageErrorMessage());
                        //new //SSystemEvent("SYS_PLAY", "error").append("uri", str).append("storage_state", getStorageErrorMessage()).append("usable_space", Long.valueOf(m8469a)).append("error_code", Integer.valueOf(i)).post();
                        return;
                    }
                    if (-34 != i) {
                        i2 = i;
                    }
                    Player.this.processPlayError(i2);
                    //ErrorStatistic.m5241a(str, i2, str2);
                } else {
                    retryOnlineMediaUrl(m2606g.getSongID());
                }
            }
        }

        /* renamed from: h */
        private String getStorageErrorMessage() {
            if (!EnvironmentUtils.StorageConfig.isExternalStorageMounted() && !EnvironmentUtils.StorageConfig.isPathWritable(EnvironmentUtils.StorageConfig.getSdcardPath())) {
                return "storage does not exist";
            }
            if (!FileUtils.isDir(TTPodConfig.getTTPodPath())) {
                return "/sdcard/ttpod not exist";
            }
            if (FileUtils.isDir(TTPodConfig.getCachePath())) {
                if (!FileUtils.isDir(Player.CACHE_MEDIA_PATH)) {
                    return "/sdcard/ttpod/cache/media not exist";
                }
                return "/sdcard/ttpod/cache/media exist";
            }
            return "/sdcard/ttpod/cache not exist";
        }

        /* renamed from: a */
        private void retryOnlineMediaUrl(Long l) {
            Player.computeValue(Player.this);
            LogUtils.error("Player", "onError: request Url:" + Player.this.audioSessionId + " songId:" + l);
            if (Player.this.audioSessionId < 4) {
                OnlineMediaItemAPI.getSong(l).executeAsync(this.retryRequestCallback);
            } else {
                OnlineMediaItemAPI.getSongByIp(l).executeAsync(this.retryRequestCallback);
            }
        }

        /* renamed from: a */
        private boolean isRecoverableNetworkError(int i) {
            return i == -34 || i == -21 || i == -6 || i == -15 || i == -36 || i == -57 || i == -54 || i == -18;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void playDataSource(String str) {
            try {
                MediaItem m2655b = Player.this.mediaSelector.getMediaItem();
                if (m2655b != null && !StringUtils.equals(str, m2655b.getExtra())) {
                    m2655b.setExtra(str);
                    MediaStorage.updateMediaItem(Player.this.context, m2655b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: e */
        public void onBufferingStart() {
            if (System.currentTimeMillis() - Player.this.currentTimeMillis > 4000) {
                Player.this.currentTimeMillis = System.currentTimeMillis();
                ReceiverUtils.sendBroadcast(Player.this.context, new Intent(Action.PLAY_BUFFERING_STARTED));
            }
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: f */
        public void onBufferingDone() {
            ReceiverUtils.sendBroadcast(Player.this.context, new Intent(Action.PLAY_BUFFERING_DONE));
        }

        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnPlayerEventListener
        /* renamed from: g */
        public void onSeekCompleted() {
            MediaItem m2606g;
            String m5310C = TTPodConfig.getAudioTmp();
            if (FileUtils.exists(m5310C) && (m2606g = Player.this.getMediaItem()) != null && m2606g.isOnline()) {
                FileUtils.copyFile(TTPodConfig.getSongIdPath(m2606g.getSongID()), m5310C);
            }
        }
    };

    /* renamed from: y */
    private MediaPlayerProxy.OnDurationChangedListener onDurationChangedListener = new MediaPlayerProxy.OnDurationChangedListener() { // from class: com.sds.android.ttpod.framework.support.a.f.4
        @Override // com.sds.android.ttpod.framework.support.p134a.MediaPlayerProxy.OnDurationChangedListener
        /* renamed from: a */
        public void onDurationChanged(int i) {
            MediaItem m2606g = Player.this.getMediaItem();
            if (m2606g != null && m2606g.getStartTime() != null && m2606g.getStartTime().intValue() == 0) {
                Player.this.updateMediaDuration(i);
            }
        }
    };

    /* compiled from: Player.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.f$a */
    /* loaded from: classes.dex */
    public interface OnPlayerTrafficListener {
        /* renamed from: a */
        void onPlayerTrafficUpdated(long j);
    }

    /* compiled from: Player.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.f$b */
    /* loaded from: classes.dex */
    public interface OnMediaItemChangedListener {
        /* renamed from: a */
        void onMediaItemChanged(MediaItem mediaItem);
    }

    /* compiled from: Player.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.f$c */
    /* loaded from: classes.dex */
    public interface OnPlayStatusChangedListener {
        /* renamed from: a */
        void onPlayStatusChanged();
    }

    /* renamed from: n */
    static /* synthetic */ int computeValue(Player player) {
        int i = player.audioSessionId;
        player.audioSessionId = i + 1;
        return i;
    }

    /* renamed from: a */
    public void setOnPlayStatusChangedListener(OnPlayStatusChangedListener interfaceC2056c) {
        this.playStatusChangedListener = interfaceC2056c;
    }

    /* renamed from: a */
    public void setOnMediaItemChangedListener(OnMediaItemChangedListener interfaceC2055b) {
        this.mediaItemChangedListener = interfaceC2055b;
    }

    /* renamed from: a */
    public void setOnPlayerTrafficListener(OnPlayerTrafficListener interfaceC2054a) {
        this.trafficListener = interfaceC2054a;
    }

    /* renamed from: a */
    public void setProxyServerParameter(String str, int i, String str2, boolean z) {
        LogUtils.debug("Player", "unicom flow setProxyServerParameter ip:" + str + " port:" + i + " authenkey:" + str2 + " useProxy:" + z);
        this.mediaPlayerProxy.setProxyServer(str, i, str2, z);
    }

    /* renamed from: a */
    public boolean handleIntent(Intent intent) {
        if (intent == null) {
            throw new NullPointerException("intent should not be null!");
        }
        String stringExtra = intent.getStringExtra("command");
        MediaItem m2655b = this.mediaSelector.getMediaItem();
        if ("start_command".equals(stringExtra)) {
            if (m2655b != null) {
                if (m2655b.isOnline()) {
                    //OnlineMediaStatistic.m5041b(m2655b.getSongID().longValue(), 1);
                }
                notifyMediaItemChanged();
                startPlayCurrentMedia();
            } else {
                playNext();
            }
            this.audioEffectLoader.loadAudioEffect(this.mediaSelector.getMediaItem(), 0);
        } else if ("previous_command".equals(stringExtra)) {
            if (m2655b != null && m2655b.isOnline()) {
                //OnlineMediaStatistic.m5041b(m2655b.getSongID().longValue(), 1);
            }
            playPrevious();
        } else if ("next_command".equals(stringExtra)) {
            if (m2655b != null && m2655b.isOnline()) {
                //OnlineMediaStatistic.m5041b(m2655b.getSongID().longValue(), 1);
            }
            playNext();
        } else if ("pause_command".equals(stringExtra)) {
            requestAudioFocusIfNeeded();
        } else if ("resume_command".equals(stringExtra)) {
            pause();
        } else if ("play_command".equals(stringExtra)) {
            this.retryCount = 0;
            MediaItem mediaItem = (MediaItem) intent.getExtras().get("mediaItem");
            if (mediaItem != null) {
                playSelectedMedia();
                this.mediaSelector.setCurrentMediaItem(mediaItem);
                notifyMediaItemChanged();
            }
            if (!StringUtils.isEmpty(intent.getStringExtra("group")) || !StringUtils.isEmpty(intent.getStringExtra("media_source"))) {
                this.mediaSelector.selectMedia(intent.getStringExtra("group"), intent.getStringExtra("media_source"));
            }
            startPlayCurrentMedia();
        } else if ("sync_command".equals(stringExtra)) {
            String stringExtra2 = intent.getStringExtra("group");
            String stringExtra3 = intent.getStringExtra("media_source");
            if (StringUtils.equals(stringExtra2, MediaStorage.GROUP_ID_FAV) || stringExtra2.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX)) {
                TTPodUser getUserInfo = Preferences.getUserInfo();
                EnvironmentUtils.UUIDConfig.setTid(getUserInfo != null ? getUserInfo.getUserId() : 0L);
            }
            MediaItem mediaItem2 = (MediaItem) intent.getExtras().get("mediaItem");
            if ((mediaItem2 != null && !mediaItem2.equals(this.mediaSelector.getMediaItem())) || !StringUtils.equals(Preferences.getLocalGroupId(), stringExtra2)) {
                this.mediaSelector.setCurrentMediaItem(mediaItem2);
                notifyMediaItemChanged();
            }
            this.mediaSelector.selectMedia(stringExtra2, stringExtra3 == null ? Preferences.getMediaId() : stringExtra3);
        } else if ("play_pause_command".equals(stringExtra)) {
            togglePlayPause();
        } else if ("stop_command".equals(stringExtra)) {
            stop();
        } else if ("reload_all_audioeffect_command".equals(stringExtra)) {
            reloadAllAudioEffects();
        } else if ("reload_audioeffect_command".equals(stringExtra)) {
            reloadAudioEffect(intent.getIntExtra("effect_type", 0));
        } else if (!"reset_audioeffect_command".equals(stringExtra)) {
            return false;
        } else {
            resetAudioEffect();
        }
        return true;
    }

    /* renamed from: a */
    public void playMedia(String str, String str2) {
        if (StringUtils.equals(str, MediaStorage.GROUP_ID_FAV) || str.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX)) {
            TTPodUser getUserInfo = Preferences.getUserInfo();
            EnvironmentUtils.UUIDConfig.setTid(getUserInfo != null ? getUserInfo.getUserId() : 0L);
        }
        if (!StringUtils.equals(Preferences.getLocalGroupId(), str)) {
            notifyMediaItemChanged();
        }
        MediaSelector mediaSelector = this.mediaSelector;
        if (str2 == null) {
            str2 = Preferences.getMediaId();
        }
        mediaSelector.selectMedia(str, str2);
    }

    /* renamed from: s */
    private void registerMonitors() {
        this.headsetPlugMonitor = new HeadsetPlugMonitor();
        this.headsetPlugMonitor.setOnHeadsetPlugListener(this);
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(this.context, this.headsetPlugMonitor, HeadsetPlugMonitor.createIntentFilter());
        this.callMonitor = new CallMonitor();
        this.callMonitor.register(this.context, this);
        this.lockScreenMonitor = new LockScreenMonitor(this);
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(this.context, this.lockScreenMonitor, LockScreenMonitor.createIntentFilter());
        MediaButtonReceiver.registerMediaButtonEvent();
    }

    /* renamed from: t */
    private void unregisterMonitors() {
        this.headsetPlugMonitor.setOnHeadsetPlugListener((HeadsetPlugMonitor.OnHeadsetPlugListener) null);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(this.context, this.headsetPlugMonitor);
        this.callMonitor.register(this.context, (CallMonitor.OnCallStateListener) null);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(this.context, this.lockScreenMonitor);
    }

    /* renamed from: e */
    public static Player getInstance() {
        synchronized (Player.class) {
            if (instance == null) {
                instance = new Player();
            }
        }
        return instance;
    }

    /* renamed from: a */
    public void init(Context context) {
        this.context = context;
        this.mediaPlayerProxy = new MediaPlayerProxy(context);
        this.mediaPlayerProxy.setOnPlayerEventListener(this.onPlayerEventListener);
        this.mediaPlayerProxy.setOnTrafficListener(this.onTrafficListener);
        this.mediaPlayerProxy.setOnDurationChangedListener(this.onDurationChangedListener);
        this.mediaSelector = new MediaSelector(context);
        this.audioEffectLoader = new AudioEffectLoader(context, this.mediaPlayerProxy);
        this.audioEffectLoader.loadAudioEffect(getMediaItem(), 0);
        registerMonitors();
    }

    /* renamed from: f */
    public void release() {
        this.mediaPlayerProxy.setOnPlayerEventListener((MediaPlayerProxy.OnPlayerEventListener) null);
        this.mediaPlayerProxy.setOnTrafficListener((MediaPlayerProxy.OnTrafficListener) null);
        this.mediaPlayerProxy.setOnDurationChangedListener((MediaPlayerProxy.OnDurationChangedListener) null);
        this.mediaPlayerProxy.release();
        if (EffectDetect.usingAudioPlus()) {
            Intent intent = new Intent("android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION");
            intent.putExtra("android.media.extra.AUDIO_SESSION", TTAudioTrack.audioSessionId());
            intent.putExtra("android.media.extra.PACKAGE_NAME", this.context.getPackageName());
            this.context.sendBroadcast(intent);
        }
        unregisterMonitors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void acquireWakeLock() {
        if (this.wakeLock == null) {
            this.wakeLock = ((PowerManager) this.context.getSystemService(Context.POWER_SERVICE)).newWakeLock(1, getClass().getName());
            this.wakeLock.acquire();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void releaseWakeLock() {
        if (this.wakeLock != null) {
            this.wakeLock.release();
            this.wakeLock = null;
        }
    }

    /* renamed from: g */
    public MediaItem getMediaItem() {
        return this.mediaSelector.getMediaItem();
    }

    /* renamed from: h */
    public PlayStatus getPlayStatus() {
        return this.mediaPlayerProxy.getPlayStatus();
    }

    /* renamed from: i */
    public int getPlayPosition() {
        return this.mediaPlayerProxy.getPlayStatus() == PlayStatus.STATUS_STOPPED ? getMediaItemId() : this.mediaPlayerProxy.getPosition();
    }

    /* renamed from: j */
    public float getBufferPercent() {
        return this.mediaPlayerProxy.getBufferPercent();
    }

    /* renamed from: b */
    public void seekTo(int i) {
        if (this.mediaPlayerProxy.getPlayStatus() == PlayStatus.STATUS_STOPPED && getMediaItem() != null) {
            Preferences.getPositionInfo(Preferences.getMediaId() + File.pathSeparator + i);
        } else {
            this.mediaPlayerProxy.seekTo(i);
        }
    }

    /* renamed from: k */
    public int getCurrentIndex() {
        return this.mediaSelector.getCurrentIndex();
    }

    /* renamed from: a */
    public boolean getCurrentFreq(int[] iArr, int i) {
        return this.mediaPlayerProxy.getCurrentFreq(iArr, i);
    }

    /* renamed from: a */
    public boolean getCurrentWave(short[] sArr, int i) {
        return this.mediaPlayerProxy.getCurrentWave(sArr, i);
    }

    /* renamed from: l */
    public String getEqualizerName() {
        return this.audioEffectLoader.getEqualizerName();
    }

    /* renamed from: w */
    private void reloadAllAudioEffects() {
        this.mediaSelector.getMediaItem();
        this.audioEffectLoader.loadAudioEffect((MediaItem) null, 8);
    }

    /* renamed from: x */
    private void resetAudioEffect() {
        this.mediaSelector.getMediaItem();
        this.audioEffectLoader.resetAudioEffect();
    }

    /* renamed from: c */
    private void reloadAudioEffect(int i) {
        this.mediaSelector.getMediaItem();
        this.audioEffectLoader.loadAudioEffect((MediaItem) null, i);
    }

    /* renamed from: m */
    public void stop() {
        savePlayPosition();
        this.mediaPlayerProxy.stop();
        notifyPlayStatusChanged();
    }

    /* renamed from: y */
    private boolean isLowStorageSpace() {
        return EnvironmentUtils.StorageConfig.getUsableSpace(new File(EnvironmentUtils.StorageConfig.getSdcardPath())) < 3145728;
    }

    /* renamed from: z */
    private void ensureCacheDir() {
        if (this.cacheDirPath == null) {
            this.cacheDirPath = this.onlineMediaUrl + File.separator + CACHE_MEDIA_PATH.substring(CACHE_MEDIA_PATH.indexOf("ttpod"));
            FileUtils.createFolder(this.cacheDirPath);
        }
    }

    /* renamed from: n */
    public void startPlayCurrentMedia() {
        MediaItem queryMediaItemBySongID;
        MediaButtonReceiver.reloadMediaButtonMonitorDelay();
        this.audioSessionId = 0;
        try {
            this.mediaPlayerProxy.stop();
            MediaItem m2606g = getMediaItem();
            if (m2606g != null) {
                String localDataSource = m2606g.getLocalDataSource();
                if (StringUtils.isEmpty(localDataSource) && m2606g.getSongID().longValue() > 0 && (queryMediaItemBySongID = MediaStorage.queryMediaItemBySongID(this.context, MediaStorage.GROUP_ID_ALL_LOCAL, m2606g.getSongID())) != null) {
                    localDataSource = queryMediaItemBySongID.getLocalDataSource();
                }
                if (FileUtils.isFile(localDataSource)) {
                    this.mediaPlayerProxy.setDataSource(localDataSource, (Long) null);
                    //LocalMediaStatistic.m5199a(localDataSource, System.nanoTime());
                    //new //SSystemEvent("SYS_PLAY", "start").append("play_type", "local").append("song_id", localDataSource).post();
                } else {
                    if (m2606g.isOnline()) {
                        playMediaItem(m2606g);
                    } else if (m2606g.getID().equals(SecurityUtils.MD5Hex.stringToMD5Hex(m2606g.getExtra()))) {
                        this.mediaPlayerProxy.setDataSource(m2606g.getExtra(), TTPodConfig.getAudioTmp(), (Long) null);
                    } else {
                        processPlayError(-99);
                    }
                    final String getDataSource = this.mediaPlayerProxy.getDataSource();
                    TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.support.a.f.1
                        @Override // java.lang.Runnable
                        public void run() {
                            long m8405g = FileUtils.getFolderSize(Player.CACHE_MEDIA_PATH);
                            if (m8405g > 209715200 || EnvironmentUtils.StorageConfig.getUsableSpace(new File(Player.CACHE_MEDIA_PATH)) <= 52428800) {
                                long j = m8405g - 41943040;
                                long j2 = j > 0 ? j : 0L;
                                String str = Player.CACHE_MEDIA_PATH;
                                if (j2 <= 209715200) {
                                    j2 = 209715200;
                                }
                                FileUtils.limitFolderSize(str, j2, new String[]{TTPodConfig.getAudioTmp(), getDataSource});
                            }
                        }
                    });
                }
            } else {
                releaseWakeLock();
                LogUtils.debug("Player", "PLAYLIST_IS_EMPTY");
                ReceiverUtils.sendBroadcast(this.context, new Intent(Action.PLAYLIST_IS_EMPTY));
            }
            this.hasAudioFocus = true;
        } catch (Exception e) {
            LogUtils.error("Player", "processPlayError above MAX_ERROR_COUNT");
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void playMediaItem(MediaItem mediaItem) {
        String str;
        long longValue = mediaItem.getSongID().longValue();
        int getCurrentIndex = getCurrentIndex() + 1;
        //SSystemEvent //SSystemEvent = //new //SSystemEvent("SYS_PLAY", "start");
        //SSystemEvent.append("song_id", Long.valueOf(longValue));
        String m2926bc = Preferences.getOnlineMediaListGroupName();
        if (!StringUtils.isEmpty(m2926bc) && m2926bc.startsWith("音乐圈_")) {
            //SSystemEvent.append(BaseFragment.KEY_SONG_LIST_ID, m2926bc.substring("音乐圈_".length()));
        }
        //OnlineMediaStatistic.m5050a(longValue, System.nanoTime());
        //OnlineMediaStatistic.m5036c(longValue, getCurrentIndex);
        String str2 = Preferences.getCacheMediaFolderPath() + File.separator + mediaItem.getSongID();
        if (FileUtils.isFile(str2)) {
            new File(str2).setLastModified(System.currentTimeMillis());
            //OnlineMediaStatistic.m5039b(longValue, true);
            //SSystemEvent.append("play_type", "cache").post();
            try {
                this.mediaPlayerProxy.setDataSource(str2, mediaItem.getSongID());
                return;
            } catch (Exception e) {
                LogUtils.error("Player", "processPlayError above MAX_ERROR_COUNT");
                e.printStackTrace();
                return;
            }
        }
        if (isLowStorageSpace()) {
            this.onlineMediaUrl = EnvironmentUtils.StorageConfig.getSecondarySdcardPath(this.context);
            if (SDKVersionUtils.sdkThan19()) {
                this.onlineMediaUrl = EnvironmentUtils.StorageConfig.getDataPath(this.context, EnvironmentUtils.StorageConfig.SdcardType.SECOND_SD_CARD);
            }
            if (StringUtils.isEmpty(this.onlineMediaUrl)) {
                ReceiverUtils.sendBroadcast(this.context, new Intent(Action.PLAY_STATUS_CHANGED).putExtra("play_status", PlayStatus.STATUS_ERROR.ordinal()).putExtra("play_error_code", -5000));
                return;
            } else {
                ensureCacheDir();
                str = this.cacheDirPath;
            }
        } else {
            str = CACHE_MEDIA_PATH;
        }
        if (!str.equals(this.cacheMediaPath)) {
            this.cacheMediaPath = str;
            Preferences.setCacheMediaFolderPath(str);
        }
        //OnlineMediaStatistic.m5039b(longValue, false);
        //SSystemEvent.append("play_type", "online").post();
        OnlineMediaItem.Url getAuditionUrlByNetwork = OnlineMediaItemUtils.getAuditionUrlByNetwork((OnlineMediaItem) JSONUtils.fromJson(mediaItem.getExtra(), OnlineMediaItem.class), EnvironmentUtils.DeviceConfig.getNetworkType());
        if (getAuditionUrlByNetwork != null) {
            try {
                this.mediaPlayerProxy.setDataSource(getAuditionUrlByNetwork.getUrl(), TTPodConfig.getAudioTmp(), mediaItem.getSongID());
            } catch (Exception e2) {
                LogUtils.error("Player", "processPlayError above MAX_ERROR_COUNT");
                e2.printStackTrace();
            }
            updateMediaDuration((int) DateTimeUtils.parseDateTimeMillis(getAuditionUrlByNetwork.getDuration()));
            return;
        }
        processPlayError(-100);
    }

    /* renamed from: A */
    private void prepareAndPlay() {
        try {
            MediaItem m2655b = this.mediaSelector.getMediaItem();
            if (!m2655b.isOnline()) {
                m2655b.setErrorStatus(1);
                MediaStorage.updateMediaItem(this.context, m2655b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void processPlayError(int i) {
        LogUtils.error("Player", "processPlayError");
        if (this.retryCount < 5) {
            this.retryCount++;
            //new //SSystemEvent("SYS_PLAY", "next").append("type", "system").post();
            this.context.startService(new Intent(this.context, SupportService.class).putExtra("command", "next_command"));
        } else {
            releaseWakeLock();
            LogUtils.error("Player", "processPlayError above MAX_ERROR_COUNT");
        }
        Preferences.getPositionInfo("");
        prepareAndPlay();
        ReceiverUtils.sendBroadcast(this.context, new Intent(Action.PLAY_STATUS_CHANGED).putExtra("play_status", PlayStatus.STATUS_ERROR.ordinal()).putExtra("play_error_code", i));
    }

    /* renamed from: B */
    private void requestAudioFocusIfNeeded() {
        if (this.hasAudioFocus) {
            this.mediaPlayerProxy.pause();
        }
    }

    /* renamed from: C */
    private void togglePlayPause() {
        PlayStatus m2690f = this.mediaPlayerProxy.getPlayStatus();
        if (m2690f == PlayStatus.STATUS_PLAYING) {
            requestAudioFocusIfNeeded();
        } else if (m2690f == PlayStatus.STATUS_PAUSED) {
            pause();
        } else if (getMediaItem() == null) {
            playNext();
        } else {
            startPlayCurrentMedia();
        }
    }

    /* renamed from: D */
    private void pause() {
        this.isPausedByCall = false;
        this.mediaPlayerProxy.resume();
    }

    /* renamed from: E */
    private void playPrevious() {
        playSelectedMedia();
        this.mediaSelector.selectPrevious();
        notifyMediaItemChanged();
        startPlayCurrentMedia();
    }

    /* renamed from: F */
    private void playNext() {
        playSelectedMedia();
        this.mediaSelector.selectNext();
        notifyMediaItemChanged();
        startPlayCurrentMedia();
    }

    /* renamed from: G */
    private void playSelectedMedia() {
        if (this.mediaSelector.getMediaItem() != null) {
            Preferences.getPositionInfo("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public int getMediaItemId() {
        if (getMediaItem() != null) {
            String positionInfo = Preferences.getPositionInfo();
            String idPath = getMediaItem().getID() + File.pathSeparator;
            if (StringUtils.isEmpty(positionInfo) || !positionInfo.startsWith(idPath)) {
                return 0;
            }
            try {
                return Integer.valueOf(positionInfo.substring(idPath.length())).intValue();
            } catch (Exception e) {
                return 0;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void savePlayPosition() {
        if (getMediaItem() != null) {
            Preferences.getPositionInfo(getMediaItem().getID() + File.pathSeparator + getPlayPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void updateMediaDuration(int i) {
        getMediaItem().setDuration(Integer.valueOf(i));
        Intent intent = new Intent(Action.UPDATE_MEDIA_DURATION);
        intent.putExtra("media_id", getMediaItem().getID());
        intent.putExtra("media_duration", i);
        ReceiverUtils.sendBroadcast(this.context, intent);
    }

    @Override // com.sds.android.ttpod.framework.support.monitor.HeadsetPlugMonitor.OnHeadsetPlugListener
    /* renamed from: c */
    public void onHeadsetUnplugged() {
        //StatisticUtils.m4909a("startup", "headset", "unplugged", 1L);
        if (Preferences.isHeadsetUnplugAutoStopEnabled()) {
            this.isPausedByCall = true;
            requestAudioFocusIfNeeded();
        }
        ReceiverUtils.sendBroadcast(this.context, new Intent(Action.PLAY_HEADSET_UNPLUG));
        MediaButtonReceiver.reloadMediaButtonMonitorDelay();
    }

    @Override // com.sds.android.ttpod.framework.support.monitor.HeadsetPlugMonitor.OnHeadsetPlugListener
    /* renamed from: d */
    public void onHeadsetPlugged() {
        this.isPausedByCall = false;
        //StatisticUtils.m4909a("startup", "headset", "plugged", 1L);
        if (this.callMonitor.isCalling(this.context)) {
            if (Preferences.isHeadsetPlugAutoPlayEnabled()) {
                PlayStatus m2690f = this.mediaPlayerProxy.getPlayStatus();
                if (m2690f == PlayStatus.STATUS_PAUSED) {
                    pause();
                } else if (m2690f != PlayStatus.STATUS_PLAYING) {
                    startPlayCurrentMedia();
                }
            }
            ReceiverUtils.sendBroadcast(this.context, new Intent(Action.PLAY_HEADSET_PLUG));
        }
        MediaButtonReceiver.reloadMediaButtonMonitorDelay();
    }

    @Override // com.sds.android.ttpod.framework.support.monitor.CallMonitor.OnCallStateListener
    /* renamed from: a */
    public void onCallActive() {
        if (this.playStatus == PlayStatus.STATUS_PLAYING && !this.isPausedByCall) {
            pause();
        }
        this.playStatus = null;
    }

    @Override // com.sds.android.ttpod.framework.support.monitor.CallMonitor.OnCallStateListener
    /* renamed from: b */
    public void onCallIdle() {
        if (this.playStatus == null) {
            this.playStatus = this.mediaPlayerProxy.getPlayStatus();
            if (this.playStatus == PlayStatus.STATUS_PLAYING) {
                requestAudioFocusIfNeeded();
            }
        }
    }

    /* renamed from: o */
    public String getAudioEffectParamJson() {
        return this.audioEffectLoader.getAudioEffectParamJson();
    }

    /* renamed from: p */
    public void loadAudioEffect() {
        this.audioEffectLoader.loadAudioEffect(getMediaItem(), 0);
    }

    /* renamed from: q */
    public void reloadAudioEffectNow() {
        this.audioEffectLoader.reloadAudioEffect();
    }

    /* renamed from: a */
    public void setAudioEffectEnabled(Boolean bool) {
        this.audioEffectLoader.setAudioEffectEnabled(bool);
    }

    /* renamed from: a */
    public void applyAudioEffectItem(String str, boolean z) {
        AudioEffectItem audioEffectItem = (AudioEffectItem) JSONUtils.fromJson(str, AudioEffectItem.class);
        if (audioEffectItem != null) {
            this.audioEffectLoader.applyAudioEffectItem(audioEffectItem, z);
        }
    }

    @Override // com.sds.android.ttpod.framework.support.monitor.LockScreenMonitor.OnLockScreenListener
    /* renamed from: a */
    public void onScreenStateChanged(int i) {
        this.mediaPlayerProxy.setAudioEffectLowDelay(i == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void notifyMediaItemChanged() {
        MediaItem m2606g = getMediaItem();
        if (this.mediaItemChangedListener != null) {
            this.mediaItemChangedListener.onMediaItemChanged(m2606g);
        }
        updateRemoteControlMetadata(m2606g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void notifyPlayStatusChanged() {
        if (this.playStatusChangedListener != null) {
            this.playStatusChangedListener.onPlayStatusChanged();
        }
        updateRemoteControlMetadata(getMediaItem());
    }

    /* renamed from: b */
    private void updateRemoteControlMetadata(MediaItem mediaItem) {
        if (SDKVersionUtils.sdkThan11() && mediaItem != null) {
            this.context.sendStickyBroadcast(new Intent("com.android.music.metachanged").putExtra("id", mediaItem.getID()).putExtra("artist", mediaItem.getArtist()).putExtra("album", mediaItem.getAlbum()).putExtra("track", mediaItem.getTitle()).putExtra("playing", this.mediaPlayerProxy.getPlayStatus() == PlayStatus.STATUS_PLAYING).putExtra("isfavorite", mediaItem.getFav()));
        }
    }
}
