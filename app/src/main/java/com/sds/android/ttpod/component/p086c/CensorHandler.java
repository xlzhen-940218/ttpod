package com.sds.android.ttpod.component.p086c;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;

import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.web.WebActivity;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.p088a.NoCopyrightDialog;
import com.sds.android.ttpod.fragment.WebFragment;
import com.sds.android.ttpod.framework.p106a.ListUtils;
import com.sds.android.ttpod.framework.p106a.p107a.SAction;
import com.sds.android.ttpod.framework.p106a.p107a.SPage;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.c.a */
/* loaded from: classes.dex */
public class CensorHandler {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private MediaItem mediaItem;

    public CensorHandler(Context context, MediaItem mediaItem) {
        if (context == null || mediaItem == null) {
            throw new IllegalArgumentException("Context or MediaItem can NOT be null!!");
        }
        this.context = context;
        this.mediaItem = mediaItem;
    }

    /* renamed from: a */
    public void performAction3() {
        List<ActionItem> getActionItemList = getActionItemList(this.mediaItem);
        switch (this.mediaItem.getCensorLevel()) {
            case 1:
                showPopup();
                return;
            case 2:
            default:
                handleActionItemList(getActionItemList);
                return;
            case 3:
                performAction();
                return;
            case 4:
                performAction2();
                return;
        }
    }

    /* renamed from: b */
    private void performAction2() {
    }

    /* renamed from: c */
    private void performAction() {
        ArrayList<OnlineMediaItem.OutListItem> outList = this.mediaItem.getOutList();
        if (!ListUtils.isEmpty(outList)) {
            openTargetActivity(outList.get(0));
        }
    }

    /* renamed from: a */
    private void handleActionItemList(List<ActionItem> list) {
        final NoCopyrightDialog noCopyrightDialog = new NoCopyrightDialog(this.context, list, this.mediaItem);
        noCopyrightDialog.setActionCallback2(new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.component.c.a.1
            @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
            /* renamed from: a */
            public void savePreferenceValue5(ActionItem actionItem, int i) {
                CensorHandler.this.openTargetActivity((OnlineMediaItem.OutListItem) actionItem.getDataValue());
                noCopyrightDialog.dismiss();
            }
        });
        noCopyrightDialog.show();
    }

    /* renamed from: d */
    private void showPopup() {
        new NoCopyrightDialog(this.context, new ArrayList(), this.mediaItem).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void openTargetActivity(OnlineMediaItem.OutListItem outListItem) {
        Intent intent = new Intent(this.context, WebActivity.class);
        intent.setData(Uri.parse(outListItem.getUrl()));
        intent.putExtra(WebFragment.EXTRA_TITLE, outListItem.getName());
        intent.putExtra(WebFragment.EXTRA_ENABLE_SLIDING_CLOSABLE, false);
        this.context.startActivity(intent);
        //SearchStatistic.m4941b(this.f3855b);
        //new SUserEvent("PAGE_CLICK", SAction.ACTION_CLICK_OUT_LIST.getValue(), String.valueOf(SPage.PAGE_DIALOG_COPYRIGHT.getValue()), outListItem.getName()).post();
    }

    /* renamed from: a */
    private List<ActionItem> getActionItemList(MediaItem mediaItem) {
        ArrayList<OnlineMediaItem.OutListItem> outList = mediaItem.getOutList();
        if (ListUtils.isEmpty(outList)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= outList.size()) {
                return arrayList;
            }
            OnlineMediaItem.OutListItem outListItem = outList.get(i2);
            if (!StringUtils.isEmpty(outListItem.getUrl())) {
                ActionItem actionItem = new ActionItem(i2, (int) R.drawable.img_setting_right_arrow, outListItem.getName());
                actionItem.setStateType2(ActionItem.StateType2.RIGHT_ICON);
                actionItem.getT3(outListItem);
                arrayList.add(actionItem);
            }
            i = i2 + 1;
        }
    }
}
