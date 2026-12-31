package com.sds.android.ttpod.framework.modules.core.audioeffect;

import com.sds.android.ttpod.media.mediastore.MediaItem;

/* renamed from: com.sds.android.ttpod.framework.modules.core.audioeffect.f */
/* loaded from: classes.dex */
public class PrivateEffectItem {

    /* renamed from: a */
    private long f5887a;

    /* renamed from: b */
    private String f5888b;

    /* renamed from: c */
    private String f5889c;

    /* renamed from: d */
    private String f5890d;

    /* renamed from: e */
    private String f5891e;

    /* renamed from: f */
    private String f5892f;

    /* renamed from: g */
    private MediaItem f5893g;

    /* renamed from: h */
    private long f5894h;

    /* renamed from: i */
    private short[] f5895i;

    /* renamed from: j */
    private int f5896j;

    /* renamed from: k */
    private int f5897k;

    /* renamed from: l */
    private int f5898l;

    public PrivateEffectItem(String str, AudioEffectCache audioEffectCache) {
        this.f5887a = 0L;
        this.f5895i = new short[]{10};
        this.f5896j = 0;
        this.f5897k = 0;
        this.f5898l = 0;
        this.f5887a = audioEffectCache.getSongId().longValue();
        this.f5888b = audioEffectCache.getSingerName() + " - " + audioEffectCache.getSongName();
        this.f5889c = audioEffectCache.getNickName();
        this.f5890d = EqualizerPreset.getPresetNameByIndex(audioEffectCache.getStyle());
        this.f5891e = str;
        this.f5892f = audioEffectCache.getFilePath();
        this.f5895i = audioEffectCache.getEqualizerData();
        this.f5896j = audioEffectCache.getBass();
        this.f5897k = audioEffectCache.getTreble();
        this.f5898l = audioEffectCache.getVirtualizer();
    }

    /* renamed from: a */
    public String getEffectId() {
        return this.f5888b;
    }

    /* renamed from: b */
    public String getSongName() {
        return this.f5889c;
    }

    /* renamed from: c */
    public String getFilePath() {
        return this.f5891e;
    }

    /* renamed from: d */
    public String getNickName() {
        return this.f5892f;
    }

    /* renamed from: e */
    public long getSongId() {
        return this.f5887a;
    }

    /* renamed from: f */
    public MediaItem getMediaItem() {
        return this.f5893g;
    }

    /* renamed from: a */
    public void setMediaItem(MediaItem mediaItem) {
        this.f5893g = mediaItem;
    }

    /* renamed from: g */
    public long getUpdateTime() {
        return this.f5894h;
    }

    /* renamed from: a */
    public void setUpdateTime(long j) {
        this.f5894h = j;
    }

    /* renamed from: h */
    public short[] getEqualizerData() {
        return this.f5895i;
    }

    /* renamed from: i */
    public int getBass() {
        return this.f5896j;
    }

    /* renamed from: j */
    public int getVirtualizer() {
        return this.f5897k;
    }

    /* renamed from: k */
    public int getReverb() {
        return this.f5898l;
    }
}
