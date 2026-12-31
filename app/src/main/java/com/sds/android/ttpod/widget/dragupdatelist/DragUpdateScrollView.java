package com.sds.android.ttpod.widget.dragupdatelist;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper;

/* loaded from: classes.dex */
public class DragUpdateScrollView extends ScrollView implements ThemeManager.OnThemeLoadedListener {

    /* renamed from: a */
    private DragUpdateHelper dragUpdateHelper;

    /* renamed from: b */
    private int[] intArray2;

    /* renamed from: c */
    private DragUpdateHelper.ActionCallback23 actionCallback233;

    public DragUpdateScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragUpdateScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dragUpdateHelper = null;
        this.intArray2 = new int[2];
        this.actionCallback233 = new DragUpdateHelper.ActionCallback23() { // from class: com.sds.android.ttpod.widget.dragupdatelist.DragUpdateScrollView.1
            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: a */
            public boolean checkCondition21() {
                int[] iArr = new int[2];
                DragUpdateScrollView.this.getChildAt(0).getLocationOnScreen(iArr);
                return iArr[1] + DragUpdateScrollView.this.dragUpdateHelper.computeValue10() > DragUpdateScrollView.this.intArray2[1];
            }

            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: b */
            public void performAction60() {
                int[] iArr = new int[2];
                DragUpdateScrollView.this.getChildAt(0).getLocationOnScreen(iArr);
                if (DragUpdateScrollView.this.getScrollY() != 0) {
                    DragUpdateScrollView.this.scrollTo(0, (DragUpdateScrollView.this.intArray2[1] - iArr[1]) / 2);
                }
            }

            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: a */
            public void handleView14(View view) {
                if (DragUpdateScrollView.this.getChildCount() > 0) {
                    View childAt = DragUpdateScrollView.this.getChildAt(0);
                    if (childAt instanceof ViewGroup) {
                        ((ViewGroup) childAt).addView(view, 0, new ViewGroup.LayoutParams(-1, -2));
                    }
                }
            }

            @Override // com.sds.android.ttpod.widget.dragupdatelist.DragUpdateHelper.InterfaceC2272b
            /* renamed from: c */
            public void performAction59() {
                if (DragUpdateScrollView.this.getScrollY() != 0) {
                    DragUpdateScrollView.this.scrollTo(0, 0);
                }
            }
        };
        this.dragUpdateHelper = new DragUpdateHelper();
        this.dragUpdateHelper.handleContext6(context, this.actionCallback233);
        setWillNotDraw(true);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        getLocationOnScreen(this.intArray2);
    }

    public void setOnStartRefreshListener(DragUpdateHelper.ActionCallback24 interfaceC2273c) {
        this.dragUpdateHelper.setActionCallback242(interfaceC2273c);
    }

    public void setLoadingTitleColor(int i) {
        this.dragUpdateHelper.updateContent30(i);
    }

    public void setLoadingTitleColor(ColorStateList colorStateList) {
        this.dragUpdateHelper.handleColorStateList3(colorStateList);
    }

    @Override // com.sds.android.ttpod.framework.modules.theme.ThemeManager.OnThemeLoadedListener
    public void onThemeLoaded() {
        setLoadingTitleColor(ThemeManager.getColorStateList(ThemeElement.COMMON_CONTENT_TEXT));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.dragUpdateHelper.performAction37();
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.dragUpdateHelper.handleMotionEvent8(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
