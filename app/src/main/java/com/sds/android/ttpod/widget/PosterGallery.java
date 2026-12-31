package com.sds.android.ttpod.widget;

import android.content.Context;
import androidx.core.view.ViewCompat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.sds.android.cloudapi.ttpod.data.RecommendData;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.FindSongConfig;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class PosterGallery extends RelativeLayout implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private ScrollableViewGroup layoutGallery;

    /* renamed from: b */
    private IconPageIndicator pageIndicator;

    /* renamed from: c */
    private ActionCallback18 actionCallback18;

    /* renamed from: d */
    private ArrayList<RecommendData> recommendDataList2;

    /* renamed from: com.sds.android.ttpod.widget.PosterGallery$a */
    /* loaded from: classes.dex */
    public interface ActionCallback18 {
        /* renamed from: a */
        View.OnClickListener getOnClickListener(int i);
    }

    public PosterGallery(Context context) {
        this(context, null);
    }

    public PosterGallery(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PosterGallery(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.actionCallback18 = null;
        LayoutInflater.from(context).inflate(R.layout.find_song_poser_gallery, (ViewGroup) this, true);
        this.layoutGallery = (ScrollableViewGroup) findViewById(R.id.layout_gallery);
        this.pageIndicator = (IconPageIndicator) findViewById(R.id.page_indicator);
        this.pageIndicator.setVisibility(View.VISIBLE);
        this.pageIndicator.updateContent2(R.drawable.img_page_indicator, R.drawable.img_page_indicator_selected);
        this.layoutGallery.setOnCurrentViewChangedListener(new ScrollableViewGroup.ActionCallback() { // from class: com.sds.android.ttpod.widget.PosterGallery.1
            @Override // com.sds.android.ttpod.widget.ScrollableViewGroup.InterfaceC2225a
            /* renamed from: a */
            public void handleView15(View view, int i2) {
                PosterGallery.this.pageIndicator.updateContent3(i2);
                if (PosterGallery.this.recommendDataList2 != null && i2 < PosterGallery.this.recommendDataList2.size()) {
                   // FindSongNewStatistic.m5229a(((RecommendData) PosterGallery.this.f7853d.get(i2)).getId(), i2 + 1);
                    //new SUserEvent("PAGE_CLICK", SAction.ACTION_POST_GALLERY_SCROLL.getValue(), SPage.PAGE_ONLINE_FIND_SONG.getValue()).append(BaseFragment.KEY_SONG_LIST_ID, Long.valueOf(((RecommendData) PosterGallery.this.f7853d.get(i2)).getId())).append("song_list_name", ((RecommendData) PosterGallery.this.f7853d.get(i2)).getName()).post();
                }
            }
        });
        ViewCompat.setLayerType(this, View.LAYER_TYPE_SOFTWARE, null);
    }

    /* renamed from: a */
    public void handleRecommendDataList(ArrayList<RecommendData> arrayList) {
        initLayoutNullRelativeLayout(arrayList, 1, 5);
    }

    /* renamed from: a */
    public void initLayoutNullRelativeLayout(ArrayList<RecommendData> arrayList, int i, int i2) {
        this.recommendDataList2 = arrayList;
        int size = arrayList.size();
        int min = Math.min(size % i == 0 ? size / i : (size / i) + 1, i2);
        this.pageIndicator.updateContent(min);
        this.layoutGallery.removeAllViews();
        for (int i3 = 0; i3 < min; i3++) {
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.layout_null_relative_layout, (ViewGroup) null);
            viewGroup.addView(getImageView(arrayList.get(i3), i3));
            if (arrayList.get(i3).getTag() >= 0 && arrayList.get(i3).getTag() <= 6) {
                viewGroup.addView(getImageView2(arrayList.get(i3)));
            }
            this.layoutGallery.addView(viewGroup);
        }
    }

    /* renamed from: a */
    private ImageView getImageView(RecommendData recommendData, int i) {
        RoundedImageView roundedImageView = new RoundedImageView(getContext(), 16.0f);
        roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        layoutParams.setMargins(DisplayUtils.dp2px(4), 0, DisplayUtils.dp2px(4), 0);
        roundedImageView.setLayoutParams(layoutParams);
        roundedImageView.setOnClickListener(this.actionCallback18.getOnClickListener(i));
        String picUrl = recommendData.getPicUrl();
        roundedImageView.setTag(R.id.view_bind_data, recommendData);
        int m7225c = DisplayUtils.getWidth();
        int m7225c2 = (int) (DisplayUtils.getWidth() * 0.469d);
        LogUtils.debug("PosterGallery", "poster url: " + picUrl + ", size: " + m7225c + "*" + m7225c2);
        ImageCacheUtils.displayImage(roundedImageView, picUrl, m7225c, m7225c2, (int) R.drawable.img_background_publish_poster_gallery);
        return roundedImageView;
    }

    /* renamed from: a */
    private ImageView getImageView2(RecommendData recommendData) {
        ImageView imageView = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(DisplayUtils.dp2px(73), DisplayUtils.dp2px(28));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, 0, DisplayUtils.dp2px(12));
        imageView.setLayoutParams(layoutParams);
        try {
            imageView.setBackgroundResource(FindSongConfig.TagDrawableConfig.getTagDrawableResId(recommendData.getTag()));
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
        }
        return imageView;
    }

    public void setEnableAutoScroll(boolean z) {
        if (this.layoutGallery != null) {
            this.layoutGallery.setEnableAutoScroll(z);
        }
    }

    public void setPosterCallback(ActionCallback18 interfaceC2222a) {
        this.actionCallback18 = interfaceC2222a;
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
    }
}
