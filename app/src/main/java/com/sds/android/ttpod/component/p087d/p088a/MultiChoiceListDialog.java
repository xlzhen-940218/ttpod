package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;

import com.sds.android.ttpod.component.p085b.CheckableActionItem;
import com.sds.android.ttpod.component.p087d.MultiChoicePopupsListAdapter;
import com.sds.android.ttpod.component.p087d.PopupsListAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.j */
/* loaded from: classes.dex */
public class MultiChoiceListDialog extends ListDialog<CheckableActionItem> {

    /* renamed from: a */
    private MultiChoicePopupsListAdapter multiChoicePopupsListAdapter;

    public MultiChoiceListDialog(Context context, List<CheckableActionItem> list, OnClickListener<MultiChoiceListDialog> onClickListener, OnClickListener<MultiChoiceListDialog> onClickListener2) {
        super(context, list, onClickListener, onClickListener2);
    }

    public MultiChoiceListDialog(Context context, CheckableActionItem[] checkableActionItemArr, OnClickListener<MultiChoiceListDialog> onClickListener, OnClickListener<MultiChoiceListDialog> onClickListener2) {
        this(context, new ArrayList(Arrays.asList(checkableActionItemArr)), onClickListener, onClickListener2);
    }

    @Override // com.sds.android.ttpod.component.p087d.p088a.ListDialog
    /* renamed from: a */
    protected PopupsListAdapter<CheckableActionItem> getPopupsListAdapter(Context context, List<CheckableActionItem> list) {
        this.multiChoicePopupsListAdapter = new MultiChoicePopupsListAdapter(context, list);
        return this.multiChoicePopupsListAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.p087d.p088a.ListDialog
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void refreshListData(CheckableActionItem checkableActionItem, int i) {
        checkableActionItem.setChecked(!checkableActionItem.isChecked());
        this.multiChoicePopupsListAdapter.notifyDataSetChanged();
    }

    /* renamed from: e */
    public List<CheckableActionItem> getCheckableActionItemList() {
        List<CheckableActionItem> b = this.multiChoicePopupsListAdapter.getMList();
        ArrayList arrayList = new ArrayList();
        for (CheckableActionItem checkableActionItem : b) {
            if (checkableActionItem.isChecked()) {
                arrayList.add(checkableActionItem);
            }
        }
        return arrayList;
    }

    @Override
    public ListDialog getDialog() {
        return this;
    }
}
