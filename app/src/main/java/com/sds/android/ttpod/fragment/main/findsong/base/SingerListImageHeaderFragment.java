package com.sds.android.ttpod.fragment.main.findsong.base;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.SingerData;
import com.sds.android.cloudapi.ttpod.result.SingerListResult;

import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.ThirdParty.update.VersionUpdateConst;
import com.sds.android.ttpod.adapter.SectionListAdapter;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.fragment.base.SlidingClosableFragment;
import com.sds.android.ttpod.fragment.main.findsong.SingerCategoryHotDetailFragment;
import com.sds.android.ttpod.fragment.main.findsong.singer.SingerDetailFragmentNew;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.media.mediastore.PinyinUtils;
import com.sds.android.ttpod.utils.ArtistUtils;
import com.sds.android.ttpod.widget.AZSideBar;
import com.sds.android.ttpod.widget.RoundedImageView;
import com.sds.android.ttpod.widget.SimpleGridView;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class SingerListImageHeaderFragment extends SlidingClosableFragment {
    private static final int HEADER_MAX_SIZE = 8;
    private static final String[] SEGMENT_CHAR = {"A", VersionUpdateConst.KEY_BAIDU_UPDATE_CATEGORY, "C", "D", "E", "F", "G", VersionUpdateConst.KEY_HIAPK_UPDATE_CATEGORY, "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", VersionUpdateConst.KEY_WANTOUJIA_UPDATE_CATEGORY, "X", "Y", "Z", "#"};
    protected AZSideBar mAZSideBar;
    protected View mFailedView;
    private String mHotCharacter;
    private int mId;
    protected ListView mListView;
    private ListItemAdapter25 mSingerListAdapter;
    protected StateView mStateView;
    private String mTitle;
    private ViewHolder21 mTopSingerManager;
    private ArrayList<SingerData> mSingerDataList = null;
    private ArrayList<SingerData> mHeaderSingerDataList = null;
    private View.OnClickListener mOnSingerClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.6
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View findViewById;
            SingerData singerData = (SingerData) view.getTag(R.id.view_bind_data);
            if (singerData == null && (findViewById = view.findViewById(R.id.singer_item)) != null) {
                singerData = (SingerData) findViewById.getTag(R.id.view_bind_data);
            }
            if (singerData != null) {
                //OnlineMediaStatistic.m5045a("library-music-singer_" + SingerListImageHeaderFragment.this.mTitle + "_" + //MusicLibraryStatistic.m5069a());
                Bundle bundle = new Bundle();
                SingerDetailFragmentNew singerDetailFragmentNew = new SingerDetailFragmentNew(singerData.getName());
                bundle.putString(SingerCategoryHotDetailFragment.KEY_CHANNEL, SingerListImageHeaderFragment.this.mTitle);
                bundle.putSerializable("key_data", singerData);
                singerDetailFragmentNew.setArguments(bundle);
                SingerListImageHeaderFragment.this.launchFragment(singerDetailFragmentNew);
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_SINGER_NAME.getValue(), SingerListImageHeaderFragment.this.mTitle, singerData.getName()).append(BaseFragment.KEY_SONG_LIST_ID, Integer.valueOf(singerData.getId())).post();
            }
        }
    };

    public SingerListImageHeaderFragment(String str, int i) {
        this.mId = i;
        this.mTitle = str;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mSingerListAdapter = new ListItemAdapter25();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_SINGER_CATEGORY_DETAIL, ReflectUtils.loadMethod(getClass(), "updateSingerListInfo", SingerListResult.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    public View onCreateContentView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mStateView = (StateView) layoutInflater.inflate(R.layout.fragment_singer_list, viewGroup, false);
        this.mListView = (ListView) this.mStateView.findViewById(R.id.media_listview);
        this.mAZSideBar = (AZSideBar) this.mStateView.findViewById(R.id.azsidebar);
        this.mTopSingerManager = new ViewHolder21(getActivity());
        this.mFailedView = layoutInflater.inflate(R.layout.loadingview_failed, (ViewGroup) null);
        this.mStateView.setFailedView(this.mFailedView);
        return this.mStateView;
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mStateView = null;
        this.mListView = null;
        this.mFailedView = null;
        this.mAZSideBar = null;
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.framework.base.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getActionBarController().updateContent20((CharSequence) this.mTitle);
        setupListView();
        this.mStateView.setState(StateView.ResultStatus.LOADING);
        this.mStateView.setOnRetryRequestListener(new StateView.ActionCallback22() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.1
            @Override // com.sds.android.ttpod.widget.StateView.InterfaceC2247a
            /* renamed from: a */
            public void performAction61() {
                SingerListImageHeaderFragment.this.mStateView.setState(StateView.ResultStatus.LOADING);
                SingerListImageHeaderFragment.this.requestDataList(1);
            }
        });
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                SingerListImageHeaderFragment.this.mOnSingerClickListener.onClick(view2);
            }
        });
        this.mAZSideBar.setIndexWords(SEGMENT_CHAR);
        this.mAZSideBar.setOnMatchedPositionChangeListener(new AZSideBar.OnMatchedPositionChangeListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.3
            @Override // com.sds.android.ttpod.widget.AZSideBar.InterfaceC2161a
            /* renamed from: a */
            public void positionChanged(int position, String str) {
                SingerListImageHeaderFragment.this.selectSection(position, str);
            }
        });
        this.mListView.setOnScrollListener(this.mAZSideBar);
        this.mHotCharacter = getString(R.string.hot_singer_character);
        requestDataList(1);
    }

    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        this.mStateView.onThemeLoaded();
        this.mAZSideBar.onThemeLoaded();
        ThemeManager.applyTheme(this.mListView, ThemeElement.COMMON_SEPARATOR);
        this.mSingerListAdapter.notifyDataSetChanged();
        if (this.mTopSingerManager != null) {
            this.mTopSingerManager.applyThemeStyle11();
        }
    }

    public void updateSingerListInfo(SingerListResult singerListResult) {
        if (isViewAccessAble()) {
            ArrayList<SingerData> dataList = singerListResult.getDataList();
            if (dataList != null && dataList.size() > 0) {
                int i = dataList.size() <= 8 ? 0 : 8;
                this.mHeaderSingerDataList = new ArrayList<>();
                if (i > 0) {
                    this.mHeaderSingerDataList.addAll(dataList.subList(0, i));
                }
                this.mSingerDataList = new ArrayList<>();
                this.mSingerDataList.addAll(dataList);
                TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<Object, List<String>>(null) { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.4
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                    /* renamed from: c */
                    public List<String> inBackground(Object obj) {
                        return SingerListImageHeaderFragment.this.buildRawAZKeys(SingerListImageHeaderFragment.this.mSingerDataList);
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                    /* renamed from: a */
                    public void postExecute(List<String> list) {
                        if (SingerListImageHeaderFragment.this.isViewAccessAble()) {
                            SingerListImageHeaderFragment.this.updateAZKeys(list);
                            SingerListImageHeaderFragment.this.mTopSingerManager.handleSingerDataList(SingerListImageHeaderFragment.this.mHeaderSingerDataList);
                            SingerListImageHeaderFragment.this.mSingerListAdapter.refreshListData21(SingerListImageHeaderFragment.this.mSingerDataList);
                            SingerListImageHeaderFragment.this.mStateView.setState(StateView.ResultStatus.SUCCESS);
                        }
                    }
                });
                return;
            }
            this.mStateView.setState(StateView.ResultStatus.FAILED);
        }
    }

    private void setupListView() {
        this.mListView.addHeaderView(this.mTopSingerManager.getView17());
        this.mListView.setAdapter((ListAdapter) this.mSingerListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> buildRawAZKeys(ArrayList<SingerData> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Collections.sort(arrayList, new Comparator<SingerData>() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.5
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(SingerData singerData, SingerData singerData2) {
                return PinyinUtils.buildKey(singerData.getName()).compareTo(PinyinUtils.buildKey(singerData2.getName()));
            }
        });
        Iterator<SingerData> it = arrayList.iterator();
        String str = null;
        while (it.hasNext()) {
            SingerData next = it.next();
            String buildKey = PinyinUtils.buildKey(next.getName());
            if (str == null) {
                arrayList2.add(buildKey.charAt(0) + "");
            } else if (str.charAt(0) != buildKey.charAt(0)) {
                arrayList2.add(buildKey.charAt(0) + "");
            }
            arrayList2.add(next.getName());
            str = buildKey;
        }
        return arrayList2;
    }

    protected void updateAZKeys(List<String> AZKeys) {
        DebugUtils.assertNotNull((Object) AZKeys, "AZKeys");
        if (isViewAccessAble()) {
            AZKeys.add(0, this.mHotCharacter);
            this.mAZSideBar.setAZKeys(AZKeys);
            this.mAZSideBar.updateContent37(this.mHotCharacter, 0);
            this.mAZSideBar.setVisibility(View.VISIBLE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectSection(int i, String str) {
        int i2 = 0;
        if (!str.equals(this.mHotCharacter)) {
            int computeValue29 = this.mSingerListAdapter.computeValue29(str);
            i2 = computeValue29 >= 0 ? computeValue29 + this.mListView.getHeaderViewsCount() : -1;
        }
        if (i2 >= 0) {
            this.mListView.requestFocus();
            this.mListView.setSelection(i2);
        }
    }

    protected void requestDataList(int i) {
        CommandCenter.getInstance().execute(new Command(CommandID.GET_SINGER_CATEGORY_DETAIL, Integer.valueOf(this.mId), Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment$b */
    /* loaded from: classes.dex */
    public class ViewHolder21 {

        /* renamed from: b */
        private Context context7;

        /* renamed from: c */
        private int color2;

        /* renamed from: d */
        private View view17;

        /* renamed from: e */
        private TextView singerHeaderName;

        /* renamed from: f */
        private SimpleGridView singerHeaderGridView;

        /* renamed from: g */
        private final int width3 = DisplayUtils.getWidth() / 4;

        public ViewHolder21(Context context) {
            this.context7 = context;
            this.view17 = LayoutInflater.from(context).inflate(R.layout.fragment_singer_image_list_header, (ViewGroup) null);
            this.singerHeaderName = (TextView) this.view17.findViewById(R.id.singer_header_name);
            this.singerHeaderGridView = (SimpleGridView) this.view17.findViewById(R.id.singer_header_grid_view);
            if (this.singerHeaderGridView != null) {
                this.singerHeaderGridView.setNumColumns(4);
            }
            applyThemeStyle11();
        }

        /* renamed from: a */
        public void applyThemeStyle11() {
            ThemeManager.applyTheme(this.singerHeaderName, ThemeElement.SUB_BAR_TEXT);
            ThemeManager.applyTheme(this.singerHeaderName, ThemeElement.TILE_MASK);
            this.color2 = ThemeManager.getColor(ThemeElement.SONG_LIST_ITEM_TEXT);
        }

        /* renamed from: b */
        View getView17() {
            return this.view17;
        }

        /* renamed from: a */
        void handleSingerDataList(List<SingerData> list) {
            if (list != null && list.size() > 0 && this.singerHeaderGridView != null) {
                if (this.singerHeaderGridView.getChildCount() > 0) {
                    this.singerHeaderGridView.removeAllViews();
                }
                for (SingerData singerData : list) {
                    View inflatePictureWithBottomText = inflatePictureWithBottomText();
                    bindViews8(inflatePictureWithBottomText, singerData);
                    this.singerHeaderGridView.addView(inflatePictureWithBottomText);
                }
            }
        }

        /* renamed from: c */
        View inflatePictureWithBottomText() {
            return LayoutInflater.from(this.context7).inflate(R.layout.picture_with_bottom_text, (ViewGroup) null);
        }

        /* renamed from: a */
        void bindViews8(View view, SingerData singerData) {
            if (view != null && singerData != null) {
                TextView textView = (TextView) view.findViewById(R.id.item_name);
                View findViewById = view.findViewById(R.id.item_click_view);
                textView.setGravity(17);
                textView.setTextColor(this.color2);
                textView.setText(singerData.getName());
                findViewById.setTag(R.id.view_bind_data, singerData);
                findViewById.setTag(R.id.view_tag_index, singerData.getName());
                findViewById.setOnClickListener(SingerListImageHeaderFragment.this.mOnSingerClickListener);
                ImageCacheUtils.displayImage((RoundedImageView) view.findViewById(R.id.item_picture), SingerListImageHeaderFragment.this.getImageUrl(singerData), this.width3, this.width3, (int) R.drawable.img_background_song_publish);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getImageUrl(SingerData singerData) {
        if (singerData == null) {
            return null;
        }
        return ArtistUtils.getSingerPicUrl(singerData.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment$a */
    /* loaded from: classes.dex */
    public class ListItemAdapter25 extends SectionListAdapter {

        /* renamed from: c */
        private List<Map.Entry<String, ArrayList<SingerData>>> arrayListSingerDataList;

        private ListItemAdapter25() {
        }

        /* renamed from: a */
        public void refreshListData21(ArrayList arrayList) {
            this.arrayListSingerDataList = m5518b(arrayList);
            performAction();
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public int computeValue29(String str) {
            int size = this.arrayListSingerDataList.size();
            for (int i = 0; i < size; i++) {
                Map.Entry<String, ArrayList<SingerData>> entry = this.arrayListSingerDataList.get(i);
                if (entry != null && entry.getKey().equalsIgnoreCase(str)) {
                    return computeValue(i);
                }
            }
            return -1;
        }

        /* renamed from: b */
        private List<Map.Entry<String, ArrayList<SingerData>>> m5518b(ArrayList<SingerData> arrayList) {
            HashMap<String, ArrayList<SingerData>> hashMap = new HashMap<>();
            Iterator<SingerData> it = arrayList.iterator();
            while (it.hasNext()) {
                SingerData next = it.next();
                if (next != null) {
                    String buildKey = PinyinUtils.buildKey(next.getName());
                    if (!"".equals(buildKey) && buildKey.length() > 1) {
                        String upperCase = buildKey.substring(0, 1).toUpperCase();
                        char charAt = upperCase.charAt(0);
                        String str = (charAt < 'A' || charAt > 'Z') ? "#" : upperCase;
                        ArrayList<SingerData> arrayList2 = hashMap.get(str);
                        if (arrayList2 != null) {
                            arrayList2.add(next);
                        } else {
                            ArrayList<SingerData> arrayList3 = new ArrayList<>();
                            arrayList3.add(next);
                            hashMap.put(str, arrayList3);
                        }
                    }
                }
            }
            return m5520a(hashMap);
        }

        /* renamed from: a */
        private List<Map.Entry<String, ArrayList<SingerData>>> m5520a(HashMap<String, ArrayList<SingerData>> hashMap) {
            ArrayList arrayList = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, ArrayList<SingerData>>>() { // from class: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment.a.1
                @Override // java.util.Comparator
                /* renamed from: a */
                public int compare(Map.Entry<String, ArrayList<SingerData>> entry, Map.Entry<String, ArrayList<SingerData>> entry2) {
                    if ("#".equals(entry.getKey())) {
                        return 1;
                    }
                    if ("#".equals(entry2.getKey())) {
                        return -1;
                    }
                    return entry.getKey().compareTo(entry2.getKey());
                }
            });
            return arrayList;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected int computeValue24() {
            return this.arrayListSingerDataList.size();
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected int computeValue23(int i) {
            Map.Entry<String, ArrayList<SingerData>> entry = this.arrayListSingerDataList.get(i);
            ArrayList<SingerData> value = entry != null ? entry.getValue() : null;
            if (value != null) {
                return value.size();
            }
            return 0;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected Object getFirstPublishAlbumData(int i, int i2) {
            Map.Entry<String, ArrayList<SingerData>> entry = this.arrayListSingerDataList.get(i);
            ArrayList<SingerData> value = entry != null ? entry.getValue() : null;
            if (value != null) {
                return value.get(i2);
            }
            return null;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: c */
        protected Object resolveResult2(int i) {
            Map.Entry<String, ArrayList<SingerData>> entry = this.arrayListSingerDataList.get(i);
            if (entry != null) {
                return entry.getKey();
            }
            return null;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected View getSectionConvertView(ViewGroup viewGroup) {
            View inflate = this.layoutInflater.inflate(R.layout.singer_list_section_header, viewGroup, false);
            inflate.setTag(new ViewHolder20(inflate));
            inflate.setClickable(false);
            return inflate;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: b */
        protected View getSubConvertView(ViewGroup viewGroup) {
            View inflate = this.layoutInflater.inflate(R.layout.singer_list_item, viewGroup, false);
            inflate.setTag(new ViewHolder20(inflate));
            return inflate;
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected void bindViews7(int i, View view) {
            Map.Entry<String, ArrayList<SingerData>> entry = this.arrayListSingerDataList.get(i);
            String key = entry != null ? entry.getKey() : null;
            if (!TextUtils.isEmpty(key)) {
                ViewHolder20 c1603a = (ViewHolder20) view.getTag();
                ThemeManager.applyTheme(c1603a.artistName, ThemeElement.SUB_BAR_TEXT);
                ThemeManager.applyTheme(c1603a.artistName, ThemeElement.TILE_MASK);
                c1603a.artistName.setText(key);
            }
        }

        @Override // com.sds.android.ttpod.adapter.SectionListAdapter
        /* renamed from: a */
        protected void applyThemeStyle8(int i, int i2, View view) {
            Map.Entry<String, ArrayList<SingerData>> entry = this.arrayListSingerDataList.get(i);
            ArrayList<SingerData> value = entry != null ? entry.getValue() : null;
            SingerData singerData = value != null ? value.get(i2) : null;
            if (singerData != null) {
                ViewHolder20 c1603a = (ViewHolder20) view.getTag();
                c1603a.artistName.setText(singerData.getName());
                ThemeManager.applyTheme(c1603a.artistName, ThemeElement.SONG_LIST_ITEM_TEXT);
                ThemeManager.applyTheme(view, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
                ThemeManager.applyTheme(view.findViewById(R.id.item_click_view), ThemeElement.HOME_ARROW_IMAGE);
                view.setTag(R.id.view_bind_data, singerData);
            }
        }

        /* renamed from: com.sds.android.ttpod.fragment.main.findsong.base.SingerListImageHeaderFragment$a$a */
        /* loaded from: classes.dex */
        private class ViewHolder20 {

            /* renamed from: b */
            private TextView artistName;

            public ViewHolder20(View view) {
                this.artistName = (TextView) view.findViewById(R.id.artist_name);
            }
        }
    }
}
