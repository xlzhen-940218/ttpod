package com.sds.android.ttpod.framework.modules.core.audioeffect;

import com.sds.android.sdk.lib.util.SecurityUtils;

/* renamed from: com.sds.android.ttpod.framework.modules.core.audioeffect.b */
/* loaded from: classes.dex */
public class AudioEffectID {

    /* renamed from: a */
    private long timeMs;

    /* renamed from: b */
    private String text;

    /* renamed from: c */
    private String text2;

    /* renamed from: d */
    private short[] shortArray;

    /* renamed from: e */
    private int stateValue;

    /* renamed from: f */
    private int stateValue2;

    /* renamed from: g */
    private int stateValue3;

    /* renamed from: h */
    private int stateValue4;

    /* renamed from: i */
    private float ratio;

    /* renamed from: j */
    private boolean isEnabled;

    public AudioEffectID() {
        this.timeMs = 0L;
        this.text = "";
        this.text2 = "";
        this.shortArray = new short[]{0};
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
        this.ratio = 0.0f;
        this.isEnabled = false;
    }

    public AudioEffectID(long j, String str, String str2, short[] sArr, int i, int i2, int i3, int i4, float f, boolean z) {
        this.timeMs = 0L;
        this.text = "";
        this.text2 = "";
        this.shortArray = new short[]{0};
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
        this.ratio = 0.0f;
        this.isEnabled = false;
        this.timeMs = j;
        this.text = str;
        this.text2 = str2;
        this.shortArray = sArr;
        this.stateValue = i;
        this.stateValue2 = i2;
        this.stateValue3 = i3;
        this.stateValue4 = i4;
        this.ratio = f;
        this.isEnabled = z;
    }

    /* renamed from: a */
    public void initFromCache(long j, String str, String str2, AudioEffectCache audioEffectCache) {
        this.timeMs = j;
        this.text = str;
        this.text2 = str2;
        this.shortArray = audioEffectCache.getEqualizerData();
        this.stateValue = audioEffectCache.getBass();
        this.stateValue2 = audioEffectCache.getTreble();
        this.stateValue3 = audioEffectCache.getVirtualizer();
        this.stateValue4 = audioEffectCache.getReverb();
        this.ratio = audioEffectCache.getChannelBalance();
        this.isEnabled = audioEffectCache.isBoostLimit();
    }

    /* renamed from: a */
    public String toEffectIdString() {
        String str = "Equalizer:{";
        for (short s = 0; s < this.shortArray.length; s = (short) (s + 1)) {
            str = str + "Level" + ((int) s) + ":" + ((int) this.shortArray[s]) + ",";
        }
        return SecurityUtils.MD5Hex.stringToHex("UserId:" + this.timeMs + " SongName:" + this.text + " SingerName:" + this.text2 + " Bass:" + this.stateValue + " Treble:" + this.stateValue2 + " Virtualizer:" + this.stateValue3 + " Reverb:" + this.stateValue4 + " Balance:" + this.ratio + " Islimit:" + this.isEnabled + " " + (str + "}"));
    }
}
