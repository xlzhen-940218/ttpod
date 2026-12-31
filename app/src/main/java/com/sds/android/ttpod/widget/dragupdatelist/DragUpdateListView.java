package com.sds.android.ttpod.widget.dragupdatelist;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper;

/* loaded from: classes.dex */
public class DragUpdateListView extends ListView {

    /* renamed from: a */
    private DragUpdateHelper dragUpdateHelper;

    /* renamed from: b */
    private boolean isEnabled;

    /* renamed from: c */
    private DragUpdateHelper.ActionCallback23 actionCallback23;

    public DragUpdateListView(Context context) {
        this(context, null);
    }

    public DragUpdateListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragUpdateListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dragUpdateHelper = null;
        this.isEnabled = true;
        this.actionCallback23 = new DragUpdateHelper.ActionCallback23() { // from class: com.sds.android.ttpod.widget.dragupdatelist.DragUpdateListView.1
            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: a */
            public boolean checkCondition21() {
                return DragUpdateListView.this.getFirstVisiblePosition() == 0;
            }

            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: b */
            public void performAction60() {
                DragUpdateListView.this.setSelection(0);
            }

            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: a */
            public void handleView14(View view) {
                DragUpdateListView.this.addHeaderView(view);
            }

            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: c */
            public void performAction59() {
            }
        };
        this.dragUpdateHelper = new DragUpdateHelper();
        this.dragUpdateHelper.handleContext6(context, this.actionCallback23);
        this.dragUpdateHelper.performAction37();
    }

    public void setEnableDragUpdate(boolean z) {
        this.isEnabled = z;
    }

    public TextView getTitleTextView() {
        return this.dragUpdateHelper.getTextView2();
    }

    public TextView getContentTextView() {
        return this.dragUpdateHelper.getTextView();
    }

    /* renamed from: a */
    public void performAction2() {
        this.dragUpdateHelper.performAction36();
    }

    public void setOnStartRefreshListener(DragUpdateHelper.ActionCallback24 interfaceC2273c) {
        this.dragUpdateHelper.setActionCallback242(interfaceC2273c);
    }

    public void setLoadingTitleColor(ColorStateList colorStateList) {
        this.dragUpdateHelper.handleColorStateList3(colorStateList);
    }

    /* renamed from: b */
    public void performAction() {
        this.dragUpdateHelper.performAction38();
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.isEnabled) {
            this.dragUpdateHelper.handleMotionEvent8(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
