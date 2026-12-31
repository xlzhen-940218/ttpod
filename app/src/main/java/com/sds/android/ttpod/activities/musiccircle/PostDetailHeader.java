package com.sds.android.ttpod.activities.musiccircle;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.p124f.PostUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.UserAvatarView;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.c */
/* loaded from: classes.dex */
public class PostDetailHeader {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private View view;

    /* renamed from: c */
    private ImageView postHeaderPlay;

    /* renamed from: d */
    private TextView postHeaderDownload;

    /* renamed from: e */
    private TextView postHeaderShare;

    /* renamed from: f */
    private IconTextView postHeadFavoriteIconText;

    /* renamed from: g */
    private IconTextView postHeadCommentIconText;

    /* renamed from: h */
    private IconTextView postHeadShareIconText;

    /* renamed from: i */
    private IconTextView postHeadDownloadIconText;

    /* renamed from: j */
    private TextView postHeaderFavorite;

    /* renamed from: k */
    private TextView postHeaderComment;

    /* renamed from: l */
    private TextView postHeaderUserName;

    /* renamed from: m */
    private TextView postHeaderTweet;

    /* renamed from: n */
    private IconTextView postHeaderRightArrow;

    /* renamed from: o */
    private UserAvatarView postHeaderUserAvatar;

    /* renamed from: p */
    private View postDetailHeaderOperations;

    /* renamed from: q */
    private View postHeaderBackground;

    /* renamed from: r */
    private RelativeLayout postHeaderUserClickBounds;

    /* renamed from: s */
    private RelativeLayout postHeaderTweetBounds;

    /* renamed from: t */
    private ImageView postHeaderPicture;

    /* renamed from: u */
    private boolean isEnabled;

    public PostDetailHeader(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (context == null) {
            throw new IllegalArgumentException("context and post must not be null");
        }
        this.context = context;
        this.view = layoutInflater.inflate(R.layout.musiccircle_post_detail_header, viewGroup, false);
        this.view.setEnabled(false);
        this.view.setOnClickListener(null);
        this.postHeaderPicture = (ImageView) this.view.findViewById(R.id.post_header_picture);
        this.postHeaderPlay = (ImageView) this.view.findViewById(R.id.post_header_play);
        this.postHeaderDownload = (TextView) this.view.findViewById(R.id.post_header_download);
        this.postHeaderShare = (TextView) this.view.findViewById(R.id.post_header_share);
        this.postHeadFavoriteIconText = (IconTextView) this.view.findViewById(R.id.post_head_favorite_icon_text);
        this.postHeadCommentIconText = (IconTextView) this.view.findViewById(R.id.post_head_comment_icon_text);
        this.postHeadShareIconText = (IconTextView) this.view.findViewById(R.id.post_head_share_icon_text);
        this.postHeadDownloadIconText = (IconTextView) this.view.findViewById(R.id.post_head_download_icon_text);
        this.postHeaderFavorite = (TextView) this.view.findViewById(R.id.post_header_favorite);
        this.postHeaderComment = (TextView) this.view.findViewById(R.id.post_header_comment);
        this.postHeaderUserName = (TextView) this.view.findViewById(R.id.post_header_user_name);
        this.postHeaderTweet = (TextView) this.view.findViewById(R.id.post_header_tweet);
        this.postHeaderRightArrow = (IconTextView) this.view.findViewById(R.id.post_header_right_arrow);
        this.postHeaderUserAvatar = (UserAvatarView) this.view.findViewById(R.id.post_header_user_avatar);
        this.postDetailHeaderOperations = this.view.findViewById(R.id.post_detail_header_operations);
        this.postHeaderBackground = this.view.findViewById(R.id.post_header_background);
        this.postHeaderUserClickBounds = (RelativeLayout) this.view.findViewById(R.id.post_header_user_click_bounds);
        this.postHeaderTweetBounds = (RelativeLayout) this.view.findViewById(R.id.post_header_tweet_bounds);
        bindViews();
    }

    public PostDetailHeader() {
    }

    /* renamed from: a */
    public void setupClickListeners(View.OnClickListener onClickListener) {
        this.postHeaderDownload.setOnClickListener(onClickListener);
        this.postHeaderFavorite.setOnClickListener(onClickListener);
        this.postHeaderShare.setOnClickListener(onClickListener);
        this.postHeaderComment.setOnClickListener(onClickListener);
        this.postHeaderPlay.setOnClickListener(onClickListener);
        this.postHeaderTweetBounds.setOnClickListener(onClickListener);
        this.postHeaderUserClickBounds.setOnClickListener(onClickListener);
    }

    /* renamed from: a */
    public void executeIsFavoritePost(Post post) {
        ImageCacheUtils.displayImage(this.postHeaderPicture, PostUtils.getPostCoverUrl(post), this.postHeaderPicture.getWidth(), this.postHeaderPicture.getHeight(), (int) R.drawable.img_musiccircle_post_pic_default);
        if (!StringUtils.isEmpty(post.getTweet())) {
            this.postHeaderTweet.setText(post.getTweet());
        }
        this.postHeaderUserName.setText(post.getUser().getNickName());
        if (post.getCommentCount() > 0) {
            this.postHeaderComment.setText(post.getCommentCount() + "");
        }
        ImageCacheUtils.displayImage(this.postHeaderUserAvatar, post.getUser().getAvatarUrl(), this.postHeaderUserAvatar.getWidth(), this.postHeaderUserAvatar.getHeight(), (int) R.drawable.img_avatar_default);
        updateContent(((Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_FAVORITE_POST, Long.valueOf(post.getId())), Boolean.class)).booleanValue(), post.getFavoriteCount());
    }

    /* renamed from: a */
    public void updateContent(boolean z, int i) {
        this.isEnabled = z;
        this.postHeadFavoriteIconText.setText(z ? R.string.icon_post_header_favorite_yes : R.string.icon_post_header_favorite_no);
        updateContent2(this.isEnabled);
        this.postHeaderFavorite.setText(i > 0 ? String.valueOf(i) : this.context.getResources().getString(R.string.favorite));
    }

    /* renamed from: a */
    public View getViewValue() {
        return this.view;
    }

    /* renamed from: b */
    public void bindViews() {
        ThemeManager.applyTheme(this.postHeaderUserName, ThemeElement.SONG_LIST_ITEM_TEXT);
        ThemeManager.applyTheme(this.postHeaderTweet, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
        ThemeManager.applyTheme(this.view.findViewById(R.id.post_header_info_divider), ThemeElement.COMMON_SEPARATOR);
        ThemeManager.applyTheme(this.view.findViewById(R.id.post_header_bottom_divider), ThemeElement.COMMON_SEPARATOR);
        ThemeManager.applyTheme(this.postDetailHeaderOperations, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
        ThemeManager.applyTheme(this.postHeaderBackground, ThemeElement.TILE_MASK);
        ThemeUtils.applyIconDrawableOrText(this.postHeaderRightArrow, ThemeElement.SONG_LIST_ITEM_SUB_TEXT, (int) R.string.icon_arrow_right, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
        applyThemeStyle();
    }

    /* renamed from: c */
    private void applyThemeStyle() {
        String str = ThemeElement.SONG_LIST_ITEM_TEXT;
        String str2 = ThemeElement.SONG_LIST_ITEM_SUB_TEXT;
        updateContent2(this.isEnabled);
        ThemeUtils.applyIconDrawableOrText(this.postHeadCommentIconText, str, (int) R.string.icon_post_header_comments, str);
        ThemeUtils.applyIconDrawableOrText(this.postHeadShareIconText, str, (int) R.string.icon_post_header_share, str);
        ThemeUtils.applyIconDrawableOrText(this.postHeadDownloadIconText, str, (int) R.string.icon_post_header_download, str);
        ThemeManager.applyTheme(this.postHeaderFavorite, str2);
        ThemeManager.applyTheme(this.postHeaderComment, str2);
        ThemeManager.applyTheme(this.postHeaderShare, str2);
        ThemeManager.applyTheme(this.postHeaderDownload, str2);
    }

    /* renamed from: a */
    private void updateContent2(boolean z) {
        if (z) {
            this.postHeadFavoriteIconText.setTextColor(Color.parseColor("#FF617C"));
        } else {
            ThemeUtils.applyIconDrawableOrText(this.postHeadFavoriteIconText, ThemeElement.SONG_LIST_ITEM_TEXT, (int) R.string.icon_post_header_favorite_no, ThemeElement.SONG_LIST_ITEM_TEXT);
        }
    }

    /* compiled from: PostDetailHeader.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.c$a */
    /* loaded from: classes.dex */
    public static class CustomPostDetailHeader extends PostDetailHeader {
        @Override // com.sds.android.ttpod.activities.musiccircle.PostDetailHeader
        /* renamed from: b */
        public void bindViews() {
        }
    }
}
