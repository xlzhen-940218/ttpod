package com.sds.android.ttpod.widget.mediamenu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MediaMenuLayout extends LinearLayout {

    /* renamed from: a */
    private SparseArray<View> viewMap;

    /* renamed from: b */
    private SparseArray<View> viewMap2;

    /* renamed from: c */
    private List<MenuItem> menuItemList;

    /* renamed from: a */
    public abstract List<MenuItem> getMenuItemList();

    public MediaMenuLayout(Context context) {
        super(context);
        this.viewMap = new SparseArray<>(5);
        this.viewMap2 = new SparseArray<>();
        handleContext(context);
    }

    public MediaMenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.viewMap = new SparseArray<>(5);
        this.viewMap2 = new SparseArray<>();
        handleContext(context);
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        setOrientation(LinearLayout.HORIZONTAL);
        setGravity(17);
        handleMenuItemList(getMenuItemList());
    }

    /* renamed from: a */
    private void handleMenuItemList(List<MenuItem> list) {
        int size = list == null ? 0 : list.size();
        this.menuItemList = new ArrayList();
        if (size > 0) {
            this.menuItemList.addAll(list);
            initLayoutMediaMenuItem();
        }
    }

    /* renamed from: b */
    private void initLayoutMediaMenuItem() {
        for (MenuItem menuItem : this.menuItemList) {
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_media_menu_item, (ViewGroup) this, false);
            IconTextView iconTextView = (IconTextView) inflate.findViewById(R.id.itv_media_menu_icon);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_media_menu_text);
            if (menuItem.getStateValue3() > 0) {
                iconTextView.setCheckable(true);
                iconTextView.setText(menuItem.getStateValue(), menuItem.getStateValue3());
            } else {
                iconTextView.setText(menuItem.getStateValue());
            }
            iconTextView.setTextColor(Color.parseColor("#FFFFFF"));
            textView.setText(menuItem.getStateValue4());
            textView.setId(menuItem.getStateValue2());
            if (menuItem.getStateValue2() == R.id.media_menu_favor) {
                iconTextView.setId(R.id.media_menu_favor_icon);
                this.viewMap.put(R.id.media_menu_favor_icon, iconTextView);
            }
            addView(inflate);
            if (getChildCount() > 5) {
                inflate.setVisibility(View.GONE);
            }
            this.viewMap.put(menuItem.getStateValue2(), inflate);
            this.viewMap2.put(menuItem.getStateValue2(), textView);
        }
    }

    /* renamed from: a */
    @SuppressLint("WrongConstant")
    public void updateContent(int i, boolean z) {
        int i2 = z ? 0 : 8;
        View view = this.viewMap.get(i);
        if (view != null && view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
    }

    /* renamed from: a */
    public View getViewValue(int i) {
        return this.viewMap.get(i);
    }

    public void setMenuItemClickListener(View.OnClickListener onClickListener) {
        for (int i = 0; i < this.viewMap2.size(); i++) {
            setupClickListeners(this.viewMap2.keyAt(i), onClickListener);
        }
    }

    /* renamed from: a */
    public void setupClickListeners(int i, View.OnClickListener onClickListener) {
        View view = this.viewMap2.get(i);
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }
}
