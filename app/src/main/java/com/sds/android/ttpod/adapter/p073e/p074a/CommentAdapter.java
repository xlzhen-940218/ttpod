package com.sds.android.ttpod.adapter.p073e.p074a;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.Comment;
import com.sds.android.cloudapi.ttpod.data.Notice;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.SubPostDetailFragment;
import com.sds.android.ttpod.activities.musiccircle.message.LookNoticeListener;
import com.sds.android.ttpod.activities.musiccircle.message.MessageClickableSpan;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.component.emoticons.EmoticonConversionUtil;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;
import com.sds.android.ttpod.framework.modules.p124f.MusiccircleContentType;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.TextViewFixTouchConsume;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.a.a */
/* loaded from: classes.dex */
public class CommentAdapter extends BaseListAdapter<Notice> {

    /* renamed from: a */
    private WrapUserPostListFragment.ActionCallback43 interfaceC1704a;

    /* renamed from: e */
    private SubPostDetailFragment.ActionCallback30 interfaceC0795a;

    /* renamed from: a */
    public void setInterfaceC1704a(WrapUserPostListFragment.ActionCallback43 interfaceC1704a) {
        this.interfaceC1704a = interfaceC1704a;
    }

    /* renamed from: a */
    public void setInterfaceC0795a(SubPostDetailFragment.ActionCallback30 interfaceC0795a) {
        this.interfaceC0795a = interfaceC0795a;
    }

    public CommentAdapter(Context context, List<Notice> list) {
        super(context, list);
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_message_comment_item, (ViewGroup) null, false);
        inflate.setTag(new ViewHolder(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void buildDataUI(View view, Notice notice, int i) {
        String songListName;
        String str;
        String str2;
        ViewHolder c0972a = (ViewHolder) view.getTag();
        Comment comment = notice.getComment();
        if (comment != null) {
            final TTPodUser user = comment.getUser();
            if (user != null) {
                ImageCacheUtils.displayImage(c0972a.imageAvatar, user.getAvatarUrl(), c0972a.imageAvatar.getWidth(), c0972a.imageAvatar.getHeight(), (int) R.drawable.img_avatar_default);
                c0972a.tvUserName.setText(user.getNickName());
            }
            c0972a.tvTime.setText(TimeUtils.formatRelativeTime(getContext(), comment.getCreateTimeInSecond()));
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.a.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (user != null) {
                        CommentAdapter.this.interfaceC1704a.openTargetFragment2(user);
                    }
                }
            };
            c0972a.imageAvatar.setOnClickListener(onClickListener);
            c0972a.tvUserName.setOnClickListener(onClickListener);
        }
        Comment originComment = notice.getOriginComment();
        EmoticonConversionUtil getEmoticonConversionUtil = EmoticonConversionUtil.getEmoticonConversionUtil();
        String tweet = (comment == null || comment.getUser() == null) ? null : comment.getTweet();
        if (!StringUtils.isEmpty(tweet)) {
            CharSequence getSpannableString = getEmoticonConversionUtil.getSpannableString(getContext(), tweet);
            if (getSpannableString == null) {
                getSpannableString = "";
            }
            c0972a.tvTweet.setText(getSpannableString);
            c0972a.tvTweet.setTextColor(getContext().getResources().getColor(R.color.post_text_tweet));
        } else {
            c0972a.tvTweet.setText("抱歉，评论已被删除");
            c0972a.tvTweet.setTextColor(getContext().getResources().getColor(R.color.post_text_title));
        }
        Post originPost = notice.getOriginPost();
        if (originPost != null) {
            String str3 = "";
            if (originPost.getType() < MusiccircleContentType.DJ.value()) {
                OnlineMediaItem mediaItem = originPost.getMediaItem();
                if (mediaItem != null) {
                    str3 = mediaItem.getTitle();
                }
                songListName = str3;
            } else {
                songListName = originPost.getSongListName();
            }
            if (originComment == null) {
                str = "评论了 ";
                str2 = "评论了 " + songListName;
            } else {
                str = "在 ";
                str2 = "在 " + songListName + " 回复了我的评论: " + originComment.getTweet();
            }
            SpannableString spannableString = new SpannableString(str2);
            int length = str.length();
            spannableString.setSpan(new MessageClickableSpan(notice, originPost, new LookNoticeListener() { // from class: com.sds.android.ttpod.adapter.e.a.a.2
                @Override // com.sds.android.ttpod.activities.musiccircle.message.LookNoticeListener
                /* renamed from: a */
                public void handleNotice(Notice notice2, Post post) {
                    CommentAdapter.this.interfaceC0795a.openTargetFragment4(post);
                }
            }), length, songListName.length() + length, 33);
            c0972a.tvContent.setText(getEmoticonConversionUtil.getSpannableString(getContext(), spannableString));
            c0972a.tvContent.setMovementMethod(TextViewFixTouchConsume.CustomLinkMovementMethod.getCustomLinkMovementMethod());
            return;
        }
        c0972a.tvContent.setText((CharSequence) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.a$a */
    /* loaded from: classes.dex */
    public class ViewHolder {

        /* renamed from: b */
        private ImageView imageAvatar;

        /* renamed from: c */
        private TextView tvTime;

        /* renamed from: d */
        private TextView tvUserName;

        /* renamed from: e */
        private TextView tvTweet;

        /* renamed from: f */
        private TextViewFixTouchConsume tvContent;

        public ViewHolder(View view) {
            View findViewById = view.findViewById(R.id.layout_avatar);
            findViewById.findViewById(R.id.iv_flag).setVisibility(View.GONE);
            this.imageAvatar = (ImageView) findViewById.findViewById(R.id.image_avatar);
            this.tvTime = (TextView) view.findViewById(R.id.tv_time);
            this.tvUserName = (TextView) view.findViewById(R.id.tv_user_name);
            this.tvTweet = (TextView) view.findViewById(R.id.tv_tweet);
            this.tvContent = (TextViewFixTouchConsume) view.findViewById(R.id.tv_content);
        }
    }
}
