package com.sds.android.ttpod.fragment.main.list;

import android.graphics.drawable.AnimationDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.view.AnimationImageView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.AsyncLoadMediaItemList;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.utils.ThemeUtils;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public class PlayerMediaListFragment extends PlayingFragment {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.list.PlayingFragment, com.sds.android.ttpod.fragment.main.list.MediaListFragment, com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment, com.sds.android.ttpod.framework.base.BaseFragment
    public void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        super.onLoadCommandMap(map);
        map.put(CommandID.ON_PLAYING_PANEL_SHOW, ReflectUtils.loadMethod(getClass(), "scrollToPlayingRow", new Class[0]));
    }

    @Override // com.sds.android.ttpod.fragment.main.list.PlayingFragment, com.sds.android.ttpod.fragment.main.list.MediaListFragment, com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment
    protected boolean isAZSideBarEnable() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.list.PlayingFragment, com.sds.android.ttpod.fragment.main.list.MediaListFragment, com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment
    public void configListFooterView(View view) {
    }

    @Override // com.sds.android.ttpod.fragment.main.list.MediaListFragment, com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment
    protected View onCreateListFooterView(LayoutInflater layoutInflater) {
        return null;
    }

    @Override // com.sds.android.ttpod.fragment.main.list.MediaListFragment
    public void updateAsyncloadMediaItemList(String str, AsyncLoadMediaItemList asyncLoadMediaItemList) {
        super.updateAsyncloadMediaItemList(str, asyncLoadMediaItemList);
        if (str.equals(this.mGroupID)) {
            this.mListView.setFastScrollEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.list.MediaListFragment, com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment
    public View onCreateFailedView(LayoutInflater layoutInflater) {
        View onCreateFailedView = super.onCreateFailedView(layoutInflater);
        onCreateFailedView.setEnabled(false);
        return onCreateFailedView;
    }

    @Override // com.sds.android.ttpod.fragment.main.list.MediaListFragment
    protected void configNoDataView(IconTextView iconTextView, TextView textView, TextView textView2) {
        iconTextView.setText(R.string.icon_no_playing);
        textView.setText(R.string.no_song_playing);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.fragment.main.list.MediaListFragment, com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment
    public View getMediaItemView(MediaItem mediaItem, View view, ViewGroup viewGroup, int i) {
        if (view == null) {
            view = getLayoutInflater(null).inflate(R.layout.player_media_list_item, (ViewGroup) null);
            view.setTag(new CustomThemeObserver4(view));
        }
        bindView((CustomThemeObserver4) view.getTag(), mediaItem);
        return view;
    }

    private void bindView(CustomThemeObserver4 c1669a, MediaItem mediaItem) {
        c1669a.getTitleView4().setText(mediaItem.getTitle());
        c1669a.getMediaItemSinger().setText(mediaItem.getArtist());
        c1669a.updateContent47(StringUtils.equals(this.mGroupID, Preferences.getLocalGroupId()) && StringUtils.equals(Preferences.getMediaId(), mediaItem.getID()), this.mPlayStatus);
        c1669a.notifyThemeChanged(ThemeUtils.getSkinProtocolPath());
    }

    @Override // com.sds.android.ttpod.fragment.main.list.AbsMediaListFragment, com.sds.android.ttpod.framework.base.BaseFragment, com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        ThemeUtils.bindViewWithFallback(this.mListView, ThemeElement.PLAYER_MUSIC_LIST_SEPARATOR, ThemeElement.COMMON_SEPARATOR);
        ThemeUtils.applyPlayerMusicListTheme(this.mFailedView);
    }

    public void scrollToPlayingRow() {
        selectRow(SupportFactory.getInstance(BaseApplication.getApplication()).getCurrentPlayIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.fragment.main.list.PlayerMediaListFragment$a */
    /* loaded from: classes.dex */
    public class CustomThemeObserver4 extends ThemeManager.ThemeObserver {

        /* renamed from: b */
        private View view18;

        /* renamed from: c */
        private TextView titleView4;

        /* renamed from: d */
        private TextView mediaItemSinger;

        /* renamed from: e */
        private AnimationImageView playIcon;

        public CustomThemeObserver4(View view) {
            this.view18 = view;
            this.titleView4 = (TextView) view.findViewById(R.id.title_view);
            this.mediaItemSinger = (TextView) view.findViewById(R.id.media_item_singer);
            this.playIcon = (AnimationImageView) view.findViewById(R.id.play_icon);
        }

        /* renamed from: b */
        public TextView getTitleView4() {
            return this.titleView4;
        }

        /* renamed from: c */
        public TextView getMediaItemSinger() {
            return this.mediaItemSinger;
        }

        /* renamed from: a */
        public void updateContent47(boolean z, PlayStatus playStatus) {
            this.view18.setSelected(z);
            if (z) {
                this.playIcon.setVisibility(View.VISIBLE);
                AnimationDrawable createSpectrumAnimationDrawable = ThemeUtils.createSpectrumAnimationDrawable();
                if (createSpectrumAnimationDrawable.getNumberOfFrames() == 0) {
                    createSpectrumAnimationDrawable = (AnimationDrawable) PlayerMediaListFragment.this.getResources().getDrawable(R.drawable.xml_spectrum_animation);
                    int dimensionPixelSize = PlayerMediaListFragment.this.getResources().getDimensionPixelSize(R.dimen.spectrum_padding);
                    this.playIcon.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                } else {
                    this.playIcon.setPadding(0, 0, 0, 0);
                }
                this.playIcon.setAnimationDrawable(createSpectrumAnimationDrawable);
                boolean z2 = playStatus == PlayStatus.STATUS_PLAYING;
                this.playIcon.startAnim();
                if (!z2) {
                    this.playIcon.stopAnim();
                    return;
                }
                return;
            }
            this.playIcon.setVisibility(View.INVISIBLE);
            this.playIcon.stopAnim();
        }

        @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.ThemeObserver
        /* renamed from: a */
        public void onThemeLoaded() {
            ThemeManager.applyTheme(this.view18, ThemeElement.PLAYER_MUSIC_LIST_BACKGROUND);
            ThemeManager.applyTheme(this.titleView4, ThemeElement.PLAYER_MUSIC_LIST_TEXT);
            ThemeManager.applyTheme(this.mediaItemSinger, ThemeElement.PLAYER_MUSIC_LIST_SUB_TEXT);
        }
    }
}
