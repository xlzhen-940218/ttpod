package com.sds.android.ttpod.framework.modules.core.audioeffect;

import com.sds.android.ttpod.media.mediastore.MediaItem;

/* renamed from: com.sds.android.ttpod.framework.modules.core.audioeffect.f */
/* loaded from: classes.dex */
public class PrivateEffectItem {

    /* renamed from: a */
    private long timeMs;

    /* renamed from: b */
    private String name;

    /* renamed from: c */
    private String name2;

    /* renamed from: d */
    private String name3;

    /* renamed from: e */
    private String text;

    /* renamed from: f */
    private String filePath;

    /* renamed from: g */
    private MediaItem mediaItem;

    /* renamed from: h */
    private long timeMs2;

    /* renamed from: i */
    private short[] shortArray;

    /* renamed from: j */
    private int stateValue;

    /* renamed from: k */
    private int stateValue2;

    /* renamed from: l */
    private int stateValue3;

    public PrivateEffectItem(String str, AudioEffectCache audioEffectCache) {
        this.timeMs = 0L;
        this.shortArray = new short[]{10};
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.timeMs = audioEffectCache.getSongId().longValue();
        this.name = audioEffectCache.getSingerName() + " - " + audioEffectCache.getSongName();
        this.name2 = audioEffectCache.getNickName();
        this.name3 = EqualizerPreset.getPresetNameByIndex(audioEffectCache.getStyle());
        this.text = str;
        this.filePath = audioEffectCache.getFilePath();
        this.shortArray = audioEffectCache.getEqualizerData();
        this.stateValue = audioEffectCache.getBass();
        this.stateValue2 = audioEffectCache.getTreble();
        this.stateValue3 = audioEffectCache.getVirtualizer();
    }

    /* renamed from: a */
    public String getEffectId() {
        return this.name;
    }

    /* renamed from: b */
    public String getSongName() {
        return this.name2;
    }

    /* renamed from: c */
    public String getFilePath() {
        return this.text;
    }

    /* renamed from: d */
    public String getNickName() {
        return this.filePath;
    }

    /* renamed from: e */
    public long getSongId() {
        return this.timeMs;
    }

    /* renamed from: f */
    public MediaItem getMediaItem() {
        return this.mediaItem;
    }

    /* renamed from: a */
    public void setMediaItem(MediaItem mediaItem) {
        this.mediaItem = mediaItem;
    }

    /* renamed from: g */
    public long getUpdateTime() {
        return this.timeMs2;
    }

    /* renamed from: a */
    public void setUpdateTime(long j) {
        this.timeMs2 = j;
    }

    /* renamed from: h */
    public short[] getEqualizerData() {
        return this.shortArray;
    }

    /* renamed from: i */
    public int getBass() {
        return this.stateValue;
    }

    /* renamed from: j */
    public int getVirtualizer() {
        return this.stateValue2;
    }

    /* renamed from: k */
    public int getReverb() {
        return this.stateValue3;
    }
}
