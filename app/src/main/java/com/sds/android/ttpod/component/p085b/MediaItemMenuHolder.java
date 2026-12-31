package com.sds.android.ttpod.component.p085b;

import android.graphics.Color;
import android.view.View;


import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.utils.FavoriteUtils;
import com.sds.android.ttpod.widget.mediamenu.MediaMenuLayout;

/* renamed from: com.sds.android.ttpod.component.b.f */
/* loaded from: classes.dex */
public class MediaItemMenuHolder {

    /* renamed from: a */
    private ActionCallback actionCallback;

    /* renamed from: b */
    private MediaMenuLayout mediaMenuLayout;

    /* compiled from: MediaItemMenuHolder.java */
    /* renamed from: com.sds.android.ttpod.component.b.f$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleMediaItem3(MediaItem mediaItem, boolean z);
    }

    public MediaItemMenuHolder(View view) {
        this.mediaMenuLayout = null;
        if (view instanceof MediaMenuLayout) {
            this.mediaMenuLayout = (MediaMenuLayout) view;
        }
    }

    /* renamed from: a */
    public MediaMenuLayout getMediaMenuLayout() {
        return this.mediaMenuLayout;
    }

    /* renamed from: a */
    public void handleOnClickListener(View.OnClickListener onClickListener) {
        if (this.mediaMenuLayout != null && this.mediaMenuLayout.getVisibility() == View.VISIBLE) {
            this.mediaMenuLayout.setMenuItemClickListener(onClickListener);
        }
    }

    /* renamed from: a */
    public void handleMediaItem2(MediaItem mediaItem) {
        boolean z = true;
        boolean hasOutList = mediaItem.hasOutList();
        boolean z2 = !StringUtils.isEmpty(mediaItem.getLocalDataSource());
        this.mediaMenuLayout.updateContent(R.id.media_menu_favor, !hasOutList);
        if (this.mediaMenuLayout != null && this.mediaMenuLayout.getVisibility() == View.VISIBLE) {
            this.mediaMenuLayout.updateContent(R.id.media_menu_share, !hasOutList);
            MediaMenuLayout mediaMenuLayout = this.mediaMenuLayout;
            if (!mediaItem.containMV() || z2) {
                z = false;
            }
            mediaMenuLayout.updateContent(R.id.media_menu_mv, z);
        }
        updateContent(mediaItem.getFav());
    }

    /* renamed from: b */
    public void handleMediaItem(MediaItem mediaItem) {
        boolean z = true;
        boolean z2 = !StringUtils.isEmpty(mediaItem.getLocalDataSource());
        if (this.mediaMenuLayout != null && this.mediaMenuLayout.getVisibility() == View.VISIBLE) {
            this.mediaMenuLayout.updateContent(R.id.media_menu_delete, z2);
            this.mediaMenuLayout.updateContent(R.id.media_menu_add, z2);
            this.mediaMenuLayout.updateContent(R.id.media_menu_ring, z2);
            this.mediaMenuLayout.updateContent(R.id.media_menu_more, z2);
            this.mediaMenuLayout.updateContent(R.id.media_menu_download, !z2);
            this.mediaMenuLayout.updateContent(R.id.media_menu_share, !z2);
            MediaMenuLayout mediaMenuLayout = this.mediaMenuLayout;
            if (!mediaItem.containMV() || z2) {
                z = false;
            }
            mediaMenuLayout.updateContent(R.id.media_menu_mv, z);
        }
        updateContent(mediaItem.getFav());
    }

    /* renamed from: a */
    private void updateContent(boolean z) {
        IconTextView iconTextView;
        if (this.mediaMenuLayout != null && this.mediaMenuLayout.getVisibility() == View.VISIBLE && (iconTextView = (IconTextView) this.mediaMenuLayout.getViewValue(R.id.media_menu_favor_icon)) != null) {
            iconTextView.setChecked(z);
            iconTextView.setTextColor(z ? Color.parseColor("#FF617C") : Color.parseColor("#FFFFFF"));
        }
    }

    /* renamed from: a */
    public void favority(MediaItem mediaItem, int i) {
        if (!mediaItem.isThirdParty()) {
            boolean fav = mediaItem.getFav();
            if (mediaItem.isOnline() && Preferences.getUserInfo() == null) {
                updateContent(false);
                EntryUtils.launchLogin(true);
                //m6978a(SPage.PAGE_CIRCLE_LOGIN, mediaItem, false);
                return;
            }
            mediaItem.setFav(!fav);
            if (!fav) {
                FavoriteUtils.addFavorite(mediaItem, true);
            } else {
                FavoriteUtils.removeFavorite(mediaItem, false);
            }
            //OnlineMediaStatistic.m5053a(i + 1);
            if (this.actionCallback != null) {
                this.actionCallback.handleMediaItem3(mediaItem, !fav);
            }
            updateContent(mediaItem.getFav());
            //m6978a(SPage.PAGE_NONE, mediaItem, fav ? false : true);
            return;
        }
        updateContent(false);
        PopupsUtils.showPopup2("第三方无法歌曲不能收藏！");
    }

    /* renamed from: a */


    /* renamed from: a */
    public void setActionCallback(ActionCallback interfaceC1136a) {
        this.actionCallback = interfaceC1136a;
    }
}
