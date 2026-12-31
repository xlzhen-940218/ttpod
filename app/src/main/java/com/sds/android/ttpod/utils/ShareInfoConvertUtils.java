package com.sds.android.ttpod.utils;

import android.graphics.Bitmap;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.sdk.lib.util.BitmapUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.p139d.ShareContentUtil;
import java.io.File;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.a.t */
/* loaded from: classes.dex */
public class ShareInfoConvertUtils {

    /* renamed from: a */
    private static final String TEMP_SHARE_IMAGE_PATH = TTPodConfig.getCacheTmpPath() + File.separator + "Player.jpg";

    /* renamed from: a */
    public static ShareInfo fromMediaItem(MediaItem mediaItem, Bitmap bitmap) {
        if (bitmap != null) {
            BitmapUtils.saveBitmapToFile(bitmap, TEMP_SHARE_IMAGE_PATH);
            bitmap.recycle();
        }
        return fromMediaItem(mediaItem, TEMP_SHARE_IMAGE_PATH);
    }

    /* renamed from: a */
    public static ShareInfo fromMediaItem(MediaItem mediaItem, String str) {
        if (mediaItem != null) {
            ShareInfo shareInfo = new ShareInfo(mediaItem.getTitle(), mediaItem.getArtist(), mediaItem.getSongID());
            shareInfo.setText2(str);
            shareInfo.setText7(ShareContentUtil.buildText2(shareInfo));
            shareInfo.setText6(getShareSongUrl(mediaItem));
            shareInfo.setText8(mediaItem.getID());
            shareInfo.handleLong(mediaItem.getSongID());
            if (!FileUtils.exists(mediaItem.getLocalDataSource())) {
                shareInfo.setTimeMs(mediaItem.getArtistID());
                shareInfo.setIsEnabled2(false);
                return shareInfo;
            }
            return shareInfo;
        }
        return null;
    }

    /* renamed from: a */
    public static ShareInfo fromPost(Post post, String str) {
        OnlineMediaItem mediaItem;
        if (post != null) {
            if (post.getSongList() != null && post.getSongList().size() > 0) {
                mediaItem = post.getSongList().get(0);
            } else {
                mediaItem = post.getMediaItem();
            }
            if (mediaItem != null) {
                ShareInfo shareInfo = new ShareInfo(post.getSongListName(), post.getUser().getNickName(), Long.valueOf(mediaItem.getSongId()));
                String getFirstPostPicUrl = getFirstPostPicUrl(post);
                shareInfo.setTextValue(getFirstPostPicUrl);
                shareInfo.setText2(getCachedImagePath(getFirstPostPicUrl));
                shareInfo.setText7("http://quan.dongting.com/do.html?m=music&a=details&id=" + post.getId());
                shareInfo.setTimeMs(mediaItem.getArtistId());
                shareInfo.setIsEnabled2(false);
                shareInfo.setTimeMs3(post.getUser().getUserId());
                shareInfo.setTimeMs2(post.getPostId());
                shareInfo.setIsEnabled(true);
                return shareInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String getCachedImagePath(String str) {
        String str2 = ImageCacheUtils.getImageCache().getCacheImagePath() + File.separator + SecurityUtils.MD5Hex.stringToHex(str);
        return new File(str2).exists() ? str2 : "";
    }

    /* renamed from: a */
    private static String getFirstPostPicUrl(Post post) {
        ArrayList<String> picList = post.getPicList();
        if (picList == null || picList.size() <= 0) {
            return null;
        }
        return picList.get(0);
    }

    /* renamed from: a */
    private static String getShareSongUrl(MediaItem mediaItem) {
        String extra = mediaItem.getExtra();
        if (extra == null) {
            return "";
        }
        return ShareContentUtil.buildText6((OnlineMediaItem) JSONUtils.fromJson(extra, OnlineMediaItem.class));
    }
}
