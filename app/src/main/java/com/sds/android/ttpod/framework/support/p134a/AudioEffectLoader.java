package com.sds.android.ttpod.framework.support.p134a;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.sds.android.cloudapi.ttpod.data.AudioEffectItem;
import com.sds.android.cloudapi.ttpod.api.CloudAudioEffectAPI;
import com.sds.android.cloudapi.ttpod.result.AudioEffectItemResult;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectCache;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectParam;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectUtils;
import com.sds.android.ttpod.framework.modules.core.audioeffect.EqualizerPreset;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.audiofx.TTEqualizer;
import com.sds.android.ttpod.media.mediastore.MediaItem;

import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.sds.android.ttpod.framework.support.a.a */
/* loaded from: classes.dex */
public class AudioEffectLoader {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private MediaPlayerProxy mediaPlayerProxy;

    /* renamed from: c */
    private TTEqualizer.Settings settings;

    /* renamed from: d */
    private Handler handler = new Handler();

    /* renamed from: e */
    private String text = "";

    /* renamed from: f */
    private int stateValue2 = 0;

    /* renamed from: g */
    private int stateValue3 = 0;

    /* renamed from: h */
    private int stateValue4 = 0;

    /* renamed from: i */
    private int stateValue5 = 0;

    /* renamed from: j */
    private float ratio = 0.0f;

    /* renamed from: k */
    private boolean isEnabled = true;

    /* renamed from: l */
    private boolean isEnabled2 = false;

    /* renamed from: m */
    private boolean isEnabled3 = false;

    /* renamed from: n */
    private boolean isEnabled4 = false;

    /* renamed from: o */
    private String text2 = "";

    /* renamed from: p */
    private String text3 = "";

    /* renamed from: q */
    private int stateValue6 = 0;

    /* renamed from: r */
    private Context context;

    public AudioEffectLoader(Context context, MediaPlayerProxy mediaPlayerProxy) {
        this.stateValue = 0;
        this.settings = null;
        this.context = null;
        this.context = context;
        if (mediaPlayerProxy == null) {
            throw new IllegalArgumentException("attachedMediaPlayerProxy must not be null!");
        }
        this.mediaPlayerProxy = mediaPlayerProxy;
        this.stateValue = 4;
        this.settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
    }

    /* renamed from: a */
    public void setBoostLimitEnabled(boolean z) {
        this.isEnabled2 = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String getAudioEffectParamJson() {
        AudioEffectParam audioEffectParam = new AudioEffectParam();
        audioEffectParam.setBass(this.stateValue2);
        audioEffectParam.setTreble(this.stateValue3);
        audioEffectParam.setVirtualizer(this.stateValue4);
        audioEffectParam.setReverb(this.stateValue5);
        audioEffectParam.setChannelBalance(this.ratio);
        audioEffectParam.setBoostLimit(this.isEnabled);
        audioEffectParam.setIsCloudEffect(Preferences.isEffectIsEdit());
        audioEffectParam.setOutput(this.stateValue6);
        audioEffectParam.setDevice(this.text3);
        audioEffectParam.setStyle(this.stateValue);
        audioEffectParam.setEffectId(this.text);
        if (this.settings == null) {
            this.settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
        }
        audioEffectParam.setEqualizerText(this.settings.toString());
        return JSONUtils.toJson(audioEffectParam);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void reloadAudioEffect() {
        this.settings = loadEqualizerSettings();
        this.stateValue3 = Preferences.getTrebleboostStrength();
        this.stateValue2 = Preferences.getBassboostStrength();
        this.stateValue4 = Preferences.getVirtualizerStrength();
        this.stateValue5 = clampReverbPreset(Preferences.getReverbPreset());
        this.ratio = Preferences.getChannelBalance();
        this.isEnabled = Preferences.isBoostlimitEnabled();
        this.text3 = "";
        this.stateValue6 = 0;
        this.stateValue = 4;
        applyAllEffects(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setAudioEffectEnabled(Boolean bool) {
        this.isEnabled4 = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean isAudioEffectEnabled() {
        return this.isEnabled4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void setUseCloudEffect(Boolean bool) {
        this.isEnabled3 = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void applyAudioEffectItem(AudioEffectItem audioEffectItem, boolean z) {
        this.isEnabled3 = z;
        if (z) {
            this.stateValue2 = audioEffectItem.getDataBass();
            this.stateValue3 = audioEffectItem.getDataTreble();
            this.stateValue4 = audioEffectItem.getDataVirtualizer();
            this.stateValue5 = clampReverbPreset(audioEffectItem.getDataReverb());
            this.ratio = audioEffectItem.getDataBalance();
            this.isEnabled = audioEffectItem.getDataIsLimit();
            this.text3 = audioEffectItem.getNickName();
            this.stateValue6 = audioEffectItem.getStyle();
            this.text = audioEffectItem.getID();
            this.settings = new TTEqualizer.Settings(EqualizerPreset.getPresetNameByIndex(this.stateValue6), (short) 10, audioEffectItem.getDataEqualizer());
            this.isEnabled2 = false;
            applyAllEffects(true);
            this.stateValue = 3;
            return;
        }
        applyCloudEffectItem(audioEffectItem, false);
    }

    /* renamed from: a */
    public void loadAudioEffect(MediaItem mediaItem, int i) {
        if (mediaItem == null) {
            Preferences.setForceRequestAudioEffect(false);
            if (this.settings == null) {
                this.settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
            }
            switch (i) {
                case 1:
                    this.stateValue2 = Preferences.getBassboostStrength();
                    applyBassBoost(this.stateValue2);
                    break;
                case 2:
                    this.stateValue3 = Preferences.getTrebleboostStrength();
                    applyTrebleBoost(this.stateValue3);
                    break;
                case 3:
                    this.stateValue4 = Preferences.getVirtualizerStrength();
                    applyVirtualizer(this.stateValue4);
                    break;
                case 4:
                    this.stateValue5 = clampReverbPreset(Preferences.getReverbPreset());
                    applyReverb(this.stateValue5);
                    break;
                case 5:
                    this.ratio = Preferences.getChannelBalance();
                    applyChannelBalance(this.ratio);
                    break;
                case 6:
                    this.isEnabled = Preferences.isBoostlimitEnabled();
                    applyBoostLimit(this.isEnabled);
                    break;
                case 7:
                    this.settings = new TTEqualizer.Settings(Preferences.getEqualizerSetting());
                    applyEqualizer(this.settings);
                    break;
                case 8:
                    applyAllEffects(false);
                    break;
            }
            Preferences.setEqualizerSetting(this.settings.toString());
            Preferences.setBassboostStrength(this.stateValue2);
            Preferences.setTrebleboostStrength(this.stateValue3);
            Preferences.setVirtualizerStrength(this.stateValue4);
            Preferences.setReverbPreset(this.stateValue5);
            Preferences.setChannelBalance(this.ratio);
            Preferences.setBoostlimitEnabled(this.isEnabled);
            this.text3 = "";
            this.stateValue6 = 0;
            this.text = "";
            this.stateValue = 4;
        } else if (this.isEnabled3) {
            this.isEnabled3 = false;
        } else if (this.isEnabled4) {
            this.isEnabled4 = false;
            applyAllEffects(false);
        } else if (this.isEnabled2) {
            reloadAudioEffect();
            this.stateValue = 4;
        } else {
            if (mediaItem.isOnline() && StringUtils.isEmpty(mediaItem.getLocalDataSource())) {
                Preferences.setEffectIsEdit(false);
                loadCloudEffectForMedia(mediaItem);
            } else {
                Preferences.setEffectIsEdit(false);
                queryCloudAudioEffect(mediaItem);
            }
            applyAllEffects(true);
        }
    }

    /* renamed from: b */
    private void applyAllEffects(boolean z) {
        applyEqualizer(this.settings);
        applyReverb(this.stateValue5);
        applyBassBoost(this.stateValue2);
        applyTrebleBoost(this.stateValue3);
        applyVirtualizer(this.stateValue4);
        applyBoostLimit(this.isEnabled);
        applyChannelBalance(this.ratio);
        if (z) {
            ReceiverUtils.sendBroadcast(this.context, new Intent(Action.AUDIOEFFECT_CHANGED));
        }
    }

    /* renamed from: b */
    private void applyCloudEffectItem(AudioEffectItem audioEffectItem, boolean z) {
        applyEqualizer(new TTEqualizer.Settings(EqualizerPreset.getPresetNameByIndex(this.stateValue6), (short) 10, audioEffectItem.getDataEqualizer()));
        applyReverb(audioEffectItem.getDataReverb());
        applyBassBoost(audioEffectItem.getDataBass());
        applyTrebleBoost(audioEffectItem.getDataTreble());
        applyVirtualizer(audioEffectItem.getDataVirtualizer());
        applyBoostLimit(audioEffectItem.getDataIsLimit());
        applyChannelBalance(audioEffectItem.getDataBalance());
        if (z) {
            ReceiverUtils.sendBroadcast(this.context, new Intent(Action.AUDIOEFFECT_CHANGED));
        }
    }

    /* renamed from: a */
    private void queryCloudAudioEffect(final MediaItem mediaItem) {
        if (Preferences.isCloudAudioEffectEnabled()) {
            String buildEffectPath = AudioEffectUtils.buildEffectPath(mediaItem.getSongID(), mediaItem.getTitle(), mediaItem.getArtist());
            if (mediaItem.getSongID() != null && AudioEffectUtils.hasSavedEffect(mediaItem) && FileUtils.isFile(buildEffectPath)) {
                this.stateValue = 1;
                loadEffectFromFile(buildEffectPath);
                if (Preferences.isForceRequestAudioEffect()) {
                    Preferences.setForceRequestAudioEffect(false);
                    return;
                }
                return;
            }
            resetAndApplyEffects();
            if (2 == EnvironmentUtils.DeviceConfig.getNetworkType() || !Preferences.isOnlyUseWifi() || Preferences.isForceRequestAudioEffect()) {
                if (Preferences.isForceRequestAudioEffect()) {
                    Preferences.setForceRequestAudioEffect(false);
                }
                this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.framework.support.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CloudAudioEffectAPI.queryBySongInfo(mediaItem.getTitle(), mediaItem.getArtist(), 1, 1).executeAsync(new RequestCallback<AudioEffectItemResult>() { // from class: com.sds.android.ttpod.framework.support.a.a.1.1
                            @Override // com.sds.android.sdk.lib.request.RequestCallback
                            /* renamed from: a */
                            public void onRequestSuccess(AudioEffectItemResult audioEffectItemResult) {
                                AudioEffectItem audioEffectItem;
                                if (audioEffectItemResult.getEffectList().size() > 0 && (audioEffectItem = audioEffectItemResult.getEffectList().get(0)) != null && audioEffectItem.getPickCount() > 1) {
                                    AudioEffectLoader.this.saveCloudEffectToCache(mediaItem.getSongID(), mediaItem.getTitle(), mediaItem.getArtist(), audioEffectItem);
                                }
                            }

                            @Override // com.sds.android.sdk.lib.request.RequestCallback
                            /* renamed from: b */
                            public void onRequestFailure(AudioEffectItemResult audioEffectItemResult) {
                            }
                        });
                    }
                });
                return;
            }
            return;
        }
        loadLocalEffectPreferences();
    }

    /* renamed from: f */
    private void loadLocalEffectPreferences() {
        this.stateValue2 = Preferences.getBassboostStrength();
        this.stateValue3 = Preferences.getTrebleboostStrength();
        this.stateValue4 = Preferences.getVirtualizerStrength();
        this.stateValue5 = clampReverbPreset(Preferences.getReverbPreset());
        this.ratio = Preferences.getChannelBalance();
        this.isEnabled = Preferences.isBoostlimitEnabled();
        this.text3 = "";
        this.stateValue6 = 0;
        this.text = "";
        this.settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
        String getEqualizerSetting = Preferences.getEqualizerSetting();
        if (!StringUtils.isEmpty(getEqualizerSetting)) {
            this.settings = new TTEqualizer.Settings(getEqualizerSetting);
        }
        this.stateValue = 4;
    }

    /* renamed from: a */
    private String formatTimestamp(long j) {
        return new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date(j));
    }

    /* renamed from: a */
    private boolean isValidDateString(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        try {
            return (new Date(System.currentTimeMillis()).getTime() - new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(str).getTime()) / 3600000 > 24;
        } catch (Exception e) {
            return false;
        }
    }

    /* renamed from: g */
    private void resetEffectValues() {
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
        this.stateValue5 = 0;
        this.ratio = 0.0f;
        this.isEnabled = true;
        this.text3 = "";
        this.stateValue6 = 0;
        this.text = "";
        this.settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
    }

    /* renamed from: h */
    private void resetAndApplyEffects() {
        resetEffectValues();
        this.stateValue = 0;
    }

    /* renamed from: b */
    private void loadEffectFromFile(String str) {
        String m8403i = FileUtils.readStringFromFile(str);
        if (m8403i != null) {
            AudioEffectCache audioEffectCache = (AudioEffectCache) JSONUtils.fromJson(m8403i, AudioEffectCache.class);
            if (audioEffectCache != null) {
                this.text3 = audioEffectCache.getNickName();
                this.stateValue6 = audioEffectCache.getStyle();
                this.stateValue2 = audioEffectCache.getBass();
                this.stateValue3 = audioEffectCache.getTreble();
                this.stateValue4 = audioEffectCache.getVirtualizer();
                this.stateValue5 = clampReverbPreset(audioEffectCache.getReverb());
                this.ratio = audioEffectCache.getChannelBalance();
                this.isEnabled = audioEffectCache.isBoostLimit();
                this.text = audioEffectCache.getEffectId();
                this.settings = new TTEqualizer.Settings(EqualizerPreset.getPresetNameByIndex(this.stateValue6), (short) 10, audioEffectCache.getEqualizerData());
                this.text2 = formatTimestamp(audioEffectCache.getUpdateTime());
                return;
            }
            resetAndApplyEffects();
            return;
        }
        resetAndApplyEffects();
    }

    /* renamed from: b */
    private void loadCloudEffectForMedia(MediaItem mediaItem) {
        if (Preferences.isCloudAudioEffectEnabled()) {
            try {
                String buildEffectPath = AudioEffectUtils.buildEffectPath(mediaItem.getSongID(), mediaItem.getTitle(), mediaItem.getArtist());
                if (FileUtils.isFile(buildEffectPath) && AudioEffectUtils.hasSavedEffect(mediaItem)) {
                    this.stateValue = 1;
                    loadEffectFromFile(buildEffectPath);
                } else {
                    resetAndApplyEffects();
                }
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        loadLocalEffectPreferences();
    }

    /* renamed from: i */
    private TTEqualizer.Settings loadEqualizerSettings() {
        TTEqualizer.Settings settings;
        try {
            String getEqualizerSetting = Preferences.getEqualizerSetting();
            if (getEqualizerSetting != null && !StringUtils.isEmpty(getEqualizerSetting)) {
                settings = new TTEqualizer.Settings(getEqualizerSetting);
            } else {
                settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
            }
            return settings;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public String getEqualizerName() {
        if (this.settings == null) {
            this.settings = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
        }
        return this.settings.toString();
    }

    /* renamed from: a */
    private void applyEqualizer(TTEqualizer.Settings settings) {
        if (settings != null) {
            this.mediaPlayerProxy.setEqualizer(settings);
        }
        if (settings == null || settings.isFlat()) {
            this.mediaPlayerProxy.setEqualizerEnabled(false);
        } else {
            this.mediaPlayerProxy.setEqualizerEnabled(true);
        }
    }

    /* renamed from: a */
    private void applyReverb(int i) {
        this.mediaPlayerProxy.setReverb(i);
        if (i == 0) {
            this.mediaPlayerProxy.setReverbEnabled(false);
        } else {
            this.mediaPlayerProxy.setReverbEnabled(true);
        }
    }

    /* renamed from: b */
    private void applyBassBoost(int i) {
        this.mediaPlayerProxy.setBassBoost(i);
        if (i == 0) {
            this.mediaPlayerProxy.setBassBoostEnabled(false);
        } else {
            this.mediaPlayerProxy.setBassBoostEnabled(true);
        }
    }

    /* renamed from: c */
    private void applyBoostLimit(boolean z) {
        this.mediaPlayerProxy.setBoostLimitEnabled(z);
    }

    /* renamed from: c */
    private void applyTrebleBoost(int i) {
        this.mediaPlayerProxy.setTrebleBoost(i);
        if (i == 0) {
            this.mediaPlayerProxy.setTrebleBoostEnabled(false);
        } else {
            this.mediaPlayerProxy.setTrebleBoostEnabled(true);
        }
    }

    /* renamed from: d */
    private void applyVirtualizer(int i) {
        this.mediaPlayerProxy.setVirtualizer(i);
        if (i == 0) {
            this.mediaPlayerProxy.setVirtualizerEnabled(false);
        } else {
            this.mediaPlayerProxy.setVirtualizerEnabled(true);
        }
    }

    /* renamed from: a */
    private void applyChannelBalance(float f) {
        this.mediaPlayerProxy.setChannelBalance(f);
    }

    /* renamed from: e */
    public void resetAudioEffect() {
        resetEffectValues();
        Preferences.setEqualizerSetting(this.settings.toString());
        Preferences.setBassboostStrength(this.stateValue2);
        Preferences.setTrebleboostStrength(this.stateValue3);
        Preferences.setVirtualizerStrength(this.stateValue4);
        Preferences.setReverbPreset(this.stateValue5);
        Preferences.setChannelBalance(this.ratio);
        Preferences.setBoostlimitEnabled(this.isEnabled);
        applyAllEffects(true);
        this.stateValue = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void saveCloudEffectToCache(Long l, String str, String str2, AudioEffectItem audioEffectItem) {
        String buildCacheEffectPath = AudioEffectUtils.buildCacheEffectPath(l, str, str2);
        AudioEffectCache audioEffectCache = new AudioEffectCache();
        audioEffectCache.setEffectId(audioEffectItem.getID());
        audioEffectCache.setSongId(l);
        audioEffectCache.setSongName(str2);
        audioEffectCache.setSingerName(str);
        audioEffectCache.setStyle(audioEffectItem.getStyle());
        audioEffectCache.setOutput(audioEffectItem.getOutput());
        audioEffectCache.setDevice(audioEffectItem.getDevice());
        audioEffectCache.setPickCount(audioEffectItem.getTotal());
        audioEffectCache.setUserId(audioEffectItem.getPickCount());
        audioEffectCache.setNickName(audioEffectItem.getNickName());
        audioEffectCache.setUserPic(audioEffectItem.getPic());
        audioEffectCache.setCreateTime(audioEffectItem.getUserId());
        audioEffectCache.setBass(audioEffectItem.getDataBass());
        audioEffectCache.setTreble(audioEffectItem.getDataTreble());
        audioEffectCache.setVirtualizer(audioEffectItem.getDataVirtualizer());
        audioEffectCache.setReverb(audioEffectItem.getDataReverb());
        audioEffectCache.setChannelBalance(audioEffectItem.getDataBalance());
        audioEffectCache.setBoostLimit(audioEffectItem.getDataIsLimit());
        audioEffectCache.setEqualizerData(audioEffectItem.getDataEqualizer());
        audioEffectCache.setUpdateTime(System.currentTimeMillis());
        FileUtils.writeStringToFile(JSONUtils.toJson(audioEffectCache), buildCacheEffectPath);
    }

    /* renamed from: e */
    private int clampReverbPreset(int i) {
        if (i > Preferences.getCurrentReverbNum() - 1) {
            return 0;
        }
        return i;
    }
}
