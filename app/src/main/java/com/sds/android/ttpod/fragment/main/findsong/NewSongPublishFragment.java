package com.sds.android.ttpod.fragment.main.findsong;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.MusicCircleFirstPublish;
import com.sds.android.cloudapi.ttpod.result.FirstPublishNewSongMoreResult;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.MusiccircleFooter;
import com.sds.android.ttpod.activities.musiccircle.SubPostDetailFragment;
import com.sds.android.ttpod.adapter.SectionListAdapter;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.component.RequestState;
import com.sds.android.ttpod.fragment.base.SlidingClosableFragment;
import com.sds.android.ttpod.fragment.main.ResultHelper;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.Pager;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.NetworkLoadView;
import com.sds.android.ttpod.widget.NewSongPublishHeaderView;
import com.sds.android.ttpod.widget.SimpleSongView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public class NewSongPublishFragment extends SlidingClosableFragment implements AdapterView.OnItemClickListener {
    private static final int DEFAULT_PAGE_TOTAL = 1;
    private static final int MAX_HEADER_VIEW_NUMBER = 3;
    private static final int PAGE_1 = 1;
    private static final int PAGE_SIZE = 30;
    private ListItemAdapter20 mAdapter;
    private ArrayList<FirstPublishNewSongMoreResult.AlbumData> mAlbumList;
    private MusiccircleFooter mFooter;
    private ArrayList<MusicCircleFirstPublish> mHeaderDataList;
    private NewSongPublishHeaderView mListHeader;
    private ListView mListView;
    private NetworkLoadView mLoadingView;
    private FirstPublishNewSongMoreResult mResult;
    private Pager mPager = new Pager();
    private RequestState mRequestState = RequestState.IDLE;
    private SimpleSongView.ActionCallback20 mOnSectionViewItemClickListener = new SimpleSongView.ActionCallback20() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment.4
        @Override // com.sds.android.ttpod.widget.SimpleSongView.InterfaceC2231b
        /* renamed from: a */
        public void updateContent41(Object obj) {
            NewSongPublishFragment.this.launchFragment(SubPostDetailFragment.createById(((MusicCircleFirstPublish) obj).getMsgId(), "first-publish"));
        }
    };
    private NetworkLoadView.ActionCallback17 mOnLoadingViewStartLoadingListener = new NetworkLoadView.ActionCallback17() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment.5
        @Override // com.sds.android.ttpod.widget.NetworkLoadView.InterfaceC2206b
        /* renamed from: a */
        public void performAction64() {
            if (NewSongPublishFragment.this.mRequestState != RequestState.REQUESTING) {
                NewSongPublishFragment.this.requestDataList(1);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_MORE_NEW_SONG_PUBLISH_LIST, ReflectUtils.loadMethod(getClass(), "updatePublishResult", FirstPublishNewSongMoreResult.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mFooter = new MusiccircleFooter(layoutInflater, new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewSongPublishFragment.this.requestDataList(NewSongPublishFragment.this.mPager.getCurrentPage());
            }
        });
        this.mFooter.onThemeLoaded();
        return layoutInflater.inflate(R.layout.fragment_new_song_publish, viewGroup, false);
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getActionBarController().updateContent18(R.string.new_song_publish);
        this.mLoadingView = (NetworkLoadView) view.findViewById(R.id.market_load_view);
        this.mListView = (ListView) view.findViewById(R.id.market_app_list);
        this.mListHeader = new NewSongPublishHeaderView(getActivity());
        this.mAdapter = new ListItemAdapter20();
        this.mAdapter.setActivity2(getActivity());
        this.mListView.setOnScrollListener(new ListViewUtils.ScrollStateListener());
        this.mLoadingView.setOnStartLoadingListener(this.mOnLoadingViewStartLoadingListener);
        this.mListHeader.setOnSectionViewItemClickListener(this.mOnSectionViewItemClickListener);
        this.mListView.addHeaderView(this.mListHeader);
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        this.mListView.setDivider(null);
        this.mListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment.2
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (ListViewUtils.isNearBottom(i, i2, i3) && NewSongPublishFragment.this.mRequestState != RequestState.REQUESTING) {
                    NewSongPublishFragment.this.requestDataList(NewSongPublishFragment.this.mPager.getCurrentPage());
                }
            }
        });
        this.mLoadingView.setLoadState(NetworkLoadView.StateType.LOADING);
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        updatePublishData(this.mResult);
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        this.mListHeader.onThemeLoaded();
        this.mAdapter.notifyDataSetChanged();
        this.mLoadingView.onThemeLoaded();
        ThemeManager.applyTheme(this.mListView, "BackgroundMaskColor");
    }

    protected void requestDataList(int i) {
        this.mRequestState = RequestState.REQUESTING;
        if (i != 1) {
            this.mFooter.updateContent56(false, 0, getString(R.string.loading));
        }
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_MORE_NEW_SONG_PUBLISH_LIST, Integer.valueOf(i), 30));
    }

    public void updatePublishResult(FirstPublishNewSongMoreResult firstPublishNewSongMoreResult) {
        this.mResult = firstPublishNewSongMoreResult;
        ResultHelper.handleILoadFinished(this, firstPublishNewSongMoreResult, new ResultHelper.ActionCallback<FirstPublishNewSongMoreResult>() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment.3
            @Override // com.sds.android.ttpod.fragment.main.ResultHelper.InterfaceC1510a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void handleFindSongModuleResult(FirstPublishNewSongMoreResult firstPublishNewSongMoreResult2) {
                NewSongPublishFragment.this.updatePublishData(firstPublishNewSongMoreResult2);
            }
        });
    }

    public void updatePublishData(FirstPublishNewSongMoreResult firstPublishNewSongMoreResult) {
        if (firstPublishNewSongMoreResult != null) {
            if (!firstPublishNewSongMoreResult.isSuccess()) {
                if (this.mPager.getTotalPages() == 1) {
                    this.mLoadingView.setLoadState(NetworkLoadView.StateType.FAILED);
                } else {
                    this.mFooter.updateContent56(true, 8, getString(R.string.load_comment_fail));
                }
                this.mRequestState = RequestState.REQUESTED_FAIL;
                return;
            }
            if (this.mPager.getTotalPages() == 1) {
                this.mListView.addFooterView(this.mFooter.getView11());
                this.mPager.setStartPage(1);
                this.mPager.setTotalPages(firstPublishNewSongMoreResult.getPageCount());
                this.mPager.setCurrentPage(1);
                this.mHeaderDataList = firstPublishNewSongMoreResult.getSingleList();
                this.mListHeader.handleArrayList(this.mHeaderDataList, 3);
            }
            this.mLoadingView.setLoadState(NetworkLoadView.StateType.IDLE);
            if (this.mAlbumList == null) {
                this.mAlbumList = new ArrayList<>();
            }
            this.mAlbumList.addAll(firstPublishNewSongMoreResult.getDataList());
            if (!this.mPager.isBeyondLastPage(this.mPager.getNextPage())) {
                this.mPager.setCurrentPage(this.mPager.getNextPage());
            } else {
                this.mListView.removeFooterView(this.mFooter.getView11());
                this.mListView.setOnScrollListener(null);
            }
            this.mAdapter.refreshListData22(this.mAlbumList);
            this.mRequestState = RequestState.REQUESTED_SUCCESS;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter20 extends SectionListAdapter {

        /* renamed from: c */
        private Activity activity2;

        /* renamed from: e */
        private ArrayList<FirstPublishNewSongMoreResult.AlbumData> albumDataList;

        /* renamed from: f */
        private boolean isEnabled42 = false;

        /* renamed from: g */
        private View.OnClickListener onClickListener13 = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewSongPublishFragment.this.launchFragment(SubPostDetailFragment.createById(((FirstPublishNewSongMoreResult.AlbumData) view.getTag(R.id.view_bind_data)).getMsgId(), "first-publish"));
            }
        };

        /* renamed from: d */
        private LayoutInflater layoutInflater3 = LayoutInflater.from(BaseApplication.getApplication());

        public ListItemAdapter20() {
        }

        /* renamed from: a */
        public void setActivity2(Activity activity) {
            this.activity2 = activity;
        }

        /* renamed from: a */
        public void refreshListData22(ArrayList arrayList) {
            this.albumDataList = arrayList;
            performAction();
            notifyDataSetChanged();
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected int computeValue24() {
            return 1;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected int computeValue23(int i) {
            if (this.albumDataList != null) {
                return (int) Math.ceil(this.albumDataList.size() / 3.0d);
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: c */
        public FirstPublishNewSongMoreResult.AlbumData getFirstPublishAlbumData(int i, int i2) {
            if (this.albumDataList == null || i2 >= this.albumDataList.size()) {
                return null;
            }
            return this.albumDataList.get(i2);
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: c */
        protected Object resolveResult2(int i) {
            if (this.albumDataList != null) {
                return this.albumDataList;
            }
            return null;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected View getSectionConvertView(ViewGroup viewGroup) {
            return this.layoutInflater3.inflate(R.layout.new_song_publish_section_view, viewGroup, false);
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: b */
        protected View getSubConvertView(ViewGroup viewGroup) {
            View inflate = this.layoutInflater3.inflate(R.layout.new_song_publish_list_item, viewGroup, false);
            inflate.setTag(new ViewHolder17[]{new ViewHolder17(inflate.findViewById(R.id.song_item1)), new ViewHolder17(inflate.findViewById(R.id.song_item2)), new ViewHolder17(inflate.findViewById(R.id.song_item3))});
            return inflate;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected void bindViews7(int i, View view) {
            if (this.albumDataList != null) {
                View findViewById = view.findViewById(R.id.new_song_publish_divider_line);
                TextView textView = (TextView) view.findViewById(R.id.new_song_publish_section_year);
                ((TextView) view.findViewById(R.id.new_song_publish_section_week)).setVisibility(View.GONE);
                textView.setVisibility(View.GONE);
                ThemeManager.applyTheme(findViewById, ThemeElement.COMMON_SEPARATOR);
                ThemeManager.applyTheme(textView, ThemeElement.TILE_TEXT);
            }
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected void applyThemeStyle8(int i, int i2, View view) {
            FirstPublishNewSongMoreResult.AlbumData getFirstPublishAlbumData = getFirstPublishAlbumData(i, i2 * 3);
            FirstPublishNewSongMoreResult.AlbumData mo5526a2 = getFirstPublishAlbumData(i, (i2 * 3) + 1);
            FirstPublishNewSongMoreResult.AlbumData mo5526a3 = getFirstPublishAlbumData(i, (i2 * 3) + 2);
            Object tag = view.getTag();
            if (tag != null) {
                ViewHolder17[] c1542bArr = (ViewHolder17[]) tag;
                applyThemeStyle13(c1542bArr[0], getFirstPublishAlbumData);
                applyThemeStyle13(c1542bArr[1], mo5526a2);
                applyThemeStyle13(c1542bArr[2], mo5526a3);
            }
        }

        /* renamed from: a */
        private void applyThemeStyle13(ViewHolder17 c1542b, FirstPublishNewSongMoreResult.AlbumData albumData) {
            if (c1542b != null && albumData != null) {
                handleC1542b2(c1542b, true);
                c1542b.firstPublishFlag.setVisibility(View.INVISIBLE);
                c1542b.itemName2.setText(albumData.getTitle());
                c1542b.itemClickView.setTag(R.id.view_bind_data, albumData);
                c1542b.itemClickView.setOnClickListener(this.onClickListener13);
                ThemeManager.applyTheme(c1542b.itemName2, ThemeElement.COMMON_CONTENT_TEXT);
                ImageView imageView = c1542b.itemPicture2;
                int m7225c = DisplayUtils.getWidth() / 4;
                ImageCacheUtils.displayImage(imageView, albumData.getPicUrl(), m7225c, m7225c, (int) R.drawable.img_background_song_publish);
                return;
            }
            handleC1542b2(c1542b, false);
        }

        /* renamed from: a */
        private void handleC1542b2(ViewHolder17 c1542b, boolean z) {
            if (c1542b != null) {
                int i = z ? 0 : 4;
                c1542b.firstPublishFlag.setVisibility(i);
                c1542b.itemName2.setVisibility(i);
                c1542b.itemClickView.setVisibility(i);
                c1542b.itemPicture2.setVisibility(i);
            }
        }
    }

    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.NewSongPublishFragment$b */
    /* loaded from: classes.dex */
    public static class ViewHolder17 {

        /* renamed from: a */
        private View itemClickView;

        /* renamed from: b */
        private TextView itemName2;

        /* renamed from: c */
        private ImageView itemPicture2;

        /* renamed from: d */
        private ImageView firstPublishFlag;

        public ViewHolder17(View view) {
            this.itemClickView = view.findViewById(R.id.item_click_view);
            this.itemName2 = (TextView) view.findViewById(R.id.item_name);
            this.itemPicture2 = (ImageView) view.findViewById(R.id.item_picture);
            this.firstPublishFlag = (ImageView) view.findViewById(R.id.first_publish_flag);
        }

        /* renamed from: a */
        public View getItemClickView() {
            return this.itemClickView;
        }

        /* renamed from: b */
        public TextView getItemName2() {
            return this.itemName2;
        }

        /* renamed from: c */
        public ImageView getItemPicture2() {
            return this.itemPicture2;
        }

        /* renamed from: d */
        public ImageView getFirstPublishFlag() {
            return this.firstPublishFlag;
        }
    }
}
