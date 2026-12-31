package com.sds.android.ttpod.fragment.main.findsong;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.fragment.main.findsong.d */
/* loaded from: classes.dex */
public class RecommendPostViewHolder {

    /* renamed from: a */
    private TextView tvAuthor;

    /* renamed from: b */
    private TextView tvCount;

    /* renamed from: c */
    private View layoutCount;

    /* renamed from: d */
    private TextView tvTitle;

    /* renamed from: e */
    private TextView textTime;

    /* renamed from: f */
    private TextView textTweet;

    /* renamed from: g */
    private ImageView ivPlayPause;

    /* renamed from: h */
    private ImageView pic;

    /* renamed from: i */
    private View layoutDiscoveryListItem;

    /* renamed from: j */
    private View layoutContainer;

    public RecommendPostViewHolder(View view) {
        this.tvAuthor = (TextView) view.findViewById(R.id.tv_author);
        this.tvCount = (TextView) view.findViewById(R.id.tv_count);
        this.layoutCount = view.findViewById(R.id.layout_count);
        this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
        this.textTime = (TextView) view.findViewById(R.id.text_time);
        this.ivPlayPause = (ImageView) view.findViewById(R.id.iv_play_pause);
        this.textTweet = (TextView) view.findViewById(R.id.text_tweet);
        this.pic = (ImageView) view.findViewById(R.id.pic);
        this.layoutDiscoveryListItem = view.findViewById(R.id.layout_discovery_list_item);
        this.layoutContainer = view.findViewById(R.id.layout_container);
    }

    /* renamed from: a */
    public TextView getTvAuthor() {
        return this.tvAuthor;
    }

    /* renamed from: b */
    public TextView getTvCount() {
        return this.tvCount;
    }

    /* renamed from: c */
    public View getLayoutCount() {
        return this.layoutCount;
    }

    /* renamed from: d */
    public TextView getTvTitle() {
        return this.tvTitle;
    }

    /* renamed from: e */
    public TextView getTextTime() {
        return this.textTime;
    }

    /* renamed from: f */
    public TextView getTextTweet() {
        return this.textTweet;
    }

    /* renamed from: g */
    public ImageView getIvPlayPause() {
        return this.ivPlayPause;
    }

    /* renamed from: h */
    public ImageView getPic() {
        return this.pic;
    }

    /* renamed from: i */
    public View getLayoutContainer() {
        return this.layoutContainer;
    }

    /* renamed from: j */
    public View getLayoutDiscoveryListItem() {
        return this.layoutDiscoveryListItem;
    }
}
