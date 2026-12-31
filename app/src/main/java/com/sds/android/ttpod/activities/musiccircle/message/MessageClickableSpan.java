package com.sds.android.ttpod.activities.musiccircle.message;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.sds.android.cloudapi.ttpod.data.Notice;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.message.b */
/* loaded from: classes.dex */
public class MessageClickableSpan extends ClickableSpan {

    /* renamed from: f */
    private static int stateValue = -11365447;

    /* renamed from: a */
    private WrapUserPostListFragment.ActionCallback43 actionCallback43;

    /* renamed from: b */
    private Post post;

    /* renamed from: c */
    private Notice notice;

    /* renamed from: d */
    private LookNoticeListener lookNoticeListener;

    /* renamed from: e */
    private TTPodUser ttPodUser;

    /* renamed from: a */
    public static void setStateValue(int i) {
        stateValue = i;
    }

    public MessageClickableSpan(Notice notice, Post post, LookNoticeListener lookNoticeListener) {
        this.notice = notice;
        this.post = post;
        this.lookNoticeListener = lookNoticeListener;
    }

    public MessageClickableSpan(TTPodUser tTPodUser, WrapUserPostListFragment.ActionCallback43 interfaceC1704a) {
        this.ttPodUser = tTPodUser;
        this.actionCallback43 = interfaceC1704a;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(stateValue);
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (this.post != null) {
            this.lookNoticeListener.handleNotice(this.notice, this.post);
        }
        if (this.ttPodUser != null && this.actionCallback43 != null) {
            this.actionCallback43.openTargetFragment2(this.ttPodUser);
        }
    }
}
