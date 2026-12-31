package com.sds.android.ttpod.framework.modules.skin.lyric;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.d.m */
/* loaded from: classes.dex */
public interface Sentence extends Comparable<Sentence> {
    /* renamed from: a */
    int getLrcTextWidth();

    /* renamed from: a */
    void setLyricInfo(LyricInfo lyricInfo);

    /* renamed from: b */
    int getIndex();

    /* renamed from: c */
    int getCharCountAtTime(int i);

    /* renamed from: e */
    long getNextTime();

    /* renamed from: f */
    int getDuration();

    /* renamed from: g */
    String getCurrentLrcText();
}
