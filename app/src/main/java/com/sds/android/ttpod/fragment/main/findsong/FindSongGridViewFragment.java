package com.sds.android.ttpod.fragment.main.findsong;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.FindSongHotListData;
import com.sds.android.cloudapi.ttpod.data.RecommendData;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.ItemsAdapter;
import com.sds.android.ttpod.adapter.p071c.FindSongBaseAdapter;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.fragment.main.FindSongBaseViewFragment;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.FindSongConfig;
import com.sds.android.ttpod.widget.FoldableListLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes.dex */
public class FindSongGridViewFragment extends FindSongBaseViewFragment {
    private static final int FORWARD_TYPE_XIA_MI = 13;
    private int mDescTextLines = 1;
    protected ListItemAdapter16 mFindSongGridAdapter;
    private ViewGroup mFindSongGridViewContainer;

    /* JADX INFO: Access modifiers changed from: private */
    public int getDescTextLines() {
        return this.mDescTextLines;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescTextLines(int i) {
        this.mDescTextLines = i;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.mFindSongGridViewContainer == null) {
            this.mFindSongGridViewContainer = (ViewGroup) layoutInflater.inflate(R.layout.layout_null_linear_layout, (ViewGroup) null);
            addViewToContainer(createTitleBarView(layoutInflater), createGridView());
        }
        return this.mFindSongGridViewContainer;
    }

    private void addViewToContainer(View view, View view2) {
        int m7229a = DisplayUtils.dp2px(8);
        if (getModuleDataType().equals("song_list")) {
            this.mFindSongGridViewContainer.addView(view);
            this.mFindSongGridViewContainer.setPadding(m7229a, 0, m7229a, 0);
        } else {
            this.mFindSongGridViewContainer.setPadding(m7229a, m7229a, m7229a, 0);
        }
        this.mFindSongGridViewContainer.addView(view2);
    }

    private GridView createGridView() {
        GridView gridView = new GridView(getActivity());
        int getColumnCount = FindSongConfig.GridConfig.getColumnCount(getModuleData().getStyle());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, FindSongConfig.GridConfig.calculateGridHeight(getModuleData().getDataList().size(), getColumnCount, getModuleDataType(), getModuleData().getDataList()));
        gridView.setNumColumns(getColumnCount);
        gridView.setSelector(new ColorDrawable(0));
        gridView.setVerticalSpacing(DisplayUtils.dp2px(0));
        gridView.setHorizontalSpacing(DisplayUtils.dp2px(8));
        gridView.setStretchMode(2);
        gridView.setLayoutParams(layoutParams);
        gridView.setGravity(17);
        this.mFindSongGridAdapter = new ListItemAdapter16(getActivity(), getModuleData().getDataList(), getColumnCount);
        gridView.setAdapter((ListAdapter) this.mFindSongGridAdapter);
        return gridView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.FindSongGridViewFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter16 extends FindSongBaseAdapter {

        /* renamed from: b */
        private int stateValue42;

        /* renamed from: c */
        private final int stateValue43;

        public ListItemAdapter16(Context context, ArrayList<? extends RecommendData> arrayList, int i) {
            super(context, arrayList);
            this.stateValue43 = i;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            this.stateValue42 = -1;
            super.notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View inflate;
            if (FindSongGridViewFragment.this.getItemData(i).getForwardAction().getType() == 13) {
                inflate = getLayoutInflater().inflate(R.layout.find_song_grid_view_item, (ViewGroup) null);
            } else {
                inflate = getLayoutInflater().inflate(R.layout.fing_song_grid_view_normal_item, (ViewGroup) null);
            }
            if (!checkCondition29(i) || view == null) {
                bindViews11(i, inflate);
                bindViews12(i, inflate);
                updateContent48(i, inflate);
                bindViews9(i, inflate);
                bindViews10(i, inflate);
                ThemeManager.applyTheme(inflate.findViewById(R.id.id_grid_view_item_name), ThemeElement.SONG_LIST_ITEM_TEXT);
                return inflate;
            }
            return view;
        }

        /* renamed from: a */
        private void bindViews12(int i, View view) {
            if (FindSongGridViewFragment.this.isSongListItemInSongListModule(i)) {
                TextView textView = (TextView) view.findViewById(R.id.id_grid_view_item_author_name);
                textView.setText(((FindSongHotListData) FindSongGridViewFragment.this.getItemData(i)).getAuthor());
                float m7229a = DisplayUtils.dp2px(11) - (this.stateValue43 * 1.0f);
                textView.setTextSize(0, m7229a);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) m7229a, (int) m7229a);
                layoutParams.addRule(15);
                layoutParams.rightMargin = DisplayUtils.dp2px(3);
                layoutParams.leftMargin = DisplayUtils.dp2px(5);
                view.findViewById(R.id.id_author_icon).setLayoutParams(layoutParams);
                return;
            }
            view.findViewById(R.id.id_author_layout).setVisibility(View.GONE);
        }

        /* renamed from: b */
        private void bindViews11(int i, View view) {
            if (FindSongGridViewFragment.this.isSongListItemInSongListModule(i)) {
                TextView textView = (TextView) view.findViewById(R.id.id_grid_view_item_listen_count);
                textView.setText(String.valueOf(((FindSongHotListData) FindSongGridViewFragment.this.getItemData(i)).getListenCount()));
                float m7229a = DisplayUtils.dp2px(10) - (this.stateValue43 * 1.0f);
                textView.setTextSize(0, m7229a);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(((int) m7229a) + 1, ((int) m7229a) + 1);
                layoutParams.addRule(15);
                layoutParams.rightMargin = DisplayUtils.dp2px(3);
                view.findViewById(R.id.id_listen_count_icon).setLayoutParams(layoutParams);
                return;
            }
            view.findViewById(R.id.id_listen_count_layout).setVisibility(View.GONE);
        }

        /* renamed from: c */
        private void updateContent48(int i, View view) {
            int i2;
            TextView textView = (TextView) view.findViewById(R.id.id_grid_view_item_name);
            if (FindSongGridViewFragment.this.isInSongListModule()) {
                textView.setVisibility(View.VISIBLE);
                if (FindSongGridViewFragment.this.getItemData(i).getName() != null) {
                    textView.setText(FindSongGridViewFragment.this.getItemData(i).getName());
                } else {
                    textView.setText("");
                }
                textView.setTextSize(0, FindSongConfig.GridConfig.getTitleTextSize(this.stateValue43));
                if (FindSongGridViewFragment.this.getItemData(i).getName() != null) {
                    i2 = FindSongGridViewFragment.this.getItemData(i).getName().length() > FindSongConfig.GridConfig.getMaxTitleChars(this.stateValue43) ? 2 : 1;
                } else {
                    i2 = 1;
                }
                if ((i + 1) % this.stateValue43 == 0) {
                    FindSongGridViewFragment.this.setDescTextLines(Math.max(FindSongGridViewFragment.this.getDescTextLines(), i2));
                    i2 = FindSongGridViewFragment.this.getDescTextLines();
                    FindSongGridViewFragment.this.setDescTextLines(1);
                } else {
                    FindSongGridViewFragment.this.setDescTextLines(Math.max(FindSongGridViewFragment.this.getDescTextLines(), i2));
                }
                textView.getLayoutParams().height = i2 == 2 ? DisplayUtils.dp2px(48) : DisplayUtils.dp2px(30);
                textView.setMaxLines(i2);
                return;
            }
            textView.setVisibility(View.GONE);
        }

        /* renamed from: d */
        private void bindViews10(int i, View view) {
            view.findViewById(R.id.id_click_view).getBackground().setAlpha(50);
            view.findViewById(R.id.id_click_view).setOnClickListener(FindSongGridViewFragment.this.createItemOnClickListener(i));
        }

        /* renamed from: e */
        private void bindViews9(int i, View view) {
            if (FindSongGridViewFragment.this.getItemData(i).getForwardAction().getType() == 13) {
                FoldableListLayout foldableListLayout = (FoldableListLayout) view.findViewById(R.id.id_grid_view_image_layout);
                int getColumnWidth = FindSongConfig.GridConfig.getColumnWidth(this.stateValue43);
                ViewGroup.LayoutParams layoutParams = foldableListLayout.getLayoutParams();
                layoutParams.height = this.stateValue43 == 1 ? getColumnWidth / 2 : getColumnWidth;
                layoutParams.width = getColumnWidth;
                foldableListLayout.setLayoutParams(layoutParams);
                ArrayList arrayList = new ArrayList();
                arrayList.add(FindSongGridViewFragment.this.getItemData(i));
                Calendar calendar = Calendar.getInstance();
                if (Preferences.getLastOpenRecommendPageTime() != calendar.get(5)) {
                    arrayList.add(FindSongGridViewFragment.this.getItemData(i));
                    Preferences.setLastOpenRecommendPageTime(calendar.get(5));
                }
                foldableListLayout.setAdapter(new ListItemAdapter17(FindSongGridViewFragment.this.getActivity(), arrayList, this.stateValue43));
                return;
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.id_grid_view_no_fold_image);
            int m8276b2 = FindSongConfig.GridConfig.getColumnWidth(this.stateValue43);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.height = this.stateValue43 == 1 ? m8276b2 / 2 : m8276b2;
            layoutParams2.width = m8276b2;
            imageView.setLayoutParams(layoutParams2);
            ImageCacheUtils.displayImage(imageView, FindSongGridViewFragment.this.getItemData(i).getPicUrl(), m8276b2, this.stateValue43 == 1 ? m8276b2 / 2 : m8276b2, (int) R.drawable.img_music_default_icon);
        }

        /* renamed from: a */
        private boolean checkCondition29(int i) {
            if (i == 0) {
                this.stateValue42++;
            } else {
                this.stateValue42 = 0;
            }
            return this.stateValue42 > 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.FindSongGridViewFragment$b */
    /* loaded from: classes.dex */
    public class ListItemAdapter17 extends ItemsAdapter<RecommendData> {

        /* renamed from: b */
        private final int stateValue44;

        public ListItemAdapter17(Context context, List<RecommendData> list, int i) {
            super(context);
            setDataList(list);
            this.stateValue44 = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.sds.android.ttpod.fragment.main.findsong.FindSongGridViewFragment$b$a */
        /* loaded from: classes.dex */
        public class ViewHolder14 {

            /* renamed from: b */
            private ImageView idGridViewItemImage;

            /* renamed from: c */
            private TextView idWeekText;

            /* renamed from: d */
            private TextView idDayText;

            public ViewHolder14(View view) {
                this.idGridViewItemImage = (ImageView) view.findViewById(R.id.id_grid_view_item_image);
                this.idWeekText = (TextView) view.findViewById(R.id.id_week_text);
                this.idDayText = (TextView) view.findViewById(R.id.id_day_text);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.adapter.ItemsAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public View getConvertView(RecommendData recommendData, int i, ViewGroup viewGroup, LayoutInflater layoutInflater) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_find_song_gridview_image, viewGroup, false);
            inflate.setTag(new ViewHolder14(inflate));
            return inflate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.adapter.ItemsAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void buildDataUI(RecommendData recommendData, int i, View view) {
            handleRecommendData(recommendData, (ViewHolder14) view.getTag(), i);
        }

        /* renamed from: a */
        private void handleRecommendData(RecommendData recommendData, ViewHolder14 c1518a, int i) {
            int getColumnWidth = FindSongConfig.GridConfig.getColumnWidth(this.stateValue44);
            ViewGroup.LayoutParams layoutParams = c1518a.idGridViewItemImage.getLayoutParams();
            layoutParams.height = this.stateValue44 == 1 ? getColumnWidth / 2 : getColumnWidth;
            layoutParams.width = getColumnWidth;
            c1518a.idGridViewItemImage.setLayoutParams(layoutParams);
            ImageCacheUtils.displayImage(c1518a.idGridViewItemImage, recommendData.getPicUrl(), getColumnWidth, this.stateValue44 == 1 ? getColumnWidth / 2 : getColumnWidth, (int) R.drawable.img_music_default_icon);
            if (recommendData.getForwardAction().getType() == 13) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(5, (i + 1) - getDataList().size());
                c1518a.idDayText.setText("" + calendar.get(5));
                c1518a.idDayText.setVisibility(View.VISIBLE);
                c1518a.idWeekText.setText(FindSongConfig.GridConfig.WEEK_DAY_NAMES.get(calendar.get(7)));
                c1518a.idWeekText.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        if (isViewAccessAble() && this.mThemeReload) {
            setTitleBarTheme();
            this.mFindSongGridAdapter.notifyDataSetChanged();
            this.mThemeReload = false;
        }
    }
}
