package com.sds.android.ttpod.component.p087d;

import android.content.Context;
import android.view.View;

import com.sds.android.ttpod.R;
import com.sds.android.ttpod.component.p085b.CheckableActionItem;
import com.sds.android.ttpod.component.p087d.PopupsListAdapter;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.e */
/* loaded from: classes.dex */
public class SingleChoicePopupsListAdapter extends PopupsListAdapter<CheckableActionItem> {

    /* renamed from: a */
    private int stateValue;

    public SingleChoicePopupsListAdapter(Context context, List<CheckableActionItem> list) {
        super(context, list);
    }

    /* renamed from: b */
    public void refreshListData(int i) {
        this.stateValue = i;
        notifyDataSetChanged();
    }

    @Override // com.sds.android.ttpod.component.p087d.PopupsListAdapter
    /* renamed from: a */
    protected int computeValue() {
        return R.layout.popups_list_item;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.sds.android.ttpod.component.p087d.PopupsListAdapter
    /* renamed from: a */
    public void handleC1171a(PopupsListAdapter.ViewHolder c1171a, CheckableActionItem checkableActionItem) {
        if (this.stateValue == checkableActionItem.getStateValue()) {
            c1171a.getIconRight().setImageResource(R.drawable.img_setting_single_choice_checked);
            c1171a.getIconRight().setVisibility(View.VISIBLE);
            return;
        }
        c1171a.getIconRight().setVisibility(View.INVISIBLE);
    }
}
