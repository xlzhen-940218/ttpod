package com.sds.android.ttpod.framework.support.p134a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;


import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.audiofx.IEffectHandle;
import com.sds.android.ttpod.media.audiofx.SystemEffectHandle;
import com.sds.android.ttpod.media.audiofx.TTEffectHandle;
import com.sds.android.ttpod.media.audiofx.TTEqualizer;
import com.sds.android.ttpod.media.player.IMediaPlayer;
import com.sds.android.ttpod.media.player.MediaPlayerNotificationInfo;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.media.player.SystemMediaPlayer;
import com.sds.android.ttpod.media.player.TTMediaPlayer;

import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;

/* renamed from: com.sds.android.ttpod.framework.support.a.b */
/* loaded from: classes.dex */
public final class MediaPlayerProxy {

    /* renamed from: d */
    private boolean isEnabled;

    /* renamed from: f */
    private String text;

    /* renamed from: g */
    private int stateValue;

    /* renamed from: h */
    private String text2;

    /* renamed from: k */
    private float ratio;

    /* renamed from: l */
    private float ratio2;

    /* renamed from: o */
    private String text3;

    /* renamed from: p */
    private Long fieldVal;

    /* renamed from: q */
    private volatile TTMediaPlayer ttMediaPlayer;

    /* renamed from: r */
    private SystemMediaPlayer systemMediaPlayer;

    /* renamed from: s */
    private IMediaPlayer iMediaPlayer;

    /* renamed from: v */
    private IEffectHandle iEffectHandle;

    /* renamed from: w */
    private final byte[] byteArray;

    /* renamed from: x */
    private OnPlayerEventListener onPlayerEventListener;

    /* renamed from: y */
    private OnTrafficListener onTrafficListener;

    /* renamed from: z */
    private OnDurationChangedListener onDurationChangedListener;

    /* renamed from: a */
    private short[] shortArray = new short[512];

    /* renamed from: b */
    private VolumeFader volumeFader = new VolumeFader();

    /* renamed from: c */
    private int stateValue2 = 0;

    /* renamed from: e */
    private float ratio3 = 1.0f;

    /* renamed from: i */
    private boolean isEnabled2 = false;

    /* renamed from: j */
    private boolean isEnabled3 = false;

    /* renamed from: m */
    private String text4 = "";

    /* renamed from: n */
    private PlayStatus playStatus = PlayStatus.STATUS_STOPPED;

    /* renamed from: t */
    private volatile TTEffectHandle ttEffectHandle = null;

    /* renamed from: u */
    private SystemEffectHandle systemEffectHandle = null;

    /* renamed from: A */
    private TTMediaPlayer.OnMediaPlayerNotifyEventListener onMediaPlayerNotifyEventListener = new TTMediaPlayer.OnMediaPlayerNotifyEventListener() { // from class: com.sds.android.ttpod.framework.support.a.b.1
        @Override // com.sds.android.ttpod.media.player.TTMediaPlayer.OnMediaPlayerNotifyEventListener
        public void onMediaPlayerNotify(int i, int i2, int i3, Object obj) {
            LogUtils.debug("MediaPlayerProxy", "MsgId:" + i);
            switch (i) {
                case 1:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_PREPARE");
                    MediaPlayerProxy.this.resetEffects();
                    return;
                case 2:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_PLAY");
                    MediaPlayerProxy.this.playStatus = PlayStatus.STATUS_PLAYING;
                    MediaPlayerProxy.this.setChannelBalance(Preferences.getChannelBalance());
                    if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                        MediaPlayerProxy.this.onPlayerEventListener.onPlayStarted();
                        return;
                    }
                    return;
                case 3:
                    MediaPlayerProxy.this.notifyCompleted();
                    return;
                case 4:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_PAUSE");
                    return;
                case 5:
                    if (MediaPlayerProxy.this.onTrafficListener != null) {
                        MediaPlayerProxy.this.onTrafficListener.onTrafficUpdated(i3);
                    }
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_CLOSE");
                    return;
                case 6:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_EXCEPTION");
                    MediaPlayerProxy.this.notifyError(i2, i3, (MediaPlayerNotificationInfo) obj);
                    return;
                case 7:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_UPDATE_DURATION");
                    if (MediaPlayerProxy.this.onDurationChangedListener != null) {
                        MediaPlayerProxy.this.onDurationChangedListener.onDurationChanged(MediaPlayerProxy.this.iMediaPlayer.duration());
                    }
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5023j(MediaPlayerProxy.this.f7049p.longValue(), MediaPlayerProxy.this.f7052s.duration() / 1000);
                        //new //SSystemEvent("SYS_PLAY", "update_duration").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).append("duration", Integer.valueOf(MediaPlayerProxy.this.f7052s.duration() / 1000)).post();
                        return;
                    }
                    return;
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                default:
                    return;
                case 16:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_BUFFERING_START");
                    if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                        MediaPlayerProxy.this.onPlayerEventListener.onBufferingStart();
                    }
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5051a(MediaPlayerProxy.this.f7049p.longValue(), MediaPlayerProxy.this.getPosition());
                        //new //SSystemEvent("SYS_PLAY", "block_start").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 17:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_BUFFERING_DONE");
                    if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                        MediaPlayerProxy.this.onPlayerEventListener.onBufferingDone();
                    }
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //new //SSystemEvent("SYS_PLAY", "block_done").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 18:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_DNS_DONE");
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5025h(MediaPlayerProxy.this.f7049p.longValue(), System.nanoTime());
                        //new //SSystemEvent("SYS_PLAY", "dns_done").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 19:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_CONNECT_DONE");
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5024i(MediaPlayerProxy.this.f7049p.longValue(), System.nanoTime());
                        //new //SSystemEvent("SYS_PLAY", "connect_done").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 20:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_HTTP_HEADER_RECEIVED");
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5026g(MediaPlayerProxy.this.f7049p.longValue(), System.nanoTime());
                        //new //SSystemEvent("SYS_PLAY", "header_received").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 21:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_START_RECEIVE_DATA");
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5022k(MediaPlayerProxy.this.f7049p.longValue(), System.nanoTime());
                        //new //SSystemEvent("SYS_PLAY", "receive_data_start").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 22:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_PREFETCH_COMPLETED");
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5030e(MediaPlayerProxy.this.f7049p.longValue(), System.nanoTime());
                        //new //SSystemEvent("SYS_PLAY", "receive_data_end").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
                case 23:
                    LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_CACHE_COMPLETED");
                    if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                        MediaPlayerProxy.this.onPlayerEventListener.onSeekCompleted();
                    }
                    if (MediaPlayerProxy.this.fieldVal != null) {
                        //OnlineMediaStatistic.m5035c(MediaPlayerProxy.this.f7049p.longValue(), System.nanoTime());
                        //new //SSystemEvent("SYS_PLAY", "cache_done").append("song_id", MediaPlayerProxy.this.f7049p).append("play_type", MediaPlayerProxy.this.f7046m).post();
                        return;
                    }
                    return;
            }
        }
    };

    /* renamed from: B */
    private MediaPlayer.OnPreparedListener onPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: com.sds.android.ttpod.framework.support.a.b.2
        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (MediaPlayerProxy.this.stateValue2 != 0) {
                MediaPlayerProxy.this.iMediaPlayer.setPosition(MediaPlayerProxy.this.stateValue2);
                MediaPlayerProxy.this.stateValue2 = 0;
            }
            if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                MediaPlayerProxy.this.onPlayerEventListener.onPrepared();
            }
        }
    };

    /* renamed from: C */
    private MediaPlayer.OnCompletionListener onCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.sds.android.ttpod.framework.support.a.b.3
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            MediaPlayerProxy.this.playStatus = PlayStatus.STATUS_STOPPED;
            if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                MediaPlayerProxy.this.onPlayerEventListener.onCompleted();
            }
        }
    };

    /* renamed from: D */
    private MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.sds.android.ttpod.framework.support.a.b.4
        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        }
    };

    /* renamed from: E */
    private MediaPlayer.OnErrorListener onErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.sds.android.ttpod.framework.support.a.b.5
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            MediaPlayerProxy.this.playStatus = PlayStatus.STATUS_STOPPED;
            if (MediaPlayerProxy.this.onPlayerEventListener != null) {
                MediaPlayerProxy.this.onPlayerEventListener.onError(i, 0, null);
                return true;
            }
            return true;
        }
    };

    /* compiled from: MediaPlayerProxy.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.b$a */
    /* loaded from: classes.dex */
    public interface OnTrafficListener {
        /* renamed from: a */
        void onTrafficUpdated(long j);
    }

    /* compiled from: MediaPlayerProxy.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.b$b */
    /* loaded from: classes.dex */
    public interface OnDurationChangedListener {
        /* renamed from: a */
        void onDurationChanged(int i);
    }

    /* compiled from: MediaPlayerProxy.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.b$c */
    /* loaded from: classes.dex */
    public interface OnPlayerEventListener {
        /* renamed from: a */
        void onPrepared();

        /* renamed from: a */
        void onError(int i, int i2, MediaPlayerNotificationInfo mediaPlayerNotificationInfo);

        /* renamed from: b */
        void onPlayStarted();

        /* renamed from: c */
        void onPlayStatusChanged();

        /* renamed from: d */
        void onCompleted();

        /* renamed from: e */
        void onBufferingStart();

        /* renamed from: f */
        void onBufferingDone();

        /* renamed from: g */
        void onSeekCompleted();
    }

    /* renamed from: a */
    private static byte[] loadActiveKey(Context context) {
        byte[] bArr;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(EnvironmentUtils.getAppPackageName(), 64);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byteArrayOutputStream = new ByteArrayOutputStream();
            Signature[] signatureArr = packageInfo.signatures;
            for (Signature signature : signatureArr) {
                byteArrayOutputStream.write(messageDigest.digest(signature.toByteArray()));
            }
            bArr = byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            bArr = null;
            e = e2;
        }
        try {
            byteArrayOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return bArr;
        }
        return bArr;
    }

    public MediaPlayerProxy(Context context) {
        this.ratio = 1.0f;
        this.ratio2 = 1.0f;
        // Default to SystemMediaPlayer & SystemEffectHandle for robust arm64-v8a support
        this.isEnabled = true;
        this.byteArray = loadActiveKey(context);
        this.iMediaPlayer = createMediaPlayer(this.isEnabled);
        float getChannelBalance = Preferences.getChannelBalance();
        this.ratio = 1.0f - getChannelBalance;
        this.ratio2 = getChannelBalance + 1.0f;
    }

    /* renamed from: h */
    private IMediaPlayer createMediaPlayer(boolean z) {
        releaseSystemEffectHandle();
        if (!z) {
            try {
                this.ttMediaPlayer = this.ttMediaPlayer == null ? createTTMediaPlayer() : this.ttMediaPlayer;
                this.ttEffectHandle = this.ttEffectHandle == null ? new TTEffectHandle() : this.ttEffectHandle;
                this.iEffectHandle = this.ttEffectHandle;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (z || this.ttMediaPlayer == null) {
            this.systemMediaPlayer = createSystemMediaPlayer();
            if (this.systemEffectHandle == null) {
                try {
                    this.systemEffectHandle = new SystemEffectHandle(this.systemMediaPlayer.getAudioSessionId());
                } catch (Throwable th2) {
                    this.systemEffectHandle = new SystemEffectHandle(0);
                    th2.printStackTrace();
                }
                this.iEffectHandle = this.systemEffectHandle;
            }
            return this.systemMediaPlayer;
        }
        return this.ttMediaPlayer;
    }

    /* renamed from: a */
    public void setDataSource(String str, Long l) throws Exception {
        this.stateValue2 = 0;
        this.iMediaPlayer = createMediaPlayer(this.isEnabled);
        this.iMediaPlayer.setDataSourceAsync(str);
        this.text3 = str;
        this.fieldVal = l;
        if (this.fieldVal != null) {
            this.text4 = "cache";
        } else {
            this.text4 = "local";
        }
    }

    /* renamed from: a */
    public void setDataSource(String str, String str2, Long l) throws Exception {
        this.stateValue2 = 0;
        this.iMediaPlayer = createMediaPlayer(this.isEnabled);
        if (this.isEnabled3) {
            this.isEnabled3 = false;
            this.iMediaPlayer.setProxyServerConfig(this.text, this.stateValue, this.text2, this.isEnabled2);
        }
        this.iMediaPlayer.setCacheFilePath(str2);
        this.iMediaPlayer.setDataSourceAsync(str);
        this.text3 = str;
        this.fieldVal = l;
        this.text4 = "online";
    }

    /* renamed from: a */
    public String getDataSource() {
        return this.text3;
    }

    /* renamed from: b */
    public void stop() {
        if (this.fieldVal != null) {
            //OnlineMediaStatistic.m5035c(this.f7049p.longValue(), System.nanoTime());
            //OnlineMediaStatistic.m5040b(this.f7049p.longValue(), getPosition() / 1000);
            //OnlineMediaStatistic.m5032d(this.f7049p.longValue(), this.f7052s.getBufferSize());
            try {
                //OnlineMediaStatistic.m5052a(this.f7049p.longValue());
            } catch (Exception e) {
                e.printStackTrace();
            }
            //new //SSystemEvent("SYS_PLAY", "stop").append("song_id", this.f7049p).append("buffer_size", Integer.valueOf(this.f7052s.getBufferSize())).append("time_played", Integer.valueOf(getPosition() / 1000)).append("play_type", this.f7046m).post();
        } else if (FileUtils.isFile(this.text3)) {
            //LocalMediaStatistic.m5194d(this.f7048o, getPosition() / 1000);
            try {
                //LocalMediaStatistic.m5200a(this.f7048o);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            //new //SSystemEvent("SYS_PLAY", "stop").append("song_id", this.f7048o).append("buffer_size", Integer.valueOf(this.f7052s.getBufferSize())).append("time_played", Integer.valueOf(getPosition() / 1000)).append("play_type", this.f7046m).post();
        }
        if (PlayStatus.STATUS_PLAYING == this.playStatus || (this.iMediaPlayer instanceof TTMediaPlayer)) {
            this.iMediaPlayer.stop();
        }
        this.playStatus = PlayStatus.STATUS_STOPPED;
    }

    /* renamed from: c */
    public void pause() {
        this.iMediaPlayer.pause();
        this.playStatus = PlayStatus.STATUS_PAUSED;
        if (this.onPlayerEventListener != null) {
            this.onPlayerEventListener.onPlayStatusChanged();
        }
        //SSystemEvent //SSystemEvent = //new //SSystemEvent("SYS_PLAY", "pause");
        if (this.fieldVal != null) {
            //SSystemEvent.append("song_id", this.f7049p).append("play_type", this.f7046m).post();
        } else if (FileUtils.exists(this.text3)) {
            //SSystemEvent.append("song_id", this.f7048o).append("play_type", this.f7046m).post();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void pauseDirect() {
        this.iMediaPlayer.pause();
        if (this.iMediaPlayer == this.systemMediaPlayer && this.onPlayerEventListener != null) {
            this.playStatus = PlayStatus.STATUS_PAUSED;
            this.onPlayerEventListener.onPlayStatusChanged();
        }
    }

    /* renamed from: d */
    public void play() {
        this.iMediaPlayer.play();
        if (this.iMediaPlayer == this.systemMediaPlayer) {
            this.playStatus = PlayStatus.STATUS_PLAYING;
            if (this.onPlayerEventListener != null) {
                this.onPlayerEventListener.onPlayStarted();
            }
        }
    }

    /* renamed from: e */
    public void resume() {
        resumeDirect();
        //SSystemEvent //SSystemEvent = //new //SSystemEvent("SYS_PLAY", "resume");
        if (this.fieldVal != null) {
            //SSystemEvent.append("song_id", this.f7049p).append("play_type", this.f7046m).post();
        } else if (FileUtils.exists(this.text3)) {
            //SSystemEvent.append("song_id", this.f7048o).append("play_type", this.f7046m).post();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void resumeDirect() {
        this.iMediaPlayer.resume();
        if (this.iMediaPlayer == this.systemMediaPlayer && this.onPlayerEventListener != null) {
            this.playStatus = PlayStatus.STATUS_PLAYING;
            this.onPlayerEventListener.onPlayStarted();
        }
    }

    /* renamed from: f */
    public PlayStatus getPlayStatus() {
        return this.playStatus;
    }

    /* renamed from: g */
    public int getPosition() {
        if (this.iMediaPlayer != null) {
            return this.iMediaPlayer.getPosition();
        }
        return 0;
    }

    /* renamed from: h */
    public float getBufferPercent() {
        if (this.playStatus == PlayStatus.STATUS_PLAYING || this.playStatus == PlayStatus.STATUS_PAUSED) {
            return this.iMediaPlayer.getBufferPercent();
        }
        return 0.0f;
    }

    /* renamed from: a */
    public void seekTo(int i) {
        int bufferedPercent = this.iMediaPlayer.bufferedPercent();
        if (bufferedPercent <= 0 || (bufferedPercent * this.iMediaPlayer.duration()) / 100 >= i) {
            this.iMediaPlayer.setPosition(i);
            if (this.playStatus == PlayStatus.STATUS_PLAYING) {
                this.volumeFader.startFade(Preferences.getAudioFadeSeekLength() / 10, 1);
            }
        }
    }

    /* renamed from: a */
    public void setPlayRange(int i, int i2) {
        this.iMediaPlayer.setPlayRange(i, i2);
    }

    /* renamed from: a */
    public void setProxyServer(String str, int i, String str2, boolean z) {
        this.text = str;
        this.stateValue = i;
        this.text2 = str2;
        this.isEnabled2 = z;
        this.isEnabled3 = true;
    }

    /* renamed from: l */
    private TTMediaPlayer createTTMediaPlayer() {
        TTMediaPlayer tTMediaPlayer = new TTMediaPlayer(this.byteArray, "/data/data/" + EnvironmentUtils.getAppPackageName() + "/lib");
        tTMediaPlayer.setOnMediaPlayerNotifyEventListener(this.onMediaPlayerNotifyEventListener);
        return tTMediaPlayer;
    }

    /* renamed from: m */
    private SystemMediaPlayer createSystemMediaPlayer() {
        SystemMediaPlayer systemMediaPlayer = new SystemMediaPlayer();
        systemMediaPlayer.setOnPreparedListener(this.onPreparedListener);
        systemMediaPlayer.setOnCompletionListener(this.onCompletionListener);
        systemMediaPlayer.setOnBufferingUpdateListener(this.onBufferingUpdateListener);
        systemMediaPlayer.setOnErrorListener(this.onErrorListener);
        return systemMediaPlayer;
    }

    /* renamed from: n */
    private void releaseSystemEffectHandle() {
        if (this.systemEffectHandle != null) {
            this.systemEffectHandle.release();
            this.systemEffectHandle = null;
        }
        if (this.systemMediaPlayer != null) {
            this.systemMediaPlayer.setOnPreparedListener(null);
            this.systemMediaPlayer.setOnCompletionListener(null);
            this.systemMediaPlayer.setOnBufferingUpdateListener(null);
            this.systemMediaPlayer.setOnErrorListener(null);
            this.systemMediaPlayer.release();
            this.systemMediaPlayer = null;
        }
    }

    /* renamed from: o */
    private void releaseTTEffectHandle() {
        if (this.ttEffectHandle != null) {
            this.ttEffectHandle.release();
            this.ttEffectHandle = null;
        }
        if (this.ttMediaPlayer != null) {
            this.ttMediaPlayer.setOnMediaPlayerNotifyEventListener(null);
            this.ttMediaPlayer.release();
            this.ttMediaPlayer = null;
        }
    }

    /* renamed from: a */
    public void setOnPlayerEventListener(OnPlayerEventListener interfaceC2044c) {
        this.onPlayerEventListener = interfaceC2044c;
    }

    /* renamed from: a */
    public void setOnTrafficListener(OnTrafficListener interfaceC2042a) {
        this.onTrafficListener = interfaceC2042a;
    }

    /* renamed from: a */
    public void setOnDurationChangedListener(OnDurationChangedListener interfaceC2043b) {
        this.onDurationChangedListener = interfaceC2043b;
    }

    /* renamed from: i */
    public void release() {
        releaseSystemEffectHandle();
        releaseTTEffectHandle();
        this.iMediaPlayer = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void notifyCompleted() {
        LogUtils.debug("statistic_MediaPlayerProxy", "MEDIA_COMPLETE");
        this.playStatus = PlayStatus.STATUS_STOPPED;
        if (this.fieldVal != null) {
            //OnlineMediaStatistic.m5048a(this.f7049p.longValue(), true);
            //new //SSystemEvent("SYS_PLAY", "complete").append("song_id", this.f7049p).append("play_type", this.f7046m).post();
        } else if (FileUtils.isFile(this.text3)) {
            //LocalMediaStatistic.m5198a(this.f7048o, true);
            //new //SSystemEvent("SYS_PLAY", "complete").append("song_id", this.f7048o).append("play_type", this.f7046m).post();
        }
        if (this.onPlayerEventListener != null) {
            this.onPlayerEventListener.onCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void notifyError(int i, int i2, MediaPlayerNotificationInfo mediaPlayerNotificationInfo) {
        this.playStatus = PlayStatus.STATUS_STOPPED;
        if (this.text3.startsWith("/")) {
            this.stateValue2 = this.iMediaPlayer.getPosition();
            this.iMediaPlayer = createMediaPlayer(true);
            try {
                this.iMediaPlayer.setDataSourceAsync(this.text3);
            } catch (Exception e) {
                e.printStackTrace();
                if (this.onPlayerEventListener != null) {
                    this.onPlayerEventListener.onError(i, i2, mediaPlayerNotificationInfo);
                }
            }
            //new //SSystemEvent("SYS_PLAY", "error").append("song_id", this.f7048o).append("error_code", Integer.valueOf(i)).append("play_type", this.f7046m).post();
            return;
        }
        if (this.onPlayerEventListener != null) {
            this.onPlayerEventListener.onError(i, i2, mediaPlayerNotificationInfo);
        }
        String str = "";
        String str2 = "";
        if (mediaPlayerNotificationInfo != null) {
            str = mediaPlayerNotificationInfo.getURL();
            str2 = mediaPlayerNotificationInfo.getIP();
        }
        //new //SSystemEvent("SYS_PLAY", "error").append("song_id", this.f7049p).append("uri", str).append("error_code", Integer.valueOf(i)).append("response_code", Integer.valueOf(i2)).append("ip", str2).append("play_type", this.f7046m).post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void resetEffects() {
        this.iEffectHandle.reset();
        if (this.onPlayerEventListener != null) {
            this.onPlayerEventListener.onPrepared();
        }
        setVolume(0.0f, 0.0f);
        if (this.fieldVal != null) {
            //OnlineMediaStatistic.m5030e(this.f7049p.longValue(), System.nanoTime());
            //OnlineMediaStatistic.m5028f(this.f7049p.longValue(), this.f7052s.getFileSize());
            //OnlineMediaStatistic.m5023j(this.f7049p.longValue(), this.f7052s.duration() / 1000);
            //OnlineMediaStatistic.m5049a(this.f7049p.longValue(), this.f7048o);
            //new //SSystemEvent("SYS_PLAY", "prepare").append("song_id", this.f7049p).append("file_size", Integer.valueOf(this.f7052s.getFileSize())).append("duration", Integer.valueOf(this.f7052s.duration() / 1000)).append("uri", this.f7048o).append("play_type", this.f7046m).post();
        } else if (FileUtils.isFile(this.text3)) {
            //LocalMediaStatistic.m5195c(this.f7048o, this.f7052s.getFileSize());
            //LocalMediaStatistic.m5196b(this.f7048o, this.f7052s.duration() / 1000);
            //StatisticUtils.m4910a("song", "listen_info", "local");
            //new //SSystemEvent("SYS_PLAY", "prepare").append("song_id", this.f7048o).append("file_size", Integer.valueOf(this.f7052s.getFileSize())).append("duration", Integer.valueOf(this.f7052s.duration() / 1000)).append("uri", this.f7048o).append("play_type", this.f7046m).post();
        }
    }

    /* renamed from: a */
    public boolean getCurrentFreq(int[] iArr, int i) {
        if (iArr.length >= i && this.iMediaPlayer.getCurFreq(this.shortArray, 512) == 0) {
            if (this.iMediaPlayer == this.ttMediaPlayer) {
                return Normalizer.normalizeSpectrum(iArr, i, this.shortArray, 512) == 0;
            }
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = this.shortArray[i2];
            }
            Normalizer.smoothSpectrum(iArr, i);
            Normalizer.smoothSpectrum(iArr, i);
            Normalizer.smoothSpectrum(iArr, i);
            Normalizer.smoothSpectrum(iArr, i);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean getCurrentWave(short[] sArr, int i) {
        return sArr.length >= i && this.iMediaPlayer.getCurWave(sArr, i) == 0;
    }

    /* renamed from: a */
    public void setEqualizerEnabled(boolean z) {
        this.iEffectHandle.setEqualizerEnabled(z);
    }

    /* renamed from: a */
    public void setEqualizer(TTEqualizer.Settings settings) {
        this.iEffectHandle.setEqualizer(settings);
    }

    /* renamed from: b */
    public void setBassBoostEnabled(boolean z) {
        this.iEffectHandle.setBassBoostEnabled(z);
    }

    /* renamed from: b */
    public void setBassBoost(int i) {
        this.iEffectHandle.setBassBoost(i);
    }

    /* renamed from: c */
    public void setBoostLimitEnabled(boolean z) {
        this.iEffectHandle.setBoostLimitEnabled(z);
    }

    /* renamed from: d */
    public void setTrebleBoostEnabled(boolean z) {
        this.iEffectHandle.setTrebleBoostEnabled(z);
    }

    /* renamed from: c */
    public void setTrebleBoost(int i) {
        this.iEffectHandle.setTrebleBoost(i);
    }

    /* renamed from: e */
    public void setVirtualizerEnabled(boolean z) {
        this.iEffectHandle.setVirtualizerEnabled(z);
    }

    /* renamed from: d */
    public void setVirtualizer(int i) {
        this.iEffectHandle.setVirtualizer(i);
    }

    /* renamed from: f */
    public void setReverbEnabled(boolean z) {
        this.iEffectHandle.setReverbEnabled(z);
    }

    /* renamed from: e */
    public void setReverb(int i) {
        this.iEffectHandle.setReverb(i);
    }

    /* renamed from: a */
    public void setChannelBalance(float f) {
        if (this.playStatus != PlayStatus.STATUS_STOPPED) {
            this.iMediaPlayer.setChannelBalance(f);
        }
        this.ratio = 1.0f - f;
        this.ratio2 = 1.0f + f;
    }

    /* renamed from: g */
    public void setAudioEffectLowDelay(boolean z) {
        this.iMediaPlayer.setAudioEffectLowDelay(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void setVolume(float f, float f2) {
        this.iMediaPlayer.setVolume(f, f2);
    }

    /* compiled from: MediaPlayerProxy.java */
    /* renamed from: com.sds.android.ttpod.framework.support.a.b$d */
    /* loaded from: classes.dex */
    public class VolumeFader {

        /* renamed from: b */
        private int stateValue3;

        /* renamed from: c */
        private int stateValue4;

        /* renamed from: d */
        private float ratio4;

        /* renamed from: e */
        private float ratio5;

        /* renamed from: f */
        private float ratio6 = 1.0f;

        /* renamed from: g */
        private Handler handler;

        /* renamed from: h */
        private int stateValue5;

        public VolumeFader() {
            this.handler = new Handler(Looper.getMainLooper()) { // from class: com.sds.android.ttpod.framework.support.a.b.d.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    VolumeFader.this.handleFadeMessage(message);
                }
            };
        }

        /* renamed from: a */
        public void startFade(int i, float f, int i2) {
            if (i > 0) {
                this.stateValue3 = i;
                this.ratio4 = f;
                this.stateValue5 = i2;
                this.handler.removeCallbacksAndMessages(null);
                this.ratio6 = 0.0f;
                MediaPlayerProxy.this.ratio = 0.0f;
                MediaPlayerProxy.this.ratio2 = 0.0f;
                restoreVolume();
                if (i2 == 0) {
                    MediaPlayerProxy.this.resumeDirect();
                }
                if (i2 == 1) {
                    this.handler.sendEmptyMessageDelayed(0, 200L);
                } else {
                    this.handler.sendEmptyMessageDelayed(0, this.stateValue3);
                }
            } else if (i2 == 0) {
                this.ratio6 = 1.0f;
                float getChannelBalance = Preferences.getChannelBalance();
                MediaPlayerProxy.this.ratio = 1.0f - getChannelBalance;
                MediaPlayerProxy.this.ratio2 = getChannelBalance + 1.0f;
                restoreVolume();
                MediaPlayerProxy.this.resumeDirect();
            }
        }

        /* renamed from: a */
        public void startFade(int i, int i2) {
            startFade(i, 0.1f, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleFadeMessage(Message message) {
            switch (message.what) {
                case 0:
                    this.ratio6 += this.ratio4;
                    float getChannelBalance = Preferences.getChannelBalance();
                    MediaPlayerProxy.this.ratio = Math.min(this.ratio6, 1.0f - getChannelBalance);
                    MediaPlayerProxy.this.ratio2 = Math.min(this.ratio6, 1.0f + getChannelBalance);
                    if (MediaPlayerProxy.this.ratio + 1.0E-5f < 1.0f - getChannelBalance || MediaPlayerProxy.this.ratio2 + 1.0E-5f < 1.0f + getChannelBalance) {
                        this.handler.sendEmptyMessageDelayed(0, this.stateValue3);
                        break;
                    } else {
                        this.ratio6 = 1.0f;
                        MediaPlayerProxy.this.ratio = 1.0f - getChannelBalance;
                        MediaPlayerProxy.this.ratio2 = getChannelBalance + 1.0f;
                        break;
                    }
                case 1:
                    this.ratio6 -= this.ratio5;
                    MediaPlayerProxy.this.ratio = Math.max(MediaPlayerProxy.this.ratio - this.ratio5, 0.0f);
                    MediaPlayerProxy.this.ratio2 = Math.max(MediaPlayerProxy.this.ratio2 - this.ratio5, 0.0f);
                    if (MediaPlayerProxy.this.ratio > 1.0E-5f || MediaPlayerProxy.this.ratio2 > 1.0E-5f) {
                        this.handler.sendEmptyMessageDelayed(1, this.stateValue4);
                        break;
                    } else {
                        this.ratio6 = 0.0f;
                        MediaPlayerProxy.this.ratio = 0.0f;
                        MediaPlayerProxy.this.ratio2 = 0.0f;
                        if (this.stateValue5 == 0) {
                            MediaPlayerProxy.this.pauseDirect();
                            break;
                        }
                    }
                    break;
            }
            restoreVolume();
        }

        /* renamed from: a */
        private void restoreVolume() {
            MediaPlayerProxy.this.setVolume(MediaPlayerProxy.this.ratio, MediaPlayerProxy.this.ratio2);
        }
    }
}
