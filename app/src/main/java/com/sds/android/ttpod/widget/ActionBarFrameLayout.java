package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class ActionBarFrameLayout extends FrameLayout {

    /* renamed from: a */
    private Rect rect;

    /* renamed from: b */
    private boolean isEnabled;

    public ActionBarFrameLayout(Context context) {
        super(context);
        this.rect = null;
        this.isEnabled = false;
    }

    public ActionBarFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rect = null;
        this.isEnabled = false;
    }

    public void setTouchArea(Rect rect) {
        this.rect = rect;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.rect == null) {
            return false;
        }
        if (this.rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.isEnabled = false;
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.isEnabled = true;
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.isEnabled && super.onTouchEvent(motionEvent);
    }
}
