package com.sds.android.ttpod.component.p087d;

import android.content.Context;
import android.view.View;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsListAdapter;
import com.sds.android.ttpod.component.p087d.p088a.ActionListDialog;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a */
/* loaded from: classes.dex */
public class ActionListAdapter extends PopupsListAdapter<ActionItem> {

    /* renamed from: a */
    private ActionListDialog.ActionCallback actionCallback;

    /* renamed from: b */
    private View.OnClickListener onClickListener;

    public ActionListAdapter(Context context, List<ActionItem> list) {
        super(context, list);
        this.onClickListener = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActionItem actionItem = (ActionItem) view.getTag();
                List<ActionItem> b = ActionListAdapter.this.getMList();
                b.remove(actionItem);
                ActionListAdapter.this.refreshListData2(b);
                if (ActionListAdapter.this.actionCallback != null) {
                    ActionListAdapter.this.actionCallback.handleActionItem(actionItem);
                }
            }
        };
    }

    /* renamed from: a */
    public void setActionCallback(ActionListDialog.ActionCallback interfaceC1142a) {
        this.actionCallback = interfaceC1142a;
    }

    @Override // com.sds.android.ttpod.component.p087d.PopupsListAdapter
    /* renamed from: a */
    protected int computeValue() {
        return R.layout.popups_action_list_item;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.p087d.PopupsListAdapter
    /* renamed from: a */
    public void setupClickListeners(PopupsListAdapter.ViewHolder c1171a) {
        super.setupClickListeners(c1171a);
        c1171a.getTvAction().setOnClickListener(this.onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.p087d.PopupsListAdapter
    /* renamed from: a */
    public void handleC1171a(PopupsListAdapter.ViewHolder c1171a, ActionItem actionItem) {
        super.handleC1171a(c1171a,  actionItem);
        c1171a.getTvAction().setTag(actionItem);
    }
}
