package com.sds.android.ttpod.fragment.main.findsong;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.MusicRank;
import com.sds.android.cloudapi.ttpod.result.MusicRanksResult;


import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.adapter.p073e.OnlinePlayStatus;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.component.p086c.DownloadMenuHandler;
import com.sds.android.ttpod.component.p086c.OnlinePlayingGroupUtils;
import com.sds.android.ttpod.fragment.main.ResultHelper;
import com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.MediaItemListResult;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.p106a.ListUtils;
import com.sds.android.ttpod.framework.p106a.ViewUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.widget.RectangleImageView;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class RankDetailFragment extends ImageHeaderMusicListFragment {
    private MusicRank mMusicRank;
    private OnlinePlayStatus mOnlinePlayStatus;
    private ViewHolder18 mRankDetailHeader = new ItemHolder10();
    private MediaItemListResult mResult;

    public RankDetailFragment(MusicRank musicRank) {
        this.mMusicRank = musicRank;
        setPlayingGroupName(OnlinePlayingGroupUtils.buildText6(musicRank));
    }

    public RankDetailFragment(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("rank id can NOT be negative: Rank id = " + i);
        }
        this.mMusicRank = new MusicRank();
        this.mMusicRank.setId(i);
        CommandCenter.getInstance().execute(new Command(CommandID.GET_MUSIC_RANKS, getRequestId()));
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.UPDATE_RANK_MUSIC_LIST, ReflectUtils.loadMethod(getClass(), "updateRankDetailResult", MediaItemListResult.class, String.class));
        map.put(CommandID.UPDATE_MUSIC_RANKS, ReflectUtils.loadMethod(getClass(), "updateMusicRanks", MusicRanksResult.class, String.class));
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    public void updatePlayStatus(PlayStatus playStatus) {
        if (playStatus != null) {
            this.mOnlinePlayStatus = OnlinePlayStatus.from(playStatus);
            this.mRankDetailHeader.updateContent67(this.mOnlinePlayStatus == OnlinePlayStatus.PLAYING && isPlayingItem());
        }
    }

    public void updateMusicRanks(MusicRanksResult musicRanksResult, String str) {
        if (musicRanksResult.isSuccess() && str != null && str.equals(getRequestId())) {
            Iterator<MusicRank> it = musicRanksResult.getDataList().iterator();
            while (it.hasNext()) {
                MusicRank next = it.next();
                if (next.getId() == this.mMusicRank.getId()) {
                    this.mMusicRank = next;
                    setupListHeader();
                    setPlayingGroupName(OnlinePlayingGroupUtils.buildText6(this.mMusicRank));
                    return;
                }
            }
        }
    }

    public void updateRankDetailResult(MediaItemListResult mediaItemListResult, String str) {
        if (str != null && str.equals(getRequestId())) {
            this.mResult = mediaItemListResult;
            ResultHelper.handleILoadFinished(this, mediaItemListResult, new ResultHelper.ActionCallback<MediaItemListResult>() { // from class: com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.1
                @Override // com.sds.android.ttpod.fragment.main.ResultHelper.InterfaceC1510a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void handleFindSongModuleResult(MediaItemListResult mediaItemListResult2) {
                    RankDetailFragment.this.updateRankDetailData(mediaItemListResult2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRankDetailData(MediaItemListResult mediaItemListResult) {
        if (mediaItemListResult != null) {
            updateData(mediaItemListResult.getDataList(), Integer.valueOf(mediaItemListResult.getExtra().getAllPage()));
        }
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadFinished() {
        super.onLoadFinished();
        updateRankDetailData(this.mResult);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    public void doStatisticMediaClick(MediaItem mediaItem) {
        super.doStatisticMediaClick(mediaItem);
        Preferences.setOnlineMediaListGroupName(OnlinePlayingGroupUtils.buildText6(this.mMusicRank));
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    protected void doStatiticFavorite(MediaItem mediaItem, boolean z) {
        int indexOf;
        if (this.mOnlineMediaListFragment != null) {
            List<MediaItem> mediaItemList = this.mOnlineMediaListFragment.getMediaItemList();
            if (ListUtils.isNotEmpty(mediaItemList) && (indexOf = mediaItemList.indexOf(mediaItem)) > -1) {
               // RankStatistic.m4963a(this.mMusicRank.getTitle(), z, indexOf + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    public void onDownloadButtonClick() {
        super.onDownloadButtonClick();
        if (getActivity() != null) {
            new DownloadMenuHandler(getActivity()).showActionPopup(this.mediaItemList);
        }
        //StatisticUtils.m4917a(295, (int) 65537, 1L);
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        super.onThemeLoaded();
        this.mRankDetailHeader.applyThemeStyle17();
    }

    @Override // com.sds.android.ttpod.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRankDetailHeader.performAction74();
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    protected void setupListHeader() {
        if (this.mRankDetailHeader instanceof ItemHolder10) {
            this.mRankDetailHeader = new ViewHolder18(getActivity());
            this.mRankDetailHeader.setupClickListeners8(new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (RankDetailFragment.this.isPlayingItem()) {
                        RankDetailFragment.this.mRankDetailHeader.updateContent66(RankDetailFragment.this.mOnlinePlayStatus == OnlinePlayStatus.PLAYING);
                    }
                    RankDetailFragment.this.togglePlayMedia(0L);
                    RankDetailFragment.this.onPlayButtonClick();
                }
            });
            this.mOnlineMediaListFragment.getListView().addHeaderView(this.mRankDetailHeader.getLayout());
        }
        setTitle(this.mMusicRank.getTitle());
        this.mRankDetailHeader.handleMusicRank(this.mMusicRank);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    public void requestDataList(int i) {
        super.requestDataList(i);
        CommandCenter.getInstance().execute(new Command(CommandID.GET_RANK_MUSIC_LIST, Integer.valueOf(this.mMusicRank.getId()), Integer.valueOf(i), getRequestId()));
    }

    @Override // com.sds.android.ttpod.fragment.main.findsong.base.ImageHeaderMusicListFragment
    protected String onLoadTitleText() {
        return this.mMusicRank.getTitle();
    }



    /* JADX INFO: Access modifiers changed from: private */
    public void onPlayButtonClick() {
        Preferences.setOnlineMediaListGroupName(OnlinePlayingGroupUtils.buildText6(this.mMusicRank));
       // RankStatistic.m4967a(this.mMusicRank.getId(), this.mMusicRank.getTitle());
        //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_RANK_DETAIL_PLAY_ALL.getValue(), SPage.PAGE_RANK_DETAIL.getValue(), 0).append(BaseFragment.KEY_SONG_LIST_ID, Integer.valueOf(this.mMusicRank.getId())).append("title", this.mMusicRank.getTitle()).post();
    }



    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment$b */
    /* loaded from: classes.dex */
    public static class ViewHolder18 {

        /* renamed from: a */
        protected ImageView headerPictureImageView;

        /* renamed from: b */
        protected TextView headerDateTextView;

        /* renamed from: c */
        protected TextView headerSummaryTextView;

        /* renamed from: d */
        private ImageView headerPlayImageView;

        /* renamed from: e */
        private View headerImageLayout;

        public ViewHolder18() {
        }

        public ViewHolder18(Context context) {
            this.headerImageLayout = View.inflate(context, R.layout.find_song_list_image_header, null);
            this.headerDateTextView = (TextView) this.headerImageLayout.findViewById(R.id.find_song_list_image_header_date);
            this.headerPictureImageView = (ImageView) this.headerImageLayout.findViewById(R.id.find_song_list_image_header_pic);
            try {
                this.headerPictureImageView.setImageResource(R.drawable.img_background_ttpod_music_large_logo);
            } catch (Resources.NotFoundException e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            ((RectangleImageView) this.headerPictureImageView).setAspectRatio(1.88f);
            this.headerPlayImageView = (ImageView) this.headerImageLayout.findViewById(R.id.find_song_list_image_header_play);
            this.headerSummaryTextView = (TextView) this.headerImageLayout.findViewById(R.id.find_song_list_image_header_summary);
        }

        /* renamed from: c */
        public View getLayout() {
            return this.headerImageLayout;
        }

        /* renamed from: a */
        public void handleMusicRank(MusicRank musicRank) {
            this.headerSummaryTextView.setText(musicRank.getDetail());
            this.headerDateTextView.setText(musicRank.getTime());
            ImageCacheUtils.displayImage(this.headerPictureImageView, StringUtils.isEmpty(musicRank.getBigPicUrl()) ? musicRank.getPicUrl() : musicRank.getBigPicUrl(), DisplayUtils.getWidth(), DisplayUtils.getHeight() / 2, (int) R.drawable.img_background_ttpod_music_large_logo);
        }

        /* renamed from: a */
        public void updateContent67(boolean z) {
            this.headerPlayImageView.clearAnimation();
            this.headerPlayImageView.setEnabled(true);
            this.headerPlayImageView.setSelected(z);
        }

        /* renamed from: a */
        public void setupClickListeners8(View.OnClickListener onClickListener) {
            this.headerPlayImageView.setOnClickListener(onClickListener);
        }

        /* renamed from: b */
        public void updateContent66(boolean z) {
            this.headerPlayImageView.clearAnimation();
            this.headerPlayImageView.setSelected(z);
        }

        /* renamed from: a */
        public void applyThemeStyle17() {
            ThemeManager.applyTheme(this.headerImageLayout, ThemeElement.TILE_BACKGROUND);
            ThemeManager.applyTheme(this.headerSummaryTextView, ThemeElement.SONG_LIST_ITEM_TEXT);
        }

        /* renamed from: b */
        public void performAction74() {
            ViewUtils.clearBackgroundCallback(this.headerImageLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment$a */
    /* loaded from: classes.dex */
    public static final class ItemHolder10 extends ViewHolder18 {
        private ItemHolder10() {
        }

        @Override // com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.C1561b
        /* renamed from: a */
        public void handleMusicRank(MusicRank musicRank) {
        }

        @Override // com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.C1561b
        /* renamed from: a */
        public void updateContent67(boolean z) {
        }

        @Override // com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.C1561b
        /* renamed from: a */
        public void setupClickListeners8(View.OnClickListener onClickListener) {
        }

        @Override // com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.C1561b
        /* renamed from: b */
        public void updateContent66(boolean z) {
        }

        @Override // com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.C1561b
        /* renamed from: a */
        public void applyThemeStyle17() {
        }

        @Override // com.sds.android.ttpod.fragment.main.findsong.RankDetailFragment.C1561b
        /* renamed from: b */
        public void performAction74() {
        }
    }

    private String getRequestId() {
        return toString() + this.mMusicRank.getId();
    }
}
