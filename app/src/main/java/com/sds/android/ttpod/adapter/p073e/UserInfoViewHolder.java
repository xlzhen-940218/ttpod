package com.sds.android.ttpod.adapter.p073e;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.widget.UserAvatarView;

/* renamed from: com.sds.android.ttpod.adapter.e.h */
/* loaded from: classes.dex */
public class UserInfoViewHolder {

    /* renamed from: a */
    private UserAvatarView userAvatar;

    /* renamed from: b */
    private TextView userName;

    /* renamed from: c */
    private TextView userExtraInfo1;

    /* renamed from: d */
    private TextView userExtraInfo2;

    /* renamed from: e */
    private Button followButton;

    public UserInfoViewHolder(View view) {
        this.userAvatar = (UserAvatarView) view.findViewById(R.id.user_avatar);
        this.userName = (TextView) view.findViewById(R.id.user_name);
        this.userExtraInfo1 = (TextView) view.findViewById(R.id.user_extra_info_1);
        this.userExtraInfo2 = (TextView) view.findViewById(R.id.user_extra_info_2);
        this.followButton = (Button) view.findViewById(R.id.follow_button);
    }

    /* renamed from: a */
    public UserAvatarView getUserAvatar() {
        return this.userAvatar;
    }

    /* renamed from: b */
    public TextView getUserName() {
        return this.userName;
    }

    /* renamed from: c */
    public TextView getUserExtraInfo1() {
        return this.userExtraInfo1;
    }

    /* renamed from: d */
    public TextView getUserExtraInfo2() {
        return this.userExtraInfo2;
    }

    /* renamed from: e */
    public Button getFollowButton() {
        return this.followButton;
    }
}
