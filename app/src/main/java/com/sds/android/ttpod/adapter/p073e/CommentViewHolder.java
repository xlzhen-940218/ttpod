package com.sds.android.ttpod.adapter.p073e;

import android.view.View;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.widget.TextViewFixTouchConsume;
import com.sds.android.ttpod.widget.UserAvatarView;

/* renamed from: com.sds.android.ttpod.adapter.e.a */
/* loaded from: classes.dex */
public class CommentViewHolder {

    /* renamed from: a */
    public static final int CONST_VALUE = "回复 %1$s: %2$s".indexOf("%1$s");

    /* renamed from: b */
    private UserAvatarView imageAvatar;

    /* renamed from: c */
    private TextView tvUserName;

    /* renamed from: d */
    private TextView tvTweet;

    /* renamed from: e */
    private TextView tvTime;

    public CommentViewHolder(View view) {
        this.imageAvatar = (UserAvatarView) view.findViewById(R.id.image_avatar);
        this.tvUserName = (TextView) view.findViewById(R.id.tv_user_name);
        this.tvTweet = (TextView) view.findViewById(R.id.tv_tweet);
        this.tvTime = (TextView) view.findViewById(R.id.tv_time);
        this.tvTweet.setMovementMethod(TextViewFixTouchConsume.CustomLinkMovementMethod.getCustomLinkMovementMethod());
    }

    /* renamed from: a */
    public UserAvatarView getImageAvatar() {
        return this.imageAvatar;
    }

    /* renamed from: b */
    public TextView getTvUserName() {
        return this.tvUserName;
    }

    /* renamed from: c */
    public TextView getTvTweet() {
        return this.tvTweet;
    }

    /* renamed from: d */
    public TextView getTvTime() {
        return this.tvTime;
    }
}
