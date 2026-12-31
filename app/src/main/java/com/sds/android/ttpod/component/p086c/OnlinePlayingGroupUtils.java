package com.sds.android.ttpod.component.p086c;

import com.sds.android.cloudapi.ttpod.data.AlbumItem;
import com.sds.android.cloudapi.ttpod.data.MusicRank;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.data.RadioCategoryChannel;
import com.sds.android.cloudapi.ttpod.data.SingerData;
import com.sds.android.cloudapi.ttpod.result.OnlineMusicSubCategoryResult;
import com.sds.android.sdk.lib.util.StringUtils;

/* renamed from: com.sds.android.ttpod.component.c.c */
/* loaded from: classes.dex */
public class OnlinePlayingGroupUtils {
    /* renamed from: a */
    public static String buildText6(MusicRank musicRank) {
        return musicRank == null ? "" : "排行榜_" + musicRank.getTitle();
    }

    /* renamed from: a */
    public static boolean checkCondition4(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("排行榜_");
    }

    /* renamed from: a */
    public static String buildText2(OnlineMusicSubCategoryResult.SubCategoryData subCategoryData) {
        return subCategoryData == null ? "" : "分类_" + subCategoryData.getName();
    }

    /* renamed from: a */
    public static String buildText4(RadioCategoryChannel radioCategoryChannel) {
        return radioCategoryChannel == null ? "" : "电台_" + radioCategoryChannel.getCategoryChannelName();
    }

    /* renamed from: b */
    public static boolean checkCondition(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("电台_");
    }

    /* renamed from: a */
    public static String buildText3(SingerData singerData) {
        return singerData == null ? "" : "歌手_" + singerData.getName();
    }

    /* renamed from: a */
    public static String buildText5(Post post) {
        return post == null ? "" : "音乐圈_" + post.getId();
    }

    /* renamed from: a */
    public static boolean checkCondition2(String str, Post post) {
        return StringUtils.equals(str, buildText5(post));
    }

    /* renamed from: c */
    public static String buildText(String str) {
        return StringUtils.isEmpty(str) ? "" : "音乐圈_" + str;
    }

    /* renamed from: a */
    public static String buildText7(AlbumItem albumItem) {
        return albumItem == null ? "" : "专辑_" + albumItem.getId();
    }

    /* renamed from: a */
    public static boolean checkCondition3(String str, AlbumItem albumItem) {
        return StringUtils.equals(str, buildText7(albumItem));
    }
}
