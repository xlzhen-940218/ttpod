package com.sds.android.ttpod.fragment.main.list;

import android.app.Activity;
import android.content.Context;
import android.view.View;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p086c.DownloadMenuHandler;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.EditTextDialog;
import com.sds.android.ttpod.component.video.VideoPlayManager;
import com.sds.android.ttpod.fragment.main.findsong.MvManager;
import com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.expandablelist.ActionExpandableListView;

/* renamed from: com.sds.android.ttpod.fragment.main.list.d */
/* loaded from: classes.dex */
public abstract class MediaItemMenuClickStub implements View.OnClickListener {

    /* renamed from: a */
    private Activity activity;

    /* renamed from: b */
    private ActionExpandableListView actionExpandableListView;

    /* renamed from: c */
    private MediaItem mediaItem2;

    /* renamed from: d */
    private int stateValue;

    /* renamed from: a */
    protected abstract void performAction73();

    /* renamed from: a */
    protected abstract void handleMediaItem7(MediaItem mediaItem);

    /* renamed from: b */
    protected abstract void handleMediaItem6(MediaItem mediaItem);

    public MediaItemMenuClickStub(Activity activity, ActionExpandableListView actionExpandableListView, MediaItem mediaItem, int i) {
        this.activity = activity;
        this.actionExpandableListView = actionExpandableListView;
        this.mediaItem2 = mediaItem;
        this.stateValue = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ListViewUtils.collapseActionViewDelayed(this.actionExpandableListView);
        //SUserUtils.m4958a(this.f5424d);
        int id = view.getId();
        if (id == R.id.media_menu_add) {
            PopupsUtils.handleContext(this.activity, Cache.getInstance().getCustomGroupItems(), this.mediaItem2, (ActionItem.ActionCallback) null, (BaseDialog.OnClickListener<EditTextDialog>) null);
            //LocalStatistic.m5144aJ();
            //m5442a(SAction.ACTION_RIGHT_MENU_ADD_TO, SPage.PAGE_DIALOG_ADD_SONG);
        } else if (id == R.id.media_menu_delete) {
            handleMediaItem6(this.mediaItem2);
            //m5442a(SAction.ACTION_RIGHT_MENU_DELETE, SPage.PAGE_DIALOG_DELETE);
        } else if (id == R.id.media_menu_download) {
            new DownloadMenuHandler(this.activity).savePreferenceValue(this.mediaItem2, null);
        } else if (id == R.id.media_menu_favor) {
            performAction73();
        } else if (id == R.id.media_menu_more) {
            handleMediaItem7(this.mediaItem2);
            //m5442a(SAction.ACTION_RIGHT_MENU_MORE, SPage.PAGE_DIALOG_MORE);
        } else if (id == R.id.media_menu_mv) {
            final MediaItem mediaItem = this.mediaItem2;
            MvManager.showMv(this.activity, new MvPopupDialogCallBack() { // from class: com.sds.android.ttpod.fragment.main.list.d.1
                @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                /* renamed from: a */
                public void onSuccess() {
                    VideoPlayManager.playVideo(MediaItemMenuClickStub.this.activity, mediaItem);
                }

                @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                /* renamed from: b */
                public void performAction13() {
                    MvManager.executeAddDownloadTask(mediaItem);
                }
            }, 0);
            //m5442a(SAction.ACTION_RIGHT_MENU_MV, SPage.PAGE_NONE);
        } else if (id == R.id.media_menu_ring) {
            PopupsUtils.getListDialog4((Context) this.activity, this.mediaItem2);
            //m5442a(SAction.ACTION_RIGHT_MENU_RING, SPage.PAGE_DIALOG_RING);
        } else if (id == R.id.media_menu_share) {
            PopupsUtils.shareMediaItem(this.activity, this.mediaItem2);
            //m5442a(SAction.ACTION_RIGHT_MENU_SHARE, SPage.PAGE_DIALOG_SHARE);
        }
    }

    /* renamed from: a */
   
}
