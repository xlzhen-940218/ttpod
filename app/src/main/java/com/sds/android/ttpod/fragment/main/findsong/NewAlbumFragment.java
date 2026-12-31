package com.sds.android.ttpod.fragment.main.findsong;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.FirstPublishAlbumData;
import com.sds.android.cloudapi.ttpod.result.FirstPublishNewAlbumResult;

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
import com.sds.android.ttpod.framework.p106a.p107a.SPage;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.NetworkLoadView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class NewAlbumFragment extends SlidingClosableFragment {
    private static final String CURRENT_WEEK = "本周新碟";
    private static final int DEFAULT_PAGE_TOTAL = 1;
    private static final String MANY_SINGERS = "群星";
    private static final int NUMBER_ROW = 2;
    private static final int PAGE_1 = 1;
    private static final int PAGE_SIZE = 10;
    private static final String WEEK = "周";
    private ListItemAdapter19 mAdapter;
    private MusiccircleFooter mFooter;
    private ArrayList<ItemHolder9> mListDataList;
    private ListView mListView;
    private NetworkLoadView mLoadingView;
    private FirstPublishNewAlbumResult mResult;
    private Pager mPager = new Pager();
    private RequestState mRequestState = RequestState.IDLE;
    private NetworkLoadView.ActionCallback17 mOnLoadingViewStartLoadingListener = new NetworkLoadView.ActionCallback17() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment.2
        @Override // com.sds.android.ttpod.widget.NetworkLoadView.InterfaceC2206b
        /* renamed from: a */
        public void performAction64() {
            if (NewAlbumFragment.this.mRequestState != RequestState.REQUESTING) {
                NewAlbumFragment.this.requestAlbumList(1);
            }
        }
    };

    public NewAlbumFragment() {
        initBundle(SPage.PAGE_ONLINE_NEW_ALBUM, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mFooter = new MusiccircleFooter(layoutInflater, null);
        return layoutInflater.inflate(R.layout.fragment_new_album_publish, viewGroup, false);
    }

    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    protected boolean needSearchAction() {
        return false;
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getActionBarController().updateContent18(R.string.new_album_publish);
        this.mLoadingView = (NetworkLoadView) view.findViewById(R.id.load_view);
        this.mListView = (ListView) view.findViewById(R.id.listview_new_disc);
        this.mAdapter = new ListItemAdapter19();
        this.mLoadingView.setOnStartLoadingListener(this.mOnLoadingViewStartLoadingListener);
        this.mListView.addFooterView(this.mFooter.getView11());
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        this.mListView.setOnScrollListener(new AbsListView.OnScrollListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment.1
            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView absListView, int i) {
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView absListView, int i, int i2, int i3) {
                if (ListViewUtils.isNearBottom(i, i2, i3) && NewAlbumFragment.this.mRequestState != RequestState.REQUESTING) {
                    NewAlbumFragment.this.requestAlbumList(NewAlbumFragment.this.mPager.getCurrentPage());
                }
            }
        });
        this.mLoadingView.setLoadState(NetworkLoadView.StateType.LOADING);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_NEW_ALBUM_PUBLISH_LIST, ReflectUtils.loadMethod(getClass(), "updateAlbumResult", FirstPublishNewAlbumResult.class));
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        updatePublishData(this.mResult);
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        this.mAdapter.notifyDataSetChanged();
        this.mLoadingView.onThemeLoaded();
        this.mFooter.onThemeLoaded();
        ThemeManager.applyTheme(this.mListView, "BackgroundMaskColor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAlbumList(int i) {
        this.mRequestState = RequestState.REQUESTING;
        if (i != 1) {
            this.mFooter.updateContent56(false, 0, getString(R.string.loading));
        }
        CommandCenter.getInstance().execute(new Command(CommandID.REQUEST_NEW_ALBUM_PUBLISH_LIST, Integer.valueOf(i), 10));
    }

    public void updateAlbumResult(FirstPublishNewAlbumResult firstPublishNewAlbumResult) {
        this.mResult = firstPublishNewAlbumResult;
        ResultHelper.handleILoadFinished(this, firstPublishNewAlbumResult, new ResultHelper.ActionCallback<FirstPublishNewAlbumResult>() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment.3
            @Override // com.sds.android.ttpod.fragment.main.ResultHelper.InterfaceC1510a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void handleFindSongModuleResult(FirstPublishNewAlbumResult firstPublishNewAlbumResult2) {
                NewAlbumFragment.this.updatePublishData(firstPublishNewAlbumResult2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePublishData(FirstPublishNewAlbumResult firstPublishNewAlbumResult) {
        boolean z;
        if (firstPublishNewAlbumResult != null) {
            if (!firstPublishNewAlbumResult.isSuccess()) {
                if (this.mPager.getTotalPages() == 1) {
                    this.mLoadingView.setLoadState(NetworkLoadView.StateType.FAILED);
                } else {
                    this.mFooter.updateContent56(true, 8, getString(R.string.load_comment_fail));
                }
                this.mRequestState = RequestState.REQUESTED_FAIL;
                return;
            }
            if (this.mPager.getTotalPages() == 1) {
                this.mPager.setStartPage(1);
                this.mPager.setTotalPages(firstPublishNewAlbumResult.getPageCount());
                this.mPager.setCurrentPage(1);
            } else {
                this.mFooter.updateContent56(true, 8, getString(R.string.load_comment_fail));
            }
            this.mLoadingView.setLoadState(NetworkLoadView.StateType.IDLE);
            if (this.mListDataList == null) {
                this.mListDataList = new ArrayList<>();
            }
            for (FirstPublishAlbumData firstPublishAlbumData : firstPublishNewAlbumResult.getDataList()) {
                Iterator<ItemHolder9> it = this.mListDataList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    ItemHolder9 next = it.next();
                    if (next.getStateValue45() == firstPublishAlbumData.getYear() && next.getStateValue46() == firstPublishAlbumData.getWeek()) {
                        if (!isAlubmDataAdded(next.getFirstPublishAlbumDataList(), firstPublishAlbumData)) {
                            next.getFirstPublishAlbumDataList().add(firstPublishAlbumData);
                        }
                        z = true;
                    }
                }
                if (!z) {
                    this.mListDataList.add(new ItemHolder9(firstPublishAlbumData.getYear(), firstPublishAlbumData.getWeek(), firstPublishAlbumData));
                }
            }
            if (!this.mPager.isBeyondLastPage(this.mPager.getNextPage())) {
                this.mPager.setCurrentPage(this.mPager.getNextPage());
            } else {
                this.mListView.setOnScrollListener(null);
            }
            this.mAdapter.refreshListData23(this.mListDataList);
            this.mRequestState = RequestState.REQUESTED_SUCCESS;
        }
    }

    private boolean isAlubmDataAdded(List<FirstPublishAlbumData> list, FirstPublishAlbumData firstPublishAlbumData) {
        Iterator<FirstPublishAlbumData> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getMsgId() == firstPublishAlbumData.getMsgId()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment$b */
    /* loaded from: classes.dex */
    public class ItemHolder9 {

        /* renamed from: b */
        private int stateValue45;

        /* renamed from: c */
        private int stateValue46;

        /* renamed from: d */
        private ArrayList<FirstPublishAlbumData> firstPublishAlbumDataList = new ArrayList<>();

        public ItemHolder9(int i, int i2, FirstPublishAlbumData firstPublishAlbumData) {
            this.stateValue45 = i;
            this.stateValue46 = i2;
            this.firstPublishAlbumDataList.add(firstPublishAlbumData);
        }

        /* renamed from: a */
        public int getStateValue45() {
            return this.stateValue45;
        }

        /* renamed from: b */
        public int getStateValue46() {
            return this.stateValue46;
        }

        /* renamed from: c */
        public ArrayList<FirstPublishAlbumData> getFirstPublishAlbumDataList() {
            return this.firstPublishAlbumDataList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter19 extends SectionListAdapter {

        /* renamed from: d */
        private ArrayList<ItemHolder9> c1534bList;

        /* renamed from: e */
        private View.OnClickListener onClickListener12 = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FirstPublishAlbumData firstPublishAlbumData = (FirstPublishAlbumData) view.getTag(R.id.view_bind_data);
                NewAlbumFragment.this.launchFragment(SubPostDetailFragment.createById(firstPublishAlbumData.getMsgId(), "first-publish"));

            }
        };

        /* renamed from: c */
        private LayoutInflater layoutInflater2 = LayoutInflater.from(BaseApplication.getApplication());

        public ListItemAdapter19() {
        }

        /* renamed from: a */
        public void refreshListData23(ArrayList<ItemHolder9> arrayList) {
            this.c1534bList = arrayList;
            performAction();
            notifyDataSetChanged();
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected int computeValue24() {
            return this.c1534bList.size();
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected int computeValue23(int i) {
            ItemHolder9 c1534b;
            ArrayList<FirstPublishAlbumData> getFirstPublishAlbumDataList;
            if (i >= computeValue24() || (c1534b = this.c1534bList.get(i)) == null || (getFirstPublishAlbumDataList = c1534b.getFirstPublishAlbumDataList()) == null) {
                return 0;
            }
            return (int) Math.ceil(getFirstPublishAlbumDataList.size() / 2.0d);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: c */
        public FirstPublishAlbumData getFirstPublishAlbumData(int i, int i2) {
            ItemHolder9 c1534b;
            ArrayList<FirstPublishAlbumData> getFirstPublishAlbumDataList;
            if (i >= this.c1534bList.size() || (c1534b = this.c1534bList.get(i)) == null || (getFirstPublishAlbumDataList = c1534b.getFirstPublishAlbumDataList()) == null || i2 >= getFirstPublishAlbumDataList.size()) {
                return null;
            }
            return getFirstPublishAlbumDataList.get(i2);
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: c */
        protected Object resolveResult2(int i) {
            if (i < this.c1534bList.size()) {
                return this.c1534bList.get(i);
            }
            return null;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected View getSectionConvertView(ViewGroup viewGroup) {
            return this.layoutInflater2.inflate(R.layout.new_disc_section_view, viewGroup, false);
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: b */
        protected View getSubConvertView(ViewGroup viewGroup) {
            View inflate = this.layoutInflater2.inflate(R.layout.new_disc_list_item, viewGroup, false);
            inflate.setTag(new ViewHolder16[]{new ViewHolder16(inflate.findViewById(R.id.song_item1)), new ViewHolder16(inflate.findViewById(R.id.song_item2))});
            return inflate;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected void bindViews7(int i, View view) {
            String str;
            ItemHolder9 c1534b = this.c1534bList.get(i);
            if (c1534b != null) {
                TextView textView = (TextView) view.findViewById(R.id.new_disc_section_week);
                TextView textView2 = (TextView) view.findViewById(R.id.new_disc_section_year);
                if (i == 0) {
                    str = NewAlbumFragment.CURRENT_WEEK;
                    textView2.setVisibility(View.GONE);
                } else {
                    textView2.setVisibility(View.VISIBLE);
                    textView2.setText(String.valueOf(c1534b.getStateValue45()));
                    str = String.valueOf(c1534b.getStateValue46()) + NewAlbumFragment.WEEK;
                }
                textView.setText(str);
                ThemeManager.applyTheme(textView, ThemeElement.TILE_TEXT);
                ThemeManager.applyTheme(textView2, ThemeElement.TILE_SUB_TEXT);
                ThemeManager.applyTheme(view.findViewById(R.id.id_title_bar_left_line), ThemeElement.SONG_LIST_ITEM_INDICATOR);
                ThemeManager.applyTheme(view.findViewById(R.id.id_title_bar_layout), ThemeElement.TILE_BACKGROUND);
            }
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected void applyThemeStyle8(int i, int i2, View view) {
            Object tag = view.getTag();
            if (tag != null) {
                FirstPublishAlbumData getFirstPublishAlbumData = getFirstPublishAlbumData(i, i2 * 2);
                FirstPublishAlbumData mo5526a2 = getFirstPublishAlbumData(i, (i2 * 2) + 1);
                ViewHolder16[] c1533aArr = (ViewHolder16[]) tag;
                applyThemeStyle14(c1533aArr[0], getFirstPublishAlbumData);
                applyThemeStyle14(c1533aArr[1], mo5526a2);
            }
        }

        /* renamed from: a */
        private void applyThemeStyle14(ViewHolder16 c1533a, FirstPublishAlbumData firstPublishAlbumData) {
            String str;
            String str2;
            if (c1533a != null && firstPublishAlbumData != null) {
                handleC1533a(c1533a, true);
                String title = firstPublishAlbumData.getTitle();
                if (title.contains("-")) {
                    int indexOf = title.indexOf("-");
                    String substring = title.substring(0, indexOf);
                    int i = indexOf + 2;
                    if (i < title.length()) {
                        title = title.substring(i);
                    }
                    str = title;
                    str2 = substring;
                } else {
                    str = title;
                    str2 = NewAlbumFragment.MANY_SINGERS;
                }
                c1533a.itemName.setText(str);
                c1533a.itemArtist.setText(str2);
                c1533a.view16.setTag(R.id.view_bind_data, firstPublishAlbumData);
                c1533a.view16.setOnClickListener(this.onClickListener12);
                ThemeManager.applyTheme(c1533a.itemName, ThemeElement.COMMON_TITLE_TEXT);
                ThemeManager.applyTheme(c1533a.itemArtist, ThemeElement.COMMON_CONTENT_TEXT);
                ImageView imageView = c1533a.itemPicture;
                if (imageView.getTag(R.id.view_bind_data) != firstPublishAlbumData.getPicUrl()) {
                    imageView.setTag(R.id.view_bind_data, firstPublishAlbumData.getPicUrl());
                    int m7225c = DisplayUtils.getWidth() / 2;
                    ImageCacheUtils.displayImage(imageView, firstPublishAlbumData.getPicUrl(), m7225c, m7225c, (int) R.drawable.img_background_song_publish);
                    return;
                }
                return;
            }
            handleC1533a(c1533a, false);
        }

        /* renamed from: a */
        private void handleC1533a(ViewHolder16 c1533a, boolean z) {
            if (c1533a != null) {
                int i = z ? 0 : 4;
                c1533a.itemName.setVisibility(i);
                c1533a.itemArtist.setVisibility(i);
                c1533a.view16.setVisibility(i);
                c1533a.itemPicture.setVisibility(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.sds.android.ttpod.fragment.main.findsong.NewAlbumFragment$a$a */
        /* loaded from: classes.dex */
        public class ViewHolder16 {

            /* renamed from: b */
            private View view16;

            /* renamed from: c */
            private TextView itemName;

            /* renamed from: d */
            private TextView itemArtist;

            /* renamed from: e */
            private ImageView itemPicture;

            public ViewHolder16(View view) {
                this.view16 = view;
                this.itemName = (TextView) view.findViewById(R.id.item_name);
                this.itemArtist = (TextView) view.findViewById(R.id.item_artist);
                this.itemPicture = (ImageView) view.findViewById(R.id.item_picture);
            }
        }
    }
}
