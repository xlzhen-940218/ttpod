package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.CheckableActionItem;
import com.sds.android.ttpod.component.p087d.PopupsListAdapter;
import com.sds.android.ttpod.component.p087d.SingleChoicePopupsListAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.q */
/* loaded from: classes.dex */
public class SingleChoiceListDialog extends ListDialog<CheckableActionItem> {

    /* renamed from: a */
    private SingleChoicePopupsListAdapter singleChoicePopupsListAdapter;

    public SingleChoiceListDialog(Context context, List<CheckableActionItem> list, OnClickListener<SingleChoiceListDialog> onClickListener, OnClickListener<SingleChoiceListDialog> onClickListener2) {
        super(context, list, onClickListener, onClickListener2);
    }

    public SingleChoiceListDialog(Context context, CheckableActionItem[] checkableActionItemArr, OnClickListener<SingleChoiceListDialog> onClickListener, OnClickListener<SingleChoiceListDialog> onClickListener2) {
        this(context, new ArrayList(Arrays.asList(checkableActionItemArr)), onClickListener, onClickListener2);
    }

    public SingleChoiceListDialog(Context context, CheckableActionItem[] checkableActionItemArr, OnClickListener<SingleChoiceListDialog> onClickListener) {
        super(context, checkableActionItemArr, (int) R.string.cancel, onClickListener);
    }

    /* renamed from: c */
    public void updateContent(int i) {
        this.singleChoicePopupsListAdapter.refreshListData(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.p087d.p088a.ListDialog
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void refreshListData(CheckableActionItem checkableActionItem, int i) {
        updateContent(checkableActionItem.getStateValue());
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ListDialog
    /* renamed from: a */
    protected PopupsListAdapter<CheckableActionItem> getPopupsListAdapter(Context context, List<CheckableActionItem> list) {
        this.singleChoicePopupsListAdapter = new SingleChoicePopupsListAdapter(context, list) { // from class: com.sds.android.ttpod.component.d.a.q.1
            @Override // com.sds.android.ttpod.component.p087d.PopupsListAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                return super.getView(i, view, viewGroup);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.sds.android.ttpod.component.p087d.SingleChoicePopupsListAdapter, com.sds.android.ttpod.component.p087d.PopupsListAdapter
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void handleC1171a(PopupsListAdapter.ViewHolder c1171a, CheckableActionItem checkableActionItem) {
                super.handleC1171a(c1171a, checkableActionItem);
            }
        };
        return this.singleChoicePopupsListAdapter;
    }

    @Override
    public ListDialog getDialog() {
        return this;
    }
}
