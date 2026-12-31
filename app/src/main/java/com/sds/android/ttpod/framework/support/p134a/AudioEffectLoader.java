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
    private int f7008a;

    /* renamed from: b */
    private MediaPlayerProxy f7009b;

    /* renamed from: c */
    private TTEqualizer.Settings f7010c;

    /* renamed from: d */
    private Handler f7011d = new Handler();

    /* renamed from: e */
    private String f7012e = "";

    /* renamed from: f */
    private int f7013f = 0;

    /* renamed from: g */
    private int f7014g = 0;

    /* renamed from: h */
    private int f7015h = 0;

    /* renamed from: i */
    private int f7016i = 0;

    /* renamed from: j */
    private float f7017j = 0.0f;

    /* renamed from: k */
    private boolean f7018k = true;

    /* renamed from: l */
    private boolean f7019l = false;

    /* renamed from: m */
    private boolean f7020m = false;

    /* renamed from: n */
    private boolean f7021n = false;

    /* renamed from: o */
    private String f7022o = "";

    /* renamed from: p */
    private String f7023p = "";

    /* renamed from: q */
    private int f7024q = 0;

    /* renamed from: r */
    private Context f7025r;

    public AudioEffectLoader(Context context, MediaPlayerProxy mediaPlayerProxy) {
        this.f7008a = 0;
        this.f7010c = null;
        this.f7025r = null;
        this.f7025r = context;
        if (mediaPlayerProxy == null) {
            throw new IllegalArgumentException("attachedMediaPlayerProxy must not be null!");
        }
        this.f7009b = mediaPlayerProxy;
        this.f7008a = 4;
        this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
    }

    /* renamed from: a */
    public void setBoostLimitEnabled(boolean z) {
        this.f7019l = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String getAudioEffectParamJson() {
        AudioEffectParam audioEffectParam = new AudioEffectParam();
        audioEffectParam.setBass(this.f7013f);
        audioEffectParam.setTreble(this.f7014g);
        audioEffectParam.setVirtualizer(this.f7015h);
        audioEffectParam.setReverb(this.f7016i);
        audioEffectParam.setChannelBalance(this.f7017j);
        audioEffectParam.setBoostLimit(this.f7018k);
        audioEffectParam.setIsCloudEffect(Preferences.isEffectIsEdit());
        audioEffectParam.setOutput(this.f7024q);
        audioEffectParam.setDevice(this.f7023p);
        audioEffectParam.setStyle(this.f7008a);
        audioEffectParam.setEffectId(this.f7012e);
        if (this.f7010c == null) {
            this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
        }
        audioEffectParam.setEqualizerText(this.f7010c.toString());
        return JSONUtils.toJson(audioEffectParam);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void reloadAudioEffect() {
        this.f7010c = loadEqualizerSettings();
        this.f7014g = Preferences.getTrebleboostStrength();
        this.f7013f = Preferences.getBassboostStrength();
        this.f7015h = Preferences.getVirtualizerStrength();
        this.f7016i = clampReverbPreset(Preferences.getReverbPreset());
        this.f7017j = Preferences.getChannelBalance();
        this.f7018k = Preferences.isBoostlimitEnabled();
        this.f7023p = "";
        this.f7024q = 0;
        this.f7008a = 4;
        applyAllEffects(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setAudioEffectEnabled(Boolean bool) {
        this.f7021n = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean isAudioEffectEnabled() {
        return this.f7021n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void setUseCloudEffect(Boolean bool) {
        this.f7020m = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void applyAudioEffectItem(AudioEffectItem audioEffectItem, boolean z) {
        this.f7020m = z;
        if (z) {
            this.f7013f = audioEffectItem.getDataBass();
            this.f7014g = audioEffectItem.getDataTreble();
            this.f7015h = audioEffectItem.getDataVirtualizer();
            this.f7016i = clampReverbPreset(audioEffectItem.getDataReverb());
            this.f7017j = audioEffectItem.getDataBalance();
            this.f7018k = audioEffectItem.getDataIsLimit();
            this.f7023p = audioEffectItem.getNickName();
            this.f7024q = audioEffectItem.getStyle();
            this.f7012e = audioEffectItem.getID();
            this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getPresetNameByIndex(this.f7024q), (short) 10, audioEffectItem.getDataEqualizer());
            this.f7019l = false;
            applyAllEffects(true);
            this.f7008a = 3;
            return;
        }
        applyCloudEffectItem(audioEffectItem, false);
    }

    /* renamed from: a */
    public void loadAudioEffect(MediaItem mediaItem, int i) {
        if (mediaItem == null) {
            Preferences.setForceRequestAudioEffect(false);
            if (this.f7010c == null) {
                this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
            }
            switch (i) {
                case 1:
                    this.f7013f = Preferences.getBassboostStrength();
                    applyBassBoost(this.f7013f);
                    break;
                case 2:
                    this.f7014g = Preferences.getTrebleboostStrength();
                    applyTrebleBoost(this.f7014g);
                    break;
                case 3:
                    this.f7015h = Preferences.getVirtualizerStrength();
                    applyVirtualizer(this.f7015h);
                    break;
                case 4:
                    this.f7016i = clampReverbPreset(Preferences.getReverbPreset());
                    applyReverb(this.f7016i);
                    break;
                case 5:
                    this.f7017j = Preferences.getChannelBalance();
                    applyChannelBalance(this.f7017j);
                    break;
                case 6:
                    this.f7018k = Preferences.isBoostlimitEnabled();
                    applyBoostLimit(this.f7018k);
                    break;
                case 7:
                    this.f7010c = new TTEqualizer.Settings(Preferences.getEqualizerSetting());
                    applyEqualizer(this.f7010c);
                    break;
                case 8:
                    applyAllEffects(false);
                    break;
            }
            Preferences.setEqualizerSetting(this.f7010c.toString());
            Preferences.setBassboostStrength(this.f7013f);
            Preferences.setTrebleboostStrength(this.f7014g);
            Preferences.setVirtualizerStrength(this.f7015h);
            Preferences.setReverbPreset(this.f7016i);
            Preferences.setChannelBalance(this.f7017j);
            Preferences.setBoostlimitEnabled(this.f7018k);
            this.f7023p = "";
            this.f7024q = 0;
            this.f7012e = "";
            this.f7008a = 4;
        } else if (this.f7020m) {
            this.f7020m = false;
        } else if (this.f7021n) {
            this.f7021n = false;
            applyAllEffects(false);
        } else if (this.f7019l) {
            reloadAudioEffect();
            this.f7008a = 4;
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
        applyEqualizer(this.f7010c);
        applyReverb(this.f7016i);
        applyBassBoost(this.f7013f);
        applyTrebleBoost(this.f7014g);
        applyVirtualizer(this.f7015h);
        applyBoostLimit(this.f7018k);
        applyChannelBalance(this.f7017j);
        if (z) {
            ReceiverUtils.sendBroadcast(this.f7025r, new Intent(Action.AUDIOEFFECT_CHANGED));
        }
    }

    /* renamed from: b */
    private void applyCloudEffectItem(AudioEffectItem audioEffectItem, boolean z) {
        applyEqualizer(new TTEqualizer.Settings(EqualizerPreset.getPresetNameByIndex(this.f7024q), (short) 10, audioEffectItem.getDataEqualizer()));
        applyReverb(audioEffectItem.getDataReverb());
        applyBassBoost(audioEffectItem.getDataBass());
        applyTrebleBoost(audioEffectItem.getDataTreble());
        applyVirtualizer(audioEffectItem.getDataVirtualizer());
        applyBoostLimit(audioEffectItem.getDataIsLimit());
        applyChannelBalance(audioEffectItem.getDataBalance());
        if (z) {
            ReceiverUtils.sendBroadcast(this.f7025r, new Intent(Action.AUDIOEFFECT_CHANGED));
        }
    }

    /* renamed from: a */
    private void queryCloudAudioEffect(final MediaItem mediaItem) {
        if (Preferences.isCloudAudioEffectEnabled()) {
            String buildEffectPath = AudioEffectUtils.buildEffectPath(mediaItem.getSongID(), mediaItem.getTitle(), mediaItem.getArtist());
            if (mediaItem.getSongID() != null && AudioEffectUtils.hasSavedEffect(mediaItem) && FileUtils.isFile(buildEffectPath)) {
                this.f7008a = 1;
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
                this.f7011d.post(new Runnable() { // from class: com.sds.android.ttpod.framework.support.a.a.1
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
        this.f7013f = Preferences.getBassboostStrength();
        this.f7014g = Preferences.getTrebleboostStrength();
        this.f7015h = Preferences.getVirtualizerStrength();
        this.f7016i = clampReverbPreset(Preferences.getReverbPreset());
        this.f7017j = Preferences.getChannelBalance();
        this.f7018k = Preferences.isBoostlimitEnabled();
        this.f7023p = "";
        this.f7024q = 0;
        this.f7012e = "";
        this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
        String getEqualizerSetting = Preferences.getEqualizerSetting();
        if (!StringUtils.isEmpty(getEqualizerSetting)) {
            this.f7010c = new TTEqualizer.Settings(getEqualizerSetting);
        }
        this.f7008a = 4;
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
        this.f7013f = 0;
        this.f7014g = 0;
        this.f7015h = 0;
        this.f7016i = 0;
        this.f7017j = 0.0f;
        this.f7018k = true;
        this.f7023p = "";
        this.f7024q = 0;
        this.f7012e = "";
        this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
    }

    /* renamed from: h */
    private void resetAndApplyEffects() {
        resetEffectValues();
        this.f7008a = 0;
    }

    /* renamed from: b */
    private void loadEffectFromFile(String str) {
        String m8403i = FileUtils.readStringFromFile(str);
        if (m8403i != null) {
            AudioEffectCache audioEffectCache = (AudioEffectCache) JSONUtils.fromJson(m8403i, AudioEffectCache.class);
            if (audioEffectCache != null) {
                this.f7023p = audioEffectCache.getNickName();
                this.f7024q = audioEffectCache.getStyle();
                this.f7013f = audioEffectCache.getBass();
                this.f7014g = audioEffectCache.getTreble();
                this.f7015h = audioEffectCache.getVirtualizer();
                this.f7016i = clampReverbPreset(audioEffectCache.getReverb());
                this.f7017j = audioEffectCache.getChannelBalance();
                this.f7018k = audioEffectCache.isBoostLimit();
                this.f7012e = audioEffectCache.getEffectId();
                this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getPresetNameByIndex(this.f7024q), (short) 10, audioEffectCache.getEqualizerData());
                this.f7022o = formatTimestamp(audioEffectCache.getUpdateTime());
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
                    this.f7008a = 1;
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
        if (this.f7010c == null) {
            this.f7010c = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName()));
        }
        return this.f7010c.toString();
    }

    /* renamed from: a */
    private void applyEqualizer(TTEqualizer.Settings settings) {
        if (settings != null) {
            this.f7009b.setEqualizer(settings);
        }
        if (settings == null || settings.isFlat()) {
            this.f7009b.setEqualizerEnabled(false);
        } else {
            this.f7009b.setEqualizerEnabled(true);
        }
    }

    /* renamed from: a */
    private void applyReverb(int i) {
        this.f7009b.setReverb(i);
        if (i == 0) {
            this.f7009b.setReverbEnabled(false);
        } else {
            this.f7009b.setReverbEnabled(true);
        }
    }

    /* renamed from: b */
    private void applyBassBoost(int i) {
        this.f7009b.setBassBoost(i);
        if (i == 0) {
            this.f7009b.setBassBoostEnabled(false);
        } else {
            this.f7009b.setBassBoostEnabled(true);
        }
    }

    /* renamed from: c */
    private void applyBoostLimit(boolean z) {
        this.f7009b.setBoostLimitEnabled(z);
    }

    /* renamed from: c */
    private void applyTrebleBoost(int i) {
        this.f7009b.setTrebleBoost(i);
        if (i == 0) {
            this.f7009b.setTrebleBoostEnabled(false);
        } else {
            this.f7009b.setTrebleBoostEnabled(true);
        }
    }

    /* renamed from: d */
    private void applyVirtualizer(int i) {
        this.f7009b.setVirtualizer(i);
        if (i == 0) {
            this.f7009b.setVirtualizerEnabled(false);
        } else {
            this.f7009b.setVirtualizerEnabled(true);
        }
    }

    /* renamed from: a */
    private void applyChannelBalance(float f) {
        this.f7009b.setChannelBalance(f);
    }

    /* renamed from: e */
    public void resetAudioEffect() {
        resetEffectValues();
        Preferences.setEqualizerSetting(this.f7010c.toString());
        Preferences.setBassboostStrength(this.f7013f);
        Preferences.setTrebleboostStrength(this.f7014g);
        Preferences.setVirtualizerStrength(this.f7015h);
        Preferences.setReverbPreset(this.f7016i);
        Preferences.setChannelBalance(this.f7017j);
        Preferences.setBoostlimitEnabled(this.f7018k);
        applyAllEffects(true);
        this.f7008a = 1;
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
