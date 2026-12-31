package com.sds.android.ttpod.adapter.p073e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.widget.UserAvatarView;

/* renamed from: com.sds.android.ttpod.adapter.e.f */
/* loaded from: classes.dex */
public class PostViewItemHolder {

    /* renamed from: a */
    private TextView textName;

    /* renamed from: b */
    private TextView tvPostTitle;

    /* renamed from: c */
    private TextView textTime;

    /* renamed from: d */
    private TextView tvFrom;

    /* renamed from: e */
    private TextView textPickAmount;

    /* renamed from: f */
    private TextView tvReplyAmount;

    /* renamed from: g */
    private TextView tvRepostAmount;

    /* renamed from: h */
    private TextView textTweet;

    /* renamed from: i */
    private UserAvatarView imageAvatar;

    /* renamed from: j */
    private ImageView ivPlaypause;

    /* renamed from: k */
    private ImageView ivPostType;

    /* renamed from: l */
    private ImageView pic;

    /* renamed from: m */
    private View layoutReplyAmount;

    /* renamed from: n */
    private View layoutRepostAmount;

    /* renamed from: o */
    private View layoutPickAmount;

    /* renamed from: p */
    private View layoutUserinfo;

    /* renamed from: q */
    private View layoutAmount;

    /* renamed from: r */
    private View viewAmountDividerReply;

    /* renamed from: s */
    private View viewAmountDividerRepost;

    /* renamed from: t */
    private View layoutSocialPostItemRoot;

    /* renamed from: u */
    private boolean isEnabled = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PostViewItemHolder(View view) {
        this.textName = (TextView) view.findViewById(R.id.text_name);
        this.tvPostTitle = (TextView) view.findViewById(R.id.tv_post_title);
        this.textTime = (TextView) view.findViewById(R.id.text_time);
        this.tvFrom = (TextView) view.findViewById(R.id.tv_from);
        this.textPickAmount = (TextView) view.findViewById(R.id.text_pick_amount);
        this.tvReplyAmount = (TextView) view.findViewById(R.id.tv_reply_amount);
        this.tvRepostAmount = (TextView) view.findViewById(R.id.tv_repost_amount);
        this.imageAvatar = (UserAvatarView) view.findViewById(R.id.image_avatar);
        this.ivPostType = (ImageView) view.findViewById(R.id.iv_post_type);
        this.ivPlaypause = (ImageView) view.findViewById(R.id.iv_playpause);
        this.textTweet = (TextView) view.findViewById(R.id.text_tweet);
        this.pic = (ImageView) view.findViewById(R.id.pic);
        this.layoutPickAmount = view.findViewById(R.id.layout_pick_amount);
        this.layoutReplyAmount = view.findViewById(R.id.layout_reply_amount);
        this.layoutRepostAmount = view.findViewById(R.id.layout_repost_amount);
        this.layoutUserinfo = view.findViewById(R.id.layout_userinfo);
        this.layoutAmount = view.findViewById(R.id.layout_amount);
        this.viewAmountDividerReply = view.findViewById(R.id.view_amount_divider_reply);
        this.viewAmountDividerRepost = view.findViewById(R.id.view_amount_divider_repost);
        this.layoutSocialPostItemRoot = view.findViewById(R.id.layout_social_post_item_root);
    }

    /* renamed from: a */
    public View getLayoutUserinfo() {
        return this.layoutUserinfo;
    }

    /* renamed from: b */
    public TextView getTextName() {
        return this.textName;
    }

    /* renamed from: c */
    public TextView getTvPostTitle() {
        return this.tvPostTitle;
    }

    /* renamed from: d */
    public TextView getTextTime() {
        return this.textTime;
    }

    /* renamed from: e */
    public TextView getTvFrom() {
        return this.tvFrom;
    }

    /* renamed from: f */
    public TextView getTextPickAmount() {
        return this.textPickAmount;
    }

    /* renamed from: g */
    public TextView getTvReplyAmount() {
        return this.tvReplyAmount;
    }

    /* renamed from: h */
    public TextView getTvRepostAmount() {
        return this.tvRepostAmount;
    }

    /* renamed from: i */
    public TextView getTextTweet() {
        return this.textTweet;
    }

    /* renamed from: j */
    public UserAvatarView getImageAvatar() {
        return this.imageAvatar;
    }

    /* renamed from: k */
    public ImageView getIvPlaypause() {
        return this.ivPlaypause;
    }

    /* renamed from: l */
    public ImageView getIvPostType() {
        return this.ivPostType;
    }

    /* renamed from: m */
    public ImageView getPic() {
        return this.pic;
    }

    /* renamed from: n */
    public View getLayoutReplyAmount() {
        return this.layoutReplyAmount;
    }

    /* renamed from: o */
    public View getLayoutRepostAmount() {
        return this.layoutRepostAmount;
    }

    /* renamed from: p */
    public View getLayoutPickAmount() {
        return this.layoutPickAmount;
    }

    /* renamed from: q */
    public View getLayoutAmount() {
        return this.layoutAmount;
    }

    /* renamed from: r */
    public View getViewAmountDividerReply() {
        return this.viewAmountDividerReply;
    }

    /* renamed from: s */
    public View getViewAmountDividerRepost() {
        return this.viewAmountDividerRepost;
    }

    /* renamed from: t */
    public View getLayoutSocialPostItemRoot() {
        return this.layoutSocialPostItemRoot;
    }
}
