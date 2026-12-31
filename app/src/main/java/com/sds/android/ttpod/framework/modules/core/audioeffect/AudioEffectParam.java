package com.sds.android.ttpod.framework.modules.core.audioeffect;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.media.audiofx.TTEqualizer;

import java.io.Serializable;

/* loaded from: classes.dex */
public class AudioEffectParam implements Parcelable, Serializable {
    public static final Parcelable.Creator<AudioEffectParam> CREATOR = new Parcelable.Creator<AudioEffectParam>() { // from class: com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectParam.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public AudioEffectParam createFromParcel(Parcel parcel) {
            LogUtils.debug("Parcelable.AudioEffectParam.TAG", "createFromParcel");
            AudioEffectParam audioEffectParam = new AudioEffectParam();
            audioEffectParam.stateValue = parcel.readInt();
            audioEffectParam.stateValue2 = parcel.readInt();
            audioEffectParam.stateValue3 = parcel.readInt();
            audioEffectParam.stateValue4 = parcel.readInt();
            audioEffectParam.ratio = parcel.readFloat();
            audioEffectParam.isEnabled = parcel.readInt() != 0;
            audioEffectParam.text2 = parcel.readString();
            audioEffectParam.stateValue6 = parcel.readInt();
            audioEffectParam.text = parcel.readString();
            return audioEffectParam;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public AudioEffectParam[] newArray(int i) {
            LogUtils.debug("Parcelable.AudioEffectParam.TAG", "Person[] newArray(int size)");
            return new AudioEffectParam[i];
        }
    };
    @SerializedName(value = "_id")

    /* renamed from: a */
    private String text = "";
    @SerializedName(value = "bass")

    /* renamed from: b */
    private int stateValue = 0;
    @SerializedName(value = "treble")

    /* renamed from: c */
    private int stateValue2 = 0;
    @SerializedName(value = "virtualizer")

    /* renamed from: d */
    private int stateValue3 = 0;
    @SerializedName(value = "reverb")

    /* renamed from: e */
    private int stateValue4 = 0;
    @SerializedName(value = "balance")

    /* renamed from: f */
    private float ratio = 0.0f;
    @SerializedName(value = "limit")

    /* renamed from: g */
    private boolean isEnabled = false;
    @SerializedName(value = "equalizer")

    /* renamed from: h */
    private String text2 = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName())).toString();
    @SerializedName(value = "isedit")

    /* renamed from: i */
    private boolean isEnabled2 = false;
    @SerializedName(value = "nickname")

    /* renamed from: j */
    private String text3 = "";
    @SerializedName(value = "style")

    /* renamed from: k */
    private int stateValue5 = 0;
    @SerializedName(value = "usedeffect")

    /* renamed from: l */
    private int stateValue6 = 0;

    /* renamed from: a */
    public void setDevice(String str) {
        this.text3 = str;
    }

    /* renamed from: a */
    public void setOutput(int i) {
        this.stateValue5 = i;
    }

    /* renamed from: b */
    public void setBass(int i) {
        this.stateValue = i;
    }

    /* renamed from: c */
    public void setTreble(int i) {
        this.stateValue2 = i;
    }

    /* renamed from: d */
    public void setVirtualizer(int i) {
        this.stateValue3 = i;
    }

    /* renamed from: e */
    public void setReverb(int i) {
        this.stateValue4 = i;
    }

    /* renamed from: a */
    public void setChannelBalance(float f) {
        this.ratio = f;
    }

    /* renamed from: a */
    public void setBoostLimit(boolean z) {
        this.isEnabled = z;
    }

    /* renamed from: b */
    public void setEqualizerText(String str) {
        this.text2 = str;
    }

    /* renamed from: a */
    public int getBass() {
        return this.stateValue;
    }

    /* renamed from: b */
    public int getTreble() {
        return this.stateValue2;
    }

    /* renamed from: c */
    public int getVirtualizer() {
        return this.stateValue3;
    }

    /* renamed from: d */
    public int getReverb() {
        return this.stateValue4;
    }

    /* renamed from: e */
    public float getChannelBalance() {
        return this.ratio;
    }

    /* renamed from: f */
    public boolean isBoostLimit() {
        return this.isEnabled;
    }

    /* renamed from: g */
    public String getEqualizerText() {
        return this.text2;
    }

    /* renamed from: b */
    public void setIsCloudEffect(boolean z) {
        this.isEnabled2 = z;
    }

    /* renamed from: f */
    public void setStyle(int i) {
        this.stateValue6 = i;
    }

    /* renamed from: h */
    public int getStyle() {
        return this.stateValue6;
    }

    /* renamed from: i */
    public String getEffectId() {
        return this.text;
    }

    /* renamed from: c */
    public void setEffectId(String str) {
        this.text = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.stateValue);
        parcel.writeInt(this.stateValue2);
        parcel.writeInt(this.stateValue3);
        parcel.writeInt(this.stateValue4);
        parcel.writeFloat(this.ratio);
        parcel.writeInt(this.isEnabled ? 1 : 0);
        parcel.writeString(this.text2);
        parcel.writeInt(this.stateValue6);
        parcel.writeString(this.text);
    }
}
