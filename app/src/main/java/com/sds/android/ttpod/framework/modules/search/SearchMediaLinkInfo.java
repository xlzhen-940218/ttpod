package com.sds.android.ttpod.framework.modules.search;


import com.sds.android.sdk.lib.p061c.p062a.p063a.Field;

/* loaded from: classes.dex */
public class SearchMediaLinkInfo {
    public static final int DB_VERSION = 16777216;
    private String mArtist;
    private Long mArtistSearchTime;
    private String mLyricPath;
    private Long mLyricSearchTime;
    private String mMediaId;

    @Field(order = 0, version = 16777216, primaryKey = true)
    public String getMediaId() {
        return this.mMediaId;
    }

    public void setMediaId(String str) {
        this.mMediaId = str;
    }

    @Field(order = 1, version = 16777216)
    public String getLyricPath() {
        return this.mLyricPath;
    }

    public void setLyricPath(String str) {
        this.mLyricPath = str;
    }

    @Field(order = 2, version = 16777216)
    public Long getLyricSearchTime() {
        return this.mLyricSearchTime;
    }

    public void setLyricSearchTime(Long l) {
        this.mLyricSearchTime = l;
    }

    @Field(order = 3, version = 16777216)
    public String getArtist() {
        return this.mArtist;
    }

    public void setArtist(String str) {
        this.mArtist = str;
    }

    @Field(order = 4, version = 16777216)
    public Long getArtistSearchTime() {
        return this.mArtistSearchTime;
    }

    public void setArtistSearchTime(Long l) {
        this.mArtistSearchTime = l;
    }
}
