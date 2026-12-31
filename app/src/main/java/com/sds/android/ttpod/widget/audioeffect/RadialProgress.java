package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;


/* loaded from: classes.dex */
public class RadialProgress extends RadialProgressWidget {

    /* renamed from: l */
    private boolean isEnabled;

    /* renamed from: m */
    private boolean isEnabled2;

    /* renamed from: n */
    private int stateValue;

    /* renamed from: o */
    private final float ratio;

    /* renamed from: p */
    private final int stateValue2;

    /* renamed from: q */
    private final int stateValue3;

    /* renamed from: r */
    private int stateValue4;

    /* renamed from: s */
    private final int stateValue5;

    /* renamed from: t */
    private int stateValue6;

    /* renamed from: u */
    private int stateValue7;

    /* renamed from: v */
    private int stateValue8;

    /* renamed from: w */
    private boolean isEnabled3;

    public RadialProgress(Context context) {
        this(context, null);
    }

    public RadialProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled = false;
        this.isEnabled2 = false;
        this.stateValue = 100;
        this.ratio = getResources().getDisplayMetrics().density;
        this.stateValue2 = (int) (this.ratio * 4.0f);
        this.stateValue3 = (int) (this.ratio * 20.0f);
        this.stateValue4 = 1;
        this.stateValue5 = (int) (this.ratio * 280.0f);
        this.stateValue6 = 0;
        this.stateValue7 = 0;
        this.stateValue8 = 100;
        this.isEnabled3 = false;
        performAction4();
    }

    /* renamed from: a */
    private void handleMotionEvent(MotionEvent motionEvent) {
        this.ratio6 = (int) motionEvent.getX();
        this.ratio7 = (int) motionEvent.getY();
        if (this.actionCallback != null) {
            this.actionCallback.performAction3();
        }
        if (checkCondition2((int) this.ratio6, (int) this.ratio7)) {
            this.isEnabled = true;
        } else {
            this.isEnabled = false;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        this.isEnabled3 = false;
    }

    /* renamed from: a */
    private void performAction4() {
        if (this.ratio * 10.0f == 10.0f) {
            this.stateValue6 = 50;
            this.stateValue4 = 1;
            this.stateValue8 = 78;
        } else if (this.ratio * 10.0f == 15.0f) {
            this.stateValue6 = 110;
            this.stateValue4 = 0;
        } else if (this.ratio * 10.0f == 20.0f) {
            this.stateValue6 = 240;
            this.stateValue4 = 2;
            this.stateValue8 = 100;
        } else if (this.ratio * 10.0f == 30.0f) {
            this.stateValue6 = 300;
            this.stateValue4 = 3;
            this.stateValue8 = 400;
        } else {
            this.stateValue6 = 0;
            this.stateValue4 = 0;
        }
    }

    @Override // com.sds.android.ttpod.widget.audioeffect.RadialProgressWidget, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i = 0;
        if (this.isEnabled6) {
            switch (motionEvent.getAction()) {
                case 0:
                    handleMotionEvent(motionEvent);
                    return true;
                case 1:
                    if (this.actionCallback != null) {
                        this.actionCallback.performAction();
                    }
                    this.ratio10 = 0.0f;
                    this.ratio11 = 0.0f;
                    this.isEnabled = false;
                    this.isEnabled2 = false;
                    this.isEnabled3 = false;
                    return true;
                case 2:
                    if (this.actionCallback != null) {
                        this.actionCallback.performAction2();
                    }
                    if (this.isEnabled) {
                        return true;
                    }
                    if (checkCondition2((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.isEnabled2 = true;
                        this.stateValue7 = this.stateValue5;
                    } else {
                        this.isEnabled2 = false;
                        this.stateValue7 = this.stateValue6;
                    }
                    int abs = Math.abs(((int) motionEvent.getX()) - ((int) this.ratio6));
                    int abs2 = Math.abs(((int) motionEvent.getY()) - ((int) this.ratio7));
                    if (Math.sqrt((abs * abs) + (abs2 * abs2)) >= 20.0d) {
                        this.ratio8 = motionEvent.getX() - this.ratio10;
                        this.ratio9 = motionEvent.getY() - this.ratio11;
                        int sqrt = (int) (Math.sqrt((this.ratio8 * this.ratio8) + (this.ratio9 * this.ratio9)) * 100.0d);
                        if (sqrt != 0 && this.isEnabled3) {
                            int computeValue4 = computeValue4(new Point((int) this.ratio10, (int) this.ratio11), new Point(this.width / 2, this.height / 2), new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
                            int i2 = computeValue4 / this.stateValue;
                            if ((i2 >= this.stateValue4 && Math.abs(computeValue4) > this.stateValue7) || (computeValue4 > 0 && i2 == 0 && sqrt > this.stateValue8)) {
                                i = 1;
                            } else if ((i2 <= (-this.stateValue4) && Math.abs(computeValue4) > this.stateValue7) || (computeValue4 < 0 && i2 == 0 && sqrt > this.stateValue8)) {
                                i = -1;
                            }
                            if (i != 0) {
                                updateContent(i + this.stateValue17);
                            }
                        }
                        this.ratio10 = motionEvent.getX();
                        this.ratio11 = motionEvent.getY();
                        this.isEnabled3 = true;
                        return true;
                    }
                    return true;
                default:
                    return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private int computeValue4(Point point, Point point2, Point point3) {
        Point point4 = new Point(point2.x - point.x, point2.y - point.y);
        Point point5 = new Point(point2.x - point3.x, point2.y - point3.y);
        return (point4.x * point5.y) - (point4.y * point5.x);
    }
}
