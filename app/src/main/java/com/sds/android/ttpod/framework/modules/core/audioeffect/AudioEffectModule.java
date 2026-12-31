package com.sds.android.ttpod.framework.modules.core.audioeffect;

import android.os.Build;
import android.os.Handler;
import com.sds.android.cloudapi.ttpod.data.AudioEffectItem;
import com.sds.android.cloudapi.ttpod.data.AudioEffectItemData;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.CloudAudioEffectAPI;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.result.AudioEffectAddResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectCommResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectItemResult;
import com.sds.android.cloudapi.ttpod.result.AudioEffectUserResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.audiofx.TTEqualizer;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

@ObserverCommandID(getCommandIDArray = {CommandID.AUDIOEFFECT_CHANGED})
/* renamed from: com.sds.android.ttpod.framework.modules.core.audioeffect.c */
/* loaded from: classes.dex */
public class AudioEffectModule extends BaseModule {

    /* renamed from: a */
    private static final ReentrantLock CONST_REENTRANT_LOCK = new ReentrantLock();

    /* renamed from: d */
    private HashMap<String, Boolean> booleanMap;

    /* renamed from: b */
    private volatile List<String> stringList = new ArrayList();

    /* renamed from: c */
    private volatile List<String> stringList2 = new ArrayList();

    /* renamed from: e */
    private Runnable runnable = new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.1
        @Override // java.lang.Runnable
        public void run() {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_LOCAL, Boolean.TRUE), ModuleID.AUDIO_EFFECT);
        }
    };

    /* renamed from: f */
    private Handler handler = new Handler();

    /* renamed from: g */
    private ReloadEffectRunnable reloadEffectRunnable = new ReloadEffectRunnable();

    /* compiled from: AudioEffectModule.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.core.audioeffect.c$a */
    /* loaded from: classes.dex */
    private class ReloadEffectRunnable implements Runnable {
        private ReloadEffectRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioEffectModule.this.reloadAllEffectGroups();
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.AUDIO_EFFECT;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        loadLocalEffectListsAsync();
        this.booleanMap = Cache.getInstance().getPickedEffectRecords();
    }

    /* renamed from: f */
    private void loadLocalEffectListsAsync() {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.5
            @Override // java.lang.Runnable
            public void run() {
                AudioEffectModule.CONST_REENTRANT_LOCK.lock();
                if (!MediaStorage.isGroupExisted(AudioEffectModule.sContext, MediaStorage.GROUP_ID_EFFECT_LOCAL)) {
                    MediaStorage.insertGroup(AudioEffectModule.sContext, MediaStorage.GROUP_NAME_EFFECT_LOCAL, MediaStorage.GROUP_ID_EFFECT_LOCAL, GroupType.CUSTOM_LOCAL);
                } else {
                    AudioEffectModule.this.stringList = AudioEffectModule.this.queryEffectMediaIds(MediaStorage.GROUP_ID_EFFECT_LOCAL);
                }
                if (!MediaStorage.isGroupExisted(AudioEffectModule.sContext, MediaStorage.GROUP_ID_EFFECT_ONLINE)) {
                    MediaStorage.insertGroup(AudioEffectModule.sContext, MediaStorage.GROUP_NAME_EFFECT_ONLINE, MediaStorage.GROUP_ID_EFFECT_ONLINE, GroupType.CUSTOM_ONLINE);
                } else {
                    AudioEffectModule.this.stringList2 = AudioEffectModule.this.queryEffectMediaIds(MediaStorage.GROUP_ID_EFFECT_ONLINE);
                }
                AudioEffectModule.CONST_REENTRANT_LOCK.unlock();
            }
        });
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        super.onDestroy();
        Cache.getInstance().setPickedEffectRecords(this.booleanMap);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public long timeOutInMills() {
        return 60000;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.SET_CLOUD_AUDIO_EFFECT_ENABLED, ReflectUtils.loadMethod(cls, "setCloudAudioEffectEnabled", Boolean.class));
        map.put(CommandID.SET_CLOUD_AUDIO_EFFECT, ReflectUtils.loadMethod(cls, "applyCloudAudioEffect", AudioEffectItem.class, Boolean.class));
        map.put(CommandID.SET_LOCAL_AUDIO_EFFECT, ReflectUtils.loadMethod(cls, "setLocalAudioEffectEnabled", Boolean.class));
        map.put(CommandID.SET_EQUALIZER, ReflectUtils.loadMethod(cls, "setEqualizer", TTEqualizer.Settings.class));
        map.put(CommandID.GET_EQUALIZER, ReflectUtils.loadMethod(cls, "getEqualizer", new Class[0]));
        map.put(CommandID.SET_BASSBOOST, ReflectUtils.loadMethod(cls, "setBassBoost", Integer.class));
        map.put(CommandID.SET_BOOSTLIMIT_ENABLED, ReflectUtils.loadMethod(cls, "setBoostLimitEnabled", Boolean.class));
        map.put(CommandID.SET_TREBLEBOOST, ReflectUtils.loadMethod(cls, "setTrebleBoost", Integer.class));
        map.put(CommandID.SET_VIRTUALIZER, ReflectUtils.loadMethod(cls, "setVirtualizer", Integer.class));
        map.put(CommandID.SET_REVERB, ReflectUtils.loadMethod(cls, "setReverb", Integer.class));
        map.put(CommandID.SET_CHANNELBALANCE, ReflectUtils.loadMethod(cls, "setChannelBalance", Float.class));
        map.put(CommandID.SAVE_CUSTOM_EQUALIZER, ReflectUtils.loadMethod(cls, "saveCustomEqualizer", TTEqualizer.Settings.class));
        map.put(CommandID.DELETE_CUSTOM_EQUALIZER, ReflectUtils.loadMethod(cls, "deleteCustomEqualizer", String.class));
        map.put(CommandID.QUERY_CUSTOM_EQUALIZER_LIST, ReflectUtils.loadMethod(cls, "queryCustomEqualizerList", new Class[0]));
        map.put(CommandID.QUERY_EFFECT_USERINFO, ReflectUtils.loadMethod(cls, "queryEffectUserInfo", new Class[0]));
        map.put(CommandID.QUERY_EFFECT, ReflectUtils.loadMethod(cls, "queryEffect", MediaItem.class, Integer.class, Integer.class));
        map.put(CommandID.PICK_EFFECT, ReflectUtils.loadMethod(cls, "pickEffect", String.class));
        map.put(CommandID.BIND_EFFECT, ReflectUtils.loadMethod(cls, "bindEffect", String.class));
        map.put(CommandID.QUERY_PRIVATE_EFFECT, ReflectUtils.loadMethod(cls, "queryPrivateEffect", new Class[0]));
        map.put(CommandID.DELETE_PRIVATE_EFFECT_LIST, ReflectUtils.loadMethod(cls, "deletePrivateEffectList", List.class));
        map.put(CommandID.SET_EFFECT_ITEM, ReflectUtils.loadMethod(cls, "setEffectItem", AudioEffectItem.class));
        map.put(CommandID.SAVE_EFFECT_TO_LOCAL, ReflectUtils.loadMethod(cls, "saveEffectToLocal", MediaItem.class, AudioEffectCache.class));
        map.put(CommandID.SAVE_EFFECT_TO_NETWORK, ReflectUtils.loadMethod(cls, "saveEffectToNetwork", MediaItem.class, AudioEffectItemData.class, Integer.class, Integer.class));
        map.put(CommandID.SAVE_EFFECT, ReflectUtils.loadMethod(cls, "saveEffect", MediaItem.class, AudioEffectCache.class, Boolean.class));
        map.put(CommandID.IS_PICKED_EFFECT, ReflectUtils.loadMethod(cls, "isPickedEffect", String.class));
        map.put(CommandID.SET_AUDIO_EFFECT_TRY_MODE, ReflectUtils.loadMethod(cls, "setAudioEffectTryMode", Boolean.class));
        map.put(CommandID.SET_AUDIO_EFFECT_RESET, ReflectUtils.loadMethod(cls, "setAudioEffectReset", new Class[0]));
        map.put(CommandID.AUDIOEFFECT_CHANGED, ReflectUtils.loadMethod(cls, "audioeffectChanged", new Class[0]));
    }

    public void setCloudAudioEffectEnabled(Boolean bool) {
        Preferences.setCloudAudioEffectEnabled(bool.booleanValue());
    }

    public void setLocalAudioEffectEnabled(Boolean bool) {
        if (bool.booleanValue()) {
            SupportFactory.getInstance(BaseApplication.getApplication()).reloadAudioEffectNow();
        } else {
            SupportFactory.getInstance(BaseApplication.getApplication()).loadAudioEffect();
        }
    }

    public void setAudioEffectTryMode(Boolean bool) {
        SupportFactory.getInstance(BaseApplication.getApplication()).setAudioEffectEnabled(bool);
    }

    public void applyCloudAudioEffect(AudioEffectItem audioEffectItem, Boolean bool) {
        SupportFactory.getInstance(BaseApplication.getApplication()).applyAudioEffectItem(audioEffectItem, bool.booleanValue());
    }

    public void setEqualizer(TTEqualizer.Settings settings) {
        Preferences.setEqualizerSetting(settings.toString());
        reloadAudioEffect(7);
    }

    /* renamed from: g */
    private void notifyManualEffectUpdated() {
        CommandCenter.getInstance().executeDelayed(new Command(CommandID.UPDATE_MANUAL_SETTING_EFFECT, new Object[0]), ModuleID.AUDIO_EFFECT, 500);
    }

    /* renamed from: a */
    private void reloadAudioEffect(int i) {
        SupportFactory.getInstance(BaseApplication.getApplication()).reloadAudioEffect(i);
        notifyManualEffectUpdated();
    }

    public TTEqualizer.Settings getEqualizer() {
        TTEqualizer.Settings settings;
        try {
            AudioEffectParam getAudioEffectParam = SupportFactory.getInstance(BaseApplication.getApplication()).getAudioEffectParam();
            if (getAudioEffectParam == null) {
                settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
            } else {
                settings = new TTEqualizer.Settings(getAudioEffectParam.getEqualizerText());
            }
            return settings;
        } catch (Exception e) {
            return null;
        }
    }

    public void setBassBoost(Integer num) {
        Preferences.setBassboostStrength(num.intValue());
        reloadAudioEffect(1);
    }

    public void setAudioEffectReset() {
        SupportFactory.getInstance(BaseApplication.getApplication()).resetAudioEffect();
        notifyManualEffectUpdated();
    }

    public void setBoostLimitEnabled(Boolean bool) {
        Preferences.setBoostlimitEnabled(bool.booleanValue());
        reloadAudioEffect(6);
    }

    public void setTrebleBoost(Integer num) {
        Preferences.setTrebleboostStrength(num.intValue());
        reloadAudioEffect(2);
    }

    public void setVirtualizer(Integer num) {
        Preferences.setVirtualizerStrength(num.intValue());
        reloadAudioEffect(3);
    }

    public void setReverb(Integer num) {
        Preferences.setReverbPreset(num.intValue());
        reloadAudioEffect(4);
    }

    public void setChannelBalance(Float f) {
        Preferences.setChannelBalance(f.floatValue());
        reloadAudioEffect(5);
    }

    public void saveCustomEqualizer(TTEqualizer.Settings settings) {
        DebugUtils.assertNotNull(settings, "TTEqualizer.Settings");
        validateCustomEqualizerName(settings.getName());
        String getEqualizerFilePath = getEqualizerFilePath(settings.getName());
        FileUtils.exists(getEqualizerFilePath);
        FileUtils.writeStringToFile(settings.toString(), getEqualizerFilePath);
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_CUSTOM_EQUALIZER, settings), ModuleID.AUDIO_EFFECT);
    }

    public void deleteCustomEqualizer(String str) {
        DebugUtils.assertNotNull(str, "equalizerName");
        validateCustomEqualizerName(str);
        FileUtils.exists(getEqualizerFilePath(str));
    }

    /* renamed from: a */
    private String getEqualizerFilePath(String str) {
        return TTPodConfig.getEqualizerPath() + File.separator + str + ".tteq";
    }

    public void queryCustomEqualizerList() {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.6
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                File[] listFiles = new File(TTPodConfig.getEqualizerPath()).listFiles();
                if (listFiles != null) {
                    Arrays.sort(listFiles, new Comparator<File>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.6.1
                        @Override // java.util.Comparator
                        /* renamed from: a */
                        public int compare(File file, File file2) {
                            long lastModified = file.lastModified() - file2.lastModified();
                            if (lastModified < 0) {
                                return 1;
                            }
                            if (lastModified > 0) {
                                return -1;
                            }
                            return 0;
                        }
                    });
                    for (File file : listFiles) {
                        if (file.getAbsolutePath().endsWith(".tteq")) {
                            try {
                                TTEqualizer.Settings settings = new TTEqualizer.Settings(StringUtils.streamToString(new FileInputStream(file)));
                                settings.setName(FileUtils.getFilenameWithoutExtension(file.getAbsolutePath()));
                                arrayList.add(settings);
                            } catch (Exception e) {
                                e.printStackTrace();
                                try {
                                    String[] split = StringUtils.streamToString(new FileInputStream(file)).split(" ");
                                    if (split != null && split.length == 10) {
                                        try {
                                            short[] sArr = new short[10];
                                            int length = split.length;
                                            int i = 0;
                                            int i2 = 0;
                                            while (i < length) {
                                                sArr[i2] = Short.parseShort(split[i]);
                                                i++;
                                                i2++;
                                            }
                                            arrayList.add(new TTEqualizer.Settings(FileUtils.getFilenameWithoutExtension(file.getAbsolutePath()), (short) 10, sArr));
                                        } catch (NumberFormatException e2) {
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                }
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_CUSTOM_EQUALIZER_LIST, arrayList), ModuleID.AUDIO_EFFECT);
            }
        });
    }

    /* renamed from: b */
    private void validateCustomEqualizerName(String str) {
        if (EnvironmentUtils.AppConfig.getTestMode() && EqualizerPreset.getPresetNames().contains(str)) {
            throw new IllegalArgumentException(str + " is default preset!");
        }
    }

    public void queryEffectUserInfo() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            CloudAudioEffectAPI.getUserInfo(getUserInfo.getAccessToken()).executeAsync(new RequestCallback<AudioEffectUserResult>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.7
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(AudioEffectUserResult audioEffectUserResult) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_QUERY_EFFECT_USERINFO, audioEffectUserResult), ModuleID.AUDIO_EFFECT);
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(AudioEffectUserResult audioEffectUserResult) {
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_QUERY_EFFECT_USERINFO, audioEffectUserResult), ModuleID.AUDIO_EFFECT);
                }
            });
        }
    }

    public void queryEffect(MediaItem mediaItem, Integer num, Integer num2) {
        Request<AudioEffectItemResult> queryBySongInfo;
        if (mediaItem.getSongID() != null && mediaItem.getSongID().longValue() != 0) {
            queryBySongInfo = CloudAudioEffectAPI.queryBySongId(mediaItem.getSongID().longValue(), num.intValue(), num2.intValue());
        } else {
            queryBySongInfo = CloudAudioEffectAPI.queryBySongInfo(mediaItem.getTitle(), mediaItem.getArtist(), num.intValue(), num2.intValue());
        }
        queryBySongInfo.executeAsync(new RequestCallback<AudioEffectItemResult>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.8
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(AudioEffectItemResult audioEffectItemResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_QUERY_EFFECT, audioEffectItemResult), ModuleID.AUDIO_EFFECT);
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(AudioEffectItemResult audioEffectItemResult) {
                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_QUERY_EFFECT, audioEffectItemResult), ModuleID.AUDIO_EFFECT);
            }
        });
    }

    public void pickEffect(final String str) {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            CloudAudioEffectAPI.pickAudioEffect(getUserInfo.getAccessToken(), str).executeAsync(new RequestCallback<AudioEffectCommResult>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.9
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(AudioEffectCommResult audioEffectCommResult) {
                    AudioEffectModule.this.booleanMap.put(str, Boolean.TRUE);
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PICK_EFFECT, audioEffectCommResult, str), ModuleID.AUDIO_EFFECT);
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(AudioEffectCommResult audioEffectCommResult) {
                    AudioEffectModule.this.booleanMap.put(str, Boolean.TRUE);
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_PICK_EFFECT, audioEffectCommResult, str), ModuleID.AUDIO_EFFECT);
                }
            });
        }
    }

    public void bindEffect(String str) {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            CloudAudioEffectAPI.bindAudioEffect(getUserInfo.getAccessToken(), str).executeAsync(new RequestCallback<AudioEffectCommResult>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.10
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(AudioEffectCommResult audioEffectCommResult) {
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(AudioEffectCommResult audioEffectCommResult) {
                }
            });
        }
    }

    public void queryPrivateEffect() {
        TaskScheduler.start(this.reloadEffectRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void reloadAllEffectGroups() {
        reloadLocalEffectGroup();
        File file = new File(TTPodConfig.getEffectPath());
        if (!file.exists()) {
            file.mkdirs();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_QUERY_PRIVATE_EFFECT, new ArrayList(), new ArrayList()), ModuleID.AUDIO_EFFECT);
            return;
        }
        ArrayList<PrivateEffectItem> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<PrivateEffectItem> arrayList3 = new ArrayList();
        for (File file2 : listFiles) {
            PrivateEffectItem loadPrivateEffectItem = loadPrivateEffectItem(file2.getAbsolutePath());
            if (loadPrivateEffectItem != null) {
                long getSongId = loadPrivateEffectItem.getSongId();
                if (getSongId == 0 && !StringUtils.isEmpty(loadPrivateEffectItem.getNickName())) {
                    MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(loadPrivateEffectItem.getNickName());
                    LogUtils.debug("AudioEffectModule", "buildMediaItem from " + loadPrivateEffectItem.getNickName() + ", mediaitem=" + fromLocalFile);
                    if (fromLocalFile != null) {
                        fromLocalFile.setSongID(Long.valueOf(getSongId));
                        loadPrivateEffectItem.setMediaItem(fromLocalFile);
                        arrayList.add(loadPrivateEffectItem);
                    }
                } else if (getSongId > 0) {
                    String formatSongId = formatSongId(Long.valueOf(getSongId));
                    CONST_REENTRANT_LOCK.lock();
                    if (this.stringList2.contains(formatSongId)) {
                        CONST_REENTRANT_LOCK.unlock();
                        MediaItem queryMediaItem = MediaStorage.queryMediaItem(sContext, MediaStorage.GROUP_ID_EFFECT_ONLINE, formatSongId);
                        if (queryMediaItem != null) {
                            queryMediaItem.setLocalDataSource(loadPrivateEffectItem.getNickName());
                            loadPrivateEffectItem.setMediaItem(queryMediaItem);
                            arrayList.add(loadPrivateEffectItem);
                        } else {
                            arrayList2.add(Long.valueOf(getSongId));
                            arrayList3.add(loadPrivateEffectItem);
                        }
                    } else {
                        CONST_REENTRANT_LOCK.unlock();
                        arrayList2.add(Long.valueOf(getSongId));
                        arrayList3.add(loadPrivateEffectItem);
                    }
                }
            }
        }
        if (arrayList2.size() > 0) {
            OnlineMediaItemsResult m8531f = OnlineMediaItemAPI.getDownloadSongs(arrayList2).execute();
            if (m8531f.getCode() == 1) {
                for (OnlineMediaItem onlineMediaItem : m8531f.getDataList()) {
                    for (PrivateEffectItem privateEffectItem : arrayList3) {
                        if (privateEffectItem.getSongId() == onlineMediaItem.getSongId()) {
                            MediaItem fromOnlineMediaItem = MediaItemUtils.fromOnlineMediaItem(onlineMediaItem);
                            fromOnlineMediaItem.setLocalDataSource(privateEffectItem.getNickName());
                            privateEffectItem.setMediaItem(fromOnlineMediaItem);
                            LogUtils.debug("AudioEffectModule", "insert MediaItem GROUP_ID_EFFECT_ONLINE " + fromOnlineMediaItem.getTitle() + "-" + fromOnlineMediaItem.getArtist());
                            MediaStorage.insertMediaItem(sContext, MediaStorage.GROUP_ID_EFFECT_ONLINE, fromOnlineMediaItem);
                            CONST_REENTRANT_LOCK.lock();
                            if (!this.stringList2.contains(fromOnlineMediaItem.getID())) {
                                this.stringList2.add(fromOnlineMediaItem.getID());
                            }
                            CONST_REENTRANT_LOCK.unlock();
                        }
                    }
                }
                arrayList.addAll(arrayList3);
            }
        }
        Collections.sort(arrayList, new Comparator<PrivateEffectItem>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.11
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(PrivateEffectItem privateEffectItem2, PrivateEffectItem privateEffectItem3) {
                long getUpdateTime = privateEffectItem2.getUpdateTime() - privateEffectItem3.getUpdateTime();
                if (getUpdateTime < 0) {
                    return 1;
                }
                if (getUpdateTime > 0) {
                    return -1;
                }
                return 0;
            }
        });
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        for (PrivateEffectItem privateEffectItem2 : arrayList) {
            arrayList4.add(privateEffectItem2.getMediaItem());
        }
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_QUERY_PRIVATE_EFFECT, arrayList, arrayList4), ModuleID.AUDIO_EFFECT);
    }

    /* renamed from: a */
    private String formatSongId(Long l) {
        if (l == null) {
            throw new IllegalArgumentException("SongId must not be null!");
        }
        return SecurityUtils.MD5Hex.stringToMD5Hex(String.valueOf(l));
    }

    /* renamed from: i */
    private void reloadLocalEffectGroup() {
        loadEffectGroupItems(MediaStorage.GROUP_ID_EFFECT_LOCAL);
        loadEffectGroupItems(MediaStorage.GROUP_ID_EFFECT_ONLINE);
    }

    /* renamed from: c */
    private void loadEffectGroupItems(String str) {
        Iterator<MediaItem> it = MediaStorage.queryMediaItemList(sContext, str, Preferences.getSortOrderPrefix(str)).iterator();
        while (it.hasNext()) {
            MediaItem next = it.next();
            if (!FileUtils.isFile(AudioEffectUtils.getEffectCacheFilePath(next))) {
                MediaStorage.deleteMediaItem(sContext, str, next.getID());
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public PrivateEffectItem loadPrivateEffectItem(String str) {
        AudioEffectCache audioEffectCache = (AudioEffectCache) JSONUtils.fromJson(FileUtils.readStringFromFile(str), AudioEffectCache.class);
        if (audioEffectCache == null) {
            return null;
        }
        PrivateEffectItem privateEffectItem = new PrivateEffectItem(str, audioEffectCache);
        privateEffectItem.setUpdateTime(audioEffectCache.getUpdateTime());
        return privateEffectItem;
    }

    public void deletePrivateEffectList(final List list) {
        if (list != null && list.size() != 0) {
            if (list.get(0).getClass().equals(PrivateEffectItem.class)) {
                TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.12
                    @Override // java.lang.Runnable
                    public void run() {
                        for (Object privateEffectItem : list) {
                            FileUtils.exists(((PrivateEffectItem)privateEffectItem).getFilePath());
                        }
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DELETE_PRIVATE_EFFECT_LIST, new Object[0]), ModuleID.AUDIO_EFFECT);
                    }
                });
            } else if (list.get(0).getClass().equals(MediaItem.class)) {
                TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int i = 0;
                        File file = new File(TTPodConfig.getEffectPath());
                        if (file.exists()) {
                            File[] listFiles = file.listFiles();
                            ArrayList arrayList = new ArrayList();
                            for (File file2 : listFiles) {
                                PrivateEffectItem loadPrivateEffectItem = AudioEffectModule.this.loadPrivateEffectItem(file2.getAbsolutePath());
                                if (loadPrivateEffectItem != null) {
                                    arrayList.add(loadPrivateEffectItem);
                                }
                            }
                            int size = arrayList.size();
                            if (size != 0) {
                                int size2 = list.size();
                                int i2 = 0;
                                for (int i3 = 0; i3 < size2; i3++) {
                                    MediaItem mediaItem = (MediaItem) list.get(i3);
                                    int i4 = 0;
                                    while (i4 < size) {
                                        PrivateEffectItem privateEffectItem = (PrivateEffectItem) arrayList.get(i4);
                                        if (privateEffectItem != null) {
                                            if (privateEffectItem.getNickName() == null) {
                                                i = i2;
                                            } else if (StringUtils.equals(privateEffectItem.getNickName(), mediaItem.getLocalDataSource())) {
                                                FileUtils.exists(privateEffectItem.getFilePath());
                                                i = i2 + 1;
                                            }
                                            i4++;
                                            i2 = i;
                                        }
                                        i = i2;
                                        i4++;
                                        i2 = i;
                                    }
                                    FileUtils.exists(AudioEffectUtils.buildCacheEffectPath(mediaItem.getSongID(), mediaItem.getTitle(), mediaItem.getArtist()));
                                    if (Cache.getInstance().getCurrentPlayMediaItem().equals(mediaItem)) {
                                        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SET_LOCAL_AUDIO_EFFECT, true));
                                        CommandCenter.getInstance().executeDelayed(new Command(CommandID.UPDATE_AUDIO_EFFECT_INFO, new Object[0]), ModuleID.AUDIO_EFFECT, 500);
                                    }
                                }
                                if (i2 > 0) {
                                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DELETE_PRIVATE_EFFECT_LIST, new Object[0]), ModuleID.AUDIO_EFFECT);
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public void setEffectItem(AudioEffectItem audioEffectItem) {
        setEqualizer(new TTEqualizer.Settings("", (short) 10, audioEffectItem.getDataEqualizer()));
        setReverb(Integer.valueOf(audioEffectItem.getDataReverb()));
        setBassBoost(Integer.valueOf(audioEffectItem.getDataBass()));
        setTrebleBoost(Integer.valueOf(audioEffectItem.getDataTreble()));
        setVirtualizer(Integer.valueOf(audioEffectItem.getDataVirtualizer()));
        setChannelBalance(Float.valueOf(audioEffectItem.getDataBalance()));
        setBoostLimitEnabled(Boolean.valueOf(audioEffectItem.getDataIsLimit()));
    }

    public void saveEffectToLocal(MediaItem mediaItem, AudioEffectCache audioEffectCache) {
        BufferedWriter bufferedWriter;
        Exception e;
        this.handler.removeCallbacks(this.runnable);
        try {
            String title = mediaItem.getTitle();
            String artist = mediaItem.getArtist();
            AudioEffectID audioEffectID = new AudioEffectID();
            TTPodUser getUserInfo = Preferences.getUserInfo();
            audioEffectID.initFromCache(getUserInfo == null ? 0L : getUserInfo.getUserId(), title, artist, audioEffectCache);
            audioEffectCache.setEffectId(audioEffectCache.getEffectId());
            bufferedWriter = new BufferedWriter(new FileWriter(AudioEffectUtils.getEffectCacheFilePath(mediaItem), false));
        } catch (Exception e1) {
            e = e1;
            bufferedWriter = null;
        }
        try {
            bufferedWriter.write(JSONUtils.toJson(audioEffectCache));
            bufferedWriter.flush();
            bufferedWriter.close();
            savePrivateEffect(mediaItem);
            this.handler.postDelayed(this.runnable, 160L);
        } catch (Exception e2) {
            e = e2;
            LogUtils.error("AudioEffectModule", "saveEffect error", e);
            try {
                bufferedWriter.close();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_LOCAL, Boolean.FALSE), ModuleID.AUDIO_EFFECT);
        }
    }

    public void saveEffect(final MediaItem mediaItem, final AudioEffectCache audioEffectCache, final Boolean bool) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.3
            /* JADX WARN: Removed duplicated region for block: B:12:0x00c5  */
            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                BufferedWriter bufferedWriter;
                Request<AudioEffectAddResult> createAudioEffect;
                String title = mediaItem.getTitle();
                String artist = mediaItem.getArtist();
                Long songID = mediaItem.getSongID();
                String str = Build.MODEL;
                Integer valueOf = Integer.valueOf(audioEffectCache.getStyle());
                Integer valueOf2 = Integer.valueOf(audioEffectCache.getOutput());
                AudioEffectID audioEffectID = new AudioEffectID();
                TTPodUser getUserInfo = Preferences.getUserInfo();
                audioEffectID.initFromCache(getUserInfo == null ? 0L : getUserInfo.getUserId(), title, artist, audioEffectCache);
                String toEffectIdString = audioEffectID.toEffectIdString();
                Exception e;
                try {
                    audioEffectCache.setEffectId(toEffectIdString);
                    bufferedWriter = new BufferedWriter(new FileWriter(AudioEffectUtils.getEffectCacheFilePath(mediaItem), false));
                    try {
                        bufferedWriter.write(JSONUtils.toJson(audioEffectCache));
                        bufferedWriter.flush();
                        bufferedWriter.close();
                        AudioEffectModule.this.savePrivateEffect(mediaItem);
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_LOCAL, Boolean.TRUE), ModuleID.AUDIO_EFFECT);
                        if (!bool.booleanValue()) {
                            CommandCenter.getInstance().executeOnModule(new Command(CommandID.EFFECT_SAVE_RESULT, Boolean.TRUE), ModuleID.AUDIO_EFFECT);
                        }
                    } catch (Exception e1) {
                        e = e1;
                        LogUtils.error("AudioEffectModule", "saveEffect error", e);
                        try {
                            bufferedWriter.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_LOCAL, Boolean.FALSE), ModuleID.AUDIO_EFFECT);
                        if (!bool.booleanValue()) {
                            CommandCenter.getInstance().executeOnModule(new Command(CommandID.EFFECT_SAVE_RESULT, Boolean.FALSE), ModuleID.AUDIO_EFFECT);
                        }
                        if (!bool.booleanValue()) {
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    bufferedWriter = null;
                }
                if (!bool.booleanValue()) {
                    AudioEffectItemData audioEffectItemData = new AudioEffectItemData();
                    audioEffectItemData.setEqualizer(audioEffectCache.getEqualizerData());
                    audioEffectItemData.setBalance(audioEffectCache.getChannelBalance());
                    audioEffectItemData.setBass(audioEffectCache.getBass());
                    audioEffectItemData.setTreble(audioEffectCache.getTreble());
                    audioEffectItemData.setVirtualizer(audioEffectCache.getVirtualizer());
                    audioEffectItemData.setReverb(audioEffectCache.getReverb());
                    audioEffectItemData.setIsLimit(audioEffectCache.isBoostLimit());
                    if (getUserInfo != null) {
                        if (songID == null || songID.longValue() == 0) {
                            createAudioEffect = CloudAudioEffectAPI.createAudioEffect(getUserInfo.getAccessToken(), toEffectIdString, valueOf.intValue(), title, artist, valueOf2.intValue(), str, audioEffectItemData);
                        } else {
                            createAudioEffect = CloudAudioEffectAPI.createAudioEffect(getUserInfo.getAccessToken(), toEffectIdString, valueOf.intValue(), songID.longValue(), title, artist, valueOf2.intValue(), str, audioEffectItemData);
                        }
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_NETWORK, createAudioEffect.execute()), ModuleID.AUDIO_EFFECT);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void savePrivateEffect(MediaItem mediaItem) {
        CONST_REENTRANT_LOCK.lock();
        if (mediaItem.isOnline()) {
            if (this.stringList2.contains(mediaItem.getID())) {
                MediaStorage.deleteMediaItem(sContext, MediaStorage.GROUP_ID_EFFECT_ONLINE, mediaItem.getID());
            } else {
                this.stringList2.add(mediaItem.getID());
            }
            CommandCenter.getInstance().execute(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_EFFECT_ONLINE, mediaItem));
        } else {
            if (this.stringList.contains(mediaItem.getID())) {
                MediaStorage.deleteMediaItem(sContext, MediaStorage.GROUP_ID_EFFECT_LOCAL, mediaItem.getID());
            } else {
                this.stringList.add(mediaItem.getID());
            }
            CommandCenter.getInstance().execute(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_EFFECT_LOCAL, mediaItem));
        }
        CONST_REENTRANT_LOCK.unlock();
    }

    public void saveEffectToNetwork(MediaItem mediaItem, AudioEffectItemData audioEffectItemData, Integer num, Integer num2) {
        Request<AudioEffectAddResult> createAudioEffect;
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (mediaItem != null && getUserInfo != null) {
            String title = mediaItem.getTitle();
            String artist = mediaItem.getArtist();
            Long songID = mediaItem.getSongID();
            String toEffectIdString = new AudioEffectID(getUserInfo == null ? 0L : getUserInfo.getUserId(), title, artist, audioEffectItemData.getEqualizer(), audioEffectItemData.getBass(), audioEffectItemData.getTreble(), audioEffectItemData.getVirtualizer(), audioEffectItemData.getReverb(), audioEffectItemData.getBalance(), audioEffectItemData.getIsLimit()).toEffectIdString();
            String str = Build.MODEL;
            if (songID == null || songID.longValue() == 0) {
                createAudioEffect = CloudAudioEffectAPI.createAudioEffect(getUserInfo.getAccessToken(), toEffectIdString, num.intValue(), title, artist, num2.intValue(), str, audioEffectItemData);
            } else {
                createAudioEffect = CloudAudioEffectAPI.createAudioEffect(getUserInfo.getAccessToken(), toEffectIdString, num.intValue(), songID.longValue(), title, artist, num2.intValue(), str, audioEffectItemData);
            }
            createAudioEffect.executeAsync(new RequestCallback<AudioEffectAddResult>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.c.4
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(AudioEffectAddResult audioEffectAddResult) {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_NETWORK, audioEffectAddResult), ModuleID.AUDIO_EFFECT);
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(AudioEffectAddResult audioEffectAddResult) {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SAVE_EFFECT_TO_NETWORK, audioEffectAddResult), ModuleID.AUDIO_EFFECT);
                }
            });
        }
    }

    public void audioeffectChanged() {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_AUDIO_EFFECT_INFO, new Object[0]), ModuleID.AUDIO_EFFECT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public List<String> queryEffectMediaIds(String str) {
        return MediaStorage.queryMediaIDs(sContext, str, Preferences.getSortOrderPrefix(str));
    }

    public Boolean isPickedEffect(String str) {
        return this.booleanMap.get(str);
    }
}
