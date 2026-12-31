package com.sds.android.ttpod.component.landscape;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.sds.android.ttpod.framework.p106a.ViewUtils;

/* loaded from: classes.dex */
public class GestureView extends View {

    /* renamed from: a */
    private ActionCallback4 actionCallback4;

    /* renamed from: b */
    private ActionCallback actionCallback;

    /* renamed from: c */
    private ActionCallback2 actionCallback2;

    /* renamed from: d */
    private ActionCallback3 actionCallback3;

    /* renamed from: e */
    private PointF pointF;

    /* renamed from: f */
    private PointF pointF2;

    /* renamed from: g */
    private ItemViewHolder itemViewHolder;

    /* renamed from: h */
    private ItemViewHolder2 itemViewHolder2;

    /* renamed from: i */
    private boolean isEnabled;

    /* renamed from: com.sds.android.ttpod.component.landscape.GestureView$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void handleAmount2(double d);
    }

    /* renamed from: com.sds.android.ttpod.component.landscape.GestureView$b */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: b */
        void handleAmount(double d);
    }

    /* renamed from: com.sds.android.ttpod.component.landscape.GestureView$c */
    /* loaded from: classes.dex */
    public interface ActionCallback3 {
        /* renamed from: a */
        void updateContent14(int i);
    }

    /* renamed from: com.sds.android.ttpod.component.landscape.GestureView$d */
    /* loaded from: classes.dex */
    public interface ActionCallback4 {
        /* renamed from: a */
        void handleRatio14(float f, float f2, float f3, float f4);
    }

    /* renamed from: com.sds.android.ttpod.component.landscape.GestureView$f */
    /* loaded from: classes.dex */
    public static class ItemViewHolder2 {

        /* renamed from: a */
        private View view;

        /* renamed from: b */
        private View.OnLongClickListener onLongClickListener;

        /* renamed from: c */
        private float ratio;

        /* renamed from: d */
        private float ratio2;

        /* renamed from: e */
        private float ratio3;

        /* renamed from: f */
        private boolean isEnabled2;

        public ItemViewHolder2(View view) {
            this.view = view;
            float f = view.getResources().getDisplayMetrics().density * 15.0f;
            this.ratio3 = f * f;
        }

        /* renamed from: a */
        public void handleMotionEvent2(MotionEvent motionEvent) {
            this.ratio = motionEvent.getX();
            this.ratio2 = motionEvent.getY();
            this.isEnabled2 = false;
        }

        /* renamed from: b */
        public void handleMotionEvent(MotionEvent motionEvent) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (((x - this.ratio) * (x - this.ratio)) + ((y - this.ratio2) * (y - this.ratio2)) >= this.ratio3) {
                this.isEnabled2 = true;
            }
        }

        /* renamed from: a */
        public boolean checkCondition() {
            if (this.isEnabled2 || this.onLongClickListener == null) {
                return false;
            }
            return this.onLongClickListener.onLongClick(this.view);
        }

        /* renamed from: b */
        public void performAction22() {
            this.isEnabled2 = true;
        }

        /* renamed from: a */
        public void handleOnLongClickListener(View.OnLongClickListener onLongClickListener) {
            this.onLongClickListener = onLongClickListener;
            this.view.setLongClickable(true);
        }
    }

    /* renamed from: com.sds.android.ttpod.component.landscape.GestureView$e */
    /* loaded from: classes.dex */
    public static class ItemViewHolder {

        /* renamed from: a */
        private View view2;

        /* renamed from: b */
        private View.OnClickListener onClickListener;

        /* renamed from: c */
        private float ratio4;

        /* renamed from: d */
        private float ratio5;

        /* renamed from: e */
        private float ratio6;

        /* renamed from: f */
        private long timeMs;

        /* renamed from: g */
        private boolean isEnabled3;

        public ItemViewHolder(View view) {
            this.view2 = view;
            float f = view.getResources().getDisplayMetrics().density * 15.0f;
            this.ratio6 = f * f;
        }

        /* renamed from: a */
        public void handleMotionEvent5(MotionEvent motionEvent) {
            this.ratio4 = motionEvent.getX();
            this.ratio5 = motionEvent.getY();
            this.timeMs = System.currentTimeMillis();
            this.isEnabled3 = false;
        }

        /* renamed from: b */
        public void handleMotionEvent4(MotionEvent motionEvent) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (((x - this.ratio4) * (x - this.ratio4)) + ((y - this.ratio5) * (y - this.ratio5)) >= this.ratio6) {
                this.isEnabled3 = true;
            }
        }

        /* renamed from: c */
        public void handleMotionEvent3(MotionEvent motionEvent) {
            if (!this.isEnabled3 && System.currentTimeMillis() - this.timeMs < ViewConfiguration.getLongPressTimeout()) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (((x - this.ratio4) * (x - this.ratio4)) + ((y - this.ratio5) * (y - this.ratio5)) < this.ratio6 && this.onClickListener != null) {
                    this.onClickListener.onClick(this.view2);
                }
            }
        }

        /* renamed from: a */
        public void performAction23() {
            this.isEnabled3 = true;
        }

        /* renamed from: a */
        public void handleOnClickListener(View.OnClickListener onClickListener) {
            this.onClickListener = onClickListener;
            this.view2.setClickable(true);
        }
    }

    public GestureView(Context context) {
        this(context, null);
    }

    public GestureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GestureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pointF = new PointF();
        this.pointF2 = new PointF();
        this.isEnabled = false;
    }

    public void setGestureTranslation(ActionCallback4 interfaceC1238d) {
        this.actionCallback4 = interfaceC1238d;
    }

    public void setGestureRotate(ActionCallback interfaceC1235a) {
        this.actionCallback = interfaceC1235a;
    }

    public void setGestureScale(ActionCallback2 interfaceC1236b) {
        this.actionCallback2 = interfaceC1236b;
    }

    public void setGestureState(ActionCallback3 interfaceC1237c) {
        this.actionCallback3 = interfaceC1237c;
    }

    public void setTTPodClickListener(View.OnClickListener onClickListener) {
        if (this.itemViewHolder == null) {
            this.itemViewHolder = new ItemViewHolder(this);
        }
        this.itemViewHolder.handleOnClickListener(onClickListener);
    }

    public void setTTPodLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (this.itemViewHolder2 == null) {
            this.itemViewHolder2 = new ItemViewHolder2(this);
        }
        this.itemViewHolder2.handleOnLongClickListener(onLongClickListener);
    }

    @Override // android.view.View
    public boolean performLongClick() {
        if (this.itemViewHolder2 != null) {
            this.itemViewHolder2.checkCondition();
        }
        return super.performLongClick();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                if (this.itemViewHolder != null) {
                    this.itemViewHolder.handleMotionEvent5(motionEvent);
                }
                if (this.itemViewHolder2 != null) {
                    this.itemViewHolder2.handleMotionEvent2(motionEvent);
                }
                if (this.actionCallback3 != null) {
                    this.actionCallback3.updateContent14(33);
                    break;
                }
                break;
            case 1:
                if (this.itemViewHolder != null) {
                    this.itemViewHolder.handleMotionEvent3(motionEvent);
                }
                if (this.actionCallback3 != null) {
                    this.actionCallback3.updateContent14(32);
                    break;
                }
                break;
            case 2:
                if (this.itemViewHolder != null) {
                    this.itemViewHolder.handleMotionEvent4(motionEvent);
                }
                if (this.itemViewHolder2 != null) {
                    this.itemViewHolder2.handleMotionEvent(motionEvent);
                }
                if (this.isEnabled && motionEvent.getPointerCount() >= 2) {
                    handleMotionEvent7(motionEvent);
                }
                ViewUtils.setParentDisallowIntercept((View) this, true);
                break;
            case 6:
            case 262:
                this.isEnabled = false;
                if (this.actionCallback3 != null) {
                    this.actionCallback3.updateContent14(31);
                    break;
                }
                break;
            case 261:
                if (this.itemViewHolder != null) {
                    this.itemViewHolder.performAction23();
                }
                if (this.itemViewHolder2 != null) {
                    this.itemViewHolder2.performAction22();
                }
                if (motionEvent.getPointerCount() >= 2) {
                    this.isEnabled = true;
                    if (this.actionCallback3 != null) {
                        this.actionCallback3.updateContent14(30);
                    }
                    handleMotionEvent6(motionEvent, this.pointF, this.pointF2);
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private void handleMotionEvent6(MotionEvent motionEvent, PointF pointF, PointF pointF2) {
        try {
            pointF.x = motionEvent.getX(motionEvent.getPointerId(0));
            pointF.y = motionEvent.getY(motionEvent.getPointerId(0));
            pointF2.x = motionEvent.getX(motionEvent.getPointerId(1));
            pointF2.y = motionEvent.getY(motionEvent.getPointerId(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private PointF getPointF2(PointF pointF, PointF pointF2) {
        return new PointF(pointF2.x - pointF.x, pointF2.y - pointF.y);
    }

    /* renamed from: a */
    private double computeValue12(PointF pointF) {
        return Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
    }

    /* renamed from: b */
    private double computeValue11(PointF pointF) {
        return (Math.atan2(pointF.y, pointF.x) * 180.0d) / 3.141592653589793d;
    }

    /* renamed from: a */
    private void handleMotionEvent7(MotionEvent motionEvent) {
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        handleMotionEvent6(motionEvent, pointF, pointF2);
        PointF getPointF2 = getPointF2(this.pointF, pointF);
        PointF m6389a2 = getPointF2(this.pointF2, pointF2);
        PointF m6389a3 = getPointF2(this.pointF, this.pointF2);
        PointF m6389a4 = getPointF2(pointF, pointF2);
        double computeValue12 = computeValue12(m6389a3);
        double m6390a2 = computeValue12(m6389a4);
        double computeValue11 = computeValue11(m6389a3);
        double m6386b2 = computeValue11(m6389a4);
        if (this.actionCallback4 != null) {
            this.actionCallback4.handleRatio14(getPointF2.x, getPointF2.y, m6389a2.x, m6389a2.y);
        }
        if (this.actionCallback2 != null) {
            this.actionCallback2.handleAmount(m6390a2 - computeValue12);
        }
        if (this.actionCallback != null) {
            double d = m6386b2 - computeValue11;
            if (d > 180.0d) {
                d -= 360.0d;
            } else if (d < -180.0d) {
                d += 360.0d;
            }
            this.actionCallback.handleAmount2(d);
        }
    }
}
