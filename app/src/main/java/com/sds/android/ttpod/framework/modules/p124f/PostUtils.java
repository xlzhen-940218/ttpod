package com.sds.android.ttpod.framework.modules.p124f;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.modules.f.f */
/* loaded from: classes.dex */
public class PostUtils {
    /* renamed from: a */
    public static Post getOriginPost(Post post) {
        for (Post repostedMsg = post != null ? post.getRepostedMsg() : null; repostedMsg != null; repostedMsg = repostedMsg.getRepostedMsg()) {
            post = repostedMsg;
        }
        return post;
    }

    /* renamed from: b */
    public static List<MediaItem> extractMediaItems(Post post) {
        if (post == null) {
            throw new IllegalArgumentException("post should not be null");
        }
        Post getOriginPost = getOriginPost(post);
        int type = getOriginPost.getType();
        ArrayList arrayList = new ArrayList();
        if (MusiccircleContentType.SINGLE_SONG.value() == type) {
            addSingleMediaItem(arrayList, getOriginPost);
        } else if (MusiccircleContentType.DJ.value() == type) {
            addSingleMediaItem(arrayList, getOriginPost);
            addSongListMediaItems(arrayList, getOriginPost);
        } else if (MusiccircleContentType.SONG_LIST.value() == type) {
            addSongListMediaItems(arrayList, getOriginPost);
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void addSingleMediaItem(List<MediaItem> list, Post post) {
        OnlineMediaItem mediaItem = post.getMediaItem();
        if (mediaItem != null) {
            list.add(MediaItemUtils.fromOnlineMediaItem(mediaItem));
        }
    }

    /* renamed from: b */
    private static void addSongListMediaItems(List<MediaItem> list, Post post) {
        ArrayList<OnlineMediaItem> songList = post.getSongList();
        if (songList != null) {
            Iterator<OnlineMediaItem> it = songList.iterator();
            while (it.hasNext()) {
                OnlineMediaItem next = it.next();
                if (next != null) {
                    list.add(MediaItemUtils.fromOnlineMediaItem(next));
                }
            }
        }
    }

    /* renamed from: c */
    public static List<Long> extractSongIds(Post post) {
        if (post == null) {
            throw new IllegalArgumentException("post should not be null");
        }
        Post getOriginPost = getOriginPost(post);
        int type = getOriginPost.getType();
        ArrayList arrayList = new ArrayList();
        if (MusiccircleContentType.SINGLE_SONG.value() == type) {
            addSingleSongId(arrayList, getOriginPost);
        } else if (MusiccircleContentType.DJ.value() == type) {
            addSingleSongId(arrayList, getOriginPost);
            addSongListIds(arrayList, getOriginPost);
        } else if (MusiccircleContentType.SONG_LIST.value() == type) {
            addSongListIds(arrayList, getOriginPost);
        }
        return arrayList;
    }

    /* renamed from: c */
    private static void addSingleSongId(List<Long> list, Post post) {
        OnlineMediaItem mediaItem = post.getMediaItem();
        if (mediaItem != null) {
            list.add(Long.valueOf(mediaItem.getSongId()));
        }
    }

    /* renamed from: d */
    private static void addSongListIds(List<Long> list, Post post) {
        ArrayList<OnlineMediaItem> songList = post.getSongList();
        if (songList != null) {
            for (OnlineMediaItem onlineMediaItem : songList) {
                if (onlineMediaItem != null) {
                    list.add(Long.valueOf(onlineMediaItem.getSongId()));
                }
            }
        }
    }

    /* renamed from: d */
    public static String getPostCoverUrl(Post post) {
        ArrayList<String> picList = post.getPicList();
        if (picList != null && !picList.isEmpty()) {
            return picList.get(0);
        }
        if (post.getType() == MusiccircleContentType.SINGLE_SONG.value()) {
            return getSingerPicUrl(post.getMediaItem().getArtistId());
        }
        return "";
    }

    /* renamed from: a */
    private static String getSingerPicUrl(long j) {
        return "http://pic.ttpod.cn/singerpic" + "/" + (j / 255) + "/" + (j / 7) + "/" + j + "_320.jpg";
    }
}
