package com.sds.android.ttpod.adapter.p075f;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.share.ShareType;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.adapter.f.b */
/* loaded from: classes.dex */
public class ShareSelectAdapter extends BaseAdapter {

    /* renamed from: a */
    private List<ItemHolder> c1000aList = new ArrayList();

    /* renamed from: b */
    private Context context;

    public ShareSelectAdapter(Context context) {
        this.context = context == null ? BaseApplication.getApplication() : context;
    }

    /* renamed from: a */
    public void setC1000aList(List<ItemHolder> list) {
        this.c1000aList = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.c1000aList == null) {
            return 0;
        }
        return this.c1000aList.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public ItemHolder getItem(int i) {
        return this.c1000aList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View inflate = view == null ? LayoutInflater.from(this.context).inflate(R.layout.share_select_item, viewGroup, false) : view;
        TextView textView = (TextView) inflate;
        ItemHolder item = getItem(i);
        textView.setText(item.stateValue);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, item.stateValue2, 0, 0);
        return inflate;
    }

    /* compiled from: ShareSelectAdapter.java */
    /* renamed from: com.sds.android.ttpod.adapter.f.b$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {

        /* renamed from: a */
        private int stateValue;

        /* renamed from: b */
        private int stateValue2;

        /* renamed from: c */
        private ShareType shareType;

        public ItemHolder(int i, int i2, ShareType shareType) {
            this.stateValue = i;
            this.stateValue2 = i2;
            this.shareType = shareType;
        }

        /* renamed from: a */
        public ShareType getShareType() {
            return this.shareType;
        }
    }
}
