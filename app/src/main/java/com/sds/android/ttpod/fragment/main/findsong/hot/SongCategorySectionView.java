package com.sds.android.ttpod.fragment.main.findsong.hot;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.sds.android.cloudapi.ttpod.result.OnlineMusicCategoryResult;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.FindSongGridSectionListAdapter;
import com.sds.android.ttpod.adapter.GridListAdapter;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.fragment.main.MusicLibraryFragment;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.SimpleSongView;

/* loaded from: classes.dex */
public class SongCategorySectionView extends SimpleSongView {
    public SongCategorySectionView(Context context) {
        this(context, null);
    }

    public SongCategorySectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SongCategorySectionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: a */
    public void initFindSongInnerSectionLayout(Context context) {
        super.initFindSongInnerSectionLayout(context);
        int m7229a = DisplayUtils.dp2px(8);
        this.findSongSectionGridView.setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = this.findSongSectionGridView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, m7229a, 0, 0);
        }
        this.findSongSectionGridView.setNumColumns(3);
        this.findSongSectionGridView.setChildMargin(m7229a);
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ThemeManager.applyTheme(this.findSongSectionTitle, ThemeElement.TILE_TEXT);
        ThemeManager.applyTheme(this.textChangeData, ThemeElement.TILE_TEXT);
        ThemeManager.applyTheme(this.layoutTitle, ThemeElement.TILE_MASK);
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: a */
    protected void bindViews6(View view, Object obj) {
        view.setOnClickListener(this.onClickListener10);
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: a */
    protected int computeValue22() {
        return R.string.music_library;
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: b */
    protected void applyThemeStyle7(View view, Object obj) {
        if (obj instanceof FindSongGridSectionListAdapter.ItemHolder) {
            FindSongGridSectionListAdapter.ItemHolder<OnlineMusicCategoryResult.CategoryData> c0963a = (FindSongGridSectionListAdapter.ItemHolder) obj;
            view.setTag(R.id.view_bind_data, c0963a);
            GridListAdapter.GridViewHolder c0966a = (GridListAdapter.GridViewHolder) view.getTag();
            c0966a.getName().setText(c0963a.getTextValue());
            c0966a.getNumber().setText(buildText6(c0963a));
            if (c0963a.getTextValue().equals(MusicLibraryFragment.CATEGORY_MV)) {
                c0966a.getNumber().setText(R.string.music_library_mv_title);
            }
            if (!ListViewUtils.setPlaceholderIfScrolling(c0966a.getImageView(), (int) R.drawable.img_music_default_icon)) {
                ThemeManager.applyTheme(c0966a.getMask(), ThemeElement.TILE_BACKGROUND);
                ThemeManager.applyTheme(c0966a.getName(), ThemeElement.TILE_TEXT);
                ThemeManager.applyTheme(c0966a.getNumber(), ThemeElement.TILE_SUB_TEXT);
            }
        }
    }

    @Override // com.sds.android.ttpod.widget.SimpleSongView
    /* renamed from: b */
    protected View getViewValue7() {
        View inflate = View.inflate(getContext(), R.layout.find_song_with_num_grid_list_view_item, null);
        inflate.setTag(new GridListAdapter.GridViewHolder(inflate));
        return inflate;
    }

    /* renamed from: a */
    protected String buildText6(FindSongGridSectionListAdapter.ItemHolder<OnlineMusicCategoryResult.CategoryData> c0963a) {
        int count = c0963a.getStateValue();
        if (count <= 0 || count > 100000) {
            return "";
        }
        return getContext().getString(R.string.count_of_channel, Integer.valueOf(count));
    }
}
