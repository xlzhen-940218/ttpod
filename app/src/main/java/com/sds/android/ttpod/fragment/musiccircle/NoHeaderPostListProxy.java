package com.sds.android.ttpod.fragment.musiccircle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.widget.StateView;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateListView;

/* renamed from: com.sds.android.ttpod.fragment.musiccircle.a */
/* loaded from: classes.dex */
public class NoHeaderPostListProxy {

    /* renamed from: a */
    private DragUpdateListView musiccircleDragupdateListview;

    /* renamed from: b */
    private StateView discoveryLoadingview;

    /* renamed from: c */
    private View loadingviewFailed;

    /* renamed from: d */
    private View.OnClickListener onClickListener;

    /* renamed from: e */
    private DragUpdateHelper.ActionCallback24 actionCallback24;

    public NoHeaderPostListProxy(View.OnClickListener onClickListener, DragUpdateHelper.ActionCallback24 interfaceC2273c) {
        this.onClickListener = onClickListener;
        this.actionCallback24 = interfaceC2273c;
    }

    /* renamed from: a */
    public View inflateMusiccircleNoHeaderPostListLayout(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.musiccircle_no_header_post_list_layout, viewGroup, false);
        this.discoveryLoadingview = (StateView) inflate.findViewById(R.id.discovery_loadingview);
        this.musiccircleDragupdateListview = (DragUpdateListView) this.discoveryLoadingview.findViewById(R.id.musiccircle_dragupdate_listview);
        this.musiccircleDragupdateListview.setOnStartRefreshListener(this.actionCallback24);
        this.loadingviewFailed = this.discoveryLoadingview.findViewById(R.id.loadingview_failed);
        this.loadingviewFailed.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.fragment.musiccircle.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NoHeaderPostListProxy.this.discoveryLoadingview.setState(StateView.ResultStatus.LOADING);
                if (EnvironmentUtils.DeviceConfig.isConnected()) {
                    if (NoHeaderPostListProxy.this.onClickListener != null) {
                        NoHeaderPostListProxy.this.onClickListener.onClick(view);
                        return;
                    }
                    return;
                }
                NoHeaderPostListProxy.this.discoveryLoadingview.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.fragment.musiccircle.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NoHeaderPostListProxy.this.handleResultStatus(StateView.ResultStatus.FAILED);
                        PopupsUtils.updateContent((int) R.string.network_error);
                    }
                }, 200L);
            }
        });
        return inflate;
    }

    /* renamed from: a */
    public ListView getMusiccircleDragupdateListview() {
        return this.musiccircleDragupdateListview;
    }

    /* renamed from: a */
    public void handleResultStatus(StateView.ResultStatus enumC2248b) {
        if (this.discoveryLoadingview != null) {
            this.discoveryLoadingview.setState(enumC2248b);
        }
    }

    /* renamed from: b */
    public StateView getDiscoveryLoadingview() {
        return this.discoveryLoadingview;
    }

    /* renamed from: c */
    public void performAction() {
        if (this.musiccircleDragupdateListview != null) {
            this.musiccircleDragupdateListview.performAction();
        }
    }
}
