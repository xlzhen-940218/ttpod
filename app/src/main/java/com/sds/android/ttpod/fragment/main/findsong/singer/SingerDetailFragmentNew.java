package com.sds.android.ttpod.fragment.main.findsong.singer;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.sds.android.cloudapi.ttpod.data.AlbumItem;
import com.sds.android.cloudapi.ttpod.data.SingerData;
import com.sds.android.cloudapi.ttpod.result.AlbumItemsResult;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p075f.AlbumListAdapter;
import com.sds.android.ttpod.adapter.p075f.SongListAdapter;
import com.sds.android.ttpod.adapter.p075f.TabPagerAdapter;
import com.sds.android.ttpod.component.p085b.MediaItemMenuHolder;
import com.sds.android.ttpod.component.p085b.MediaItemViewHolder;
import com.sds.android.ttpod.component.p086c.OnlinePlayingGroupUtils;
import com.sds.android.ttpod.fragment.main.findsong.SingerCategoryHotDetailFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.MediaItemListResult;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import com.sds.android.ttpod.utils.ArtistUtils;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.StateView;
import com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class SingerDetailFragmentNew extends SingerTabFragment implements AbstractExpandableListAdapter.ActionCallback25 {
    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int DELAY_REQUEST_SINGER_IMAGE = 200;
    private static final int TAB_ALBUM = 1;
    public static final int TAB_SONG = 0;
    private static final String TAG = "SingerDetailFragmentNew";
    private AlbumListAdapter mAlbumAdapter;
    private String mChannel;
    private SingerData mSingerData;
    private SingerHeader mSingerHeader;
    private String mSingerName;
    private SongListAdapter mSongAdapter;

    public SingerDetailFragmentNew(String str) {
        this.mSingerName = str;
        setGroupID(MediaStorage.GROUP_ID_ONLINE_TEMPORARY);
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment, com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mChannel = arguments.getString(SingerCategoryHotDetailFragment.KEY_CHANNEL);
            this.mSingerData = (SingerData) arguments.getSerializable("key_data");
        }
        this.mSongAdapter = new SongListAdapter(getActivity(), getGroupID());
        this.mSongAdapter.setModule(getModule());
        this.mSongAdapter.setOrigin(getOrigin());
        this.mAlbumAdapter = new AlbumListAdapter(getActivity());
        if (this.mSingerData != null) {
            setPage(this.mSingerData.getName());
        }
        this.mSongAdapter.setOnItemClickListener(new SongListAdapter.OnItemClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.singer.SingerDetailFragmentNew.1
            @Override // com.sds.android.ttpod.adapter.p075f.SongListAdapter.InterfaceC1003a
            /* renamed from: a */
            public void onItemClick(MediaItem mediaItem, View view, MediaItemMenuHolder mediaItemMenuHolder, int position) {
                ListViewUtils.collapseActionViewDelayed(SingerDetailFragmentNew.this.mListView);
            }
        });
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        new Handler().postDelayed(new Runnable() { // from class: com.sds.android.ttpod.fragment.main.findsong.singer.SingerDetailFragmentNew.2
            @Override // java.lang.Runnable
            public void run() {
                SingerDetailFragmentNew.this.requestSingerImage();
            }
        }, 200L);
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment, com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getActionBarController().updateContent20((CharSequence) this.mSingerName);
        this.mListView.setItemExpandCollapseListener(this);
    }

    private void updateMediaItemView(MediaItemViewHolder mediaItemViewHolder, int i, boolean z) {
        if (z && i < this.mSongAdapter.getCount()) {
            ((MediaItemMenuHolder) mediaItemViewHolder.getExpandable().getTag()).handleMediaItem2(this.mSongAdapter.getItem(i));
        }
        mediaItemViewHolder.getMenuView().setText(z ? R.string.icon_arrow_top : R.string.icon_arrow_down);
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter.InterfaceC2279a
    public void onExpand(View view, int i) {
        updateMediaItemView((MediaItemViewHolder) ((View) view.getParent()).getTag(), i, true);
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter.InterfaceC2279a
    public void onCollapse(View view, int i) {
        View view2;
        if (view != null && (view2 = (View) view.getParent()) != null) {
            updateMediaItemView((MediaItemViewHolder) view2.getTag(), i, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        Class<?> cls = getClass();
        map.put(CommandID.UPDATE_SINGER_SONG_LIST, ReflectUtils.loadMethod(cls, "updateSingerSongList", MediaItemListResult.class));
        map.put(CommandID.UPDATE_SEARCH_ALBUM_FINISHED, ReflectUtils.loadMethod(cls, "updateSearchAlbum", AlbumItemsResult.class));
        map.put(CommandID.UPDATE_PLAYING_MEDIA_INFO, ReflectUtils.loadMethod(cls, "updatePlayingMediaInfo", new Class[0]));
        map.put(CommandID.PLAY_MEDIA_CHANGED, ReflectUtils.loadMethod(cls, "playMediaChanged", new Class[0]));
        map.put(CommandID.UPDATE_FAVORITE_CHANGED, ReflectUtils.loadMethod(cls, "updateFavoriteChanged", new Class[0]));
    }

    public void updateSingerSongList(MediaItemListResult mediaItemListResult) {
        if (isViewAccessAble()) {
            ArrayList<MediaItem> getDataList = mediaItemListResult.getDataList();
            updateStateView(0, mediaItemListResult.getCode(), getDataList, mediaItemListResult.getExtra().getAllPage());
            if (getState(mediaItemListResult.getCode(), getDataList) == StateView.ResultStatus.SUCCESS) {
                if (getPager(0).getCurrentPage() > 1) {
                    this.mSongAdapter.getMediaItems().addAll(getDataList);
                    LogUtils.debug(TAG, "updateMediaList SYNC_NET_TEMPORARY_GROUP " + this.mSongAdapter.getMediaItems());
                    CommandCenter.getInstance().execute(new Command(CommandID.APPEND_NET_TEMPORARY_MEDIA_ITEMS, getDataList));
                } else {
                    this.mSongAdapter.setMediaItems(getDataList);
                }
                if (this.mTab == 0) {
                    this.mSongAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    public void updatePlayingMediaInfo() {
        notifyDataSetChanged();
    }

    public void updateSearchAlbum(AlbumItemsResult albumItemsResult) {
        if (isViewAccessAble()) {
            updateStateView(1, albumItemsResult.getCode(), albumItemsResult.getDataList(), albumItemsResult.getAllPage());
            if (getState(albumItemsResult.getCode(), albumItemsResult.getDataList()) == StateView.ResultStatus.SUCCESS) {
                if (getPager(1).getCurrentPage() > 1) {
                    this.mAlbumAdapter.getAlbumItemList().addAll(albumItemsResult.getDataList());
                } else {
                    this.mAlbumAdapter.setAlbumItemList(albumItemsResult.getDataList());
                }
                if (1 == this.mTab) {
                    this.mAlbumAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    public void playMediaChanged() {
        this.mSongAdapter.setLocalGroupId(Preferences.getLocalGroupId());
        this.mSongAdapter.setMediaId(Preferences.getMediaId());
        if (StringUtils.equals(getGroupID(), this.mSongAdapter.getLocalGroupId())) {
            notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    protected SingerHeader initHeaderSingerView() {
        this.mSingerHeader = new SingerHeader(getActivity(), this.mSingerName, this.mSingerData == null ? "" : ArtistUtils.getSingerPicUrl(this.mSingerData.getId()));
        return this.mSingerHeader;
    }

    @Override // com.sds.android.ttpod.fragment.base.ActionBarFragment
    protected boolean needSearchAction() {
        return false;
    }

    public void updateFavoriteChanged() {
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment, com.sds.android.ttpod.fragment.base.SlidingClosableFragment, com.sds.android.ttpod.fragment.base.ActionBarFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        if (this.mSingerHeader != null) {
            notifyDataSetChanged();
        }
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    protected List<TabPagerAdapter.ItemHolder2> onBuildTabBinders() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TabPagerAdapter.ItemHolder2(0L, R.string.singer_tab_songs, 0));
        arrayList.add(new TabPagerAdapter.ItemHolder2(1L, R.string.singer_tab_albums, 0));
        return arrayList;
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    protected BaseAdapter getAdapter(int i) {
        if (i == 0) {
            return this.mSongAdapter;
        }
        return this.mAlbumAdapter;
    }

    private void requestSongs(int i) {
        LogUtils.debug(TAG, "requestDataList mSingerName=" + this.mSingerName + ", page=" + i);
        CommandCenter.getInstance().execute(new Command(CommandID.GET_SINGER_SONG_LIST, this.mSingerName, Integer.valueOf(i)));
    }

    private void requestAlbums(String str, int i, int i2) {
        LogUtils.debug(TAG, "search album, word: " + str + ",page: " + i + ",pageSize: " + i2);
        CommandCenter.getInstance().execute(new Command(CommandID.START_SEARCH_ALBUM, str, Integer.valueOf(i), Integer.valueOf(i2), ""));
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    protected void onItemClick(int i, AdapterView<?> adapterView, View view, int i2, long j) {
        if (i == 0) {
            onSongItemClick(adapterView, view, i2, j);
        } else {
            onAlbumItemClick(adapterView, view, i2, j);
        }
    }

    private void onSongItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListViewUtils.collapseActionViewDelayed(this.mListView);
        this.mSongAdapter.executeResume2(i, onListStatistic());
        Preferences.setOnlineMediaListGroupName(OnlinePlayingGroupUtils.buildText3(this.mSingerData));
        MediaItem item = this.mSongAdapter.getItem(i);
        if (this.mSingerData != null && item != null) {
            //MusicLibraryStatistic.m5068a(this.mSingerData.getId(), this.mSingerData.getName());
            //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_ONLINE_SONG_LIST_ITEM.getValue(), this.mSingerData.getName(), String.valueOf(SPage.PAGE_NONE.getValue())).append("song_id", item.getSongID()).append(BaseFragment.KEY_SONG_LIST_ID, Integer.valueOf(this.mSingerData.getId())).append("position", Integer.valueOf(i + 1)).post();
        }
    }

    protected boolean onListStatistic() {
        return false;
    }

    private void onAlbumItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        AlbumItem item = this.mAlbumAdapter.getItem(i);
        if (item != null) {
            SingerAlbumDetailFragmentNew singerAlbumDetailFragmentNew = new SingerAlbumDetailFragmentNew(item);
            singerAlbumDetailFragmentNew.setArguments(getArguments());
            launchFragment(singerAlbumDetailFragmentNew);
            if (this.mSingerData != null) {
                //new SUserEvent("PAGE_CLICK", SAction.ACTION_SINGER_NAME_ALBUM.getValue(), this.mSingerData.getName(), item.getName()).append("song_album_id", Long.valueOf(item.getId())).append("position", Integer.valueOf(i + 1)).post();
            }
        }
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    protected boolean onItemLongClick(int i, AdapterView<?> adapterView, View view, int i2, long j) {
        if (i == 0) {
            onSongItemLongClick(adapterView, view, i2, j);
            return true;
        }
        return true;
    }

    private void onSongItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        //OnlineMediaStatistic.m5053a(i + 1);
        this.mSongAdapter.download(this.mSongAdapter.getItem(i));
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    protected void onRequestData(int i, int i2) {
        if (i == 0) {
            requestSongs(i2);
        } else {
            requestAlbums(this.mSingerName, i2, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.singer.SingerTabFragment
    public void showLastPageFooterText() {
        super.showLastPageFooterText();
        if (this.mTab == 1 && this.mFooterView != null) {
            this.mFooterView.updateContent(getString(R.string.count_of_album, Integer.valueOf(this.mAlbumAdapter.getCount())));
        }
    }
}
