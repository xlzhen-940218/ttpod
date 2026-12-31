package com.sds.android.ttpod.framework.support;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import com.sds.android.cloudapi.ttpod.data.AudioEffectItem;


import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectParam;
import com.sds.android.ttpod.framework.modules.p126h.UnicomProxyData;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.framework.support.search.task.ResultData;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.sds.android.ttpod.framework.support.c */
/* loaded from: classes.dex */
public class Support {

    /* renamed from: a */
    protected static UnicomProxyData sUnicomProxyData = null;

    /* renamed from: b */
    protected static boolean sUseUnicomProxy = false;

    /* renamed from: c */
    protected Context context;

    /* renamed from: e */
    protected ISupportService iSupportService;

    /* renamed from: d */
    protected boolean isExitCommand = false;

    /* renamed from: f */
    protected ConcurrentLinkedQueue<SupportCallback> callbacks = new ConcurrentLinkedQueue<>();

    /* renamed from: g */
    protected SupportBroadcastReceiver broadcastReceiver = new SupportBroadcastReceiver();

    /* renamed from: h */
    protected ArrayList<Object> pendingCalls = new ArrayList<>();

    /* renamed from: i */
    protected List<DownloadTaskInfo> cachedDownloadTasks = new ArrayList();

    /* renamed from: j */
    protected ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.sds.android.ttpod.framework.support.c.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Support.this.iSupportService = ISupportService.Stub.asInterface(iBinder);
            for (DownloadTaskInfo downloadTaskInfo : Support.this.cachedDownloadTasks) {
                Support.this.addDownloadTask(downloadTaskInfo);
            }
            Support.this.cachedDownloadTasks.clear();
            Iterator it = new ArrayList(Support.this.callbacks).iterator();
            while (it.hasNext()) {
                ((SupportCallback) it.next()).onServiceConnected();
            }
            Support.this.flushPendingCalls();
            Support.this.setUnicomProxy(Support.sUnicomProxyData, Support.sUseUnicomProxy);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Support.this.iSupportService = null;
            Iterator<SupportCallback> it = Support.this.callbacks.iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected();
            }
            Support.this.context.unbindService(Support.this.serviceConnection);
            LogUtils.info("Support", "音效:onServiceDisconnected");
        }
    };

    public Support(Context context) {
        DebugUtils.assertNotNull(context, "context");
        this.context = context;
    }

    /* renamed from: a */
    public void setUnicomProxy(UnicomProxyData unicomProxyData, boolean z) {
        sUnicomProxyData = unicomProxyData;
        sUseUnicomProxy = z;
        LogUtils.debug("Support", "support bindProxy is mSupportService:" + this.iSupportService);
        if (this.iSupportService != null && unicomProxyData != null) {
            try {
                this.iSupportService.bindProxyServer(unicomProxyData.getHostname(), unicomProxyData.getHttpPort()
                        , unicomProxyData.getTcpPort(), unicomProxyData.getUsername(), unicomProxyData.getPassword(), z);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void bindSupportService(SupportCallback supportCallback) {
        try {
            notifyConnected(supportCallback);
            this.callbacks.add(supportCallback);
            if (isServiceConnected()) {
                supportCallback.onServiceConnected();
            } else {
                doBindService();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void initMediaSelector() {
        throw new IllegalStateException("must be Override");
    }

    /* renamed from: c */
    public void syncMediaSource(String str, String str2) {
        throw new IllegalStateException("must be Override");
    }

    /* renamed from: d */
    public void unbindAll() {
        try {
            this.callbacks.clear();
            doUnbindService();
            this.context.stopService(new Intent(this.context, SupportService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void unbindSupportService(SupportCallback supportCallback) {
        try {
            notifyConnected(supportCallback);
            this.callbacks.remove(supportCallback);
            if (this.callbacks.isEmpty()) {
                doUnbindService();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void doBindService() {
        this.context.bindService(new Intent(this.context, SupportService.class), this.serviceConnection, Context.BIND_AUTO_CREATE);
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(this.context, this.broadcastReceiver, this.broadcastReceiver.createIntentFilter());
    }

    /* renamed from: A */
    private void doUnbindService() {
        this.context.unbindService(this.serviceConnection);
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(this.context, this.broadcastReceiver);
        this.iSupportService = null;
    }

    /* renamed from: e */
    public void exitService() {
        startServiceCommand(createCommandIntent("exit_command"));
    }

    /* renamed from: a */
    public void playMedia(String str, String str2) {
        startServiceCommand(createCommandIntent("play_command").putExtra("group", str).putExtra("media_source", str2));
    }

    /* renamed from: b */
    public void syncMedia(String str, String str2) {
        DebugUtils.assertNotNull(str2, "mediaID");
        startServiceCommand(createCommandIntent("sync_command").putExtra("group", str).putExtra("media_source", str2));
    }

    /* renamed from: f */
    public void stopPlay() {
        try {
            this.iSupportService.stopPlay();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: g */
    public void pausePlay() {
        startServiceCommand(createCommandIntent("pause_command"));
    }

    /* renamed from: h */
    public void resumePlay() {
        startServiceCommand(createCommandIntent("resume_command"));
    }

    /* renamed from: b */
    public void playPrevious() {
        //new //SSystemEvent("SYS_PLAY", "previous").append("type", "user").post();
        startServiceCommand(createCommandIntent("previous_command"));
    }

    /* renamed from: c */
    public void playNext() {
        //new //SSystemEvent("SYS_PLAY", "next").append("type", "user").post();
        startServiceCommand(createCommandIntent("next_command"));
    }

    /* renamed from: i */
    public void resumeImageSwitcher() {
        startServiceCommand(createCommandIntent("resume_image_switcher"));
    }

    /* renamed from: j */
    public void pauseImageSwitcher() {
        startServiceCommand(createCommandIntent("pause_image_switcher"));
    }

    /* renamed from: k */
    public Integer getPlayPosition() {
        try {
            if (this.iSupportService != null) {
                return Integer.valueOf(this.iSupportService.getPlayPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return getSavedPlayPosition();
    }

    /* renamed from: B */
    private Integer getSavedPlayPosition() {
        String m2850o = Preferences.getPositionInfo();
        String str = Preferences.getMediaId() + File.pathSeparator;
        if (!StringUtils.isEmpty(m2850o) && m2850o.startsWith(str)) {
            try {
                return Integer.valueOf(m2850o.substring(str.length()));
            } catch (Exception e) {
                return 0;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public void seekTo(Integer num) {
        try {
            this.iSupportService.seekTo(num.intValue());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: l */
    public float getBufferPercent() {
        try {
            if (this.iSupportService != null) {
                return this.iSupportService.getBufferPercent();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 1.0f;
    }

    /* renamed from: m */
    public PlayStatus getPlayStatus() {
        try {
            return PlayStatus.values()[this.iSupportService.getPlayStatusOrdinal()];
        } catch (Exception e) {
            e.printStackTrace();
            return PlayStatus.STATUS_STOPPED;
        }
    }

    /* renamed from: n */
    public void reloadAllAudioEffects() {
        startServiceCommand(createCommandIntent("reload_all_audioeffect_command"));
    }

    /* renamed from: a */
    public void reloadAudioEffect(int i) {
        startServiceCommand(createCommandIntent("reload_audioeffect_command").putExtra("effect_type", i));
    }

    /* renamed from: o */
    public void resetAudioEffect() {
        startServiceCommand(createCommandIntent("reset_audioeffect_command"));
    }

    /* renamed from: p */
    public void startMiniLyric() {
        startServiceCommand(createCommandIntent("start_mini_lyric_command"));
    }

    /* renamed from: q */
    public void stopMiniLyric() {
        startServiceCommand(createCommandIntent("stop_mini_lyric_command"));
    }

    /* renamed from: a */
    public void searchPicture(MediaItem mediaItem, String str, String str2) {
        sendSearchCommand(mediaItem, str, str2, "picture_type");
    }

    /* renamed from: b */
    public void searchLyric(MediaItem mediaItem, String singer, String songName) {
        sendSearchCommand(mediaItem, singer, songName, "lyric_type");
    }

    /* renamed from: a */
    private void sendSearchCommand(MediaItem mediaItem, String str, String str2, String str3) {
        startServiceCommand(createCommandIntent("search_lyric_pic_command").putExtra("type", str3).putExtra("artist_parameter", str).putExtra("title_parameter", str2).putExtra("media", (Parcelable) mediaItem));
    }

    /* renamed from: a */
    public void downloadLyric(ResultData.Item item, MediaItem mediaItem) {
        startServiceCommand(createCommandIntent("download_lyric_pic_command").putExtra("type", "lyric_type").putExtra("media", (Parcelable) mediaItem).putExtra("item", item));
    }

    /* renamed from: r */
    public int getCurrentPlayIndex() {
        try {
            return this.iSupportService.getCurrentIndex();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    public boolean getCurrentFreq(int[] iArr, int i) {
        try {
            return this.iSupportService.getCurrentFreq(iArr, i);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */


    /* renamed from: a */
    public void setOnlineMediaOrigin(Map map) {
        try {
            if (this.iSupportService == null) {
                this.pendingCalls.add(map);
            } else {
                this.iSupportService.setOnlineMediaOrigin(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public void flushPendingCalls() {
        Iterator<Object> it = this.pendingCalls.iterator();
        while (it.hasNext()) {
            Object next = it.next();if (next instanceof Map) {
                setOnlineMediaOrigin((Map) next);
            }
        }
        this.pendingCalls.clear();
        this.pendingCalls.trimToSize();
    }

    /* renamed from: s */
    public AudioEffectParam getAudioEffectParam() {
        try {
            return (AudioEffectParam) JSONUtils.fromJson(this.iSupportService.getAudioEffectParamJson(), AudioEffectParam.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: t */
    public void loadAudioEffect() {
        try {
            this.iSupportService.loadAudioEffect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: u */
    public void reloadAudioEffectNow() {
        try {
            this.iSupportService.reloadAudioEffect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void setAudioEffectEnabled(Boolean bool) {
        try {
            this.iSupportService.setAudioEffectEnabled(bool.booleanValue());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void applyAudioEffectItem(AudioEffectItem audioEffectItem, boolean z) {
        try {
            this.iSupportService.applyAudioEffectItem(JSONUtils.toJson(audioEffectItem), z);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: v */
    public MediaItem getCurrentMediaItem() {
        try {
            return this.iSupportService.getCurrentMediaItem();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void addDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        try {
            if (isServiceConnected()) {
                this.iSupportService.addDownloadTask(downloadTaskInfo);
            } else {
                this.cachedDownloadTasks.add(downloadTaskInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public DownloadTaskInfo cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        try {
            if (isServiceConnected()) {
                return this.iSupportService.cancelDownloadTask(downloadTaskInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: c */
    public DownloadTaskInfo removeDownloadTask(DownloadTaskInfo downloadTaskInfo) {
        try {
            if (isServiceConnected()) {
                return this.iSupportService.removeDownloadTask(downloadTaskInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: d */
    public int getDownloadTaskProgress(DownloadTaskInfo downloadTaskInfo) {
        if (this.iSupportService != null) {
            try {
                return this.iSupportService.getDownloadTaskProgress(downloadTaskInfo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    /* renamed from: a */
    protected void onMediaItemChangedIntent(Intent intent) {
        MediaItem mediaItem = (MediaItem) intent.getExtras().get("mediaItem");
        Iterator<SupportCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            it.next().onMediaItemChanged(mediaItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void onPlayStatusChangedIntent(Intent intent) {
        PlayStatus playStatus = PlayStatus.values()[intent.getIntExtra("play_status", PlayStatus.STATUS_STOPPED.ordinal())];
        if (playStatus == PlayStatus.STATUS_ERROR) {
            Iterator<SupportCallback> it = this.callbacks.iterator();
            while (it.hasNext()) {
                it.next().onPlaySecondChanged(intent.getIntExtra("play_error_code", 0));
            }
        }
        Iterator<SupportCallback> it2 = this.callbacks.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayStatusChanged(playStatus);
        }
    }

    /* renamed from: w */
    public long getNetworkTraffic() {
        try {
            return this.iSupportService.getNetworkTraffic();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    public void setNetworkTraffic(long j) {
        try {
            this.iSupportService.setNetworkTraffic(j);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: x */
    public boolean isServiceConnected() {
        return this.iSupportService != null;
    }

    /* renamed from: a */
    public List<DownloadTaskInfo> getDownloadTaskListByTypes(int[] iArr) {
        try {
            return this.iSupportService.getDownloadTaskListByTypes(iArr);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }

    /* renamed from: b */
    public void startSleepMode(long j) {
        try {
            this.iSupportService.startSleepMode(j);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: y */
    public void stopSleepMode() {
        try {
            this.iSupportService.stopSleepMode();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Intent createCommandIntent(String str) {
        return new Intent(this.context, SupportService.class).putExtra("command", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void startServiceCommand(Intent intent) {
        if (this.context != null && !this.isExitCommand) {
            this.isExitCommand = "exit_command".equals(intent.getStringExtra("command"));
            try {
                this.context.startService(intent);
            } catch (Throwable th) {
                LogUtils.error("Support", "startService failed: " + th.getMessage());
            }
        }
    }

    /* renamed from: c */
    private void notifyConnected(SupportCallback supportCallback) {
        if (supportCallback == null) {
            throw new NullPointerException("SupportCallback must not be null.");
        }
        if (this.callbacks.contains(supportCallback)) {
            throw new IllegalArgumentException(supportCallback.getClass().getName() + " callback is added already.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Support.java */
    /* renamed from: com.sds.android.ttpod.framework.support.c$a */
    /* loaded from: classes.dex */
    public class SupportBroadcastReceiver extends BroadcastReceiver {
        private SupportBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (Action.PLAY_MEDIA_CHANGED.equals(action)) {
                Support.this.onMediaItemChangedIntent(intent);
            } else if (Action.UPDATE_MEDIA_DURATION.equals(action)) {
                Iterator<SupportCallback> it = Support.this.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().onPlayError(intent.getStringExtra("media_id"), intent.getIntExtra("media_duration", 0));
                }
            } else if (Action.PLAY_BUFFERING_STARTED.equals(action)) {
                Iterator<SupportCallback> it2 = Support.this.callbacks.iterator();
                while (it2.hasNext()) {
                    it2.next().onBufferingDone();
                }
            } else if (Action.PLAY_BUFFERING_DONE.equals(action)) {
                Iterator<SupportCallback> it3 = Support.this.callbacks.iterator();
                while (it3.hasNext()) {
                    it3.next().onBufferingDone();
                }
            } else if (Action.PLAY_STATUS_CHANGED.equals(action)) {
                Support.this.onPlayStatusChangedIntent(intent);
            } else if (Action.EXIT.equals(action)) {
                Support.this.callbacks.clear();
                if (BaseApplication.getApplication() != null) {
                    BaseApplication.getApplication().initOnMainProcess();
                }
            }
        }

        /* renamed from: a */
        public IntentFilter createIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(Action.PLAY_MEDIA_CHANGED);
            intentFilter.addAction(Action.PLAY_STATUS_CHANGED);
            intentFilter.addAction(Action.PLAY_BUFFERING_STARTED);
            intentFilter.addAction(Action.PLAY_BUFFERING_DONE);
            intentFilter.addAction(Action.UPDATE_MEDIA_DURATION);
            intentFilter.addAction(Action.EXIT);
            intentFilter.addAction(Action.PREFERENCES_CHANGED);
            return intentFilter;
        }
    }
}
