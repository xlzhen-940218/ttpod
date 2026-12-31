package com.sds.android.ttpod.widget.mediamenu;

import android.app.Activity;
import android.view.View;
import com.sds.android.cloudapi.ttpod.data.MVOnlineData;
import com.sds.android.ttpod.fragment.main.findsong.MvManager;
import com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack;
import com.sds.android.ttpod.fragment.main.findsong.OnlineMVFragment;
import com.sds.android.ttpod.utils.ListViewUtils;
import com.sds.android.ttpod.widget.expandablelist.ActionExpandableListView;

/* renamed from: com.sds.android.ttpod.widget.mediamenu.b */
/* loaded from: classes.dex */
public class OnOnlineMVDownloadClickListener implements View.OnClickListener {

    /* renamed from: a */
    private Activity activity;

    /* renamed from: b */
    private MVOnlineData mvOnlineData;

    /* renamed from: c */
    private ActionExpandableListView actionExpandableListView;

    public OnOnlineMVDownloadClickListener(Activity activity, MVOnlineData mVOnlineData, ActionExpandableListView actionExpandableListView) {
        this.activity = activity;
        this.mvOnlineData = mVOnlineData;
        this.actionExpandableListView = actionExpandableListView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ListViewUtils.collapseActionViewDelayed(this.actionExpandableListView);
        if (this.mvOnlineData != null && this.activity != null) {
            //MVStatistic.m5070d();
            MvManager.showMv(this.activity, new MvPopupDialogCallBack() { // from class: com.sds.android.ttpod.widget.mediamenu.b.1
                @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                /* renamed from: a */
                public void onSuccess() {
                    OnlineMVFragment.downloadMv(OnOnlineMVDownloadClickListener.this.activity, OnOnlineMVDownloadClickListener.this.mvOnlineData);
                }

                @Override // com.sds.android.ttpod.fragment.main.findsong.MvPopupDialogCallBack
                /* renamed from: b */
                public void performAction13() {
                }
            }, 1);
        }
    }
}
