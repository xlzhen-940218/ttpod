package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsListAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.e */
/* loaded from: classes.dex */
public class ListDialog<M extends ActionItem> extends BaseDialog {

    /* renamed from: a */
    private ActionItem.ActionCallback actionCallback2;

    /* renamed from: b */
    private PopupsListAdapter<M> popupsListAdapter;

    /* renamed from: c */
    private ListView listView;

    /* renamed from: d */
    private M fieldVal;

    public ListDialog(Context context, List<M> list, int i, OnClickListener<? extends ListDialog> onClickListener, int i2, OnClickListener<? extends ListDialog> onClickListener2) {
        super(context);
        setOKCancelButton(i, onClickListener, i2, onClickListener2);
        this.popupsListAdapter = getPopupsListAdapter(context, list);
        performAction2();
        this.listView.setAdapter((ListAdapter) this.popupsListAdapter);
    }

    public ListDialog(Context context, M[] mArr, int i, OnClickListener<? extends ListDialog> onClickListener, int i2, OnClickListener<? extends ListDialog> onClickListener2) {
        this(context, new ArrayList(Arrays.asList(mArr)), i, onClickListener, i2, onClickListener2);
    }

    public ListDialog(Context context, List<M> list, OnClickListener<? extends ListDialog> onClickListener, OnClickListener<? extends ListDialog> onClickListener2) {
        this(context, list, (int) R.string.ok, onClickListener, (int) R.string.cancel, onClickListener2);
    }

    public ListDialog(Context context, M[] mArr, OnClickListener<? extends ListDialog> onClickListener, OnClickListener<? extends ListDialog> onClickListener2) {
        this(context, mArr, (int) R.string.ok, onClickListener, (int) R.string.cancel, onClickListener2);
    }

    public ListDialog(Context context, M[] mArr, int i, OnClickListener<? extends ListDialog> onClickListener) {
        super(context);
        setMiddleButton(i, onClickListener);
        this.popupsListAdapter = getPopupsListAdapter(context, new ArrayList(Arrays.asList(mArr)));
        performAction2();
        this.listView.setAdapter((ListAdapter) this.popupsListAdapter);
    }

    /* renamed from: a */
    protected void refreshListData(M m, int i) {
    }

    /* renamed from: a */
    public void setActionCallback2(ActionItem.ActionCallback interfaceC1135b) {
        this.actionCallback2 = interfaceC1135b;
    }

    /* renamed from: a */
    protected PopupsListAdapter<M> getPopupsListAdapter(Context context, List<M> list) {
        return new PopupsListAdapter<>(context, list);
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        this.listView = (ListView) View.inflate(context, R.layout.popups_body_list, null);
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.sds.android.ttpod.component.d.a.e.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                ListDialog.this.fieldVal = ListDialog.this.popupsListAdapter.getItem(i);
                if (ListDialog.this.actionCallback2 != null) {
                    ListDialog.this.actionCallback2.savePreferenceValue5(ListDialog.this.fieldVal, i);
                }
                ListDialog.this.refreshListData(fieldVal, i);
                ListDialog.this.popupsListAdapter.notifyDataSetChanged();
            }
        });
        return this.listView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: c */
    public ListDialog getDialog() {
        return this;
    }

    /* renamed from: e */
    private void performAction2() {
        View getViewValue4 = getViewValue4();
        if (getViewValue4 != null) {
            this.listView.addFooterView(getViewValue4);
        }
    }

    /* renamed from: b */
    protected View getViewValue4() {
        return null;
    }
}
