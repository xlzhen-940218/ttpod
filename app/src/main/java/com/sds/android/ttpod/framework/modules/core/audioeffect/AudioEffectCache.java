package com.sds.android.ttpod.framework.modules.core.audioeffect;


import com.google.gson.annotations.SerializedName;
import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.ttpod.media.mediastore.old.MediaStoreOld;

import java.io.Serializable;

/* renamed from: com.sds.android.ttpod.framework.modules.core.audioeffect.a */
/* loaded from: classes.dex */
public class AudioEffectCache implements Serializable {
    @SerializedName(value = "_ID")

    /* renamed from: a */
    private String text = "";
    @SerializedName(value = "song_id")

    /* renamed from: b */
    private long timeMs = 0;
    @SerializedName(value = "artist")

    /* renamed from: c */
    private String text2 = "";
    @SerializedName(value = "title")

    /* renamed from: d */
    private String text3 = "";
    @SerializedName(value = "style")

    /* renamed from: e */
    private int stateValue = 0;
    @SerializedName(value = "output")

    /* renamed from: f */
    private int stateValue2 = 0;
    @SerializedName(value = "device")

    /* renamed from: g */
    private String text4 = "";
    @SerializedName(value = "total")

    /* renamed from: h */
    private int stateValue3 = 0;
    @SerializedName(value = "pick_cout")

    /* renamed from: i */
    private int stateValue4 = 0;
    @SerializedName(value = "nickname")

    /* renamed from: j */
    private String text5 = "";
    @SerializedName(value = User.KEY_AVATAR)

    /* renamed from: k */
    private String text6 = "";
    @SerializedName(value = "user_id")

    /* renamed from: l */
    private long timeMs2 = 0;
    @SerializedName(value = "bass")

    /* renamed from: m */
    private int stateValue5 = 0;
    @SerializedName(value = "treble")

    /* renamed from: n */
    private int stateValue6 = 0;
    @SerializedName(value = "virtualizer")

    /* renamed from: o */
    private int stateValue7 = 0;
    @SerializedName(value = "reverb")

    /* renamed from: p */
    private int stateValue8 = 0;
    @SerializedName(value = "balance")

    /* renamed from: q */
    private float ratio = 0.0f;
    @SerializedName(value = "limit")

    /* renamed from: r */
    private boolean isEnabled = false;
    @SerializedName(value = "equalizer")

    /* renamed from: s */
    private short[] shortArray = {0};
    @SerializedName(value = "time")

    /* renamed from: t */
    private long timeMs3 = 0;
    @SerializedName(value = "media_path")

    /* renamed from: u */
    private String text7 = "";

    /* renamed from: a */
    public void setEffectId(String str) {
        this.text = str;
    }

    /* renamed from: a */
    public String getEffectId() {
        return this.text;
    }

    /* renamed from: a */
    public void setSongId(Long l) {
        this.timeMs = l.longValue();
    }

    /* renamed from: b */
    public Long getSongId() {
        return Long.valueOf(this.timeMs);
    }

    /* renamed from: b */
    public void setSongName(String str) {
        this.text2 = str;
    }

    /* renamed from: c */
    public String getSongName() {
        return this.text2;
    }

    /* renamed from: c */
    public void setSingerName(String str) {
        this.text3 = str;
    }

    /* renamed from: d */
    public String getSingerName() {
        return this.text3;
    }

    /* renamed from: a */
    public void setStyle(int i) {
        this.stateValue = i;
    }

    /* renamed from: e */
    public int getStyle() {
        return this.stateValue;
    }

    /* renamed from: b */
    public void setOutput(int i) {
        this.stateValue2 = i;
    }

    /* renamed from: f */
    public int getOutput() {
        return this.stateValue2;
    }

    /* renamed from: d */
    public void setDevice(String str) {
        this.text4 = str;
    }

    /* renamed from: c */
    public void setPickCount(int i) {
        this.stateValue3 = i;
    }

    /* renamed from: d */
    public void setUserId(int i) {
        this.stateValue4 = i;
    }

    /* renamed from: e */
    public void setUserPic(String str) {
        this.text6 = str;
    }

    /* renamed from: f */
    public void setNickName(String str) {
        this.text5 = str;
    }

    /* renamed from: g */
    public String getNickName() {
        return this.text5;
    }

    /* renamed from: a */
    public void setCreateTime(long j) {
        this.timeMs2 = j;
    }

    /* renamed from: e */
    public void setBass(int i) {
        this.stateValue5 = i;
    }

    /* renamed from: h */
    public int getBass() {
        return this.stateValue5;
    }

    /* renamed from: f */
    public void setTreble(int i) {
        this.stateValue6 = i;
    }

    /* renamed from: i */
    public int getTreble() {
        return this.stateValue6;
    }

    /* renamed from: g */
    public void setVirtualizer(int i) {
        this.stateValue7 = i;
    }

    /* renamed from: j */
    public int getVirtualizer() {
        return this.stateValue7;
    }

    /* renamed from: h */
    public void setReverb(int i) {
        this.stateValue8 = i;
    }

    /* renamed from: k */
    public int getReverb() {
        return this.stateValue8;
    }

    /* renamed from: a */
    public void setChannelBalance(float f) {
        this.ratio = f;
    }

    /* renamed from: l */
    public float getChannelBalance() {
        return this.ratio;
    }

    /* renamed from: a */
    public void setBoostLimit(boolean z) {
        this.isEnabled = z;
    }

    /* renamed from: m */
    public boolean isBoostLimit() {
        return this.isEnabled;
    }

    /* renamed from: a */
    public void setEqualizerData(short[] sArr) {
        this.shortArray = sArr;
    }

    /* renamed from: n */
    public short[] getEqualizerData() {
        return this.shortArray;
    }

    /* renamed from: b */
    public void setUpdateTime(long j) {
        this.timeMs3 = j;
    }

    /* renamed from: o */
    public long getUpdateTime() {
        return this.timeMs3;
    }

    /* renamed from: g */
    public void setFilePath(String str) {
        this.text7 = str;
    }

    /* renamed from: p */
    public String getFilePath() {
        return this.text7;
    }
}
