package com.sds.android.ttpod.component.scaleimage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.FloatMath;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* renamed from: com.sds.android.ttpod.component.scaleimage.b */
/* loaded from: classes.dex */
public class ImageScaleGestureDetector {

    /* renamed from: a */
    private final Context context;

    /* renamed from: b */
    private final ActionCallback actionCallback4;

    /* renamed from: c */
    private boolean isEnabled7;

    /* renamed from: d */
    private MotionEvent motionEvent;

    /* renamed from: e */
    private MotionEvent motionEvent2;

    /* renamed from: f */
    private float ratio;

    /* renamed from: g */
    private float ratio2;

    /* renamed from: h */
    private float ratio3;

    /* renamed from: i */
    private float ratio4;

    /* renamed from: j */
    private float ratio5;

    /* renamed from: k */
    private float ratio6;

    /* renamed from: l */
    private float ratio7;

    /* renamed from: m */
    private float ratio8;

    /* renamed from: n */
    private float ratio9;

    /* renamed from: o */
    private float ratio10;

    /* renamed from: p */
    private float ratio11;

    /* renamed from: q */
    private long timeMs;

    /* renamed from: r */
    private final float ratio12;

    /* renamed from: s */
    private float ratio13;

    /* renamed from: t */
    private float ratio14;

    /* renamed from: u */
    private boolean isEnabled12;

    /* compiled from: ImageScaleGestureDetector.java */
    /* renamed from: com.sds.android.ttpod.component.scaleimage.b$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        boolean checkCondition11(ImageScaleGestureDetector imageScaleGestureDetector);

        /* renamed from: a */
        boolean checkCondition10(ImageScaleGestureDetector imageScaleGestureDetector, float f, float f2);

        /* renamed from: b */
        void handleImageScaleGestureDetector(ImageScaleGestureDetector imageScaleGestureDetector);
    }

    /* compiled from: ImageScaleGestureDetector.java */
    /* renamed from: com.sds.android.ttpod.component.scaleimage.b$b */
    /* loaded from: classes.dex */
    public static class ItemHolder2 implements ActionCallback {
        @Override // com.sds.android.ttpod.component.scaleimage.ImageScaleGestureDetector.InterfaceC1330a
        /* renamed from: a */
        public boolean checkCondition10(ImageScaleGestureDetector imageScaleGestureDetector, float f, float f2) {
            return false;
        }

        @Override // com.sds.android.ttpod.component.scaleimage.ImageScaleGestureDetector.InterfaceC1330a
        /* renamed from: a */
        public boolean checkCondition11(ImageScaleGestureDetector imageScaleGestureDetector) {
            return true;
        }

        @Override // com.sds.android.ttpod.component.scaleimage.ImageScaleGestureDetector.InterfaceC1330a
        /* renamed from: b */
        public void handleImageScaleGestureDetector(ImageScaleGestureDetector imageScaleGestureDetector) {
        }
    }

    public ImageScaleGestureDetector(Context context, ActionCallback interfaceC1330a) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.context = context;
        this.actionCallback4 = interfaceC1330a;
        this.ratio12 = viewConfiguration.getScaledEdgeSlop();
    }

    /* renamed from: a */
    public boolean checkCondition(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        try {
            if (!this.isEnabled7) {
                switch (action & 255) {
                    case 2:
                        if (this.isEnabled12) {
                            boolean checkCondition2 = checkCondition2(motionEvent.getRawX(), motionEvent.getRawY(), this.ratio12, this.ratio13, this.ratio14);
                            boolean m5847a2 = checkCondition2(computeValue3(motionEvent, 1), computeValue(motionEvent, 1), this.ratio12, this.ratio13, this.ratio14);
                            if (!checkCondition2 && !m5847a2) {
                                this.isEnabled12 = false;
                                this.isEnabled7 = this.actionCallback4.checkCondition11(this);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (motionEvent.getPointerCount() >= 2) {
                            DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
                            this.ratio13 = displayMetrics.widthPixels - this.ratio12;
                            this.ratio14 = displayMetrics.heightPixels - this.ratio12;
                            performAction();
                            this.motionEvent = MotionEvent.obtain(motionEvent);
                            this.timeMs = 0L;
                            handleMotionEvent(motionEvent);
                            boolean m5847a3 = checkCondition2(motionEvent.getRawX(), motionEvent.getRawY(), this.ratio12, this.ratio13, this.ratio14);
                            boolean m5847a4 = checkCondition2(computeValue3(motionEvent, 1), computeValue(motionEvent, 1), this.ratio12, this.ratio13, this.ratio14);
                            if (m5847a3 || m5847a4) {
                                this.isEnabled12 = true;
                                break;
                            } else {
                                this.isEnabled7 = this.actionCallback4.checkCondition11(this);
                                break;
                            }
                        }
                        break;
                }
            } else {
                switch (action & 255) {
                    case 2:
                        if (motionEvent.getPointerCount() >= 2) {
                            handleMotionEvent(motionEvent);
                            this.ratio = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
                            this.ratio2 = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
                            if (this.ratio10 / this.ratio11 > 0.67f && this.actionCallback4.checkCondition10(this, this.ratio, this.ratio2)) {
                                this.motionEvent.recycle();
                                this.motionEvent = MotionEvent.obtain(motionEvent);
                                break;
                            }
                        }
                        break;
                    case 3:
                        if (!this.isEnabled12) {
                            this.actionCallback4.handleImageScaleGestureDetector(this);
                        }
                        performAction();
                        break;
                    case 6:
                        handleMotionEvent(motionEvent);
                        if (!this.isEnabled12) {
                            this.actionCallback4.handleImageScaleGestureDetector(this);
                        }
                        performAction();
                        break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    /* renamed from: a */
    private boolean checkCondition2(float f, float f2, float f3, float f4, float f5) {
        return f < f3 || f2 < f3 || f > f4 || f2 > f5;
    }

    /* renamed from: a */
    private static float computeValue3(MotionEvent motionEvent, int i) {
        return (motionEvent.getRawX() - motionEvent.getX()) + motionEvent.getX(i);
    }

    /* renamed from: b */
    private static float computeValue(MotionEvent motionEvent, int i) {
        return (motionEvent.getRawY() - motionEvent.getY()) + motionEvent.getY(i);
    }

    /* renamed from: b */
    private void handleMotionEvent(MotionEvent motionEvent) {
        if (this.motionEvent2 != null) {
            this.motionEvent2.recycle();
        }
        this.motionEvent2 = MotionEvent.obtain(motionEvent);
        this.ratio7 = -1.0f;
        this.ratio8 = -1.0f;
        this.ratio9 = -1.0f;
        MotionEvent motionEvent2 = this.motionEvent;
        float x = motionEvent2.getX(0);
        float y = motionEvent2.getY(0);
        float x2 = motionEvent2.getX(1);
        float y2 = motionEvent2.getY(1);
        float x3 = motionEvent.getX(0);
        float y3 = motionEvent.getY(0);
        float x4 = motionEvent.getX(1);
        this.ratio3 = x2 - x;
        this.ratio4 = y2 - y;
        this.ratio5 = x4 - x3;
        this.ratio6 = motionEvent.getY(1) - y3;
        this.timeMs = motionEvent.getEventTime() - motionEvent2.getEventTime();
        this.ratio10 = motionEvent.getPressure(0) + motionEvent.getPressure(1);
        this.ratio11 = motionEvent2.getPressure(1) + motionEvent2.getPressure(0);
    }

    /* renamed from: c */
    private void performAction() {
        if (this.motionEvent != null) {
            this.motionEvent.recycle();
            this.motionEvent = null;
        }
        if (this.motionEvent2 != null) {
            this.motionEvent2.recycle();
            this.motionEvent2 = null;
        }
        this.isEnabled12 = false;
        this.isEnabled7 = false;
    }

    /* renamed from: a */
    public boolean isEnabled7() {
        return this.isEnabled7;
    }

    /* renamed from: b */
    public float computeValue2() {
        if (this.ratio7 == -1.0f) {
            float f = this.ratio5;
            float f2 = this.ratio6;
            this.ratio7 = (float) Math.sqrt((f * f) + (f2 * f2));
        }
        if (this.ratio8 == -1.0f) {
            float f3 = this.ratio3;
            float f4 = this.ratio4;
            this.ratio8 = (float) Math.sqrt((f3 * f3) + (f4 * f4));
        }
        if (this.ratio9 == -1.0f) {
            this.ratio9 = this.ratio7 / this.ratio8;
        }
        return this.ratio9;
    }
}
