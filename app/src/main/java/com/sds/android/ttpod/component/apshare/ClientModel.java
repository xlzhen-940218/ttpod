package com.sds.android.ttpod.component.apshare;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;


/* loaded from: classes.dex */
public class ClientModel implements Parcelable {
    public static final Parcelable.Creator<ClientModel> CREATOR = new Parcelable.Creator<ClientModel>() { // from class: com.sds.android.ttpod.component.apshare.ClientModel.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ClientModel createFromParcel(Parcel parcel) {
            return new ClientModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ClientModel[] newArray(int i) {
            return new ClientModel[i];
        }
    };
    @SerializedName(value = "ip")

    /* renamed from: a */
    private String text;
    @SerializedName(value = "name")

    /* renamed from: b */
    private String text2;

    public ClientModel(String str, String str2) {
        this.text = str;
        this.text2 = str2;
    }

    public ClientModel(Parcel parcel) {
        this.text = parcel.readString();
        this.text2 = parcel.readString();
    }

    /* renamed from: a */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: b */
    public String getText2() {
        return this.text2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.text2);
    }

    public String toString() {
        return "name: " + this.text2 + ", ip: " + this.text;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ClientModel)) {
            return false;
        }
        return ((ClientModel) obj).getTextValue().equals(this.text);
    }

    public int hashCode() {
        return this.text.hashCode();
    }
}
