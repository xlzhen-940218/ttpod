package com.sds.android.ttpod.framework.modules.core.p119e;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.p126h.UnicomFlowUtil;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.Support;
import com.sds.android.ttpod.framework.support.SupportCallback;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.media.player.PlayStatus;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

@ObserverCommandID(getCommandIDArray = {CommandID.SCAN_FINISHED})
/* renamed from: com.sds.android.ttpod.framework.modules.core.e.a */
/* loaded from: classes.dex */
public final class SupportModule extends BaseModule {

    /* renamed from: d */
    private Support support;

    /* renamed from: a */
    private Random random = new Random();

    /* renamed from: b */
    private HashSet<String> stringSet = new HashSet<>();

    /* renamed from: c */
    private SupportCallback supportCallback3 = new SupportCallback() { // from class: com.sds.android.ttpod.framework.modules.core.e.a.1
        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: a */
        public void onServiceConnected() {
            super.onServiceConnected();
            Cache.getInstance().setCurrentPlayingMediaitem(MediaStorage.queryMediaItem(SupportModule.sContext, Preferences.getLocalGroupId(), Preferences.getMediaId()));
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PLAY_MEDIA_CHANGED, new Object[0]), ModuleID.SUPPORT);
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAY_POSITION, SupportModule.this.support.getPlayPosition()), ModuleID.SUPPORT);
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAY_STATUS, SupportModule.this.support.getPlayStatus()), ModuleID.SUPPORT);
            PlayStatus getPlayStatus = SupportModule.this.support.getPlayStatus();
            if (Preferences.isPlayWhileStartingEnabled() && getPlayStatus != PlayStatus.STATUS_PLAYING && getPlayStatus != PlayStatus.STATUS_PAUSED) {
                SupportModule.this.start();
            }
        }

        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: a */
        public void onMediaItemChanged(MediaItem mediaItem) {
            super.onMediaItemChanged(mediaItem);
            SupportModule.this.notifyPlayMediaItem(mediaItem);
        }

        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: a */
        public void onPlayStatusChanged(PlayStatus playStatus) {
            super.onPlayStatusChanged(playStatus);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAY_STATUS, playStatus), ModuleID.SUPPORT);
            MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
            if (playStatus == PlayStatus.STATUS_PLAYING) {
                if (!m3225N.isNull() && !m3225N.isOnline() && m3225N.getErrorStatus().intValue() == 1) {
                    m3225N.setErrorStatus(0);
                    MediaStorage.updateMediaItem(SupportModule.sContext, m3225N);
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
                }
            } else if ((playStatus == PlayStatus.STATUS_STOPPED || playStatus == PlayStatus.STATUS_ERROR) && StringUtils.isEmpty(Preferences.getMediaId())) {
                Cache.getInstance().setCurrentPlayingMediaitem((MediaItem) null);
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
            }
        }

        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: b */
        public void onBufferingDone() {
            super.onBufferingDone();
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_BUFFERING_STATE_STARTED, new Object[0]), ModuleID.SUPPORT);
        }

        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: a */
        public void onPlayError(String str, int i) {
            super.onPlayError(str, i);
            LogUtils.debug("SupportModule", "onMediaDurationUpdated");
            MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
            if (m3225N.getID().equals(str) && m3225N.getDuration().intValue() != i) {
                MediaItem queryMediaItem = MediaStorage.queryMediaItem(SupportModule.sContext, m3225N.getGroupID(), m3225N.getID());
                m3225N.setDuration(Integer.valueOf(i));
                if (queryMediaItem != null && !queryMediaItem.isNull()) {
                    queryMediaItem.setDuration(Integer.valueOf(i));
                    queryMediaItem.setDateLastPlayInMills(queryMediaItem.getDateLastAccessInMills());
                    if (!StringUtils.equals(queryMediaItem.getGroupID(), MediaStorage.GROUP_ID_ONLINE_TEMPORARY)) {
                        MediaStorage.updateMediaItem(SupportModule.sContext, queryMediaItem);
                    }
                    Cache.getInstance().setCurrentPlayingMediaitem(queryMediaItem);
                }
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
            }
        }

        @Override // com.sds.android.ttpod.framework.support.SupportCallback
        /* renamed from: a */
        public void onPlaySecondChanged(int i) {
            super.onPlaySecondChanged(i);
            MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
            if (!m3225N.isNull() && !m3225N.isOnline()) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
            }
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAY_ERROR, Integer.valueOf(i)), ModuleID.SUPPORT);
        }
    };

    /* renamed from: e */
    private Preferences.OnPreferenceChangeListener onPreferenceChangeListener = new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.framework.modules.core.e.a.2
        @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
        /* renamed from: a */
        public void onPreferenceChanged(PreferencesID preferencesID) {
            if (PreferencesID.PLAY_MODE == preferencesID) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAY_MODE, new Object[0]), ModuleID.SUPPORT);
            }
        }
    };

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.SUPPORT;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        this.support = SupportFactory.getInstance(sContext);
        this.support.bindSupportService(this.supportCallback3);
        Preferences.registerPreferenceChangeListener(PreferencesID.PLAY_MODE, this.onPreferenceChangeListener);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        Preferences.unregisterPreferenceChangeListener(PreferencesID.PLAY_MODE, this.onPreferenceChangeListener);
        this.support.unbindAll();
        super.onDestroy();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.PLAY, ReflectUtils.loadMethod(cls, "play", String.class));
        map.put(CommandID.PLAY_GROUP, ReflectUtils.loadMethod(cls, "playGroup", String.class, MediaItem.class));
        map.put(CommandID.SYNC_GROUP, ReflectUtils.loadMethod(cls, "syncGroup", String.class, MediaItem.class));
        map.put(CommandID.SYNC_PLAYING_GROUP, ReflectUtils.loadMethod(cls, "syncPlayingGroup", new Class[0]));
        map.put(CommandID.SCAN_FINISHED, ReflectUtils.loadMethod(cls, "scanFinished", Integer.class));
        map.put(CommandID.START, ReflectUtils.loadMethod(cls, "start", new Class[0]));
        map.put(CommandID.STOP, ReflectUtils.loadMethod(cls, "stop", new Class[0]));
        map.put(CommandID.PAUSE, ReflectUtils.loadMethod(cls, "pause", new Class[0]));
        map.put(CommandID.RESUME, ReflectUtils.loadMethod(cls, "resume", new Class[0]));
        map.put(CommandID.PREVIOUS, ReflectUtils.loadMethod(cls, "previous", new Class[0]));
        map.put(CommandID.NEXT, ReflectUtils.loadMethod(cls, "next", new Class[0]));
        map.put(CommandID.EXIT, ReflectUtils.loadMethod(cls, "exit", new Class[0]));
        map.put(CommandID.SWITCH_PLAY_MODE, ReflectUtils.loadMethod(cls, "switchPlayMode", new Class[0]));
        map.put(CommandID.SET_POSITION, ReflectUtils.loadMethod(cls, "setPosition", Integer.class));
        map.put(CommandID.PLAY_LOCAL_RANDOM, ReflectUtils.loadMethod(cls, "playLocalRandom", new Class[0]));
        map.put(CommandID.SYNC_CUR_MEDIA_INFO, ReflectUtils.loadMethod(cls, "ayncCurMediaInfo", new Class[0]));
        map.put(CommandID.RESUME_IMAGE_SWITCHER, ReflectUtils.loadMethod(cls, "resumeImageSwitcher", new Class[0]));
        map.put(CommandID.PAUSE_IMAGE_SWITCHER, ReflectUtils.loadMethod(cls, "pauseImageSwitcher", new Class[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void notifyPlayMediaItem(MediaItem mediaItem) {
        MediaItem m3225N = Cache.getInstance().getCurrentPlayMediaItem();
        if ((m3225N != null && !m3225N.equals(mediaItem)) || (mediaItem != null && !mediaItem.equals(m3225N))) {
            Cache.getInstance().setCurrentPlayingMediaitem(mediaItem);
            checkOnlineMediaNetwork(mediaItem);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.PLAY_MEDIA_CHANGED, new Object[0]), ModuleID.SUPPORT);
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
        }
    }

    /* renamed from: b */
    private void checkOnlineMediaNetwork(MediaItem mediaItem) {
        if (mediaItem != null && mediaItem.isOnline() && !isNetworkAvailableForOnline()) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.CHECK_USE_GPRS_POPUP_DIALOG, new Object[0]));
        }
    }

    public void play(String str) {
        MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(str);
        if (fromLocalFile != null) {
            if (MediaStorage.queryMediaItem(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile.getID()) == null) {
                MediaStorage.insertMediaItem(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile);
            }
            playGroup(MediaStorage.GROUP_ID_ALL_LOCAL, MediaStorage.queryMediaItem(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile.getID()));
        }
    }

    public Boolean playLocalRandom() {
        List<String> queryMediaIDs = MediaStorage.queryMediaIDs(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, Preferences.getSortOrderPrefix(MediaStorage.GROUP_ID_ALL_LOCAL));
        int size = queryMediaIDs.size();
        if (size == 0) {
            return false;
        }
        if (this.stringSet.size() < size) {
            queryMediaIDs.removeAll(this.stringSet);
            size = queryMediaIDs.size();
        } else {
            this.stringSet.clear();
        }
        String str = queryMediaIDs.get(this.random.nextInt(size));
        this.stringSet.add(str);
        playGroup(MediaStorage.GROUP_ID_ALL_LOCAL, MediaStorage.queryMediaItem(sContext, MediaStorage.GROUP_ID_ALL_LOCAL, str));
        return true;
    }

    public void playGroup(String str, MediaItem mediaItem) {
        boolean z = !StringUtils.equals(str, Preferences.getLocalGroupId());
        if (MediaStorage.GROUP_ID_ONLINE_TEMPORARY.equals(str)) {
            z = true;
        }
        if (!StringUtils.equals(str, MediaStorage.GROUP_ID_ONLINE_TEMPORARY)) {
            Preferences.setOnlineMediaListGroupName("");
        }
        if (z) {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.PLAY_GROUP_CHANGED, new Object[0]), ModuleID.SUPPORT);
            Preferences.setPlayingGroupid(str);
        }
        boolean z2 = StringUtils.equals(mediaItem.getID(), Preferences.getMediaId()) ? false : true;
        if (z || z2) {
            Preferences.getMediaId(mediaItem.getID());
            notifyPlayMediaItem(mediaItem);
        }
        this.support.playMedia(str, mediaItem.getID());
    }

    public void syncGroup(String str, MediaItem mediaItem) {
        DebugUtils.assertNotNull(mediaItem, "mediaItem");
        Preferences.getMediaId(mediaItem.getID());
        this.support.syncMedia(str, mediaItem.getID());
    }

    public void syncPlayingGroup() {
        this.support.syncMedia(Preferences.getLocalGroupId(), Preferences.getMediaId());
    }

    public void scanFinished(Integer num) {
        syncPlayingGroup();
    }

    public void start() {
        this.support.initMediaSelector();
    }

    public void stop() {
        this.support.stopPlay();
    }

    public void pause() {
        this.support.pausePlay();
    }

    public void resume() {
        this.support.resumePlay();
    }

    public void previous() {
        this.support.playPrevious();
    }

    public void next() {
        this.support.playNext();
    }

    public void resumeImageSwitcher() {
        this.support.resumeImageSwitcher();
    }

    public void pauseImageSwitcher() {
        this.support.pauseImageSwitcher();
    }

    public void exit() {
        CommandCenter.getInstance().execute(new Command(CommandID.SAVE_UNICOM_TOTAL_FLOW, new Object[0]));
        this.support.exitService();
    }

    public void switchPlayMode() {
        Preferences.setPlayMode(PlayMode.values()[(Preferences.getPlayMode().ordinal() + 1) % PlayMode.values().length]);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAY_MODE, new Object[0]), ModuleID.SUPPORT);
    }

    public void setPosition(Integer num) {
        this.support.seekTo(num);
    }

    public void syncCurMediaInfo() {
        String m2858m = Preferences.getLocalGroupId();
        String m2854n = Preferences.getMediaId();
        Cache.getInstance().setCurrentPlayingMediaitem(MediaStorage.queryMediaItem(sContext, m2858m, m2854n));
        this.support.syncMediaSource(m2858m, m2854n);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
        this.support.reloadAllAudioEffects();
    }

    /* renamed from: e */
    private boolean isNetworkAvailableForOnline() {
        if (HttpRequest.hasNetwork()) {
            long getNetworkTraffic = this.support.getNetworkTraffic();
            long m8718a = getNetworkTraffic + HttpRequest.getContentLength() + Cache.getInstance().getUnicomGprsTotalFlow();
            LogUtils.debug("SupportModule", "unicom flow handler greater than 30 size:" + m8718a);
            if (m8718a > 31457280) {
                Preferences.setUnicomUnopenFlowSize((float) UnicomFlowUtil.bytesToMB(m8718a));
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UNICOM_FLOW_30M_DIALOG, new Object[0]));
                return true;
            }
            return false;
        }
        return false;
    }

    public void ayncCurMediaInfo() {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PLAYING_MEDIA_INFO, new Object[0]), ModuleID.SUPPORT);
        syncPlayingGroup();
    }
}
