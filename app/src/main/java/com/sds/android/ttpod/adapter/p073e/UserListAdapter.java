package com.sds.android.ttpod.adapter.p073e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.p124f.MusicCircleModule;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.widget.UserAvatarView;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.i */
/* loaded from: classes.dex */
public class UserListAdapter<Data extends TTPodUser> extends BaseListAdapter<Data> {

    /* renamed from: a */
    private ActionCallback actionCallback;

    /* compiled from: UserListAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.i$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        void onFollow(long j);

        void onUnFollow(long j);
    }

    public UserListAdapter(Context context, List<Data> list) {
        super(context, list);
    }

    /* renamed from: a */
    public void setActionCallback(ActionCallback interfaceC0997a) {
        this.actionCallback = interfaceC0997a;
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected final View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = View.inflate(getContext(), R.layout.musiccircle_user_list_item, null);
        inflate.setTag(new UserInfoViewHolder(inflate));
        return inflate;
    }

    @Override
    protected void buildDataUI(View view, Data data, int i) {
        handleView(view,  data, i);
    }

    /* renamed from: a */
    protected final void handleView(View view, Data data, int i) {
        executeIsFollowed((UserInfoViewHolder) view.getTag(),  data);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void executeIsFollowed(final UserInfoViewHolder userInfoViewHolder, Data data) {
        UserAvatarView getUserAvatar = userInfoViewHolder.getUserAvatar();
        ImageCacheUtils.displayImage(getUserAvatar, data.getAvatarUrl(), getUserAvatar.getWidth(), getUserAvatar.getHeight(), (int) R.drawable.img_avatar_default);
        getUserAvatar.setVFlagVisible(data.isVerified());
        userInfoViewHolder.getUserName().setText(data.getNickName());
        userInfoViewHolder.getUserExtraInfo1().setText(getContext().getString(R.string.follower_str, Integer.valueOf(data.getFollowersCount())));
        final long userId = data.getUserId();
        final boolean booleanValue = ((Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_FOLLOWED, Long.valueOf(userId)), Boolean.class)).booleanValue();
        if (booleanValue) {
            userInfoViewHolder.getFollowButton().setText(R.string.remove_follow);
            userInfoViewHolder.getFollowButton().setBackgroundResource(R.drawable.xml_musiccircle_follow_button_bg);
        } else {
            userInfoViewHolder.getFollowButton().setText(R.string.add_follow);
            userInfoViewHolder.getFollowButton().setBackgroundResource(R.drawable.xml_musiccircle_unfollow_button_bg);
        }
        if (MusicCircleModule.TUID_TTPOD == userId) {
            if (userInfoViewHolder.getFollowButton().getVisibility() != View.INVISIBLE) {
                userInfoViewHolder.getFollowButton().setVisibility(View.INVISIBLE);
            }
        } else {
            userInfoViewHolder.getFollowButton().setVisibility(View.VISIBLE);
        }
        userInfoViewHolder.getFollowButton().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Preferences.getUserInfo() != null) {
                    userInfoViewHolder.getFollowButton().setText(R.string.is_processing);
                    if (booleanValue) {
                        CommandCenter.getInstance().execute(new Command(CommandID.UNFOLLOW_FRIEND, Long.valueOf(userId), ""));
                    } else {
                        CommandCenter.getInstance().execute(new Command(CommandID.FOLLOW_FRIEND, Long.valueOf(userId), ""));
                    }
                    if (UserListAdapter.this.actionCallback != null) {
                        if (booleanValue) {
                            UserListAdapter.this.actionCallback.onUnFollow(userId);
                            return;
                        } else {
                            UserListAdapter.this.actionCallback.onFollow(userId);
                            return;
                        }
                    }
                    return;
                }
                EntryUtils.launchLogin(true);
            }
        });
    }
}
