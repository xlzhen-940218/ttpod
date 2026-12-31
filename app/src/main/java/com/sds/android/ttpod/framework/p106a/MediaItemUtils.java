package com.sds.android.ttpod.framework.p106a;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.modules.skin.p130c.DateTimeUtils;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.MediaTag;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;

import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.a.i */
/* loaded from: classes.dex */
public class MediaItemUtils {
    /* renamed from: a */
    public static MediaItem fromOnlineMediaItem(OnlineMediaItem onlineMediaItem) {
        int i;
        int i2;
        int size;
        if (onlineMediaItem.getLLUrls().size() > 0) {
            int bitrate = onlineMediaItem.getLLUrls().get(0).getBitrate();
            i = (int) DateTimeUtils.parseDateTimeMillis(onlineMediaItem.getLLUrls().get(0).getDuration());
            i2 = bitrate;
        } else if (onlineMediaItem.getDownloadUrls() == null || (size = onlineMediaItem.getDownloadUrls().size()) <= 0) {
            i = 0;
            i2 = 0;
        } else {
            OnlineMediaItem.Url url = onlineMediaItem.getDownloadUrls().get(size - 1);
            int bitrate2 = url.getBitrate();
            i = (int) DateTimeUtils.parseDateTimeMillis(url.getDuration());
            i2 = bitrate2;
        }
        if (onlineMediaItem.getAuditionUrls() == null || onlineMediaItem.getAuditionUrls().size() == 0) {
            //ErrorStatistic.m5243a(onlineMediaItem.getSongId());
        } else if (onlineMediaItem.getDownloadUrls() == null || onlineMediaItem.getDownloadUrls().size() == 0) {
            //ErrorStatistic.m5238b(onlineMediaItem.getSongId());
        }
        long currentTimeMillis = System.currentTimeMillis();
        MediaItem mediaItem = new MediaItem(null, Long.valueOf(onlineMediaItem.getSongId()), null, null, onlineMediaItem.getTitle(), onlineMediaItem.getArtist(), onlineMediaItem.getAlbum(), null, null, onlineMediaItem.getMVUrls().size() > 0 ? MediaItem.MIMETYPE_MV : null, 0, Integer.valueOf(i), 0, 0, 0, Integer.valueOf(i2), 0, 0, null, 0, Integer.valueOf(onlineMediaItem.getPickCount()), Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis), null, false, JSONUtils.toJson(onlineMediaItem), MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
        ArrayList<OnlineMediaItem.OutListItem> outList = onlineMediaItem.getOutList();
        if (outList == null) {
            outList = new ArrayList<>();
        }
        mediaItem.setOutListList(outList);
        mediaItem.setHasOutList(!ListUtils.isEmpty(onlineMediaItem.getOutList()));
        mediaItem.setCensorLevel(onlineMediaItem.getCensorLevel());
        return mediaItem;
    }

    /* renamed from: a */
    public static MediaItem createStreamMediaItem(String str, String str2, String str3, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        String str4 = null;
        String str5 = null;
        if (StringUtils.isEmpty(str) || !FileUtils.exists(str)) {
            str5 = str;
        } else {
            str4 = str;
        }
        return new MediaItem(null, null, str4, null, str2, str3, null, null, null, null, 0, Integer.valueOf(i), 0, 0, 0, 0, 0, 0, null, 0, 0, Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis), null, false, str5, MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
    }

    /* renamed from: a */
    public static MediaItem fromLocalFile(String str) {
        DebugUtils.assertNotNull(str, "mediaSource");
        String m8396p = FileUtils.getCanonicalPath(str);
        if (FileUtils.isFile(m8396p)) {
            String m8399m = FileUtils.getSuffix(m8396p);
            if (m8399m.equalsIgnoreCase("mid") || m8399m.equalsIgnoreCase("midi") || m8399m.equalsIgnoreCase("amr")) {
                return new MediaItem(null, null, m8396p, FileUtils.getParentPath(m8396p), FileUtils.getFilenameWithoutExtension(m8396p), "", "", "", null, FileUtils.getSuffix(m8396p), 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(System.currentTimeMillis()), 0L, false, null, null);
            }
            MediaTag mediaTag = new MediaTag();
            long currentTimeMillis = System.currentTimeMillis();
            if (mediaTag.openFile(m8396p, true)) {
                return new MediaItem(null, null, m8396p, FileUtils.getParentPath(m8396p), mediaTag.getTitle(), mediaTag.getArtist(), mediaTag.getAlbum(), mediaTag.getGenre(), null, m8399m, 0, Integer.valueOf(mediaTag.duration()), Integer.valueOf(mediaTag.track()), Integer.valueOf(mediaTag.year()), null, Integer.valueOf(mediaTag.bitRate()), Integer.valueOf(mediaTag.sampleRate()), Integer.valueOf(mediaTag.channels()), mediaTag.getComment(), 0, 0, Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis), null, false, null, null);
            }
            mediaTag.close();
        }
        return null;
    }

    /* renamed from: a */
    public static void updateLocalPath(MediaItem mediaItem, String str) {
        mediaItem.setLocalDataSource(str);
        if (FileUtils.isFile(mediaItem.getLocalDataSource())) {
            MediaTag mediaTag = new MediaTag();
            String m8399m = FileUtils.getSuffix(mediaItem.getLocalDataSource());
            if (mediaTag.openFile(mediaItem.getLocalDataSource(), true)) {
                mediaItem.setBitRate(Integer.valueOf(mediaTag.bitRate()));
                mediaItem.setDuration(Integer.valueOf(mediaTag.duration()));
                mediaItem.setTrack(Integer.valueOf(mediaTag.track()));
                mediaItem.setYear(Integer.valueOf(mediaTag.year()));
                mediaItem.setChannels(Integer.valueOf(mediaTag.channels()));
                mediaItem.setSampleRate(Integer.valueOf(mediaTag.sampleRate()));
                mediaItem.setMimeType(m8399m);
            }
            mediaTag.close();
            return;
        }
        mediaItem.setLocalDataSource("");
        OnlineMediaItem onlineMediaItem = (OnlineMediaItem) JSONUtils.fromJson(mediaItem.getExtra(), OnlineMediaItem.class);
        if (onlineMediaItem != null) {
            MediaItem fromOnlineMediaItem = fromOnlineMediaItem(onlineMediaItem);
            mediaItem.setBitRate(fromOnlineMediaItem.getBitRate());
            mediaItem.setMimeType(fromOnlineMediaItem.getMimeType());
        } else {
            mediaItem.setMimeType(null);
        }
        mediaItem.setDuration(0);
        mediaItem.setTrack(0);
        mediaItem.setYear(0);
        mediaItem.setChannels(0);
        mediaItem.setSampleRate(0);
    }

    /* renamed from: a */
    public static boolean isFavorite(MediaItem mediaItem) {
        DebugUtils.assertNotNull(mediaItem, "mediaItem");
        if (mediaItem.isOnline()) {
            return Cache.getInstance().getOnlineFavMediaIdList().contains(mediaItem.getID());
        }
        if (Cache.getInstance().getLocalFavMediaIdList().contains(mediaItem.getID())) {
            return true;
        }
        return isOnlineFavorite(mediaItem.getSongID());
    }

    /* renamed from: a */
    public static boolean isOnlineFavorite(Long l) {
        return (l == null || l.longValue() == 0 || !Cache.getInstance().getOnlineFavMediaIdList().contains(MediaItem.genIDWithSongID(l))) ? false : true;
    }
}
