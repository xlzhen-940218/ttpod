package com.sds.android.ttpod.widget.dragupdatelist;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class ModifySizeNotifyLayout extends ViewGroup {

    /* renamed from: a */
    private int stateValue;

    /* renamed from: b */
    private int stateValue2;

    /* renamed from: c */
    private ActionCallback actionCallback;

    /* renamed from: d */
    private Handler handler;

    /* renamed from: com.sds.android.ttpod.widget.dragupdatelist.ModifySizeNotifyLayout$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: b */
        void updateContent39(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent3(int i, int i2) {
        int i3 = ((int) ((this.stateValue - i) * 0.5f)) + i;
        if (i3 <= i + 4) {
            updateContent2(i);
            this.stateValue2 = i2;
            performAction();
            return;
        }
        updateContent2(i3);
        this.handler.sendEmptyMessageDelayed(this.stateValue2, 17L);
    }

    public ModifySizeNotifyLayout(Context context) {
        this(context, null);
    }

    public ModifySizeNotifyLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ModifySizeNotifyLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.handler = new Handler() { // from class: com.sds.android.ttpod.widget.dragupdatelist.ModifySizeNotifyLayout.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 3:
                        ModifySizeNotifyLayout.this.updateContent3(ModifySizeNotifyLayout.this.getChildAt(0).getMeasuredHeight() + ModifySizeNotifyLayout.this.getPaddingBottom() + ModifySizeNotifyLayout.this.getPaddingTop(), 5);
                        return;
                    case 4:
                        ModifySizeNotifyLayout.this.updateContent3(ModifySizeNotifyLayout.this.getPaddingBottom(), 0);
                        return;
                    default:
                        return;
                }
            }
        };
        if (getPaddingBottom() != 0) {
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), 0);
        }
        this.stateValue = getPaddingBottom();
        this.stateValue2 = 0;
    }

    public void setOnShowStateChangedListener(ActionCallback interfaceC2270a) {
        this.actionCallback = interfaceC2270a;
    }

    public int getShowState() {
        return this.stateValue2;
    }

    /* renamed from: a */
    public boolean checkCondition(int i) {
        if (this.stateValue2 == 3 || this.stateValue2 == 4 || this.stateValue2 == 5) {
            return true;
        }
        if (i < getPaddingBottom()) {
            i = getPaddingBottom();
        }
        if (i == getPaddingBottom()) {
            if (this.stateValue2 == 0) {
                return false;
            }
            updateContent2(i);
            this.stateValue2 = 0;
            performAction();
        } else if (i > getPaddingBottom()) {
            updateContent2(i);
            if (i > getChildAt(0).getMeasuredHeight() + getPaddingTop() + getPaddingBottom()) {
                if (this.stateValue2 != 2) {
                    this.stateValue2 = 2;
                    performAction();
                }
            } else if (this.stateValue2 != 1) {
                this.stateValue2 = 1;
                performAction();
            }
        }
        return true;
    }

    /* renamed from: b */
    private void updateContent2(int i) {
        if (this.stateValue != i) {
            this.stateValue = i;
            requestLayout();
        }
    }

    /* renamed from: b */
    private void performAction() {
        if (this.actionCallback != null) {
            this.actionCallback.updateContent39(this.stateValue2);
        }
    }

    /* renamed from: a */
    public void performAction2() {
        if (this.stateValue2 == 2) {
            this.stateValue2 = 3;
            this.handler.sendEmptyMessage(this.stateValue2);
            performAction();
        } else if (this.stateValue2 == 1 || this.stateValue2 == 5) {
            this.stateValue2 = 4;
            this.handler.sendEmptyMessage(this.stateValue2);
            performAction();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        updateContent(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.stateValue);
    }

    /* renamed from: b */
    private void updateContent(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt.getLayoutParams() == null) {
            childAt.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        }
        measureChild(childAt, i, i2);
        if (this.stateValue2 == 5) {
            this.stateValue = childAt.getMeasuredHeight() + getPaddingBottom() + getPaddingTop();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        int left = getLeft();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        childAt.layout(left, paddingBottom - childAt.getMeasuredHeight(), childAt.getMeasuredWidth() + left, paddingBottom);
    }
}
