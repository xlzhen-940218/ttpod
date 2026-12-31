package com.sds.android.ttpod.framework.modules.skin.view;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.sds.android.ttpod.framework.modules.skin.SkinLayoutParams;

/* loaded from: classes.dex */
public class SkinAbsoluteLayout extends ViewGroup {

    /* renamed from: a */
    private MyOnLayoutChangeListener myOnLayoutChangeListener;

    /* renamed from: b */
    private int stateValue;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private int stateValue27;

    /* renamed from: e */
    private int stateValue28;

    /* renamed from: f */
    private boolean isEnabled;

    /* renamed from: g */
    private boolean isEnabled2;

    /* renamed from: h */
    private ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener;

    /* renamed from: i */
    private ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener2;

    public SkinAbsoluteLayout(Context context) {
        super(context);
        this.isEnabled = true;
        this.isEnabled2 = false;
        this.onHierarchyChangeListener = new ViewGroup.OnHierarchyChangeListener() { // from class: com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                SkinAbsoluteLayout.this.isEnabled = true;
                if (SkinAbsoluteLayout.this.onHierarchyChangeListener2 != null) {
                    SkinAbsoluteLayout.this.onHierarchyChangeListener2.onChildViewAdded(view, view2);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                SkinAbsoluteLayout.this.isEnabled = true;
                if (SkinAbsoluteLayout.this.onHierarchyChangeListener2 != null) {
                    SkinAbsoluteLayout.this.onHierarchyChangeListener2.onChildViewRemoved(view, view2);
                }
            }
        };
        super.setOnHierarchyChangeListener(this.onHierarchyChangeListener);
    }

    public SkinAbsoluteLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled = true;
        this.isEnabled2 = false;
        this.onHierarchyChangeListener = new ViewGroup.OnHierarchyChangeListener() { // from class: com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                SkinAbsoluteLayout.this.isEnabled = true;
                if (SkinAbsoluteLayout.this.onHierarchyChangeListener2 != null) {
                    SkinAbsoluteLayout.this.onHierarchyChangeListener2.onChildViewAdded(view, view2);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                SkinAbsoluteLayout.this.isEnabled = true;
                if (SkinAbsoluteLayout.this.onHierarchyChangeListener2 != null) {
                    SkinAbsoluteLayout.this.onHierarchyChangeListener2.onChildViewRemoved(view, view2);
                }
            }
        };
        super.setOnHierarchyChangeListener(this.onHierarchyChangeListener);
    }

    public SkinAbsoluteLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled = true;
        this.isEnabled2 = false;
        this.onHierarchyChangeListener = new ViewGroup.OnHierarchyChangeListener() { // from class: com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                SkinAbsoluteLayout.this.isEnabled = true;
                if (SkinAbsoluteLayout.this.onHierarchyChangeListener2 != null) {
                    SkinAbsoluteLayout.this.onHierarchyChangeListener2.onChildViewAdded(view, view2);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
                SkinAbsoluteLayout.this.isEnabled = true;
                if (SkinAbsoluteLayout.this.onHierarchyChangeListener2 != null) {
                    SkinAbsoluteLayout.this.onHierarchyChangeListener2.onChildViewRemoved(view, view2);
                }
            }
        };
        super.setOnHierarchyChangeListener(this.onHierarchyChangeListener);
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.onHierarchyChangeListener2 = onHierarchyChangeListener;
    }

    public void setOnLayoutChangeListener(MyOnLayoutChangeListener myOnLayoutChangeListener) {
        this.myOnLayoutChangeListener = myOnLayoutChangeListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.isEnabled2 = this.isEnabled;
        if (this.isEnabled) {
            SkinLayoutParams.layoutChildren((ViewGroup) this, getMeasuredWidth(), getMeasuredHeight());
            this.isEnabled = false;
        }
        measureChildren(i, i2);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i, int i2) {
        int childMeasureSpec;
        int childMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof SkinLayoutParams) {
            SkinLayoutParams skinLayoutParams = (SkinLayoutParams) layoutParams;
            childMeasureSpec = View.MeasureSpec.makeMeasureSpec(skinLayoutParams.getRight() - skinLayoutParams.getLeft(), 1073741824);
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(skinLayoutParams.getBottom() - skinLayoutParams.getTop(), 1073741824);
        } else {
            childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), layoutParams.width);
            childMeasureSpec2 = getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), layoutParams.height);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            this.isEnabled = false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.isEnabled2 |= z;
        if (this.isEnabled2) {
            this.isEnabled2 = false;
            layout(z, i, i2, i3, i4);
        } else {
            layoutAbsoluteChildren(z, i, i2, i3, i4);
        }
        if (z) {
            if (this.myOnLayoutChangeListener != null) {
                this.myOnLayoutChangeListener.handleView(this, i, i2, i3, i4, this.stateValue, this.stateValue2, this.stateValue27, this.stateValue28);
            }
            this.stateValue = i;
            this.stateValue2 = i2;
            this.stateValue27 = i3;
            this.stateValue28 = i4;
        }
    }

    /* renamed from: b */
    protected void layoutAbsoluteChildren(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof ViewGroup) {
                layout(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void layout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            layout(getChildAt(i5));
        }
    }

    /* renamed from: a */
    protected void layout(View view) {
        if (!SkinLayoutParams.hasSkinLayoutParams(view) && view.getVisibility() != View.GONE) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            view.layout(paddingLeft, paddingTop, view.getMeasuredWidth() + paddingLeft, view.getMeasuredHeight() + paddingTop);
        }
    }
}
