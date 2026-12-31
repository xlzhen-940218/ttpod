package com.sds.android.ttpod.widget.expandablelist;

import android.view.View;
import android.widget.ListAdapter;

/* renamed from: com.sds.android.ttpod.widget.expandablelist.b */
/* loaded from: classes.dex */
public class ItemExpandableListAdapter extends AbstractExpandableListAdapter {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: c */
    private int stateValue2;

    public ItemExpandableListAdapter(ListAdapter listAdapter, int i, int i2) {
        super(listAdapter);
        if (i < 0) {
            throw new IllegalArgumentException("toggleButtonId can NOT be negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("expandableViewId can NOT be negative");
        }
        this.stateValue = i;
        this.stateValue2 = i2;
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter
    /* renamed from: a */
    public View getViewValue6(View view) {
        if (this.stateValue > 0) {
            return view.findViewById(this.stateValue);
        }
        return null;
    }

    @Override // com.sds.android.ttpod.widget.expandablelist.AbstractExpandableListAdapter
    /* renamed from: b */
    public View getViewValue5(View view) {
        if (this.stateValue2 > 0) {
            return view.findViewById(this.stateValue2);
        }
        return null;
    }
}
