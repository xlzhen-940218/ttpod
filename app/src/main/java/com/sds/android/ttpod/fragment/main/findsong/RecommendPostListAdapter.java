package com.sds.android.ttpod.fragment.main.findsong;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.cloudapi.ttpod.data.RecommendPost;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.BaseListAdapter;
import com.sds.android.ttpod.framework.modules.p124f.MusiccircleContentType;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.TimeUtils;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.fragment.main.findsong.c */
/* loaded from: classes.dex */
public abstract class RecommendPostListAdapter extends BaseListAdapter<RecommendPost> {
    /* renamed from: a */
    protected abstract void handleRecommendPost2(RecommendPost recommendPost, RecommendPostViewHolder recommendPostViewHolder, int i);

    public RecommendPostListAdapter(Context context) {
        super(context, new ArrayList());
    }

    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a */
    protected View getConvertView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.recommend_post_list_item, (ViewGroup) null, false);
        inflate.setTag(new RecommendPostViewHolder(inflate));
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.adapter.BaseListAdapter
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void buildDataUI(View view, RecommendPost recommendPost, int i) {
        RecommendPostViewHolder recommendPostViewHolder = (RecommendPostViewHolder) view.getTag();
        applyThemeStyle3(recommendPostViewHolder);
        recommendPostViewHolder.getTvAuthor().setText(recommendPost.getAuthor());
        handleRecommendPostViewHolder(recommendPostViewHolder, recommendPost.getListenCount());
        handleTextView2(recommendPostViewHolder.getTextTime(), recommendPost);
        handleTextView(recommendPostViewHolder.getTextTweet(), recommendPost.getReason());
        setupClickListeners(recommendPostViewHolder, recommendPost, i);
        handleRecommendPost(recommendPost, recommendPostViewHolder.getPic());
    }

    /* renamed from: a */
    private void handleRecommendPostViewHolder(RecommendPostViewHolder recommendPostViewHolder, String str) {
        if (!StringUtils.isEmpty(str)) {
            recommendPostViewHolder.getLayoutCount().setVisibility(View.VISIBLE);
            recommendPostViewHolder.getTvCount().setText(str);
            return;
        }
        recommendPostViewHolder.getLayoutCount().setVisibility(View.GONE);
    }

    /* renamed from: a */
    private void handleTextView2(TextView textView, RecommendPost recommendPost) {
        long time = recommendPost.getTime();
        textView.setText(time > 0 ? TimeUtils.formatRelativeTime(getContext(), time) : "");
    }

    /* renamed from: a */
    private void handleTextView(TextView textView, String str) {
        if (!StringUtils.isEmpty(str)) {
            textView.setVisibility(View.VISIBLE);
            textView.setText(str);
            return;
        }
        textView.setVisibility(View.GONE);
    }

    /* renamed from: a */
    private void handleRecommendPost(RecommendPost recommendPost, ImageView imageView) {
        if (!StringUtils.isEmpty(recommendPost.getPicUrl())) {
            ImageCacheUtils.displayImage(imageView, recommendPost.getPicUrl(), imageView.getWidth(), imageView.getHeight(), (int) R.drawable.img_musiccircle_post_pic_default);
        } else {
            imageView.setImageResource(R.drawable.img_musiccircle_post_pic_default);
        }
    }

    /* renamed from: a */
    public void applyThemeStyle3(RecommendPostViewHolder recommendPostViewHolder) {
        ThemeManager.applyTheme(recommendPostViewHolder.getLayoutContainer(), ThemeElement.CARD_BACKGROUND);
        ThemeManager.applyTheme(recommendPostViewHolder.getLayoutDiscoveryListItem(), ThemeElement.CARD_CONTROL_BACKGROUND);
        ThemeManager.applyTheme(recommendPostViewHolder.getTvTitle(), ThemeElement.CARD_TEXT);
        ThemeManager.applyTheme(recommendPostViewHolder.getTextTweet(), ThemeElement.CARD_SUB_TEXT);
    }

    /* renamed from: a */
    private void setupClickListeners(final RecommendPostViewHolder recommendPostViewHolder, final RecommendPost recommendPost, final int i) {
        String name;
        int type = recommendPost.getType();
        OnlineMediaItem mediaItem = recommendPost.getMediaItem();
        handleImageView(recommendPostViewHolder.getIvPlayPause(), recommendPost);
        recommendPostViewHolder.getIvPlayPause().setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecommendPostListAdapter.this.handleRecommendPost2(recommendPost, recommendPostViewHolder, i);
            }
        });
        if (type < MusiccircleContentType.DJ.value() && type > 0) {
            name = mediaItem != null ? mediaItem.getTitle() + " - " + mediaItem.getArtist() : "没有获取到信息";
        } else {
            name = recommendPost.getName();
        }
        recommendPostViewHolder.getTvTitle().setText(name);
    }

    /* renamed from: a */
    protected void handleImageView(ImageView imageView, RecommendPost recommendPost) {
    }
}
