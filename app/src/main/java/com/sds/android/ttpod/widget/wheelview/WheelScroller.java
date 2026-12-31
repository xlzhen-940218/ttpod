package com.sds.android.ttpod.widget.wheelview;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;

import com.sds.android.cloudapi.ttpod.data.VIPPolicy;

/* renamed from: com.sds.android.ttpod.widget.wheelview.f */
/* loaded from: classes.dex */
public class WheelScroller {

    /* renamed from: a */
    private ActionCallback actionCallback;

    /* renamed from: b */
    private Context context;

    /* renamed from: c */
    private GestureDetector gestureDetector;

    /* renamed from: d */
    private Scroller scroller;

    /* renamed from: e */
    private int stateValue;

    /* renamed from: f */
    private float ratio;

    /* renamed from: g */
    private boolean isEnabled;

    /* renamed from: h */
    private GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.sds.android.ttpod.widget.wheelview.f.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            WheelScroller.this.stateValue = 0;
            WheelScroller.this.scroller.fling(0, WheelScroller.this.stateValue, 0, (int) (-f2), 0, 0, -2147483647, VIPPolicy.Entry.MAX_LIMIT);
            WheelScroller.this.updateContent2(0);
            return true;
        }
    };

    /* renamed from: i */
    private Handler handler = new Handler() { // from class: com.sds.android.ttpod.widget.wheelview.f.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WheelScroller.this.scroller.computeScrollOffset();
            int currY = WheelScroller.this.scroller.getCurrY();
            int i = WheelScroller.this.stateValue - currY;
            WheelScroller.this.stateValue = currY;
            if (i != 0) {
                WheelScroller.this.actionCallback.updateContent8(i);
            }
            if (Math.abs(currY - WheelScroller.this.scroller.getFinalY()) < 1) {
                WheelScroller.this.scroller.getFinalY();
                WheelScroller.this.scroller.forceFinished(true);
            }
            if (!WheelScroller.this.scroller.isFinished()) {
                WheelScroller.this.handler.sendEmptyMessage(message.what);
            } else if (message.what == 0) {
                WheelScroller.this.performAction2();
            } else {
                WheelScroller.this.performAction4();
            }
        }
    };

    /* compiled from: WheelScroller.java */
    /* renamed from: com.sds.android.ttpod.widget.wheelview.f$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void performAction9();

        /* renamed from: a */
        void updateContent8(int i);

        /* renamed from: b */
        void performAction8();

        /* renamed from: c */
        void performAction7();
    }

    public WheelScroller(Context context, ActionCallback interfaceC2298a) {
        this.actionCallback = interfaceC2298a;
        this.context = context;
        this.gestureDetector = new GestureDetector(this.context, this.simpleOnGestureListener);
        this.gestureDetector.setIsLongpressEnabled(false);
        this.scroller = new Scroller(this.context);
    }

    /* renamed from: a */
    public void handleInterpolator(Interpolator interpolator) {
        this.scroller.forceFinished(true);
        this.scroller = new Scroller(this.context, interpolator);
    }

    /* renamed from: a */
    public void updateContent(int i, int i2) {
        this.scroller.forceFinished(true);
        this.stateValue = 0;
        this.scroller.startScroll(0, 0, 0, i, i2 != 0 ? i2 : 400);
        updateContent2(0);
        performAction();
    }

    /* renamed from: a */
    public void performAction5() {
        this.scroller.forceFinished(true);
    }

    /* renamed from: a */
    public boolean checkCondition(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                this.ratio = motionEvent.getY();
                this.scroller.forceFinished(true);
                performAction3();
                break;
            case 2:
                int y = (int) (motionEvent.getY() - this.ratio);
                if (y != 0) {
                    performAction();
                    this.actionCallback.updateContent8(y);
                    this.ratio = motionEvent.getY();
                    break;
                }
                break;
        }
        if (!this.gestureDetector.onTouchEvent(motionEvent) && motionEvent.getAction() == 1) {
            performAction2();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void updateContent2(int i) {
        performAction3();
        this.handler.sendEmptyMessage(i);
    }

    /* renamed from: c */
    private void performAction3() {
        this.handler.removeMessages(0);
        this.handler.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void performAction2() {
        this.actionCallback.performAction7();
        updateContent2(1);
    }

    /* renamed from: e */
    private void performAction() {
        if (!this.isEnabled) {
            this.isEnabled = true;
            this.actionCallback.performAction9();
        }
    }

    /* renamed from: b */
    void performAction4() {
        if (this.isEnabled) {
            this.actionCallback.performAction8();
            this.isEnabled = false;
        }
    }
}
