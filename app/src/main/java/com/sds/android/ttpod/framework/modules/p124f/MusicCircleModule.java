package com.sds.android.ttpod.framework.modules.p124f;

import com.sds.android.cloudapi.ttpod.data.Comment;
import com.sds.android.cloudapi.ttpod.data.MessageCollectItem;
import com.sds.android.cloudapi.ttpod.data.Notice;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.CelebriteAPI;
import com.sds.android.cloudapi.ttpod.api.FriendsAPI;
import com.sds.android.cloudapi.ttpod.api.MessageCollectAPI;
import com.sds.android.cloudapi.ttpod.api.MusicCircleRecommendAPI;
import com.sds.android.cloudapi.ttpod.api.NoticeAPI;
import com.sds.android.cloudapi.ttpod.api.OnlineMediaItemAPI;
import com.sds.android.cloudapi.ttpod.api.PostAPI;
import com.sds.android.cloudapi.ttpod.api.PrivateMessageAPI;
import com.sds.android.cloudapi.ttpod.api.ShakeAPI;
import com.sds.android.cloudapi.ttpod.api.UserSystemAPI;
import com.sds.android.cloudapi.ttpod.result.CircleFirstPublishListResult;
import com.sds.android.cloudapi.ttpod.result.MessageCollectListResult;
import com.sds.android.cloudapi.ttpod.result.OnlineMediaItemsResult;
import com.sds.android.cloudapi.ttpod.result.PostResult;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.CommonResult;
import com.sds.android.ttpod.framework.base.ErrCode;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.MediaItemListResult;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.ModuleRequestHelper;
import com.sds.android.ttpod.framework.modules.ResultConvert;
import com.sds.android.ttpod.framework.p106a.SensitiveWordUtils;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaUtils;
import com.sds.android.ttpod.framework.p106a.Pager;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.f.c */
/* loaded from: classes.dex */
public final class MusicCircleModule extends BaseModule {
    public static final long TUID_TTPOD = 204713344;

    /* renamed from: a */
    private TTPodUser ttPodUser;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.MUSIC_CIRCLE;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        this.ttPodUser = Preferences.getUserInfo();
        Preferences.registerPreferenceChangeListener(PreferencesID.USER_INFO, new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.framework.modules.f.c.1
            @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
            /* renamed from: a */
            public void onPreferenceChanged(PreferencesID preferencesID) {
                MusicCircleModule.this.ttPodUser = Preferences.getUserInfo();
            }
        });
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.REQUEST_MUSIC_POSTER_LIST, ReflectUtils.loadMethod(cls, "requestMusicPosterList", new Class[0]));
        map.put(CommandID.REQUEST_NEW_SONG_PUBLISH_LIST, ReflectUtils.loadMethod(cls, "requestNewSongPublishList", new Class[0]));
        map.put(CommandID.REQUEST_MORE_NEW_SONG_PUBLISH_LIST, ReflectUtils.loadMethod(getClass(), "requestMoreNewSongPublishList", Integer.class, Integer.class));
        map.put(CommandID.REQUEST_NEW_SONG_CATEGORY_PUBLISH_LIST, ReflectUtils.loadMethod(getClass(), "requestNewSongCategoryPublishList", new Class[0]));
        map.put(CommandID.REQUEST_NEW_ALBUM_PUBLISH_LIST, ReflectUtils.loadMethod(getClass(), "requestNewAlbumPublishList", Integer.class, Integer.class));
        map.put(CommandID.REQUEST_SHACK_USERS, ReflectUtils.loadMethod(cls, "requestShakeUsers", Float.class, Float.class, String.class));
        map.put(CommandID.REQUEST_ALIKE_USERS, ReflectUtils.loadMethod(cls, "requestAlikeUsers", String.class));
        map.put(CommandID.REQUEST_STAR_USERS_BY_RANK, ReflectUtils.loadMethod(cls, "requestStarUsersByRank", Integer.class, Integer.class, Integer.class, String.class));
        map.put(CommandID.REQUEST_STAR_USERS_BY_CATEGORY, ReflectUtils.loadMethod(cls, "requestStarUsersByCategory", Integer.class, Integer.class, Integer.class, String.class));
        map.put(CommandID.REQUEST_STAR_CATEGORIES, ReflectUtils.loadMethod(cls, "requestStarCategories", String.class));
        map.put(CommandID.MUSICCIRCLE_SEARCH, ReflectUtils.loadMethod(cls, "search", String.class, String.class));
        map.put(CommandID.FOLLOW_FRIEND, ReflectUtils.loadMethod(cls, "followFriend", Long.class, String.class));
        map.put(CommandID.UNFOLLOW_FRIEND, ReflectUtils.loadMethod(cls, "unFollowFriend", Long.class, String.class));
        map.put(CommandID.REQUEST_FOLLOWING_FRIEND_IDS, ReflectUtils.loadMethod(cls, "requestFollowingFriendIds", Long.class, String.class));
        map.put(CommandID.REQUEST_FOLLOWING_FRIENDS, ReflectUtils.loadMethod(cls, "requestFollowingFriends", Long.class, Integer.class, Integer.class, Long.class, String.class));
        map.put(CommandID.REQUEST_FOLLOWER_FRIENDS, ReflectUtils.loadMethod(cls, "requestFollowerFriends", Long.class, Integer.class, Integer.class, Long.class, String.class));
        map.put(CommandID.REQUEST_USER_INFO_BY_IDS, ReflectUtils.loadMethod(cls, "requestFollowerFriends", Collection.class, String.class));
        map.put(CommandID.REQUEST_SYSTEM_NOTICES, ReflectUtils.loadMethod(cls, "requestSystemNotices", Long.class, Integer.class, String.class));
        map.put(CommandID.POST_COMMENT, ReflectUtils.loadMethod(cls, "postComment", Long.class, String.class, Long.class, Long.class, String.class));
        map.put(CommandID.DELETE_COMMENT, ReflectUtils.loadMethod(cls, "deleteComment", Long.class, Comment.class, String.class));
        map.put(CommandID.RE_POST, ReflectUtils.loadMethod(cls, "rePost", Long.class, Long.class, String.class, String.class));
        map.put(CommandID.REQUEST_PRIVATE_MESSAGES, ReflectUtils.loadMethod(cls, "requestPrivateMessages", Long.class, Integer.class, String.class));
        map.put(CommandID.QUERY_PRIVATE_MESSAGES_CONTENT, ReflectUtils.loadMethod(cls, "requestPrivateMessagesContent", Long.class, Long.class, Integer.class, String.class));
        map.put(CommandID.DELETE_PRIVATE_MESSAGE, ReflectUtils.loadMethod(cls, "deletePrivateMessage", String.class, String.class));
        map.put(CommandID.SEND_PRIVATE_MESSAGE, ReflectUtils.loadMethod(cls, "sendPrivateMessage", Long.class, String.class, String.class));
        map.put(CommandID.DELETE_PRIVATE_MESSAGES, ReflectUtils.loadMethod(cls, "deletePrivateMessages", Long.class, String.class));
        map.put(CommandID.REQUEST_USER_POST_IDS, ReflectUtils.loadMethod(cls, "requestUserPostIds", Long.class, String.class));
        map.put(CommandID.REQUEST_TIMELINE_USER_POST_IDS, ReflectUtils.loadMethod(cls, "requestTimelinePostIds", String.class));
        map.put(CommandID.REQUEST_COMMENT_IDS_BY_POST_ID, ReflectUtils.loadMethod(cls, "requestCommentsByPostId", Long.class, String.class));
        map.put(CommandID.REQUEST_COMMENT_INFOS_BY_IDS, ReflectUtils.loadMethod(cls, "requestCommentInfosByIds", Collection.class, String.class));
        map.put(CommandID.REQUEST_POST_SONG_BY_IDS, ReflectUtils.loadMethod(cls, "requestPostSongByIds", List.class, String.class));
        map.put(CommandID.REQUEST_POST_DETAIL_BY_ID, ReflectUtils.loadMethod(cls, "requestPostDetailById", Collection.class, String.class));
        map.put(CommandID.REQUEST_POST_INFOS_BY_ID, ReflectUtils.loadMethod(cls, "requestPostInfosById", Collection.class, String.class));
        map.put(CommandID.REQUEST_CELEBRITY_POSTS, ReflectUtils.loadMethod(cls, "requestCelebrityPosts", Long.class));
        map.put(CommandID.REQUEST_RECOMMEND_CELEBRATE_POST_IDS, ReflectUtils.loadMethod(cls, "requestRecommendCelebratePostIds", String.class));
        map.put(CommandID.REQUEST_FIRST_PUBLISH_CELEBRATE_POST_IDS, ReflectUtils.loadMethod(cls, "requestFirstPublishCelebratePostIds", String.class));
        map.put(CommandID.REQUEST_POSTS_BY_CATEGORY_ID, ReflectUtils.loadMethod(cls, "requestPostsByCategoryId", Long.class, Integer.class, String.class));
        map.put(CommandID.REQUEST_REPOST_NOTICES, ReflectUtils.loadMethod(cls, "requestRePostNotices", Integer.class, Integer.class, String.class));
        map.put(CommandID.REQUEST_COMMENT_NOTICES, ReflectUtils.loadMethod(cls, "requestCommentNotices", Integer.class, Integer.class, String.class));
        map.put(CommandID.REQUEST_NEW_FOLLOWER_NOTICES, ReflectUtils.loadMethod(cls, "requestNewFollowerNotices", String.class));
        map.put(CommandID.DELETE_NOTICE, ReflectUtils.loadMethod(cls, "deleteNotice", Notice.class, String.class));
        map.put(CommandID.ADD_FAVORITE_POSTS, ReflectUtils.loadMethod(cls, "addFavoritePosts", List.class, String.class));
        map.put(CommandID.REMOVE_FAVORITE_POSTS, ReflectUtils.loadMethod(cls, "removeFavoritePosts", List.class, String.class));
        map.put(CommandID.IS_FAVORITE_POST, ReflectUtils.loadMethod(cls, "isFavoritePost", Long.class));
        map.put(CommandID.REQUEST_FAVORITE_POSTS, ReflectUtils.loadMethod(cls, "requestFavoritePosts", String.class));
        map.put(CommandID.IS_FOLLOWED, ReflectUtils.loadMethod(cls, "isFollowed", Long.class));
        map.put(CommandID.SET_LOGIN_UID, ReflectUtils.loadMethod(cls, "setLoginUid", Long.class));
        map.put(CommandID.CHANGE_POST_REPLY_COUNT, ReflectUtils.loadMethod(cls, "changePostReplyCount", Post.class));
        map.put(CommandID.CHANGE_POST_REPOST_COUNT, ReflectUtils.loadMethod(cls, "changePostRepostCount", Post.class));
        map.put(CommandID.REQUEST_FAVORITE_SONG_LIST_POSTS, ReflectUtils.loadMethod(cls, "requestFavoriteSongListPosts", new Class[0]));
        map.put(CommandID.ADD_POST_TO_MEDIA_GROUP, ReflectUtils.loadMethod(cls, "addPostToMediaGroup", Post.class));
        map.put(CommandID.ADD_POSTS_TO_MEDIA_GROUP, ReflectUtils.loadMethod(cls, "addPostsToMediaGroup", List.class));
        map.put(CommandID.ADD_LISTENER_COUNT, ReflectUtils.loadMethod(cls, "addListenerCount", Long.class));
        map.put(CommandID.REQUEST_PRIVATE_CUSTOM_POSTS, ReflectUtils.loadMethod(cls, "requestRecommendPostPosts", Integer.class, Integer.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <Result extends BaseResult> Result executeSyncRequest(Request<Result> request) {
        LogUtils.info("MusicCircleModule", "request begin lookNetProblem %s", request.getFinalUri());
        Result m8531f = request.execute();
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(m8531f != null);
        objArr[1] = Integer.valueOf(m8531f != null ? m8531f.getCode() : 0);
        LogUtils.info("MusicCircleModule", "request end lookNetProblem result not null=%b code=%d", objArr);
        if (!m8531f.isSuccess()) {
            //ErrorStatistic.m5232g(request.getFinalUri());
        }
        return m8531f;
    }

    public void requestRecommendPostPosts(Integer num, Integer num2) {
        ModuleRequestHelper.execute(MusicCircleRecommendAPI.getMoreRecommends(num.intValue(), num2.intValue()), CommandID.UPDATE_PRIVATE_CUSTOM_POSTS, id(), null);
    }

    public void requestMusicPosterList() {
        ModuleRequestHelper.execute(MusicCircleRecommendAPI.getPosters(), CommandID.UPDATE_MUSIC_POSTER_LIST, ModuleID.MUSIC_CIRCLE, null);
    }

    public void requestNewSongPublishList() {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.12
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_NEW_SONG_PUBLISH_LIST, ((CircleFirstPublishListResult) MusicCircleModule.executeSyncRequest(MusicCircleRecommendAPI.getFirstPublishNewSongs())).getDataList()), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestMoreNewSongPublishList(Integer num, Integer num2) {
        ModuleRequestHelper.execute(MusicCircleRecommendAPI.getFirstPublishNewSongsMore(num.intValue(), num2.intValue()), CommandID.UPDATE_MORE_NEW_SONG_PUBLISH_LIST, id(), null);
    }

    public void requestNewSongCategoryPublishList() {
        ModuleRequestHelper.execute(MusicCircleRecommendAPI.getFirstPublishNewSongCategories(), CommandID.UPDATE_NEW_SONG_CATEGORY_PUBLISH_LIST, id(), null);
    }

    public void requestNewAlbumPublishList(Integer num, Integer num2) {
        ModuleRequestHelper.execute(MusicCircleRecommendAPI.getFirstPublishNewAlbums(num.intValue(), num2.intValue()), CommandID.UPDATE_NEW_ALBUM_PUBLISH_LIST, id(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public String getAccessToken() {
        return this.ttPodUser == null ? "" : this.ttPodUser.getAccessToken();
    }

    public void requestShakeUsers(final Float f, final Float f2, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.23
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SHAKE_RESULT, MusicCircleModule.executeSyncRequest(ShakeAPI.shakeAroundUsers(MusicCircleModule.this.getAccessToken(), f.floatValue(), f2.floatValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestAlikeUsers(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.34
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ALIKE_USER_LIST, MusicCircleModule.executeSyncRequest(UserSystemAPI.getAlikeUsers(MusicCircleModule.this.getAccessToken())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestStarUsersByRank(final Integer num, final Integer num2, final Integer num3, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.42
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_STAR_USER_LIST_BY_RANK, MusicCircleModule.executeSyncRequest(CelebriteAPI.getCelebrities(num.intValue(), num2.intValue(), num3.intValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestStarCategories(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.43
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_STAR_CATEGORIES_LIST, MusicCircleModule.executeSyncRequest(CelebriteAPI.getStarCategories()), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestStarUsersByCategory(final Integer num, final Integer num2, final Integer num3, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.44
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_STAR_USER_lIST_BY_CATEGORY, MusicCircleModule.executeSyncRequest(CelebriteAPI.getCategoryUsers(num.intValue(), num2.intValue(), num3.intValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void search(final String str, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.45
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEARCH_RESULT, MusicCircleModule.executeSyncRequest(UserSystemAPI.searchUsers(MusicCircleModule.this.getAccessToken(), str)), str2), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void followFriend(final Long l, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.46
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FOLLOW_FRIEND, FollowManager.getInstance().followUser(l.longValue()), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void unFollowFriend(final Long l, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.2
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_UNFOLLOW_FRIEND, FollowManager.getInstance().unfollowUser(l.longValue()), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public Boolean isFollowed(Long l) {
        if (this.ttPodUser == null) {
            return false;
        }
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.3
            @Override // java.lang.Runnable
            public void run() {
                FollowManager.getInstance().syncFollowings(new FollowManager.OnSyncFollowListener() { // from class: com.sds.android.ttpod.framework.modules.f.c.3.1
                    @Override // com.sds.android.ttpod.framework.modules.p124f.FollowManager.OnSyncFollowListener
                    /* renamed from: a */
                    public void onSyncFollowFinished() {
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SYNC_FOLLOWING_FINISHED, new Object[0]), ModuleID.MUSIC_CIRCLE);
                    }
                });
            }
        });
        return Boolean.valueOf(FollowManager.getInstance().isFollowing(l.longValue()));
    }

    public void requestFollowingFriendIds(final Long l, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.4
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FOLLOWING_FRIEND_ID_LIST, MusicCircleModule.executeSyncRequest(FriendsAPI.getFollowingIds(l.longValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestFollowingFriends(final Long l, final Integer num, final Integer num2, final Long l2, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.5
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FOLLOWING_FRIEND_LIST, MusicCircleModule.executeSyncRequest(FriendsAPI.getFollowings(l.longValue(), num.intValue(), num2.intValue(), l2.longValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestFollowerFriends(final Long l, final Integer num, final Integer num2, final Long l2, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.6
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FOLLOWER_FRIENDS, MusicCircleModule.executeSyncRequest(FriendsAPI.getFollowers(l.longValue(), num.intValue(), num2.intValue(), l2.longValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestFollowerFriends(final Collection<Long> collection, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.7
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FOLLOWER_FRIEND_LIST_BY_IDS, MusicCircleModule.executeSyncRequest(FriendsAPI.getFriendsInfo(collection)), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestSystemNotices(final Long l, final Integer num, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.8
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SYSTEM_NOTICE_LIST, MusicCircleModule.executeSyncRequest(NoticeAPI.getSystemMessages(MusicCircleModule.this.getAccessToken(), l.longValue(), num.intValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestRePostNotices(Integer num, Integer num2, String str) {
        requestNoticesAsync(NoticeType.REPOST, num, num2, str);
    }

    public void requestCommentNotices(Integer num, Integer num2, String str) {
        requestNoticesAsync(NoticeType.COMMENT, num, num2, str);
    }

    /* renamed from: a */
    private void requestNoticesAsync(final NoticeType noticeType, final Integer num, final Integer num2, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.9
            @Override // java.lang.Runnable
            public void run() {
                switch (noticeType) {
                    case COMMENT:
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_COMMENT_NOTICE_LIST, MusicCircleModule.executeSyncRequest(NoticeAPI.getNotices(MusicCircleModule.this.getAccessToken(), NoticeType.COMMENT.value(), num.intValue(), num2.intValue())), str), ModuleID.MUSIC_CIRCLE);
                        return;
                    case REPOST:
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_REPOST_NOTICE_LIST, MusicCircleModule.executeSyncRequest(NoticeAPI.getNotices(MusicCircleModule.this.getAccessToken(), NoticeType.REPOST.value(), num.intValue(), num2.intValue())), str), ModuleID.MUSIC_CIRCLE);
                        return;
                    default:
                        return;
                }
            }
        });
    }

    public void requestNewFollowerNotices(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.10
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_NEW_FOLLOWER_NOTICE_LIST, MusicCircleModule.executeSyncRequest(NoticeAPI.getNewFollowers(MusicCircleModule.this.getAccessToken())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestPrivateMessages(final Long l, final Integer num, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.11
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PRIVATE_MESSAGE_LIST, MusicCircleModule.executeSyncRequest(PrivateMessageAPI.getMessageList(MusicCircleModule.this.getAccessToken(), l.longValue(), num.intValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestPrivateMessagesContent(final Long l, final Long l2, final Integer num, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.13
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_PRIVATE_MESSAGE_CONTEXT_LIST, MusicCircleModule.executeSyncRequest(PrivateMessageAPI.getPrivateMessages(MusicCircleModule.this.getAccessToken(), l.longValue(), l2.longValue(), num.intValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void deletePrivateMessage(final String str, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.14
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DELETE_PRIVATE_MESSAGE, MusicCircleModule.executeSyncRequest(PrivateMessageAPI.deletePrivateMessage(MusicCircleModule.this.getAccessToken(), str)), str2), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void sendPrivateMessage(final Long l, final String str, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.15
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SEND_PRIVATE_MESSAGE, MusicCircleModule.executeSyncRequest(PrivateMessageAPI.sendPrivateMessage(MusicCircleModule.this.getAccessToken(), l.longValue(), str)), str2), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void deletePrivateMessages(final Long l, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.16
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DELETE_PRIVATE_MESSAGE_LIST, MusicCircleModule.executeSyncRequest(PrivateMessageAPI.deleteMessageList(MusicCircleModule.this.getAccessToken(), l.longValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public CommonResult postComment(final Long l, final String str, final Long l2, final Long l3, final String str2) {
        String trim = str.trim();
        if (trim.length() == 0) {
            return new CommonResult(ErrCode.ErrArgument, "请输入有效评论");
        }
        if (SensitiveWordUtils.getInstance(sContext).containsSensitiveWord(trim)) {
            return new CommonResult(ErrCode.ErrArgument, "内容含有敏感词，提交失败");
        }
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.17
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_COMMENT_POSTED, MusicCircleModule.executeSyncRequest(PostAPI.comment(MusicCircleModule.this.getAccessToken(), l.longValue(), str, l2.longValue(), l3.longValue())), str2), ModuleID.MUSIC_CIRCLE);
            }
        });
        return new CommonResult(ErrCode.ErrNone, "Success");
    }

    public void deleteComment(final Long l, final Comment comment, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.18
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_COMMENT_DELETED, MusicCircleModule.executeSyncRequest(PostAPI.deleteComment(MusicCircleModule.this.getAccessToken(), l.longValue(), comment.getId())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void rePost(final Long l, final Long l2, final String str, final String str2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.19
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_RE_POSTED, MusicCircleModule.executeSyncRequest(PostAPI.repost(MusicCircleModule.this.getAccessToken(), l.longValue(), l2.longValue(), str)), str2), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestUserPostIds(final Long l, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.20
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_USER_POST_ID_LIST, MusicCircleModule.executeSyncRequest(PostAPI.getUserPublishIds(MusicCircleModule.this.getAccessToken(), l.longValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestTimelinePostIds(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.21
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_TIMELINE_USER_POST_IDS, MusicCircleModule.executeSyncRequest(PostAPI.getUserTimelineIds(MusicCircleModule.this.getAccessToken())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestCommentsByPostId(final Long l, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.22
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_COMMENT_ID_LIST_BY_POST_ID, MusicCircleModule.executeSyncRequest(PostAPI.getCommentIds("", l.longValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestCommentInfosByIds(final Collection collection, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.24
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_COMMENT_INFO_LIST_BY_ID_LIST, MusicCircleModule.executeSyncRequest(PostAPI.getComments(MusicCircleModule.this.getAccessToken(), collection)), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestPostSongByIds(List<Long> list, String str) {
        if (Preferences.isSearchRestricted()) {
            ModuleRequestHelper.execute(OnlineMediaItemAPI.getDownWhiteSongs(list), CommandID.UPDATE_POST_SONG_BY_IDS, id(), new ResultConvert<OnlineMediaItemsResult, MediaItemListResult>() { // from class: com.sds.android.ttpod.framework.modules.f.c.25
                @Override // com.sds.android.ttpod.framework.modules.ResultConvert
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public MediaItemListResult convertResult(OnlineMediaItemsResult onlineMediaItemsResult) {
                    return MusicCircleModule.this.toMediaItemListResult(onlineMediaItemsResult);
                }
            }, str);
        } else {
            ModuleRequestHelper.execute(OnlineMediaItemAPI.getDownloadSongs(list), CommandID.UPDATE_POST_SONG_BY_IDS, id(), new ResultConvert<OnlineMediaItemsResult, MediaItemListResult>() { // from class: com.sds.android.ttpod.framework.modules.f.c.26
                @Override // com.sds.android.ttpod.framework.modules.ResultConvert
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public MediaItemListResult convertResult(OnlineMediaItemsResult onlineMediaItemsResult) {
                    return MusicCircleModule.this.toMediaItemListResult(onlineMediaItemsResult);
                }
            }, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public MediaItemListResult toMediaItemListResult(OnlineMediaItemsResult onlineMediaItemsResult) {
        MediaItemListResult mediaItemListResult = new MediaItemListResult();
        if (onlineMediaItemsResult != null) {
            mediaItemListResult.setDataList(convertToMediaItems(onlineMediaItemsResult.getDataList()));
            mediaItemListResult.setExtra(onlineMediaItemsResult.getExtra());
            mediaItemListResult.setCode(onlineMediaItemsResult.getCode());
            mediaItemListResult.setMessage(onlineMediaItemsResult.getMessage());
        }
        return mediaItemListResult;
    }

    /* renamed from: a */
    private ArrayList convertToMediaItems(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList == null) {
            return arrayList2;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof OnlineMediaItem) {
                arrayList2.add(MediaItemUtils.fromOnlineMediaItem((OnlineMediaItem) next));
            }
        }
        return arrayList2;
    }

    public void requestPostDetailById(Collection collection, String str) {
        ModuleRequestHelper.execute(PostAPI.getUserTimeline(collection), CommandID.UPDATE_POST_DETAIL_BY_ID, id(), null, str);
    }

    public void requestPostInfosById(final Collection collection, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.27
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_POST_INFO_LIST_BY_ID, (PostResult) MusicCircleModule.executeSyncRequest(PostAPI.getUserTimeline(collection)), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestCelebrityPosts(Long l) {
        ModuleRequestHelper.execute(PostAPI.getCelebrities(l.longValue()), CommandID.UPDATE_DISCOVERY_POST_INFO_LIST_BY_ID, id(), null);
    }

    public void requestRecommendCelebratePostIds(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.28
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_RECOMMEND_CELEBRATE_POST_ID_LIST, MusicCircleModule.executeSyncRequest(PostAPI.getRecommendIds()), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestFirstPublishCelebratePostIds(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.29
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FIRST_PUBLISH_CELEBRATE_POST_ID_LIST, MusicCircleModule.executeSyncRequest(PostAPI.getFirstPublishIds()), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void deleteNotice(final Notice notice, final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.30
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_NOTICE_DELETED, MusicCircleModule.executeSyncRequest(NoticeAPI.deleteNotice(MusicCircleModule.this.getAccessToken(), notice.getNoticeId())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void addFavoritePosts(final List<Long> list, final String str) {
        if (this.ttPodUser != null) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.31
                @Override // java.lang.Runnable
                public void run() {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ADD_FAVORITE_POSTS, FavoritePostManager.getInstance().addFavoritePosts(list, MusicCircleModule.this.ttPodUser.getAccessToken()), str), ModuleID.MUSIC_CIRCLE);
                    PostResult postResult = (PostResult) MusicCircleModule.executeSyncRequest(PostAPI.getUserTimeline(list));
                    if (postResult.getDataList().size() > 0) {
                        Iterator<Post> it = postResult.getDataList().iterator();
                        while (it.hasNext()) {
                            MusicCircleModule.this.addPostToMediaGroup(it.next());
                        }
                    }
                }
            });
        }
    }

    public void removeFavoritePosts(final List<Long> list, final String str) {
        if (this.ttPodUser != null) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.32
                @Override // java.lang.Runnable
                public void run() {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_REMOVE_FAVORITE_POSTS, FavoritePostManager.getInstance().cancelFavoritePosts(list, MusicCircleModule.this.ttPodUser.getAccessToken()), str), ModuleID.MUSIC_CIRCLE);
                    String buildMusicCircleFavGroupIDPrefix = MediaStorage.buildMusicCircleFavGroupIDPrefix();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = buildMusicCircleFavGroupIDPrefix + ((Long) it.next()).longValue();
                        if (MediaStorage.isGroupExisted(MusicCircleModule.sContext, str2)) {
                            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.DELETE_GROUP, str2));
                        }
                    }
                }
            });
        }
    }

    public Boolean isFavoritePost(Long l) {
        if (this.ttPodUser == null) {
            return false;
        }
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.33
            @Override // java.lang.Runnable
            public void run() {
                FavoritePostManager.getInstance().syncFavoritePosts(new FavoritePostManager.OnSyncFavoritePostListener() { // from class: com.sds.android.ttpod.framework.modules.f.c.33.1
                    @Override // com.sds.android.ttpod.framework.modules.p124f.FavoritePostManager.OnSyncFavoritePostListener
                    /* renamed from: a */
                    public void onSyncFavoritePostFinished() {
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SYNC_FAVORITE_POST_FINISHED, new Object[0]), ModuleID.MUSIC_CIRCLE);
                    }
                }, MusicCircleModule.this.ttPodUser.getAccessToken());
            }
        });
        return Boolean.valueOf(FavoritePostManager.getInstance().isPostFavorited(l.longValue()));
    }

    public void requestFavoriteSongListPosts() {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.35
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<MessageCollectItem> dataList = ((MessageCollectListResult) MusicCircleModule.executeSyncRequest(MessageCollectAPI.getCollectMessageIds(MusicCircleModule.this.getAccessToken()))).getDataList();
                ArrayList arrayList = new ArrayList();
                if (!dataList.isEmpty()) {
                    List partitionList = Pager.partitionList(dataList, 20);
                    Pager pager = new Pager();
                    pager.setTotalPages(partitionList.size());
                    pager.setStartPage(0);
                    pager.setCurrentPage(0);
                    for (Object messageCollectItem : (List) partitionList.get(pager.getCurrentPage())) {
                        arrayList.add(Long.valueOf(((MessageCollectItem)messageCollectItem).getId()));
                    }
                }
                MusicCircleModule.this.requestPostInfosById(arrayList, "favorite");
            }
        });
    }

    public void requestFavoritePosts(final String str) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.36
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_FAVORITE_COLLECT_LIST, MusicCircleModule.executeSyncRequest(MessageCollectAPI.getCollectMessageIds(MusicCircleModule.this.getAccessToken())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void requestPostsByCategoryId(final Long l, final Integer num, final String str) {
        DebugUtils.assertNotNull(l, "timestamp not null");
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.37
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_POSTS_BY_CATEGORY_ID, MusicCircleModule.executeSyncRequest(PostAPI.getCelebritiesByCategory(l.longValue(), num.intValue())), str), ModuleID.MUSIC_CIRCLE);
            }
        });
    }

    public void setLoginUid(Long l) {
        FollowManager.getInstance().setCurrentUserId(l.longValue());
        FavoritePostManager.getInstance().setCurrentUserId(l.longValue());
    }

    public void changePostReplyCount(Post post) {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_POST_REPLY_COUNT, post), ModuleID.MUSIC_CIRCLE);
    }

    public void changePostRepostCount(Post post) {
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_POST_REPOST_COUNT, post), ModuleID.MUSIC_CIRCLE);
    }

    public void addPostToMediaGroup(final Post post) {
        final String buildMusicCircleFavGroupID = MediaStorage.buildMusicCircleFavGroupID(post.getPostId());
        OnlineMediaUtils.loadMediaItemsWithWifiCheck(OnlineMediaUtils.extractSongIds(PostUtils.extractMediaItems(post)), new OnlineMediaUtils.OnLoadMediaItemsListener<List<MediaItem>>() { // from class: com.sds.android.ttpod.framework.modules.f.c.38
            @Override // com.sds.android.ttpod.framework.p106a.OnlineMediaUtils.OnLoadMediaItemsListener
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onLoaded(List<MediaItem> list) {
                if (!list.isEmpty()) {
                    MediaStorage.insertGroup(MusicCircleModule.sContext, post.getSongListName(), buildMusicCircleFavGroupID, GroupType.CUSTOM_ONLINE);
                    MediaStorage.insertMediaItems(MusicCircleModule.sContext, buildMusicCircleFavGroupID, list);
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.ADD_POST_TO_MEDIA_GROUP_FINISHED, buildMusicCircleFavGroupID), ModuleID.MUSIC_CIRCLE);
                }
            }
        });
    }

    public void addPostsToMediaGroup(List<Post> list) {
        if (list == null) {
            throw new IllegalArgumentException("postList should not be null");
        }
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<List<Post>, Boolean>(list) { // from class: com.sds.android.ttpod.framework.modules.f.c.39
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Boolean inBackground(List<Post> list2) {
                if (Preferences.isSearchRestricted()) {
                    markPostFollowStates(list2);
                } else {
                    markPostFavoriteStates(list2);
                }
                return true;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            public void postExecute(Boolean bool) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.ADD_POSTS_TO_MEDIA_GROUP_FINISHED, new Object[0]), ModuleID.MUSIC_CIRCLE);
            }

            /* renamed from: b */
            private void markPostFavoriteStates(List<Post> list2) {
                for (Post post : list2) {
                    playPostMediaItems(post.getSongListName(), MediaStorage.buildMusicCircleFavGroupID(post.getPostId()), convertResultToMediaItems(OnlineMediaItemAPI.getDownloadSongs(extractPostSongIds(post)).execute()));
                }
            }

            /* renamed from: c */
            private void markPostFollowStates(List<Post> list2) {
                for (Post post : list2) {
                    playPostMediaItems(post.getSongListName(), MediaStorage.buildMusicCircleFavGroupID(post.getPostId()), convertResultToMediaItems(OnlineMediaItemAPI.getDownWhiteSongs(extractPostSongIds(post)).execute()));
                }
            }

            /* renamed from: a */
            private List<Long> extractPostSongIds(Post post) {
                return OnlineMediaUtils.extractSongIds(PostUtils.extractMediaItems(post));
            }

            /* renamed from: a */
            private List<MediaItem> convertResultToMediaItems(OnlineMediaItemsResult onlineMediaItemsResult) {
                ArrayList<OnlineMediaItem> dataList = onlineMediaItemsResult.getDataList();
                ArrayList arrayList = new ArrayList();
                for (OnlineMediaItem onlineMediaItem : dataList) {
                    if (onlineMediaItem != null) {
                        arrayList.add(MediaItemUtils.fromOnlineMediaItem(onlineMediaItem));
                    }
                }
                return arrayList;
            }

            /* renamed from: a */
            private void playPostMediaItems(String str, String str2, List<MediaItem> list2) {
                if (!list2.isEmpty()) {
                    MediaStorage.insertGroup(MusicCircleModule.sContext, str, str2, GroupType.CUSTOM_ONLINE);
                    MediaStorage.insertMediaItems(MusicCircleModule.sContext, str2, list2);
                }
            }
        });
    }

    public void addListenerCount(final Long l) {
        if (l.longValue() != 0) {
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.f.c.40
                @Override // java.lang.Runnable
                public void run() {
                    PostAPI.addListener(l.longValue()).execute();
                }
            });
        }
    }
}
