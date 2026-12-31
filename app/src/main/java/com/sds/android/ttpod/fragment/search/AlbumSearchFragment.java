package com.sds.android.ttpod.fragment.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.AlbumItem;
import com.sds.android.cloudapi.ttpod.data.VIPPolicy;
import com.sds.android.cloudapi.ttpod.result.AlbumItemsResult;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.fragment.main.SearchResultFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.Pager;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AlbumSearchFragment extends BaseSearchFragment {
    private static final String TAG = "AlbumSearchFragment";
    protected List<AlbumItem> mAlbumItemList = new ArrayList();

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected void search(String str, int i, int i2) {
        this.mWord = str;
        LogUtils.debug(TAG, "search album, word: " + str + ",page: " + i + ",pageSize: " + i2 + ",mUserInput: " + this.mUserInput);
        CommandCenter.getInstance().execute(new Command(CommandID.START_SEARCH_ALBUM, str, Integer.valueOf(i), Integer.valueOf(i2), this.mUserInput));
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    public View createEmptyView(LayoutInflater layoutInflater) {
        View createEmptyView = super.createEmptyView(layoutInflater);
        ((TextView) createEmptyView.findViewById(R.id.textview_load_failed)).setText(R.string.album_search_nodata);
        ((IconTextView) createEmptyView.findViewById(R.id.icon_no_data)).setText(R.string.icon_search_result_no_album);
        return createEmptyView;
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected BaseAdapter getAdapter() {
        return new ListItemAdapter29();
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected int getSize() {
        return this.mAlbumItemList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_SEARCH_ALBUM_FINISHED, ReflectUtils.loadMethod(getClass(), "updateSearchAlbum", AlbumItemsResult.class));
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected void showLastPageFooterText() {
        this.mFooterView.updateContent(getString(R.string.count_of_album, Integer.valueOf(this.mAlbumItemList.size())));
        this.mFooterView.setOnClickListener(null);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mStateView = null;
    }

    public void updateSearchAlbum(AlbumItemsResult albumItemsResult) {
        if (isAdded()) {
            int code = albumItemsResult.getCode();
            if (code == 1) {
                if (albumItemsResult.getDataList().size() == 0) {
                    this.mStateView.setState(StateView.ResultStatus.NO_DATA);
                } else {
                    int allPage = albumItemsResult.getAllPage();
                    this.mPager.setTotalPages(allPage);
                    if (this.mPager.getCurrentPage() > 1) {
                        this.mAlbumItemList.addAll(albumItemsResult.getDataList());
                        this.mAdapter.notifyDataSetChanged();
                        this.mFooterView.performAction2();
                    } else {
                        this.mAlbumItemList = albumItemsResult.getDataList();
                        if (allPage == 1) {
                            showLastPageFooterText();
                        }
                        this.mListView.setAdapter((ListAdapter) this.mAdapter);
                    }
                    this.mStateView.setState(StateView.ResultStatus.SUCCESS);
                }
                this.mIsErrorNotFirstPage = false;
            } else {
                onLoadNextPageError();
            }
            this.mIsLoading = false;
            statisticAlbum(code);
            if (this.mOnDataCountChangeListener != null && !this.mIsErrorNotFirstPage) {
                this.mOnDataCountChangeListener.updateContent50(albumItemsResult.getCount());
            }
        }
    }

    protected void statisticAlbum(int i) {
        //SearchStatistic.m4947a(Integer.valueOf(i));
    }

    public void searchAlbum(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.mPager = new Pager();
            this.mPager.setTotalPages(VIPPolicy.Entry.MAX_LIMIT);
            this.mStateView.setState(StateView.ResultStatus.LOADING);
            search(str, 1, 10);
        }
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected void performOnItemClick(int i) {
        AlbumDetailFragment albumDetailFragment = new AlbumDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(SearchResultFragment.KEY_SEARCH_WORD, this.mAlbumItemList.get(i));
        albumDetailFragment.setArguments(bundle);
        launchFragment(albumDetailFragment);
        //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_SEARCH_ALBUM_ITEM.getValue(), SPage.PAGE_SEARCH_ALBUM.getValue(), SPage.PAGE_SEARCH_ALBUM_DETAIL.getValue()).append("title", this.mAlbumItemList.get(i).getName()).append("song_album_id", Long.valueOf(this.mAlbumItemList.get(i).getId())).append("keyword", this.mWord).append("position", Integer.valueOf(i + 1)).post();
    }

    /* renamed from: com.sds.android.ttpod.fragment.search.AlbumSearchFragment$a */
    /* loaded from: classes.dex */
    private class ListItemAdapter29 extends BaseAdapter {
        private ListItemAdapter29() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (AlbumSearchFragment.this.mAlbumItemList == null) {
                return 0;
            }
            return AlbumSearchFragment.this.mAlbumItemList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = View.inflate(AlbumSearchFragment.this.getActivity(), R.layout.album_list_item, null);
                view.setTag(new ViewHolder23(view));
            }
            ViewHolder23 c1715b = (ViewHolder23) view.getTag();
            AlbumItem albumItem = AlbumSearchFragment.this.mAlbumItemList.get(i);
            ImageCacheUtils.displayImage(c1715b.imageAlbumCover, albumItem.getPic200(), DisplayUtils.dp2px(50), DisplayUtils.dp2px(50), (int) R.drawable.img_album_list_item_cover_default);
            c1715b.titleView3.setText(albumItem.getName());
            c1715b.subtitleView3.setText(albumItem.getSingerName() + " " + albumItem.getPublishTime());
            ThemeManager.applyTheme(c1715b.titleView3, ThemeElement.SONG_LIST_ITEM_TEXT);
            ThemeManager.applyTheme(c1715b.subtitleView3, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
            ThemeManager.applyTheme(view, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
            return view;
        }
    }

    /* renamed from: com.sds.android.ttpod.fragment.search.AlbumSearchFragment$b */
    /* loaded from: classes.dex */
    private class ViewHolder23 {

        /* renamed from: b */
        private ImageView imageAlbumCover;

        /* renamed from: c */
        private TextView titleView3;

        /* renamed from: d */
        private TextView subtitleView3;

        public ViewHolder23(View view) {
            this.imageAlbumCover = (ImageView) view.findViewById(R.id.image_album_cover);
            this.titleView3 = (TextView) view.findViewById(R.id.title_view);
            this.subtitleView3 = (TextView) view.findViewById(R.id.subtitle_view);
        }
    }
}
