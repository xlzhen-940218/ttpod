package com.sds.android.ttpod.widget.p140a;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.sds.android.ttpod.widget.DraggableListView;

/* renamed from: com.sds.android.ttpod.widget.a.a */
/* loaded from: classes.dex */
public class DragSortController extends SimpleFloatViewController implements GestureDetector.OnGestureListener, View.OnTouchListener {

    /* renamed from: a */
    private int stateValue2;

    /* renamed from: b */
    private boolean isEnabled5;

    /* renamed from: c */
    private GestureDetector gestureDetector2;

    /* renamed from: d */
    private int stateValue3;

    /* renamed from: e */
    private int[] intArray;

    /* renamed from: f */
    private int stateValue4;

    /* renamed from: g */
    private int stateValue5;

    /* renamed from: h */
    private boolean isEnabled6;

    /* renamed from: i */
    private int stateValue6;

    /* renamed from: j */
    private DraggableListView draggableListView;

    public DragSortController(DraggableListView draggableListView, int i, int i2) {
        super(draggableListView);
        this.stateValue2 = 0;
        this.isEnabled5 = true;
        this.stateValue3 = -1;
        this.intArray = new int[2];
        this.isEnabled6 = false;
        this.draggableListView = draggableListView;
        this.gestureDetector2 = new GestureDetector(draggableListView.getContext(), this);
        this.stateValue6 = i;
        setStateValue2(i2);
    }

    /* renamed from: a */
    public void setStateValue6(int i) {
        this.stateValue6 = i;
    }

    /* renamed from: b */
    public void setStateValue2(int i) {
        this.stateValue2 = i;
    }

    /* renamed from: a */
    public void setIsEnabled5(boolean z) {
        this.isEnabled5 = z;
    }

    /* renamed from: a */
    public boolean checkCondition(int i, int i2, int i3) {
        int i4 = 0;
        if (this.isEnabled5) {
            i4 = 12;
        }
        this.isEnabled6 = this.draggableListView.checkCondition5(i - this.draggableListView.getHeaderViewsCount(), i4, i2, i3);
        return this.isEnabled6;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.draggableListView.isEnabled9() && !this.draggableListView.isEnabled6()) {
            this.gestureDetector2.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: a */
    public int computeValue2(MotionEvent motionEvent) {
        return computeValue(motionEvent);
    }

    /* renamed from: b */
    private int computeValue(MotionEvent motionEvent) {
        return bindViews(motionEvent, this.stateValue6);
    }

    /* renamed from: a */
    private int bindViews(MotionEvent motionEvent, int i) {
        int pointToPosition = this.draggableListView.pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        int headerViewsCount = this.draggableListView.getHeaderViewsCount();
        int footerViewsCount = this.draggableListView.getFooterViewsCount();
        int count = this.draggableListView.getCount();
        if (pointToPosition != -1 && pointToPosition >= headerViewsCount && pointToPosition < count - footerViewsCount) {
            View childAt = this.draggableListView.getChildAt(pointToPosition - this.draggableListView.getFirstVisiblePosition());
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            View findViewById = i == 0 ? childAt : childAt.findViewById(i);
            if (findViewById != null) {
                findViewById.getLocationOnScreen(this.intArray);
                if (rawX > this.intArray[0] && rawY > this.intArray[1] && rawX < this.intArray[0] + findViewById.getWidth()) {
                    if (rawY < findViewById.getHeight() + this.intArray[1]) {
                        this.stateValue4 = childAt.getLeft();
                        this.stateValue5 = childAt.getTop();
                        return pointToPosition;
                    }
                }
            }
        }
        return -1;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.stateValue3 = computeValue2(motionEvent);
        if (this.stateValue3 != -1 && this.stateValue2 == 0) {
            checkCondition(this.stateValue3, ((int) motionEvent.getX()) - this.stateValue4, ((int) motionEvent.getY()) - this.stateValue5);
            return true;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
