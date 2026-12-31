package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;

import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.ActionListAdapter;
import com.sds.android.ttpod.component.p087d.PopupsListAdapter;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.a */
/* loaded from: classes.dex */
public class ActionListDialog extends ListDialog<ActionItem> {

    /* renamed from: a */
    private ActionCallback actionCallback;

    /* renamed from: b */
    private ActionListAdapter actionListAdapter;

    /* compiled from: ActionListDialog.java */
    /* renamed from: com.sds.android.ttpod.component.d.a.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleActionItem(ActionItem actionItem);
    }

    public ActionListDialog(Context context, List<ActionItem> list, ActionCallback interfaceC1142a, OnClickListener<? extends ListDialog> onClickListener, OnClickListener<? extends ListDialog> onClickListener2) {
        super(context, list, onClickListener, onClickListener2);
        this.actionCallback = interfaceC1142a;
        this.actionListAdapter.setActionCallback(this.actionCallback);
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ListDialog
    /* renamed from: a */
    protected PopupsListAdapter<ActionItem> getPopupsListAdapter(Context context, List<ActionItem> list) {
        this.actionListAdapter = new ActionListAdapter(context, list);
        return this.actionListAdapter;
    }
}
