package com.sds.android.ttpod.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.widget.p141b.FoldShading;
import com.sds.android.ttpod.widget.p141b.SimpleFoldShading;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes.dex */
public class FoldableListLayout extends FrameLayout implements GestureDetector.OnGestureListener {

    /* renamed from: a */
    private static final FrameLayout.LayoutParams CONST_LAYOUT_PARAMS = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

    /* renamed from: b */
    private ActionCallback actionCallback;

    /* renamed from: c */
    private BaseAdapter baseAdapter;

    /* renamed from: d */
    private float ratio;

    /* renamed from: e */
    private float ratio2;

    /* renamed from: f */
    private float ratio3;

    /* renamed from: g */
    private FoldableItemLayout foldableItemLayout;

    /* renamed from: h */
    private FoldableItemLayout foldableItemLayout2;

    /* renamed from: i */
    private FoldShading foldShading;

    /* renamed from: j */
    private SparseArray<FoldableItemLayout> foldableItemLayoutMap;

    /* renamed from: k */
    private Queue<FoldableItemLayout> queue;

    /* renamed from: l */
    private boolean isEnabled;

    /* renamed from: m */
    private ObjectAnimator objectAnimator;

    /* renamed from: n */
    private long timeMs;

    /* renamed from: o */
    private int stateValue;

    /* renamed from: p */
    private boolean isEnabled2;

    /* renamed from: q */
    private GestureDetector gestureDetector;

    /* renamed from: r */
    private ActionRunnable actionRunnable;

    /* renamed from: s */
    private float ratio4;

    /* renamed from: t */
    private boolean isEnabled3;

    /* renamed from: u */
    private float ratio5;

    /* renamed from: v */
    private float ratio6;

    /* renamed from: w */
    private float ratio7;

    /* renamed from: x */
    private DataSetObserver dataSetObserver;

    /* renamed from: com.sds.android.ttpod.widget.FoldableListLayout$b */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleRatio(float f, boolean z);
    }

    public FoldableListLayout(Context context) {
        super(context);
        this.foldableItemLayoutMap = new SparseArray<>();
        this.queue = new LinkedList();
        this.isEnabled = true;
        this.ratio5 = 1.33f;
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.FoldableListLayout.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                FoldableListLayout.this.performAction5();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                FoldableListLayout.this.performAction5();
            }
        };
        handleContext(context);
    }

    public FoldableListLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.foldableItemLayoutMap = new SparseArray<>();
        this.queue = new LinkedList();
        this.isEnabled = true;
        this.ratio5 = 1.33f;
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.FoldableListLayout.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                FoldableListLayout.this.performAction5();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                FoldableListLayout.this.performAction5();
            }
        };
        handleContext(context);
    }

    public FoldableListLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.foldableItemLayoutMap = new SparseArray<>();
        this.queue = new LinkedList();
        this.isEnabled = true;
        this.ratio5 = 1.33f;
        this.dataSetObserver = new DataSetObserver() { // from class: com.sds.android.ttpod.widget.FoldableListLayout.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                FoldableListLayout.this.performAction5();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                FoldableListLayout.this.performAction5();
            }
        };
        handleContext(context);
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        this.gestureDetector = new GestureDetector(context, this);
        this.gestureDetector.setIsLongpressEnabled(false);
        if (SDKVersionUtils.sdkThan11()) {
            this.objectAnimator = ObjectAnimator.ofFloat(this, "foldRotation", 0.0f);
            this.ratio4 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        }
        this.actionRunnable = new ActionRunnable();
        this.foldShading = new SimpleFoldShading();
        postDelayed(new Runnable() { // from class: com.sds.android.ttpod.widget.FoldableListLayout.1
            @Override // java.lang.Runnable
            public void run() {
                FoldableListLayout.this.actionRunnable.performAction2();
            }
        }, 2000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.foldableItemLayout != null) {
            this.foldableItemLayout.draw(canvas);
        }
        if (this.foldableItemLayout2 != null) {
            this.foldableItemLayout2.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return getCount() > 0;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.isEnabled && checkCondition3(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.isEnabled && checkCondition3(motionEvent);
    }

    public void setOnFoldRotationListener(ActionCallback interfaceC2187b) {
        this.actionCallback = interfaceC2187b;
    }

    public void setFoldShading(FoldShading foldShading) {
        this.foldShading = foldShading;
    }

    public void setGesturesEnabled(boolean z) {
        this.isEnabled = z;
    }

    protected void setScrollFactor(float f) {
        this.ratio5 = f;
    }

    public void setAdapter(BaseAdapter baseAdapter) {
        if (this.baseAdapter != null) {
            this.baseAdapter.unregisterDataSetObserver(this.dataSetObserver);
        }
        this.baseAdapter = baseAdapter;
        if (this.baseAdapter != null) {
            this.baseAdapter.registerDataSetObserver(this.dataSetObserver);
        }
        performAction5();
    }

    public BaseAdapter getAdapter() {
        return this.baseAdapter;
    }

    public int getCount() {
        if (this.baseAdapter == null) {
            return 0;
        }
        return this.baseAdapter.getCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void performAction5() {
        int count = getCount();
        this.ratio2 = 0.0f;
        this.ratio3 = count != 0 ? (count - 1) * 180 : 0.0f;
        performAction4();
        setFoldRotation(this.ratio);
    }

    public final void setFoldRotation(float f) {
        handleRatio2(f, false);
    }

    /* renamed from: a */
    protected void handleRatio2(float f, boolean z) {
        if (z) {
            this.objectAnimator.cancel();
            this.actionRunnable.performAction3();
        }
        float min = Math.min(Math.max(this.ratio2, f), this.ratio3);
        this.ratio = min;
        int i = (int) (min / 180.0f);
        float f2 = min % 180.0f;
        int count = getCount();
        boolean z2 = i < count;
        boolean z3 = i + 1 < count;
        FoldableItemLayout getFoldableItemLayout = z2 ? getFoldableItemLayout(i) : null;
        FoldableItemLayout m1751b2 = z3 ? getFoldableItemLayout(i + 1) : null;
        if (z2) {
            getFoldableItemLayout.setFoldRotation(f2);
            handleFoldableItemLayout(getFoldableItemLayout, i);
        }
        if (z3) {
            m1751b2.setFoldRotation(f2 - 180.0f);
            handleFoldableItemLayout(m1751b2, i + 1);
        }
        if (f2 <= 90.0f) {
            this.foldableItemLayout = m1751b2;
            this.foldableItemLayout2 = getFoldableItemLayout;
        } else {
            this.foldableItemLayout = getFoldableItemLayout;
            this.foldableItemLayout2 = m1751b2;
        }
        if (this.actionCallback != null) {
            this.actionCallback.handleRatio(min, z);
        }
        invalidate();
    }

    /* renamed from: a */
    protected void handleFoldableItemLayout(FoldableItemLayout foldableItemLayout, int i) {
    }

    public float getFoldRotation() {
        return this.ratio;
    }

    /* renamed from: b */
    private FoldableItemLayout getFoldableItemLayout(int i) {
        FoldableItemLayout foldableItemLayout = this.foldableItemLayoutMap.get(i);
        if (foldableItemLayout == null) {
            foldableItemLayout = this.queue.poll();
            if (foldableItemLayout == null) {
                int size = this.foldableItemLayoutMap.size();
                int i2 = 0;
                int i3 = i;
                while (i2 < size) {
                    int keyAt = this.foldableItemLayoutMap.keyAt(i2);
                    if (Math.abs(i - keyAt) <= Math.abs(i - i3)) {
                        keyAt = i3;
                    }
                    i2++;
                    i3 = keyAt;
                }
                if (Math.abs(i3 - i) > 2) {
                    foldableItemLayout = this.foldableItemLayoutMap.get(i3);
                    this.foldableItemLayoutMap.remove(i3);
                    foldableItemLayout.getBaseLayout().removeAllViews();
                }
            }
            if (foldableItemLayout == null) {
                foldableItemLayout = new FoldableItemLayout(getContext());
                foldableItemLayout.setFoldShading(this.foldShading);
                addView(foldableItemLayout, CONST_LAYOUT_PARAMS);
            }
            foldableItemLayout.getBaseLayout().addView(this.baseAdapter.getView(i, null, foldableItemLayout.getBaseLayout()), CONST_LAYOUT_PARAMS);
            this.foldableItemLayoutMap.put(i, foldableItemLayout);
        }
        return foldableItemLayout;
    }

    /* renamed from: c */
    private void performAction4() {
        int size = this.foldableItemLayoutMap.size();
        for (int i = 0; i < size; i++) {
            FoldableItemLayout valueAt = this.foldableItemLayoutMap.valueAt(i);
            valueAt.getBaseLayout().removeAllViews();
            this.queue.offer(valueAt);
        }
        this.foldableItemLayoutMap.clear();
    }

    /* renamed from: a */
    public void updateContent(int i) {
        float max = Math.max(0, Math.min(i, getCount() - 1)) * 180;
        float foldRotation = getFoldRotation();
        this.actionRunnable.performAction3();
        this.objectAnimator.cancel();
        this.objectAnimator.setFloatValues(foldRotation, max);
        this.objectAnimator.setDuration((long) Math.abs((600.0f * (max - foldRotation)) / 180.0f)).start();
    }

    /* renamed from: a */
    protected void performAction6() {
        updateContent((int) ((getFoldRotation() + 90.0f) / 180.0f));
    }

    /* renamed from: a */
    private boolean checkCondition3(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.timeMs == eventTime && this.stateValue == actionMasked) {
            return this.isEnabled2;
        }
        this.timeMs = eventTime;
        this.stateValue = actionMasked;
        if (getCount() > 0) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.offsetLocation(0.0f, getTranslationY());
            this.isEnabled2 = this.gestureDetector.onTouchEvent(obtain);
            obtain.recycle();
        } else {
            this.isEnabled2 = false;
        }
        if (actionMasked == 1 && !this.actionRunnable.isEnabled4()) {
            performAction6();
        }
        return this.isEnabled2;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.isEnabled3 = false;
        this.objectAnimator.cancel();
        this.actionRunnable.performAction3();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float y = motionEvent.getY() - motionEvent2.getY();
        int height = getHeight();
        if (!this.isEnabled3 && Math.abs(y) > this.ratio4 && height != 0) {
            this.isEnabled3 = true;
            this.ratio6 = getFoldRotation();
            this.ratio7 = y;
        }
        if (this.isEnabled3) {
            handleRatio2((((y - this.ratio7) * (180.0f * this.ratio5)) / height) + this.ratio6, true);
        }
        return this.isEnabled3;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int height = getHeight();
        if (height == 0) {
            return false;
        }
        float f3 = ((-f2) / height) * 180.0f;
        return this.actionRunnable.checkCondition2(Math.signum(f3) * Math.max(600.0f, Math.abs(f3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.widget.FoldableListLayout$a */
    /* loaded from: classes.dex */
    public class ActionRunnable implements Runnable {

        /* renamed from: b */
        private final Handler handler;

        /* renamed from: c */
        private boolean isEnabled4;

        /* renamed from: d */
        private long timeMs2;

        /* renamed from: e */
        private float ratio8;

        /* renamed from: f */
        private float ratio9;

        /* renamed from: g */
        private float ratio10;

        private ActionRunnable() {
            this.handler = new Handler();
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis();
            this.timeMs2 = currentTimeMillis;
            float max = Math.max(this.ratio9, Math.min(FoldableListLayout.this.getFoldRotation() + ((this.ratio8 / 1000.0f) * ((float) (currentTimeMillis - this.timeMs2))), this.ratio10));
            FoldableListLayout.this.setFoldRotation(max);
            if (max != this.ratio9 && max != this.ratio10) {
                performAction();
            } else {
                performAction3();
            }
        }

        /* renamed from: d */
        private void performAction() {
            this.handler.removeCallbacks(this);
            this.handler.postDelayed(this, 10L);
            this.isEnabled4 = true;
        }

        /* renamed from: a */
        void performAction3() {
            this.handler.removeCallbacks(this);
            this.isEnabled4 = false;
        }

        /* renamed from: b */
        boolean isEnabled4() {
            return this.isEnabled4;
        }

        /* renamed from: a */
        boolean checkCondition2(float f) {
            float foldRotation = FoldableListLayout.this.getFoldRotation();
            if (foldRotation % 180.0f == 0.0f) {
                return false;
            }
            this.timeMs2 = System.currentTimeMillis();
            this.ratio8 = f;
            this.ratio9 = ((int) (foldRotation / 180.0f)) * 180;
            this.ratio10 = this.ratio9 + 180.0f;
            performAction();
            return true;
        }

        /* renamed from: c */
        void performAction2() {
            this.timeMs2 = System.currentTimeMillis();
            this.ratio9 = 0.0f;
            this.ratio10 = this.ratio9 + 180.0f;
            this.ratio8 = 100.0f;
            if (FoldableListLayout.this.getCount() > 1) {
                performAction();
            }
        }
    }
}
