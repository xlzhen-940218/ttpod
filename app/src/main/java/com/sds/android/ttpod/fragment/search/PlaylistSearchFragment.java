package com.sds.android.ttpod.fragment.search;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.PlaylistResult;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.musiccircle.SubPostDetailFragment;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.widget.StateView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class PlaylistSearchFragment extends BaseSearchFragment {
    private static final String TAG = "PlaylistSearchFragment";
    protected List<PlaylistResult.PlaylistItem> mPlaylist = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_SEARCH_PLAY_LIST_RESULT, ReflectUtils.loadMethod(getClass(), "updatePlaylistResult", PlaylistResult.class));
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected void showLastPageFooterText() {
        this.mFooterView.updateContent(getString(R.string.count_of_song_list, Integer.valueOf(this.mPlaylist.size())));
        this.mFooterView.setOnClickListener(null);
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    public View createEmptyView(LayoutInflater layoutInflater) {
        View createEmptyView = super.createEmptyView(layoutInflater);
        ((TextView) createEmptyView.findViewById(R.id.textview_load_failed)).setText(R.string.song_list_search_nodata);
        ((IconTextView) createEmptyView.findViewById(R.id.icon_no_data)).setText(R.string.icon_search_result_no_song_list);
        return createEmptyView;
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected int getSize() {
        return this.mPlaylist.size();
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected BaseAdapter getAdapter() {
        return new ListItemAdapter30();
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected void search(String str, int i, int i2) {
        this.mWord = str;
        LogUtils.debug(TAG, "search playlist, word: " + str + ",page: " + i + ",pageSize: " + i2 + ",mUserInput: " + this.mUserInput);
        CommandCenter.getInstance().execute(new Command(CommandID.START_SEARCH_PLAY_LIST, str, Integer.valueOf(i), Integer.valueOf(i2), this.mUserInput));
    }

    public void updatePlaylistResult(PlaylistResult playlistResult) {
        if (isAdded()) {
            int code = playlistResult.getCode();
            if (code != 1) {
                onLoadNextPageError();
            } else {
                if (playlistResult.getDataList().size() == 0) {
                    this.mStateView.setState(StateView.ResultStatus.NO_DATA);
                } else {
                    int pages = playlistResult.getPages();
                    this.mPager.setTotalPages(pages);
                    if (this.mPager.getCurrentPage() > 1) {
                        this.mPlaylist.addAll(playlistResult.getDataList());
                        this.mAdapter.notifyDataSetChanged();
                        this.mFooterView.performAction2();
                    } else {
                        this.mPlaylist = playlistResult.getDataList();
                        if (pages == 1) {
                            showLastPageFooterText();
                        }
                        this.mAdapter.notifyDataSetChanged();
                    }
                    this.mStateView.setState(StateView.ResultStatus.SUCCESS);
                }
                this.mIsErrorNotFirstPage = false;
            }
            this.mIsLoading = false;
            statisticPlaylist(code);
            if (this.mOnDataCountChangeListener != null && !this.mIsErrorNotFirstPage) {
                this.mOnDataCountChangeListener.updateContent50(playlistResult.getCount());
            }
        }
    }

    protected void statisticPlaylist(int i) {
        //SearchStatistic.m4947a(Integer.valueOf(i));
    }

    @Override // com.sds.android.ttpod.fragment.search.BaseSearchFragment
    protected void performOnItemClick(int i) {
        PlaylistResult.PlaylistItem playlistItem = this.mPlaylist.get(i);
        if (playlistItem.getQuanId() != 0) {
            launchFragment(SubPostDetailFragment.createById(playlistItem.getQuanId(), "search-playlist"));
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_SEARCH_SONG_LIST_ITEM.getValue(), SPage.PAGE_SEARCH_SONG_LIST.getValue(), SPage.PAGE_SEARCH_SONG_LIST_DETAIL.getValue()).append("title", playlistItem.getTitle()).append(BaseFragment.KEY_SONG_LIST_ID, Long.valueOf(playlistItem.getQuanId())).append("keyword", this.mWord).append("position", Integer.valueOf(i + 1)).post();
        }
    }

    /* renamed from: com.sds.android.ttpod.fragment.search.PlaylistSearchFragment$a */
    /* loaded from: classes.dex */
    private class ListItemAdapter30 extends BaseAdapter {
        private ListItemAdapter30() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (PlaylistSearchFragment.this.mPlaylist == null) {
                return 0;
            }
            return PlaylistSearchFragment.this.mPlaylist.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return PlaylistSearchFragment.this.mPlaylist.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = View.inflate(PlaylistSearchFragment.this.getActivity(), R.layout.album_list_item, null);
                ViewHolder24 c1722b = new ViewHolder24(view);
                ThemeManager.applyTheme(c1722b.titleView5, ThemeElement.SONG_LIST_ITEM_TEXT);
                ThemeManager.applyTheme(c1722b.subtitleView4, ThemeElement.SONG_LIST_ITEM_SUB_TEXT);
                ThemeManager.applyTheme(view, ThemeElement.SONG_LIST_ITEM_BACKGROUND);
                view.setTag(c1722b);
            }
            ViewHolder24 c1722b2 = (ViewHolder24) view.getTag();
            PlaylistResult.PlaylistItem playlistItem = PlaylistSearchFragment.this.mPlaylist.get(i);
            ImageCacheUtils.displayImage(c1722b2.imageAlbumCover2, playlistItem.getPicUrl(), DisplayUtils.dp2px(50), DisplayUtils.dp2px(50), (int) R.drawable.img_album_list_item_cover_default);
            c1722b2.titleView5.setText(Html.fromHtml(playlistItem.getTitle()));
            c1722b2.subtitleView4.setText(PlaylistSearchFragment.this.getString(R.string.search_song_unit, Integer.valueOf(playlistItem.getSongListSize())));
            c1722b2.ivRightArrow.setVisibility(View.VISIBLE);
            return view;
        }
    }

    /* renamed from: com.sds.android.ttpod.fragment.search.PlaylistSearchFragment$b */
    /* loaded from: classes.dex */
    private class ViewHolder24 {

        /* renamed from: b */
        private ImageView imageAlbumCover2;

        /* renamed from: c */
        private TextView titleView5;

        /* renamed from: d */
        private TextView subtitleView4;

        /* renamed from: e */
        private ImageView ivRightArrow;

        public ViewHolder24(View view) {
            this.imageAlbumCover2 = (ImageView) view.findViewById(R.id.image_album_cover);
            this.titleView5 = (TextView) view.findViewById(R.id.title_view);
            this.subtitleView4 = (TextView) view.findViewById(R.id.subtitle_view);
            this.ivRightArrow = (ImageView) view.findViewById(R.id.iv_right_arrow);
        }
    }
}
