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
            audioEffectParam.f5816b = parcel.readInt();
            audioEffectParam.f5817c = parcel.readInt();
            audioEffectParam.f5818d = parcel.readInt();
            audioEffectParam.f5819e = parcel.readInt();
            audioEffectParam.f5820f = parcel.readFloat();
            audioEffectParam.f5821g = parcel.readInt() != 0;
            audioEffectParam.f5822h = parcel.readString();
            audioEffectParam.f5826l = parcel.readInt();
            audioEffectParam.f5815a = parcel.readString();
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
    private String f5815a = "";
    @SerializedName(value = "bass")

    /* renamed from: b */
    private int f5816b = 0;
    @SerializedName(value = "treble")

    /* renamed from: c */
    private int f5817c = 0;
    @SerializedName(value = "virtualizer")

    /* renamed from: d */
    private int f5818d = 0;
    @SerializedName(value = "reverb")

    /* renamed from: e */
    private int f5819e = 0;
    @SerializedName(value = "balance")

    /* renamed from: f */
    private float f5820f = 0.0f;
    @SerializedName(value = "limit")

    /* renamed from: g */
    private boolean f5821g = false;
    @SerializedName(value = "equalizer")

    /* renamed from: h */
    private String f5822h = new TTEqualizer.Settings(EqualizerPreset.getDefaultPresetName(), (short) 10, EqualizerPreset.getPresetLevels(EqualizerPreset.getDefaultPresetName())).toString();
    @SerializedName(value = "isedit")

    /* renamed from: i */
    private boolean f5823i = false;
    @SerializedName(value = "nickname")

    /* renamed from: j */
    private String f5824j = "";
    @SerializedName(value = "style")

    /* renamed from: k */
    private int f5825k = 0;
    @SerializedName(value = "usedeffect")

    /* renamed from: l */
    private int f5826l = 0;

    /* renamed from: a */
    public void setDevice(String str) {
        this.f5824j = str;
    }

    /* renamed from: a */
    public void setOutput(int i) {
        this.f5825k = i;
    }

    /* renamed from: b */
    public void setBass(int i) {
        this.f5816b = i;
    }

    /* renamed from: c */
    public void setTreble(int i) {
        this.f5817c = i;
    }

    /* renamed from: d */
    public void setVirtualizer(int i) {
        this.f5818d = i;
    }

    /* renamed from: e */
    public void setReverb(int i) {
        this.f5819e = i;
    }

    /* renamed from: a */
    public void setChannelBalance(float f) {
        this.f5820f = f;
    }

    /* renamed from: a */
    public void setBoostLimit(boolean z) {
        this.f5821g = z;
    }

    /* renamed from: b */
    public void setEqualizerText(String str) {
        this.f5822h = str;
    }

    /* renamed from: a */
    public int getBass() {
        return this.f5816b;
    }

    /* renamed from: b */
    public int getTreble() {
        return this.f5817c;
    }

    /* renamed from: c */
    public int getVirtualizer() {
        return this.f5818d;
    }

    /* renamed from: d */
    public int getReverb() {
        return this.f5819e;
    }

    /* renamed from: e */
    public float getChannelBalance() {
        return this.f5820f;
    }

    /* renamed from: f */
    public boolean isBoostLimit() {
        return this.f5821g;
    }

    /* renamed from: g */
    public String getEqualizerText() {
        return this.f5822h;
    }

    /* renamed from: b */
    public void setIsCloudEffect(boolean z) {
        this.f5823i = z;
    }

    /* renamed from: f */
    public void setStyle(int i) {
        this.f5826l = i;
    }

    /* renamed from: h */
    public int getStyle() {
        return this.f5826l;
    }

    /* renamed from: i */
    public String getEffectId() {
        return this.f5815a;
    }

    /* renamed from: c */
    public void setEffectId(String str) {
        this.f5815a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5816b);
        parcel.writeInt(this.f5817c);
        parcel.writeInt(this.f5818d);
        parcel.writeInt(this.f5819e);
        parcel.writeFloat(this.f5820f);
        parcel.writeInt(this.f5821g ? 1 : 0);
        parcel.writeString(this.f5822h);
        parcel.writeInt(this.f5826l);
        parcel.writeString(this.f5815a);
    }
}
