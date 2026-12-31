package com.sds.android.ttpod.adapter.p073e.p074a;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.LabeledTTPodUser;
import com.sds.android.cloudapi.ttpod.data.Notice;
import com.sds.android.cloudapi.ttpod.data.Post;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.SubPostDetailFragment;
import com.sds.android.ttpod.activities.musiccircle.message.LookNoticeListener;
import com.sds.android.ttpod.activities.musiccircle.message.MessageClickableSpan;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.fragment.musiccircle.WrapUserPostListFragment;
import com.sds.android.ttpod.framework.modules.p124f.MusiccircleContentType;
import com.sds.android.ttpod.framework.modules.p124f.PostUtils;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import com.sds.android.ttpod.widget.TextViewFixTouchConsume;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.e.a.c */
/* loaded from: classes.dex */
public class NoticeAdapter extends BaseListAdapter<Notice> {

    /* renamed from: a */
    private SubPostDetailFragment.ActionCallback30 interfaceC0795a2;

    /* renamed from: e */
    private WrapUserPostListFragment.ActionCallback43 interfaceC1704a2;

    /* renamed from: a */
    public void setInterfaceC0795a2(SubPostDetailFragment.ActionCallback30 interfaceC0795a) {
        this.interfaceC0795a2 = interfaceC0795a;
    }

    /* renamed from: a */
    public void setInterfaceC1704a2(WrapUserPostListFragment.ActionCallback43 interfaceC1704a) {
        this.interfaceC1704a2 = interfaceC1704a;
    }

    public NoticeAdapter(Context context, List<Notice> list) {
        super(context, list);
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_notice_repost_item, (ViewGroup) null, false);
        inflate.setTag(new ViewHolder3(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void buildDataUI(View view, Notice notice, int i) {
        String songListName;
        ViewHolder3 c0977a = (ViewHolder3) view.getTag();
        c0977a.ivFlag.setVisibility(notice.getReadStatus() ? View.GONE : View.VISIBLE);
        c0977a.tvTime2.setText(TimeUtils.formatRelativeTime(getContext(), notice.getTimeStamp()));
        Post post = notice.getPost();
        if (post != null) {
            final LabeledTTPodUser user = post.getUser();
            ImageCacheUtils.displayImage(c0977a.imageAvatar3, user.getAvatarUrl(), c0977a.imageAvatar3.getWidth(), c0977a.imageAvatar3.getHeight(), (int) R.drawable.img_avatar_default);
            c0977a.tvUserName2.setCompoundDrawablesWithIntrinsicBounds(user.isVerified() ? R.drawable.img_user_v : 0, 0, 0, 0);
            c0977a.tvUserName2.setText(user.getNickName());
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.adapter.e.a.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    NoticeAdapter.this.interfaceC1704a2.openTargetFragment2(user);
                }
            };
            c0977a.tvUserName2.setOnClickListener(onClickListener);
            c0977a.imageAvatar3.setOnClickListener(onClickListener);
        }
        String str = "";
        Post getOriginPost = PostUtils.getOriginPost(notice.getOriginPost());
        if (getOriginPost != null) {
            if (getOriginPost.getType() < MusiccircleContentType.DJ.value()) {
                songListName = getOriginPost.getMediaItem().getTitle();
            } else {
                songListName = getOriginPost.getSongListName();
            }
            int length = "分享了你的 ".length();
            SpannableString spannableString = new SpannableString("分享了你的 " + songListName);
            spannableString.setSpan(new MessageClickableSpan(notice, getOriginPost, new LookNoticeListener() { // from class: com.sds.android.ttpod.adapter.e.a.c.2
                @Override // com.sds.android.ttpod.activities.musiccircle.message.LookNoticeListener
                /* renamed from: a */
                public void handleNotice(Notice notice2, Post post2) {
                    NoticeAdapter.this.interfaceC0795a2.openTargetFragment4(post2);
                }
            }), length, songListName.length() + length, 33);
            str = spannableString.toString();
        }
        c0977a.tvTweet2.setText(str);
        c0977a.tvTweet2.setMovementMethod(TextViewFixTouchConsume.CustomLinkMovementMethod.getCustomLinkMovementMethod());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NoticeAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.e.a.c$a */
    /* loaded from: classes.dex */
    public class ViewHolder3 {

        /* renamed from: b */
        private ImageView imageAvatar3;

        /* renamed from: c */
        private View ivFlag;

        /* renamed from: d */
        private TextView tvTime2;

        /* renamed from: e */
        private TextView tvUserName2;

        /* renamed from: f */
        private TextViewFixTouchConsume tvTweet2;

        public ViewHolder3(View view) {
            this.imageAvatar3 = (ImageView) view.findViewById(R.id.image_avatar);
            this.ivFlag = view.findViewById(R.id.iv_flag);
            this.tvTime2 = (TextView) view.findViewById(R.id.tv_time);
            this.tvUserName2 = (TextView) view.findViewById(R.id.tv_user_name);
            this.tvTweet2 = (TextViewFixTouchConsume) view.findViewById(R.id.tv_tweet);
        }
    }
}
