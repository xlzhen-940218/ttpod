package com.sds.android.ttpod.activities.musiccircle.radar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.a */
/* loaded from: classes.dex */
public class DrawView extends View {

    /* renamed from: a */
    private final int stateValue;

    /* renamed from: b */
    private Paint paint;

    /* renamed from: c */
    private ActionCallback actionCallback;

    /* renamed from: d */
    private float ratio;

    /* renamed from: e */
    private float ratio2;

    /* renamed from: f */
    private float ratio3;

    /* renamed from: g */
    private float ratio4;

    /* renamed from: h */
    private float ratio5;

    /* renamed from: i */
    private float ratio6;

    /* renamed from: j */
    private Timer timer;

    /* renamed from: k */
    private Handler handler;

    /* compiled from: DrawView.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.radar.a$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void updateContent3(int i, int i2, int i3);
    }

    /* renamed from: a */
    static /* synthetic */ float computeValue4(DrawView drawView, double d) {
        float f = (float) (drawView.ratio5 - d);
        drawView.ratio5 = f;
        return f;
    }

    /* renamed from: b */
    static /* synthetic */ float computeValue3(DrawView drawView, double d) {
        float f = (float) (drawView.ratio5 + d);
        drawView.ratio5 = f;
        return f;
    }

    /* renamed from: c */
    static /* synthetic */ float computeValue2(DrawView drawView, double d) {
        float f = (float) (drawView.ratio6 - d);
        drawView.ratio6 = f;
        return f;
    }

    /* renamed from: d */
    static /* synthetic */ float computeValue(DrawView drawView, double d) {
        float f = (float) (drawView.ratio6 + d);
        drawView.ratio6 = f;
        return f;
    }

    public DrawView(Context context, int i, ActionCallback interfaceC0830a) {
        super(context);
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setColor(-1);
        this.paint.setStrokeWidth(3.0f);
        this.timer = new Timer();
        this.handler = new Handler() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        if (DrawView.this.ratio - DrawView.this.ratio2 > 1.0E-5d) {
                            if (Math.abs(DrawView.this.ratio5 - DrawView.this.ratio2) > 2.5d) {
                                DrawView.computeValue4(DrawView.this, 1.0d);
                            }
                        } else if (Math.abs(DrawView.this.ratio5 - DrawView.this.ratio2) > 2.5d) {
                            DrawView.computeValue3(DrawView.this, 1.0d);
                        }
                        if (DrawView.this.ratio3 - DrawView.this.ratio4 > 1.0E-5d) {
                            if (Math.abs(DrawView.this.ratio6 - DrawView.this.ratio4) > 2.5d) {
                                DrawView.computeValue2(DrawView.this, 1.0d);
                            }
                        } else if (Math.abs(DrawView.this.ratio6 - DrawView.this.ratio4) > 2.5d) {
                            DrawView.computeValue(DrawView.this, 1.0d);
                        }
                        DrawView.this.invalidate();
                        return;
                    default:
                        return;
                }
            }
        };
        this.actionCallback = interfaceC0830a;
        this.stateValue = i;
    }

    /* renamed from: a */
    public void performAction() {
        this.timer.cancel();
        this.handler.removeMessages(1);
    }

    /* renamed from: a */
    public void handleRatio(float f, float f2, float f3, float f4) {
        this.ratio = f;
        this.ratio2 = f2;
        this.ratio3 = f3;
        this.ratio4 = f4;
        this.ratio5 = this.ratio;
        this.ratio6 = this.ratio3;
        this.timer.schedule(new TimerTask() { // from class: com.sds.android.ttpod.activities.musiccircle.radar.a.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                DrawView.this.handler.sendMessage(DrawView.this.handler.obtainMessage(1));
            }
        }, 0L, 5L);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.paint;
        canvas.drawLine(this.ratio, this.ratio3, this.ratio5, this.ratio6, paint);
        if (Math.abs(this.ratio6 - this.ratio4) < 2.5d && Math.abs(this.ratio5 - this.ratio2) < 2.5d) {
            canvas.drawCircle(this.ratio5, this.ratio6, 3.0f, paint);
            this.timer.cancel();
            this.actionCallback.updateContent3(this.stateValue, (int) this.ratio5, (int) this.ratio6);
        }
    }
}
