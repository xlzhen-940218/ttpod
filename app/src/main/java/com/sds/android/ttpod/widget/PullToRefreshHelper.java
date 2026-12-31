package com.sds.android.ttpod.widget;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Scroller;

/* renamed from: com.sds.android.ttpod.widget.f */
/* loaded from: classes.dex */
public class PullToRefreshHelper {

    /* renamed from: a */
    private int stateValue25;

    /* renamed from: b */
    private float ratio18;

    /* renamed from: c */
    private Scroller scroller2;

    /* renamed from: d */
    private int height3;

    /* renamed from: e */
    private Runnable runnable;

    /* renamed from: f */
    private boolean isEnabled37;

    /* renamed from: g */
    private View view5;

    /* renamed from: h */
    private ActionCallback27 actionCallback27;

    /* renamed from: i */
    private ActionCallback26 actionCallback26;

    /* renamed from: j */
    private int stateValue26 = 0;

    /* compiled from: PullToRefreshHelper.java */
    /* renamed from: com.sds.android.ttpod.widget.f$a */
    /* loaded from: classes.dex */
    public interface ActionCallback26 {
        void onPullStateChanged(View view, int i);

        void onPullToRefresh(View view);
    }

    /* compiled from: PullToRefreshHelper.java */
    /* renamed from: com.sds.android.ttpod.widget.f$b */
    /* loaded from: classes.dex */
    public interface ActionCallback27 {
        /* renamed from: a */
        boolean checkCondition20();

        View getActionView();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PullToRefreshHelper(View view, ActionCallback27 interfaceC2285b) {
        Context context = view.getContext();
        this.view5 = view;
        this.scroller2 = new Scroller(context, new AccelerateDecelerateInterpolator());
        this.actionCallback27 = interfaceC2285b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setActionCallback26(ActionCallback26 interfaceC2284a) {
        this.actionCallback26 = interfaceC2284a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setStateValue25(int i) {
        this.stateValue25 = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean checkCondition14(MotionEvent motionEvent) {
        View actionView;
        if ((motionEvent.getAction() & 255) == 0 && (actionView = this.actionCallback27.getActionView()) != null) {
            this.isEnabled37 = false;
            this.ratio18 = motionEvent.getY();
            if (!this.scroller2.isFinished()) {
                this.scroller2.abortAnimation();
                return true;
            }
            ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
            this.height3 = layoutParams == null ? actionView.getHeight() : layoutParams.height;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void updateContent27(int i) {
        this.stateValue26 = i;
        if (this.actionCallback26 != null) {
            this.actionCallback26.onPullStateChanged(this.view5, this.stateValue26);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean checkCondition13(MotionEvent motionEvent) {
        final ViewGroup.LayoutParams layoutParams;
        final View actionView = this.actionCallback27.getActionView();
        if (actionView == null || (layoutParams = actionView.getLayoutParams()) == null) {
            return false;
        }
        switch (motionEvent.getAction() & 255) {
            case 1:
            case 3:
                if (layoutParams.height != this.height3) {
                    if (this.stateValue26 == 2 && this.actionCallback26 != null) {
                        this.actionCallback26.onPullToRefresh(this.view5);
                    }
                    this.scroller2.startScroll(0, layoutParams.height, 0, this.height3 - layoutParams.height);
                    if (this.runnable != null) {
                        this.view5.removeCallbacks(this.runnable);
                        this.runnable = null;
                    }
                    this.runnable = new Runnable() { // from class: com.sds.android.ttpod.widget.f.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (PullToRefreshHelper.this.scroller2.isFinished()) {
                                PullToRefreshHelper.this.runnable = null;
                                PullToRefreshHelper.this.updateContent27(0);
                                return;
                            }
                            if (PullToRefreshHelper.this.scroller2.computeScrollOffset()) {
                                layoutParams.height = PullToRefreshHelper.this.scroller2.getCurrY();
                                actionView.requestLayout();
                            }
                            ViewCompat.postOnAnimation(PullToRefreshHelper.this.view5, this);
                        }
                    };
                    ViewCompat.postOnAnimation(this.view5, this.runnable);
                    return true;
                } else if (this.stateValue26 != 0) {
                    updateContent27(0);
                    return false;
                } else {
                    return false;
                }
            case 2:
                float y = motionEvent.getY() - this.ratio18;
                this.ratio18 = motionEvent.getY();
                int i = layoutParams.height;
                if (i > this.height3 || this.actionCallback27.checkCondition20()) {
                    float max = Math.max(this.height3, Math.min(y + i, this.stateValue25));
                    if (max != i) {
                        layoutParams.height = (int) max;
                        actionView.requestLayout();
                    }
                    if (!this.isEnabled37) {
                        if (max != this.height3) {
                            motionEvent.setAction((motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | 3);
                            this.isEnabled37 = true;
                            updateContent27(1);
                            return false;
                        }
                        return false;
                    }
                    if (max == this.stateValue25 && this.stateValue26 != 2) {
                        updateContent27(2);
                    } else if (max == this.height3 && this.stateValue26 != 3) {
                        updateContent27(3);
                    }
                    return true;
                }
                return false;
            case 4:
            default:
                return false;
            case 5:
            case 6:
                return layoutParams.height != this.height3 || this.isEnabled37;
        }
    }
}
