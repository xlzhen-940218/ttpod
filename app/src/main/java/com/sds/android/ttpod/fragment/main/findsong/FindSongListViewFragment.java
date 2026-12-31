package com.sds.android.ttpod.fragment.main.findsong;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.RecommendData;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p071c.FindSongBaseAdapter;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.fragment.main.FindSongBaseViewFragment;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.utils.FindSongConfig;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.util.List;

/* loaded from: classes.dex */
public class FindSongListViewFragment extends FindSongBaseViewFragment implements ThemeManager.OnThemeLoadedListener {
    private ListItemAdapter18 mFindSongListAdapter;
    private ViewGroup mFindSongListViewContainer;
    private ListView mListView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.mFindSongListViewContainer == null) {
            int m7229a = DisplayUtils.dp2px(8);
            this.mFindSongListViewContainer = (ViewGroup) layoutInflater.inflate(R.layout.find_song_title_bar, (ViewGroup) null);
            this.mFindSongListViewContainer.removeAllViews();
            this.mFindSongListViewContainer.setPadding(m7229a, 0, m7229a, m7229a);
            this.mFindSongListViewContainer.addView(createTitleBarView(layoutInflater));
            this.mFindSongListViewContainer.addView(createListView());
        }
        return this.mFindSongListViewContainer;
    }

    private ListView createListView() {
        this.mListView = new ListView(getActivity());
        this.mListView.addHeaderView(new View(getActivity()));
        this.mListView.setLayoutParams(new LinearLayout.LayoutParams(-1, FindSongConfig.ListConfig.calculateListHeight(getModuleData().getDataList().size())));
        this.mListView.setDivider(new ColorDrawable(0));
        this.mListView.setDividerHeight(DisplayUtils.dp2px(1));
        this.mListView.setHeaderDividersEnabled(false);
        this.mListView.setFooterDividersEnabled(false);
        this.mListView.setFadingEdgeLength(0);
        this.mFindSongListAdapter = new ListItemAdapter18(getActivity(), getModuleData().getDataList());
        this.mListView.setAdapter((ListAdapter) this.mFindSongListAdapter);
        return this.mListView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.FindSongListViewFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter18 extends FindSongBaseAdapter {
        public ListItemAdapter18(Context context, List<? extends RecommendData> list) {
            super(context, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.sds.android.ttpod.fragment.main.findsong.FindSongListViewFragment$a$a */
        /* loaded from: classes.dex */
        public class ViewHolder15 {

            /* renamed from: b */
            private ImageView idListViewItemImage;

            /* renamed from: c */
            private TextView idListViewItemName;

            /* renamed from: d */
            private TextView idListViewItemDesc;

            /* renamed from: e */
            private View idClickView;

            /* renamed from: f */
            private View view15;

            /* renamed from: g */
            private IconTextView idImgArrow;

            public ViewHolder15(View view) {
                this.idListViewItemImage = (ImageView) view.findViewById(R.id.id_list_view_item_image);
                this.idListViewItemName = (TextView) view.findViewById(R.id.id_list_view_item_name);
                this.idListViewItemDesc = (TextView) view.findViewById(R.id.id_list_view_item_desc);
                this.idClickView = view.findViewById(R.id.id_click_view);
                this.view15 = view;
                this.idImgArrow = (IconTextView) view.findViewById(R.id.id_img_arrow);
            }
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = getLayoutInflater().inflate(R.layout.find_song_list_view_item, (ViewGroup) null);
                view.setTag(new ViewHolder15(view));
            }
            setupClickListeners5((ViewHolder15) view.getTag(), i);
            applyThemeStyle16((ViewHolder15) view.getTag());
            return view;
        }

        /* renamed from: a */
        private void setupClickListeners5(ViewHolder15 c1520a, int i) {
            int m7229a = DisplayUtils.dp2px(75);
            ImageCacheUtils.displayImage(c1520a.idListViewItemImage, FindSongListViewFragment.this.getItemData(i).getPicUrl(), m7229a, m7229a, (int) R.drawable.img_music_default_icon);
            c1520a.idListViewItemName.setText(FindSongListViewFragment.this.getItemData(i).getName());
            c1520a.idListViewItemDesc.setText(FindSongListViewFragment.this.getItemData(i).getDesc());
            c1520a.view15.setOnClickListener(FindSongListViewFragment.this.createItemOnClickListener(i));
        }

        /* renamed from: a */
        private void applyThemeStyle16(ViewHolder15 c1520a) {
            ThemeManager.applyTheme(c1520a.idListViewItemDesc, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            ThemeManager.applyTheme(c1520a.idListViewItemName, ThemeElement.SONG_LIST_ITEM_TEXT);
            ThemeManager.applyTheme(c1520a.idClickView, ThemeElement.TILE_BACKGROUND);
            ThemeManager.applyTheme(c1520a.view15, ThemeElement.TILE_BACKGROUND);
            ThemeUtils.applyIconTextColor(c1520a.idImgArrow, ThemeElement.TILE_SUB_TEXT);
            applyThemeStyle15();
        }

        /* renamed from: b */
        private void applyThemeStyle15() {
            if (SDKVersionUtils.sdkThan11()) {
                FindSongListViewFragment.this.mListView.setDivider(getInsetDrawable(ThemeManager.getDrawable(ThemeElement.COMMON_SEPARATOR), DisplayUtils.dp2px(85), 0));
                FindSongListViewFragment.this.mListView.setDividerHeight(1);
                FindSongListViewFragment.this.mListView.setHeaderDividersEnabled(true);
                FindSongListViewFragment.this.mListView.setFooterDividersEnabled(true);
            }
        }

        /* renamed from: a */
        private InsetDrawable getInsetDrawable(Drawable drawable, int i, int i2) {
            if (drawable != null) {
                return new InsetDrawable(drawable, i, 0, i2, 0);
            }
            return null;
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        if (isViewAccessAble() && this.mThemeReload) {
            setTitleBarTheme();
            this.mFindSongListAdapter.notifyDataSetChanged();
            this.mThemeReload = false;
        }
    }
}
