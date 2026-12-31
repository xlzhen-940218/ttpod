package com.sds.android.cloudapi.ttpod.api;

import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.cloudapi.ttpod.result.CommentListResult;
import com.sds.android.cloudapi.ttpod.result.CommentResult;
import com.sds.android.cloudapi.ttpod.result.ListenerCountResult;
import com.sds.android.cloudapi.ttpod.result.PostResult;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.GetMethodRequest;
import com.sds.android.sdk.lib.request.IdListResult;
import com.sds.android.sdk.lib.request.PostMethodRequestV2;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.util.StringUtils;

import java.util.Collection;

/* renamed from: com.sds.android.cloudapi.ttpod.a.s */
/* loaded from: classes.dex */
public class PostAPI {
    /* renamed from: a */
    public static Request<BaseResult> checkUpdate(String str) {
        return new PostMethodRequestV2(BaseResult.class, "http://v1.ard.q.itlily.com/share", "check_update").putParams("access_token", str);
    }

    /* renamed from: b */
    public static Request<IdListResult> getUserTimelineIds(String str) {
        return new PostMethodRequestV2(IdListResult.class, "http://v1.ard.q.itlily.com/share", "user_timeline_ids").putParams("access_token", str);
    }

    /* renamed from: a */
    public static Request<CommentResult> comment(String str, long j, String str2, long j2, long j3) {
        Request<CommentResult> request = new PostMethodRequestV2(CommentResult.class, "http://v1.ard.q.itlily.com/share", "comment").putParams("access_token", str).putParams("msg_id", Long.valueOf(j)).putParams("tweet", str2).putParams("reply_to", Long.valueOf(j2));
        if (j3 != 0) {
            request.putParams("comment_id", Long.valueOf(j3));
        }
        return request;
    }

    /* renamed from: a */
    public static Request<BaseResult> deleteComment(String str, long j, long j2) {
        return new PostMethodRequestV2(BaseResult.class, "http://v1.ard.q.itlily.com/share", "del_comment").putParams("access_token", str).putParams("msg_id", Long.valueOf(j)).putParams("comment_id", Long.valueOf(j2));
    }

    /* renamed from: a */
    public static Request<BaseResult> repost(String str, long j, long j2, String str2) {
        Request<BaseResult> request = new PostMethodRequestV2(BaseResult.class, "http://v1.ard.q.itlily.com/share", "repost").putParams("access_token", str).putParams("msg_id", Long.valueOf(j)).putParams("reply_to", Long.valueOf(j2));
        if (!StringUtils.isEmpty(str2)) {
            request.putParams("tweet", str2);
        }
        return request;
    }

    /* renamed from: a */
    public static Request<IdListResult> getCommentIds(String str, long j) {
        return new GetMethodRequest(IdListResult.class, "http://v1.ard.q.itlily.com/share", "get_comment_ids").putParams("access_token", str).putParams("msg_id", Long.valueOf(j));
    }

    /* renamed from: a */
    public static Request<CommentListResult> getComments(String str, Collection<Long> collection) {
        return new GetMethodRequest(CommentListResult.class, "http://v1.ard.q.itlily.com/share", "get_comment").putParams("access_token", str).putParams("comment_ids", collection);
    }

    /* renamed from: b */
    public static Request<IdListResult> getUserPublishIds(String str, long j) {
        return new PostMethodRequestV2(IdListResult.class, "http://v1.ard.q.itlily.com/share", "user_publish_ids").putParams("access_token", str).putParams(User.KEY_USER_ID, Long.valueOf(j));
    }

    /* renamed from: a */
    public static Request<PostResult> getCelebrities(long j) {
        return new GetMethodRequest(PostResult.class, "http://v1.ard.q.itlily.com/share", "get_celebrities").putParams("timestamp", Long.valueOf(j));
    }

    /* renamed from: a */
    public static Request<IdListResult> getRecommendIds() {
        return new GetMethodRequest(IdListResult.class, "http://star.dongting.com/uploads", "rcommend/index.html");
    }

    /* renamed from: b */
    public static Request<IdListResult> getFirstPublishIds() {
        return new GetMethodRequest(IdListResult.class, "http://star.dongting.com/uploads", "firstpub/index.html");
    }

    /* renamed from: a */
    public static Request<PostResult> getUserTimeline(Collection<Long> collection) {
        return new GetMethodRequest(PostResult.class, "http://v1.ard.q.itlily.com/share", "user_timeline").setResultHookClass(PostAPI.class).putParams("msg_ids", collection);
    }

    /* renamed from: a */
    public static Request<PostResult> getCelebritiesByCategory(long j, int i) {
        return j <= 0 ? new GetMethodRequest(PostResult.class, "http://v1.ard.q.itlily.com/share", "get_celebrities_by_cat").putParams("cat", Integer.valueOf(i)) : new GetMethodRequest(PostResult.class, "http://v1.ard.q.itlily.com/share", "get_celebrities_by_cat").putParams("timestamp", Long.valueOf(j)).putParams("cat", Integer.valueOf(i));
    }

    /* renamed from: b */
    public static Request<ListenerCountResult> addListener(long j) {
        return new GetMethodRequest(ListenerCountResult.class, "http://v1.ard.q.itlily.com/share/add_listener").putParams("msg_id", Long.valueOf(j));
    }
}
