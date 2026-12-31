package com.sds.android.ttpod.framework.modules.search.p127a;

import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.support.search.p135a.LyricSearchTaskInfo;
import com.sds.android.ttpod.framework.support.search.p135a.PictureSearchTaskInfo;
import com.sds.android.ttpod.media.mediastore.MediaItem;

/* renamed from: com.sds.android.ttpod.framework.modules.search.a.c */
/* loaded from: classes.dex */
public class SearchTaskInfoUtils {
    /* renamed from: a */
    public static LyricSearchTaskInfo createLyricSearchTaskInfo(MediaItem mediaItem) {
        LyricSearchTaskInfo lyricSearchTaskInfo = new LyricSearchTaskInfo();
        lyricSearchTaskInfo.setTag((Object) mediaItem);
        lyricSearchTaskInfo.setMediaItem(mediaItem);
        return lyricSearchTaskInfo;
    }

    /* renamed from: a */
    public static LyricSearchTaskInfo createLyricSearchTaskInfo(MediaItem mediaItem, String str, String str2) {
        LyricSearchTaskInfo createLyricSearchTaskInfo = createLyricSearchTaskInfo(mediaItem);
        createLyricSearchTaskInfo.setAuto(true);
        createLyricSearchTaskInfo.setSearchArtist(str);
        createLyricSearchTaskInfo.setSearchTitle(str2);
        return createLyricSearchTaskInfo;
    }

    /* renamed from: b */
    public static PictureSearchTaskInfo createPictureSearchTaskInfo(MediaItem mediaItem) {
        PictureSearchTaskInfo pictureSearchTaskInfo = new PictureSearchTaskInfo();
        pictureSearchTaskInfo.setMediaItem(mediaItem);
        pictureSearchTaskInfo.setTag((Object) mediaItem);
        pictureSearchTaskInfo.setTargetWidth(DisplayUtils.getWidth());
        pictureSearchTaskInfo.setTargetHeight(DisplayUtils.getHeight());
        if ("artist".equals(mediaItem.getArtist())) {
            pictureSearchTaskInfo.setSearchType(2);
        } else if ("album".equals(mediaItem.getAlbum())) {
            pictureSearchTaskInfo.setSearchType(4);
        } else {
            pictureSearchTaskInfo.setSearchType(6);
        }
        return pictureSearchTaskInfo;
    }

    /* renamed from: b */
    public static PictureSearchTaskInfo createPictureSearchTaskInfo(MediaItem mediaItem, String str, String str2) {
        PictureSearchTaskInfo createPictureSearchTaskInfo = createPictureSearchTaskInfo(mediaItem);
        createPictureSearchTaskInfo.setAuto(true);
        createPictureSearchTaskInfo.setSearchArtist(str);
        createPictureSearchTaskInfo.setSearchTitle(str2);
        return createPictureSearchTaskInfo;
    }

    /* renamed from: c */
    public static LyricSearchTaskInfo createAutoLyricSearchTaskInfo(MediaItem mediaItem) {
        LyricSearchTaskInfo createLyricSearchTaskInfo = createLyricSearchTaskInfo(mediaItem);
        createLyricSearchTaskInfo.setAutoSearch(true);
        createLyricSearchTaskInfo.setOverwrite(true);
        return createLyricSearchTaskInfo;
    }

    /* renamed from: d */
    public static PictureSearchTaskInfo createAutoPictureSearchTaskInfo(MediaItem mediaItem) {
        PictureSearchTaskInfo pictureSearchTaskInfo = new PictureSearchTaskInfo();
        pictureSearchTaskInfo.setMediaItem(mediaItem);
        pictureSearchTaskInfo.setTag((Object) mediaItem);
        pictureSearchTaskInfo.setAutoSearch(true);
        pictureSearchTaskInfo.setOverwrite(true);
        return pictureSearchTaskInfo;
    }
}
