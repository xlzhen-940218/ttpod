package com.sds.android.ttpod.widget.expandablelist;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter;

/* loaded from: classes.dex */
public class ActionExpandableListView extends ItemExpandableListView {

    /* renamed from: a */
    private ActionCallback2 actionCallback2;

    /* renamed from: b */
    private int[] intArray;

    /* renamed from: com.sds.android.ttpod.widget.expandablelist.ActionExpandableListView$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleView(View view, View view2, int i);
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.ItemExpandableListView
    /* renamed from: e */
    public /* bridge */ /* synthetic */ int computeValue12() {
        return super.computeValue12();
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.ItemExpandableListView
    /* renamed from: f */
    public /* bridge */ /* synthetic */ boolean checkCondition6() {
        return super.checkCondition6();
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.ItemExpandableListView, android.widget.AbsListView, android.view.View
    public /* bridge */ /* synthetic */ void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.ItemExpandableListView, android.widget.AbsListView, android.view.View
    public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.ItemExpandableListView
    public /* bridge */ /* synthetic */ void setItemExpandCollapseListener(AbstractExpandableListAdapter.ActionCallback25 interfaceC2279a) {
        super.setItemExpandCollapseListener(interfaceC2279a);
    }

    public ActionExpandableListView(Context context) {
        super(context);
        this.intArray = null;
    }

    public ActionExpandableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.intArray = null;
    }

    public ActionExpandableListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.intArray = null;
    }

    @Override // com.sds.android.ttpod.widget.DraggableListView, android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        bindViews(listAdapter, 0, 0);
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.ItemExpandableListView
    /* renamed from: a */
    public void bindViews(ListAdapter listAdapter, int i, int i2) {
        if (listAdapter != null) {
            super.bindViews(new WrapperListAdapterImpl(listAdapter) { // from class: com.sds.android.ttpod.widget.expandablelist.ActionExpandableListView.1
                @Override // com.sds.android.ttpod.widget.expandablelist.WrapperListAdapterImpl, android.widget.Adapter
                public View getView(final int i3, View view, ViewGroup viewGroup) {
                    int[] iArr;
                    final View view2 = this.listAdapter.getView(i3, view, viewGroup);
                    if (ActionExpandableListView.this.intArray != null && view2 != null) {
                        for (int i4 : ActionExpandableListView.this.intArray) {
                            View findViewById = view2.findViewById(i4);
                            if (findViewById != null) {
                                findViewById.findViewById(i4).setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.expandablelist.ActionExpandableListView.1.1
                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view3) {
                                        if (ActionExpandableListView.this.actionCallback2 != null) {
                                            ActionExpandableListView.this.actionCallback2.handleView(view2, view3, i3);
                                        }
                                    }
                                });
                            }
                        }
                    }
                    return view2;
                }
            }, i, i2);
        } else {
            super.bindViews((ListAdapter) null, i, i2);
        }
    }
}
