package com.sds.android.ttpod.component.apshare;


import com.google.gson.annotations.SerializedName;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;

import java.io.Serializable;

/* renamed from: com.sds.android.ttpod.component.apshare.d */
/* loaded from: classes.dex */
public class ExchangedItem implements Serializable {
    @SerializedName(value = "_id")

    /* renamed from: a */
    private String text;
    @SerializedName(value = "_data")

    /* renamed from: b */
    private String text2;
    @SerializedName(value = "title")

    /* renamed from: c */
    private String title;
    @SerializedName(value = "mime_type")

    /* renamed from: d */
    private String text3;
    @SerializedName(value = "artist")

    /* renamed from: e */
    private String text4;
    @SerializedName(value = "album")

    /* renamed from: f */
    private String text5;
    @SerializedName(value = "_size")

    /* renamed from: g */
    private String text6;
    @SerializedName(value = "duration")

    /* renamed from: h */
    private String text7;
    @SerializedName(value = "sender")

    /* renamed from: i */
    private String text8;
    @SerializedName(value = "receiver")

    /* renamed from: j */
    private String text9;
    @SerializedName(value = "receiver_ip")

    /* renamed from: k */
    private String text10;

    public ExchangedItem(MediaItem mediaItem, String str, String str2, String str3) {
        this.text = mediaItem.getID();
        this.text2 = mediaItem.getLocalDataSource();
        this.title = mediaItem.getTitle();
        this.text3 = mediaItem.getMimeType();
        this.text4 = mediaItem.getArtist();
        this.text5 = mediaItem.getAlbum();
        this.text6 = String.valueOf(mediaItem.getSize());
        this.text7 = String.valueOf(mediaItem.getDuration());
        this.text8 = str;
        this.text9 = str2;
        this.text10 = str3;
    }

    public ExchangedItem(TransmittableMediaItem transmittableMediaItem) {
        this(transmittableMediaItem.getMediaItem(), transmittableMediaItem.getTextValue(), transmittableMediaItem.getText2(), transmittableMediaItem.getText3());
    }

    public ExchangedItem() {
        this(MediaItem.MEDIA_ITEM_NULL, "", "", "");
    }

    /* renamed from: a */
    public String getTitleValue() {
        return this.title;
    }

    /* renamed from: b */
    public String getText3() {
        return this.text3;
    }

    /* renamed from: c */
    public String getText4() {
        return this.text4;
    }

    /* renamed from: d */
    public String getText5() {
        return this.text5;
    }

    /* renamed from: e */
    public String getText6() {
        return this.text6;
    }

    /* renamed from: f */
    public String getText7() {
        return this.text7;
    }

    public String toString() {
        return "_id: " + this.text + ", title: " + this.title + ", "
                + "mime_type" + ": " + this.text3 + ", _data: " + this.text2
                + ", album: " + this.text5 + ", artist: " + this.text4 + ", " + "_size" + ": "
                + this.text6 + ", " + "duration" + ": " + this.text7 + ", sender: "
                + this.text8 + ", " + "receiver" + ": " + this.text9 + ", receiver_ip: " + this.text10;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ExchangedItem) {
            ExchangedItem exchangedItem = (ExchangedItem) obj;
            return this.title.equals(exchangedItem.getTitleValue()) && this.text3.equals(exchangedItem.getText3()) && this.text5.equals(exchangedItem.getText5()) && this.text4.equals(exchangedItem.getText4()) && this.text6.equals(exchangedItem.getText6()) && this.text7.equals(exchangedItem.getText7());
        }
        return false;
    }

    public int hashCode() {
        return this.title.hashCode() & this.text3.hashCode() & this.text5.hashCode() & this.text4.hashCode() & this.text6.hashCode() & this.text7.hashCode();
    }

    /* renamed from: g */
    public TransmittableMediaItem getTransmittableMediaItem() {
        int i;
        NumberFormatException e;
        long j;
        int i2;
        try {
            i = Integer.valueOf(this.text7).intValue();
        } catch (NumberFormatException e2) {
            i = 0;
            e = e2;
        }
        try {
            j = Long.valueOf(this.text6).longValue();
            i2 = i;
        } catch (NumberFormatException e3) {
            e = e3;
            e.printStackTrace();
            j = 0;
            i2 = i;
            MediaItem mediaItem = new MediaItem(this.text, 0L, this.text2, "", this.title, this.text4, this.text5, "", "", this.text3, 0, Integer.valueOf(i2), 0, 0, 0, 0, 0, 0, "", 0, 0, 0L, 0L, 0L, false, "", "");
            mediaItem.setSize(j);
            TransmittableMediaItem transmittableMediaItem = new TransmittableMediaItem(mediaItem);
            transmittableMediaItem.updateContent3(this.text8);
            transmittableMediaItem.updateContent2(this.text9);
            transmittableMediaItem.updateContent(this.text10);
            return transmittableMediaItem;
        }
        MediaItem mediaItem2 = new MediaItem(this.text, 0L, this.text2, "", this.title, this.text4, this.text5, "", "", this.text3, 0, Integer.valueOf(i2), 0, 0, 0, 0, 0, 0, "", 0, 0, 0L, 0L, 0L, false, "", "");
        mediaItem2.setSize(j);
        TransmittableMediaItem transmittableMediaItem2 = new TransmittableMediaItem(mediaItem2);
        transmittableMediaItem2.updateContent3(this.text8);
        transmittableMediaItem2.updateContent2(this.text9);
        transmittableMediaItem2.updateContent(this.text10);
        return transmittableMediaItem2;
    }
}
