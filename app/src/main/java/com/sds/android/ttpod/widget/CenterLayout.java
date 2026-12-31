package com.sds.android.ttpod.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

@RemoteViews.RemoteView
/* loaded from: classes.dex */
public class CenterLayout extends ViewGroup {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    /* renamed from: c */
    private int stateValue3;

    /* renamed from: d */
    private int stateValue4;

    /* renamed from: e */
    private int width;

    /* renamed from: f */
    private int height;

    public CenterLayout(Context context) {
        super(context);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
    }

    public CenterLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
    }

    public CenterLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue = 0;
        this.stateValue2 = 0;
        this.stateValue3 = 0;
        this.stateValue4 = 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int childCount = getChildCount();
        measureChildren(i, i2);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != View.GONE) {
                CustomLayoutParams c2163a = (CustomLayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + c2163a.getStateValue6();
                i3 = Math.max(i6, c2163a.getStateValue5() + childAt.getMeasuredWidth());
                i4 = Math.max(i7, measuredHeight);
            } else {
                i3 = i6;
                i4 = i7;
            }
            i5++;
            i7 = i4;
            i6 = i3;
        }
        setMeasuredDimension(resolveSize(Math.max(this.stateValue + this.stateValue2 + i6, getSuggestedMinimumWidth()), i), resolveSize(Math.max(this.stateValue3 + this.stateValue4 + i7, getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredHeight;
        int childCount = getChildCount();
        this.width = getMeasuredWidth();
        this.height = getMeasuredHeight();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != View.GONE) {
                CustomLayoutParams c2163a = (CustomLayoutParams) childAt.getLayoutParams();
                int getStateValue5 = this.stateValue + c2163a.getStateValue5();
                if (c2163a.width > 0) {
                    measuredWidth = getStateValue5 + ((int) ((this.width - c2163a.width) / 2.0d));
                } else {
                    measuredWidth = getStateValue5 + ((int) ((this.width - childAt.getMeasuredWidth()) / 2.0d));
                }
                int getStateValue6 = this.stateValue3 + c2163a.getStateValue6();
                if (c2163a.height > 0) {
                    measuredHeight = ((int) ((this.height - c2163a.height) / 2.0d)) + getStateValue6;
                } else {
                    measuredHeight = ((int) ((this.height - childAt.getMeasuredHeight()) / 2.0d)) + getStateValue6;
                }
                childAt.layout(measuredWidth, measuredHeight, childAt.getMeasuredWidth() + measuredWidth, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof CustomLayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new CustomLayoutParams(layoutParams);
    }

    /* renamed from: com.sds.android.ttpod.widget.CenterLayout$a */
    /* loaded from: classes.dex */
    public static class CustomLayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        private int stateValue5;

        /* renamed from: b */
        private int stateValue6;

        public CustomLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        /* renamed from: a */
        public int getStateValue5() {
            return this.stateValue5;
        }

        /* renamed from: b */
        public int getStateValue6() {
            return this.stateValue6;
        }
    }
}
