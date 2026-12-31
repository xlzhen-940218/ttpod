package com.sds.android.ttpod.framework.modules.core.p113b.p114a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;

/* renamed from: com.sds.android.ttpod.framework.modules.core.b.a.a */
/* loaded from: classes.dex */
public class ShakeManager implements SensorEventListener {

    /* renamed from: g */
    private float[] floatArray;

    /* renamed from: o */
    private boolean isEnabled;

    /* renamed from: s */
    private SensorManager sensorManager2;

    /* renamed from: t */
    private OnShakeListener onShakeListener;

    /* renamed from: u */
    private int stateValue;

    /* renamed from: v */
    private int stateValue2;

    /* renamed from: w */
    private int stateValue3;

    /* renamed from: a */
    private float ratio = -12.0f;

    /* renamed from: b */
    private float ratio2 = 12.0f;

    /* renamed from: c */
    private float ratio3 = -12.0f;

    /* renamed from: d */
    private float ratio4 = 12.0f;

    /* renamed from: e */
    private float ratio5 = -12.0f;

    /* renamed from: f */
    private float ratio6 = 12.0f;

    /* renamed from: h */
    private float ratio7 = 0.0f;

    /* renamed from: i */
    private float ratio8 = 0.0f;

    /* renamed from: j */
    private float ratio9 = 0.0f;

    /* renamed from: k */
    private boolean isEnabled2 = false;

    /* renamed from: l */
    private boolean isEnabled3 = false;

    /* renamed from: m */
    private boolean isEnabled4 = false;

    /* renamed from: n */
    private boolean isEnabled5 = false;

    /* renamed from: p */
    private long timeMs = 0;

    /* renamed from: q */
    private long timeMs2 = 0;

    /* renamed from: r */
    private long timeMs3 = 0;

    /* renamed from: x */
    private Handler handler = new Handler() { // from class: com.sds.android.ttpod.framework.modules.core.b.a.a.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    if (ShakeManager.this.onShakeListener != null) {
                        if (ShakeManager.this.ratio7 > 0.0f) {
                            ShakeManager.this.onShakeListener.onShakeX(1);
                        } else {
                            ShakeManager.this.onShakeListener.onShakeX(2);
                        }
                    }
                    ShakeManager.this.isEnabled2 = false;
                    return;
                case 1:
                    if (ShakeManager.this.onShakeListener != null) {
                        if (ShakeManager.this.ratio8 > 0.0f) {
                            ShakeManager.this.onShakeListener.onShakeY(1);
                        } else {
                            ShakeManager.this.onShakeListener.onShakeY(2);
                        }
                    }
                    ShakeManager.this.isEnabled3 = false;
                    return;
                case 2:
                    if (ShakeManager.this.onShakeListener != null) {
                        if (ShakeManager.this.ratio9 > 0.0f) {
                            ShakeManager.this.onShakeListener.onShakeZ(1);
                        } else {
                            ShakeManager.this.onShakeListener.onShakeZ(2);
                        }
                    }
                    ShakeManager.this.isEnabled4 = false;
                    return;
                default:
                    return;
            }
        }
    };

    /* compiled from: ShakeManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.core.b.a.a$a */
    /* loaded from: classes.dex */
    public interface OnShakeListener {
        /* renamed from: a */
        void onShakeX(int i);

        /* renamed from: b */
        void onShakeY(int i);

        /* renamed from: c */
        void onShakeZ(int i);
    }

    public ShakeManager(Context context, boolean z, int i) {
        this.isEnabled = false;
        this.sensorManager2 = (SensorManager) context.getSystemService("sensor");
        if (-2 == i) {
            this.stateValue = 3;
            this.stateValue3 = 1000;
            this.isEnabled = false;
        } else {
            this.stateValue = i;
            this.stateValue3 = 800;
            this.isEnabled = z;
        }
        this.stateValue2 = 1;
    }

    /* renamed from: a */
    public void setSensitivityRange(int i, int i2) {
        if (i <= 0 && i >= -600 && i2 >= 0 && i2 <= 600) {
            setAxisThresholds((i - 30) / 10.0f, (i2 + 30) / 10.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* renamed from: a */
    private void setAxisThresholds(float f, float f2, float f3, float f4, float f5, float f6) {
        if (0.0f != f) {
            this.ratio = f;
        }
        if (0.0f != f2) {
            this.ratio2 = f2;
        }
        if (0.0f != f3) {
            this.ratio3 = f3;
        }
        if (0.0f != f4) {
            this.ratio4 = f4;
        }
        if (0.0f != f5) {
            this.ratio5 = f5;
        }
        if (0.0f != f6) {
            this.ratio6 = f6;
        }
    }

    /* renamed from: a */
    public void setOnShakeListener(OnShakeListener interfaceC1857a) {
        if (interfaceC1857a != null) {
            this.onShakeListener = interfaceC1857a;
            if (!this.isEnabled5) {
                this.sensorManager2.registerListener(this, this.sensorManager2.getDefaultSensor(1), this.stateValue);
                this.isEnabled5 = true;
            }
        }
    }

    /* renamed from: a */
    public void unregister() {
        if (this.isEnabled5) {
            this.sensorManager2.unregisterListener(this);
            this.isEnabled5 = false;
        }
        this.onShakeListener = null;
    }

    /* renamed from: a */
    private float maxAbs(float f, float f2) {
        return Math.abs(f) >= Math.abs(f2) ? f : f2;
    }

    /* renamed from: a */
    private void checkAxisX(float f) {
        if (f < this.ratio || f > this.ratio2) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.isEnabled) {
                if (this.isEnabled2) {
                    this.ratio7 = maxAbs(this.ratio7, f);
                } else if (currentTimeMillis - this.timeMs > this.stateValue3) {
                    this.isEnabled2 = true;
                    this.ratio7 = f;
                    this.handler.sendEmptyMessageDelayed(0, 500L);
                }
            } else if (currentTimeMillis - this.timeMs > this.stateValue3 && this.onShakeListener != null) {
                this.onShakeListener.onShakeX(this.stateValue2);
            }
            this.timeMs = currentTimeMillis;
        }
    }

    /* renamed from: b */
    private void checkAxisY(float f) {
        if (f < this.ratio3 || f > this.ratio4) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.isEnabled) {
                if (this.isEnabled3) {
                    this.ratio8 = maxAbs(this.ratio8, f);
                } else if (currentTimeMillis - this.timeMs2 > this.stateValue3) {
                    this.isEnabled3 = true;
                    this.ratio8 = f;
                    this.handler.sendEmptyMessageDelayed(1, 500L);
                }
            } else if (currentTimeMillis - this.timeMs2 > this.stateValue3 && this.onShakeListener != null) {
                this.onShakeListener.onShakeY(this.stateValue2);
            }
            this.timeMs2 = currentTimeMillis;
        }
    }

    /* renamed from: c */
    private void checkAxisZ(float f) {
        if (f < this.ratio5 || f > this.ratio6) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.isEnabled) {
                if (this.isEnabled4) {
                    this.ratio9 = maxAbs(this.ratio9, f);
                } else if (currentTimeMillis - this.timeMs3 > this.stateValue3) {
                    this.isEnabled4 = true;
                    this.ratio9 = f;
                    this.handler.sendEmptyMessageDelayed(2, 500L);
                }
            } else if (currentTimeMillis - this.timeMs3 > this.stateValue3 && this.onShakeListener != null) {
                this.onShakeListener.onShakeZ(this.stateValue2);
            }
            this.timeMs3 = currentTimeMillis;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            if (this.floatArray == null) {
                this.floatArray = new float[3];
                this.floatArray[0] = sensorEvent.values[0];
                this.floatArray[1] = sensorEvent.values[1];
                this.floatArray[2] = sensorEvent.values[2];
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0] - this.floatArray[0];
            float f2 = fArr[1] - this.floatArray[1];
            float f3 = fArr[2] - this.floatArray[2];
            this.floatArray[0] = sensorEvent.values[0];
            this.floatArray[1] = sensorEvent.values[1];
            this.floatArray[2] = sensorEvent.values[2];
            checkAxisX(f);
            checkAxisY(f2);
            checkAxisZ(f3);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
