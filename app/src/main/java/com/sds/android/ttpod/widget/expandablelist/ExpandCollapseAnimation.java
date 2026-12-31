package com.sds.android.ttpod.widget.expandablelist;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;

/* renamed from: com.sds.android.ttpod.widget.expandablelist.a */
/* loaded from: classes.dex */
public class ExpandCollapseAnimation extends Animation {

    /* renamed from: a */
    private View view;

    /* renamed from: b */
    private int height;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private LinearLayout.LayoutParams layoutParams;

    public ExpandCollapseAnimation(View view, int i) {
        this.view = view;
        this.height = this.view.getMeasuredHeight();
        this.layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        this.stateValue = i;
        if (this.stateValue == 0) {
            this.layoutParams.bottomMargin = -this.height;
        } else {
            this.layoutParams.bottomMargin = 0;
        }
        view.setVisibility(View.VISIBLE);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        super.applyTransformation(f, transformation);
        if (f < 1.0f) {
            if (this.stateValue == 0) {
                this.layoutParams.bottomMargin = (-this.height) + ((int) (this.height * f));
            } else {
                this.layoutParams.bottomMargin = -((int) (this.height * f));
            }
            this.view.requestLayout();
        } else if (this.stateValue == 0) {
            this.layoutParams.bottomMargin = 0;
            this.view.requestLayout();
        } else {
            this.layoutParams.bottomMargin = -this.height;
            this.view.setVisibility(View.GONE);
            this.view.requestLayout();
        }
    }
}
