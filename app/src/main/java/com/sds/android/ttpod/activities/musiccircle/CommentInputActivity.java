package com.sds.android.ttpod.activities.musiccircle;

import android.content.Intent;
import com.sds.android.cloudapi.ttpod.data.Notice;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.PostAPI;
import com.sds.android.cloudapi.ttpod.result.CommentResult;
import com.sds.android.sdk.lib.request.Request;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.modules.p124f.PostUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;

/* loaded from: classes.dex */
public class CommentInputActivity extends BaseInputActivity {
    private Notice mNotice;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mNotice = (Notice) intent.getSerializableExtra("notice");
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.BaseInputActivity
    protected void onSend(String str) {
        if (str.length() == 0) {
            PopupsUtils.showPopup2("请输入有效评论");
            return;
        }
        Post getOriginPost = PostUtils.getOriginPost(this.mNotice.getOriginPost());
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            final Request<CommentResult> comment = PostAPI.comment(getUserInfo.getAccessToken(), getOriginPost.getPostId(), str, this.mNotice.getComment().getUser().getUserId(), this.mNotice.getComment().getId());
            comment.executeAsync(new RequestCallback<CommentResult>() { // from class: com.sds.android.ttpod.activities.musiccircle.CommentInputActivity.1
                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: a */
                public void onRequestSuccess(CommentResult commentResult) {
                    CommentInputActivity.this.onSendFinished();
                }

                @Override // com.sds.android.sdk.lib.request.RequestCallback
                /* renamed from: b */
                public void onRequestFailure(CommentResult commentResult) {
                    CommentInputActivity.this.onSendFail();
                    PopupsUtils.showPopup2("评论失败");
                    //ErrorStatistic.m5232g(comment.getFinalUri());
                }
            });
        }
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.BaseInputActivity
    protected String onLoadPicUrl() {
        return getFirstPicInPost(PostUtils.getOriginPost(this.mNotice.getOriginPost()));
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.BaseInputActivity
    protected TTPodUser onLoadUser() {
        return this.mNotice.getComment().getUser();
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.BaseInputActivity
    protected String onLoadTweet() {
        return this.mNotice.getComment().getTweet();
    }
}
