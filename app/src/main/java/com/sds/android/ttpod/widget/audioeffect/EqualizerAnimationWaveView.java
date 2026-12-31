package com.sds.android.ttpod.widget.audioeffect;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class EqualizerAnimationWaveView extends EqualizerIndicatorWaveView {

    /* renamed from: c */
    private float[][] floatArray;

    /* renamed from: d */
    private Handler handler;

    public EqualizerAnimationWaveView(Context context) {
        this(context, null);
        setWillNotDraw(false);
    }

    public EqualizerAnimationWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setWillNotDraw(false);
    }

    public EqualizerAnimationWaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.handler = new Handler(Looper.getMainLooper()) { // from class: com.sds.android.ttpod.widget.audioeffect.EqualizerAnimationWaveView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                EqualizerAnimationWaveView.this.setWaveValue(EqualizerAnimationWaveView.this.floatArray[message.arg1]);
                if (message.arg1 + 1 < 6) {
                    EqualizerAnimationWaveView.this.handler.sendMessageDelayed(EqualizerAnimationWaveView.this.handler.obtainMessage(100, message.arg1 + 1, 0), 100L);
                }
            }
        };
        this.floatArray = (float[][]) Array.newInstance(Float.TYPE, 6, 10);
        setWillNotDraw(false);
    }

    public void setAnimationWaveValue(short[] sArr) {
        this.handler.removeMessages(100);
        for (int i = 0; i < 10; i++) {
            handleRatio(this.floatArray2[i], sArr[i], this.floatArray, i);
        }
        setWaveValue(this.floatArray[0]);
        this.handler.sendMessageDelayed(this.handler.obtainMessage(100, 1, 0), 100L);
    }

    /* renamed from: a */
    private void handleRatio(float f, float f2, float[][] fArr, int i) {
        float f3 = (f2 - f) / 6.0f;
        for (int i2 = 0; i2 < 6; i2++) {
            fArr[i2][i] = ((i2 + 1) * f3) + f;
        }
    }

    @Override // com.sds.android.ttpod.widget.audioeffect.EqualizerIndicatorWaveView, com.sds.android.ttpod.widget.audioeffect.EqualizerBaseWaveView
    /* renamed from: a */
    public void updateContent(int i, float f) {
        this.handler.removeMessages(100);
        super.updateContent(i, f);
    }
}
