package com.sds.android.ttpod.activities.musiccircle.shake;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.shake.c */
/* loaded from: classes.dex */
public class Shaker implements SensorEventListener {

    /* renamed from: a */
    private Sensor sensor;

    /* renamed from: b */
    private SensorManager sensorManager;

    /* renamed from: c */
    private float[] floatArray2;

    /* renamed from: d */
    private ActionCallback33 actionCallback33;

    /* renamed from: e */
    private long timeMs11;

    /* renamed from: f */
    private int stateValue38 = 1;

    /* compiled from: Shaker.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.shake.c$a */
    /* loaded from: classes.dex */
    public interface ActionCallback33 {
        void onShake();
    }

    public Shaker(Context context, ActionCallback33 interfaceC0849a) {
        this.actionCallback33 = interfaceC0849a;
        this.sensorManager = (SensorManager) context.getSystemService("sensor");
        this.sensor = this.sensorManager.getDefaultSensor(1);
    }

    /* renamed from: a */
    public void performAction69() {
        this.stateValue38 = 0;
        this.sensorManager.registerListener(this, this.sensor, 1);
    }

    /* renamed from: b */
    public void performAction68() {
        this.stateValue38 = 1;
        this.sensorManager.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            if (this.floatArray2 == null) {
                this.floatArray2 = new float[3];
                handleFloatArray(fArr);
                return;
            }
            float abs = Math.abs(fArr[0] - this.floatArray2[0]);
            float abs2 = Math.abs(fArr[1] - this.floatArray2[1]);
            float abs3 = Math.abs(fArr[2] - this.floatArray2[2]);
            handleFloatArray(fArr);
            if (this.stateValue38 == 0 && System.currentTimeMillis() - this.timeMs11 > 500 && checkCondition31(abs, abs2, abs3) && this.actionCallback33 != null) {
                this.timeMs11 = System.currentTimeMillis();
                this.actionCallback33.onShake();
            }
        }
    }

    /* renamed from: a */
    private void handleFloatArray(float[] fArr) {
        if (this.floatArray2 != null) {
            this.floatArray2[0] = fArr[0];
            this.floatArray2[1] = fArr[1];
            this.floatArray2[2] = fArr[2];
        }
    }

    /* renamed from: a */
    private boolean checkCondition31(float f, float f2, float f3) {
        return f > 9.0f || f2 > 9.0f || f3 > 9.0f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
