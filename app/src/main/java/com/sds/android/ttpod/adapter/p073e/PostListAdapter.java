package com.sds.android.ttpod.adapter.p073e;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.LabeledTTPodUser;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.CommentsFragment;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.component.p086c.OnlinePlayingGroupUtils;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.p124f.MusiccircleContentType;
import com.sds.android.ttpod.framework.modules.p124f.PostUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.OnlineMediaUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.utils.ArtistUtils;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.UserAvatarView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.e */
/* loaded from: classes.dex */
public abstract class PostListAdapter extends BaseListAdapter<Post> {

    /* renamed from: a */
    private List<MediaItem> mediaItemList;

    /* renamed from: e */
    private OnlinePlayStatus onlinePlayStatus;

    /* renamed from: f */
    private long timeMs;

    /* renamed from: g */
    private String name2;

    /* renamed from: h */
    private String text;

    /* renamed from: i */
    private CommentsFragment.ActionCallback29 interfaceC0785b;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    protected abstract void handlePost7(Post post);

    /* renamed from: a */
    protected abstract void handlePost6(Post post, boolean z);

    /* renamed from: a */
    protected abstract void openTargetFragment(TTPodUser tTPodUser);

    public PostListAdapter(Context context, List<Post> list, String str) {
        super(context, list);
        this.mediaItemList = new ArrayList();
        this.text = str;
        this.onlinePlayStatus = OnlinePlayStatus.from(SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus());
        Long songID = Cache.getInstance().getCurrentPlayMediaItem().getSongID();
        this.timeMs = songID == null ? 0L : songID.longValue();
        this.name2 = Preferences.getOnlineMediaListGroupName();
        Preferences.registerPreferenceChangeListener(context, PreferencesID.ONLINE_MEDIA_LIST_GROUP_NAME, new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.adapter.e.e.1
            @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
            /* renamed from: a */
            public void onPreferenceChanged(PreferencesID preferencesID) {
                PostListAdapter.this.name2 = Preferences.getOnlineMediaListGroupName();
                PostListAdapter.this.timeMs = Cache.getInstance().getCurrentPlayMediaItem().getSongID().longValue();
            }
        });
    }

    /* renamed from: b */
    public void refreshListData(List<Post> list) {
        this.dataList.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void setInterfaceC0785b(CommentsFragment.ActionCallback29 interfaceC0785b) {
        this.interfaceC0785b = interfaceC0785b;
    }

    /* renamed from: a */
    public void refreshListData2(Long l) {
        this.timeMs = l == null ? 0L : l.longValue();
        this.onlinePlayStatus = OnlinePlayStatus.LOADING;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void refreshListData3(PlayStatus playStatus) {
        this.onlinePlayStatus = OnlinePlayStatus.from(playStatus);
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_post_item, (ViewGroup) null, false);
        inflate.setTag(new PostViewItemHolder(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void buildDataUI(View view, Post post, int i) {
        PostViewItemHolder postViewItemHolder = (PostViewItemHolder) view.getTag();
        applyThemeStyle(postViewItemHolder);
        handlePostViewItemHolder(postViewItemHolder, post, PostUtils.getOriginPost(post), i);
    }

    /* renamed from: a */
    protected void handlePostViewItemHolder(PostViewItemHolder postViewItemHolder, Post post, Post post2, int i) {
        setupClickListeners6(postViewItemHolder, post.getUser());
        long createTimeInSecond = post.getCreateTimeInSecond();
        postViewItemHolder.getTextTime().setText(createTimeInSecond > 0 ? TimeUtils.formatRelativeTime(getContext(), createTimeInSecond) : "");
        String tweet = post.getTweet();
        if (TextUtils.isEmpty(tweet)) {
            if (postViewItemHolder.getTextTweet().getVisibility() != View.GONE) {
                postViewItemHolder.getTextTweet().setVisibility(View.GONE);
            }
        } else {
            postViewItemHolder.getTextTweet().setVisibility(View.VISIBLE);
            postViewItemHolder.getTextTweet().setText(tweet);
        }
        if (post != post2) {
            postViewItemHolder.getTvFrom().setVisibility(View.VISIBLE);
            LabeledTTPodUser user = post2.getUser();
            postViewItemHolder.getTvFrom().setText("来自 " + (user != null ? user.getNickName() : ""));
        } else {
            postViewItemHolder.getTvFrom().setVisibility(View.GONE);
        }
        setupClickListeners4(postViewItemHolder, post2, i);
        handlePost5(post2, postViewItemHolder.getPic());
        setupClickListeners3(postViewItemHolder, post, post2);
        setupClickListeners5(postViewItemHolder, post2);
        executeIsFavoritePost(postViewItemHolder, post2);
    }

    /* renamed from: a */
    private void handlePost5(Post post, ImageView imageView) {
        ArrayList<String> picList = post.getPicList();
        if (picList != null && !picList.isEmpty()) {
            String str = picList.get(0);
            if (str != null) {
                ImageCacheUtils.displayImage(imageView, str, imageView.getWidth(), imageView.getHeight(), (int) R.drawable.img_musiccircle_post_pic_default);
            }
        } else if (post.getType() == MusiccircleContentType.SINGLE_SONG.value()) {
            ImageCacheUtils.displayImage(imageView, ArtistUtils.getSingerPicUrl(post.getMediaItem().getArtistId()), imageView.getWidth(), imageView.getHeight(), (int) R.drawable.img_musiccircle_post_pic_default);
        } else {
            imageView.setImageResource(R.drawable.img_musiccircle_post_pic_default);
        }
    }

    /* renamed from: a */
    private void setupClickListeners3(PostViewItemHolder postViewItemHolder, final Post post, final Post post2) {
        postViewItemHolder.getTvReplyAmount().setText(post2.getCommentCount() > 0 ? String.valueOf(post2.getCommentCount()) : "评论");
        postViewItemHolder.getLayoutReplyAmount().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PostListAdapter.this.handlePost4(post, post2);
                PostListAdapter.this.handlePost9(post2);
            }
        });
    }

    /* renamed from: a */
    protected void handlePost4(Post post, Post post2) {
        String str = this.text + "_" + String.valueOf(post2.getTitleName());
        this.interfaceC0785b.openTargetFragment3(post2.getId(), post2.getUser().getUserId());
    }

    /* renamed from: a */
    private void applyThemeStyle(PostViewItemHolder postViewItemHolder) {
        ThemeManager.applyTheme(postViewItemHolder.getTextPickAmount(), ThemeElement.CARD_CONTROL_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getTvReplyAmount(), ThemeElement.CARD_CONTROL_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getTvRepostAmount(), ThemeElement.CARD_CONTROL_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getTextTime(), ThemeElement.CARD_SUB_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getTvFrom(), ThemeElement.CARD_SUB_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getTextName(), ThemeElement.CARD_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getTextTweet(), ThemeElement.CARD_TEXT);
        ThemeManager.applyTheme(postViewItemHolder.getLayoutPickAmount(), ThemeElement.CARD_CONTROL_BACKGROUND);
        ThemeManager.applyTheme(postViewItemHolder.getLayoutReplyAmount(), ThemeElement.CARD_CONTROL_BACKGROUND);
        ThemeManager.applyTheme(postViewItemHolder.getLayoutRepostAmount(), ThemeElement.CARD_CONTROL_BACKGROUND);
        ThemeManager.applyTheme(postViewItemHolder.getLayoutAmount(), ThemeElement.CARD_CONTROL_BACKGROUND);
        ThemeManager.applyTheme(postViewItemHolder.getLayoutUserinfo(), ThemeElement.COMMON_SUB_BAR);
        ThemeManager.applyTheme(postViewItemHolder.getViewAmountDividerReply(), ThemeElement.COMMON_SEPARATOR);
        ThemeManager.applyTheme(postViewItemHolder.getViewAmountDividerRepost(), ThemeElement.COMMON_SEPARATOR);
        ThemeManager.applyTheme(postViewItemHolder.getLayoutSocialPostItemRoot(), ThemeElement.CARD_BACKGROUND);
    }

    /* renamed from: a */
    private void setupClickListeners5(PostViewItemHolder postViewItemHolder, final Post post) {
        postViewItemHolder.getTvRepostAmount().setText(post.getRepostCount() > 0 ? String.valueOf(post.getRepostCount()) : "转发");
        postViewItemHolder.getLayoutRepostAmount().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.e.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Preferences.getUserInfo() != null) {
                    PopupsUtils.handleActivity8((Activity) PostListAdapter.this.getContext(), post);
                    PostListAdapter.this.handlePost8(post);
                    return;
                }
                EntryUtils.launchLogin(true);
            }
        });
    }

    /* renamed from: a */
    private void setupClickListeners6(PostViewItemHolder postViewItemHolder, final LabeledTTPodUser labeledTTPodUser) {
        TextView getTextName = postViewItemHolder.getTextName();
        getTextName.setText(labeledTTPodUser.getNickName());
        UserAvatarView getImageAvatar = postViewItemHolder.getImageAvatar();
        getImageAvatar.setVFlagVisible(labeledTTPodUser.isVerified());
        ImageCacheUtils.displayImage(getImageAvatar, labeledTTPodUser.getAvatarUrl(), getImageAvatar.getWidth(), getImageAvatar.getHeight(), (int) R.drawable.img_avatar_default);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.e.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Preferences.getUserInfo() != null) {
                    PostListAdapter.this.openTargetFragment((TTPodUser) labeledTTPodUser);
                } else {
                    EntryUtils.launchLogin(false);
                }
            }
        };
        postViewItemHolder.getLayoutUserinfo().setOnClickListener(onClickListener);
        getTextName.setOnClickListener(onClickListener);
        getImageAvatar.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void handlePost(Post post) {
        if (!this.mediaItemList.isEmpty()) {
            this.name2 = OnlinePlayingGroupUtils.buildText5(post);
            OnlineMediaUtils.playOnlineMediaList(this.timeMs, this.mediaItemList, this.name2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean checkCondition(Post post) {
        return OnlinePlayingGroupUtils.checkCondition2(this.name2, post);
    }

    /* renamed from: a */
    private void setupClickListeners4(final PostViewItemHolder postViewItemHolder, final Post post, int i) {
        String songListName;
        int i2;
        boolean z = post.getType() < MusiccircleContentType.DJ.value();
        OnlineMediaItem mediaItem = post.getMediaItem();
        handleView2(postViewItemHolder.getIvPlaypause(), post, this.onlinePlayStatus);
        postViewItemHolder.getIvPlaypause().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.e.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!PostListAdapter.this.checkCondition(post)) {
                    PostListAdapter.this.timeMs = 0L;
                    PostListAdapter.this.onlinePlayStatus = OnlinePlayStatus.LOADING;
                    PostListAdapter.this.setData(post);
                    new PlayOnlineMediaTask(PostListAdapter.this.getContext(), postViewItemHolder.getIvPlaypause(), PostListAdapter.this, PostListAdapter.this.mediaItemList, PostListAdapter.this.onlinePlayStatus).handlePost2(post);
                } else {
                    PostListAdapter.this.mediaItemList = PostUtils.extractMediaItems(post);
                    PostListAdapter.this.handlePost(post);
                }
                PostListAdapter.this.handlePost7(post);
            }
        });
        TextView getTvPostTitle = postViewItemHolder.getTvPostTitle();
        if (z) {
            songListName = mediaItem != null ? mediaItem.getTitle() + " - " + mediaItem.getArtist() : "没有获取到信息";
        } else {
            songListName = post.getSongListName();
        }
        getTvPostTitle.setText(songListName);
        ImageView getIvPostType = postViewItemHolder.getIvPostType();
        if (z) {
            i2 = R.drawable.img_musiccircle_song;
        } else {
            i2 = post.getType() == MusiccircleContentType.DJ.value() ? R.drawable.img_musiccircle_radio : R.drawable.img_musiccircle_songlist;
        }
        getIvPostType.setImageResource(i2);
    }

    /* renamed from: a */
    private void handleView2(View view, Post post, OnlinePlayStatus onlinePlayStatus) {
        boolean z = false;
        if (checkCondition(post)) {
            if (onlinePlayStatus == OnlinePlayStatus.LOADING) {
                view.setEnabled(false);
                view.setSelected(true);
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.unlimited_rotate));
                return;
            }
            view.setEnabled(true);
            view.clearAnimation();
            if (onlinePlayStatus == OnlinePlayStatus.PLAYING || (getData() != null && onlinePlayStatus == OnlinePlayStatus.STOP)) {
                z = true;
            }
            view.setSelected(z);
            return;
        }
        view.setEnabled(true);
        view.clearAnimation();
        view.setSelected(false);
    }

    /* renamed from: b */
    private void executeIsFavoritePost(PostViewItemHolder postViewItemHolder, final Post post) {
        postViewItemHolder.getTextPickAmount().setText(post.getFavoriteCount() > 0 ? String.valueOf(post.getFavoriteCount()) : "收藏");
        final boolean booleanValue = ((Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_FAVORITE_POST, Long.valueOf(post.getId())), Boolean.class)).booleanValue();
        postViewItemHolder.getTextPickAmount().setCompoundDrawablesWithIntrinsicBounds(booleanValue ? R.drawable.img_musiccircle_favorite_mark_yes : R.drawable.img_musiccircle_favorite_mark_no, 0, 0, 0);
        postViewItemHolder.getLayoutPickAmount().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.e.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EnvironmentUtils.DeviceConfig.isConnected() && Preferences.getUserInfo() != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(post.getId()));
                    if (booleanValue) {
                        post.decreaseFavoriteCount();
                        CommandCenter.getInstance().execute(new Command(CommandID.REMOVE_FAVORITE_POSTS, arrayList, ""));
                    } else {
                        post.increaseFavoriteCount();
                        CommandCenter.getInstance().execute(new Command(CommandID.ADD_FAVORITE_POSTS, arrayList, ""));
                    }
                    PostListAdapter.this.handlePost6(post, booleanValue);
                    return;
                }
                EntryUtils.launchLogin(true);
            }
        });
    }

    /* renamed from: b */
    protected void handlePost9(Post post) {
    }

    /* renamed from: c */
    protected void handlePost8(Post post) {
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: d */
    public void setData(Post post) {
        super.setData(post);
    }

    /* renamed from: e */
    public void handlePost3(Post post) {
        for (Post post2 : getDataList()) {
            Post getOriginPost = PostUtils.getOriginPost(post2);
            if (getOriginPost.getId() == post.getId()) {
                getOriginPost.setCommentCount(post.getCommentCount());
                return;
            }
        }
    }

    /* renamed from: f */
    public void handlePost2(Post post) {
        for (Post post2 : getDataList()) {
            Post getOriginPost = PostUtils.getOriginPost(post2);
            if (getOriginPost.getId() == post.getId()) {
                getOriginPost.setRepostCount(post.getRepostCount());
                return;
            }
        }
    }
}
