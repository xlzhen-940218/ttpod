package com.sds.android.ttpod.widget.wheelview;

import android.view.View;
import android.widget.LinearLayout;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.widget.wheelview.e */
/* loaded from: classes.dex */
public class WheelRecycle {

    /* renamed from: a */
    private List<View> viewList;

    /* renamed from: b */
    private List<View> viewList2;

    /* renamed from: c */
    private WheelView wheelView;

    public WheelRecycle(WheelView wheelView) {
        this.wheelView = wheelView;
    }

    /* renamed from: a */
    public int computeValue(LinearLayout linearLayout, int i, ItemsRange itemsRange) {
        int i2 = 0;
        int i3 = i;
        while (i2 < linearLayout.getChildCount()) {
            if (!itemsRange.checkCondition(i)) {
                handleView(linearLayout.getChildAt(i2), i);
                linearLayout.removeViewAt(i2);
                if (i2 == 0) {
                    i3++;
                }
            } else {
                i2++;
            }
            i++;
        }
        return i3;
    }

    /* renamed from: a */
    public View getViewValue3() {
        return getViewValue2(this.viewList);
    }

    /* renamed from: b */
    public View getViewValue() {
        return getViewValue2(this.viewList2);
    }

    /* renamed from: c */
    public void performAction() {
        if (this.viewList != null) {
            this.viewList.clear();
        }
        if (this.viewList2 != null) {
            this.viewList2.clear();
        }
    }

    /* renamed from: a */
    private List<View> getViewList(View view, List<View> list) {
        if (list == null) {
            list = new LinkedList<>();
        }
        list.add(view);
        return list;
    }

    /* renamed from: a */
    private void handleView(View view, int i) {
        int computeValue = this.wheelView.getViewAdapter().computeValue();
        if ((i < 0 || i >= computeValue) && !this.wheelView.isEnabled2()) {
            this.viewList2 = getViewList(view, this.viewList2);
            return;
        }
        while (i < 0) {
            i += computeValue;
        }
        int i2 = i % computeValue;
        this.viewList = getViewList(view, this.viewList);
    }

    /* renamed from: a */
    private View getViewValue2(List<View> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        View view = list.get(0);
        list.remove(0);
        return view;
    }
}
