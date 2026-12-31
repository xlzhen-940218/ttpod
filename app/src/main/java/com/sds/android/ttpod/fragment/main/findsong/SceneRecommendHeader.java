package com.sds.android.ttpod.fragment.main.findsong;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.result.OnlineMusicSubCategoryResult;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.RoundedImageView;

/* renamed from: com.sds.android.ttpod.fragment.main.findsong.e */
/* loaded from: classes.dex */
public class SceneRecommendHeader {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private View view;

    /* renamed from: c */
    private RoundedImageView imageviewHeader;

    /* renamed from: d */
    private ImageView imageviewHeaderPlay;

    /* renamed from: e */
    private TextView textviewHeaderDetail;

    /* renamed from: f */
    private IconTextView imageviewNextPage;

    /* renamed from: g */
    private IconTextView imageviewDownloadAll;

    /* renamed from: h */
    private IconTextView icontextArrowRight;

    /* renamed from: i */
    private TextView textNextPage;

    /* renamed from: j */
    private TextView textDownloadAll;

    /* renamed from: k */
    private View layoutDetailContent;

    /* renamed from: l */
    private View layoutSongCategoryOperation;

    public SceneRecommendHeader(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null, SongCategoryDetailHeader create fail");
        }
        this.context = context;
        this.view = layoutInflater.inflate(R.layout.song_category_detail_header, viewGroup, false);
        this.imageviewHeader = (RoundedImageView) this.view.findViewById(R.id.imageview_header);
        this.imageviewHeaderPlay = (ImageView) this.view.findViewById(R.id.imageview_header_play);
        this.textviewHeaderDetail = (TextView) this.view.findViewById(R.id.textview_header_detail);
        this.textNextPage = (TextView) this.view.findViewById(R.id.text_next_page);
        this.textDownloadAll = (TextView) this.view.findViewById(R.id.text_download_all);
        this.imageviewNextPage = (IconTextView) this.view.findViewById(R.id.imageview_next_page);
        this.imageviewDownloadAll = (IconTextView) this.view.findViewById(R.id.imageview_download_all);
        this.icontextArrowRight = (IconTextView) this.view.findViewById(R.id.icontext_arrow_right);
        this.layoutDetailContent = this.view.findViewById(R.id.layout_detail_content);
        this.layoutSongCategoryOperation = this.view.findViewById(R.id.layout_song_category_operation);
        applyThemeStyle();
    }

    /* renamed from: a */
    public View getViewValue() {
        return this.view;
    }

    /* renamed from: b */
    public void performAction2() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this.context, R.anim.rotate);
        loadAnimation.setFillEnabled(true);
        loadAnimation.setFillAfter(true);
        this.imageviewNextPage.startAnimation(loadAnimation);
    }

    /* renamed from: a */
    public void handleSubCategoryData(OnlineMusicSubCategoryResult.SubCategoryData subCategoryData) {
        if (subCategoryData != null) {
            updateContent(subCategoryData.getDetail(), subCategoryData.getLargePicUrl());
        }
    }

    /* renamed from: a */
    public void updateContent(String str, String str2) {
        if (StringUtils.isEmpty(str)) {
            str = this.context.getString(R.string.post_detail_header_tweet_default);
        }
        updateContent2(str);
        int dimension = (int) this.context.getResources().getDimension(R.dimen.song_category_detail_image_size);
        ImageCacheUtils.displayImage(this.imageviewHeader, str2, dimension, dimension, (int) R.drawable.img_background_song_publish);
    }

    /* renamed from: c */
    public void performAction() {
        this.imageviewNextPage.clearAnimation();
    }

    /* renamed from: a */
    public void setupClickListeners(View.OnClickListener onClickListener) {
        this.imageviewHeaderPlay.setOnClickListener(onClickListener);
        this.textNextPage.setOnClickListener(onClickListener);
        this.textDownloadAll.setOnClickListener(onClickListener);
        this.textviewHeaderDetail.setOnClickListener(onClickListener);
    }

    /* renamed from: a */
    public void updateContent2(CharSequence charSequence) {
        this.textviewHeaderDetail.setText(charSequence);
    }

    /* renamed from: d */
    public void applyThemeStyle() {
        ThemeManager.applyTheme(this.layoutDetailContent, ThemeElement.TILE_MASK);
        ThemeManager.applyTheme(this.layoutSongCategoryOperation, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
        ThemeManager.applyTheme(this.textviewHeaderDetail, ThemeElement.COMMON_TITLE_TEXT);
        ThemeManager.applyTheme(this.view.findViewById(R.id.scene_recommend_divider), ThemeElement.COMMON_SEPARATOR);
        String str = ThemeElement.SONG_LIST_ITEM_TEXT;
        String str2 = ThemeElement.SONG_LIST_ITEM_SUB_TEXT;
        ThemeUtils.applyIconDrawableOrText(this.imageviewNextPage, str, (int) R.string.icon_next_page, str);
        ThemeUtils.applyIconDrawableOrText(this.imageviewDownloadAll, str, (int) R.string.icon_post_header_download, str);
        ThemeUtils.applyIconDrawableOrText(this.icontextArrowRight, str2, (int) R.string.icon_arrow_right, str2);
        ThemeManager.applyTheme(this.textNextPage, str2);
        ThemeManager.applyTheme(this.textDownloadAll, str2);
    }
}
