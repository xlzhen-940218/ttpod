package com.sds.android.ttpod.component.landscape.temporary;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import androidx.core.internal.view.SupportMenu;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class AudioFrequencyShowView extends View {

    /* renamed from: a */
    private float ratio;

    /* renamed from: b */
    private int stateValue;

    /* renamed from: c */
    private int stateValue2;

    /* renamed from: d */
    private int[] intArray;

    /* renamed from: e */
    private int stateValue3;

    /* renamed from: f */
    private int stateValue4;

    /* renamed from: g */
    private int stateValue5;

    /* renamed from: h */
    private ActionCallback actionCallback;

    /* renamed from: i */
    private boolean isEnabled;

    /* renamed from: j */
    private Handler handler;

    /* renamed from: com.sds.android.ttpod.component.landscape.temporary.AudioFrequencyShowView$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        int[] getIntArray();
    }

    public AudioFrequencyShowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AudioFrequencyShowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateValue3 = 512;
        this.stateValue5 = 32;
        this.handler = new Handler() { // from class: com.sds.android.ttpod.component.landscape.temporary.AudioFrequencyShowView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 12:
                        if (AudioFrequencyShowView.this.actionCallback != null) {
                            AudioFrequencyShowView.this.intArray = AudioFrequencyShowView.this.actionCallback.getIntArray();
                            AudioFrequencyShowView.this.invalidate();
                        }
                        if (AudioFrequencyShowView.this.isEnabled) {
                            AudioFrequencyShowView.this.handler.sendEmptyMessageDelayed(12, 40L);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        };
    }

    public void setAudioFrequencyProvider(ActionCallback interfaceC1278a) {
        this.actionCallback = interfaceC1278a;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.handler.removeMessages(12);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.stateValue = i;
        this.stateValue2 = i2;
        this.ratio = this.stateValue2 / 100.0f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i = 0;
        super.draw(canvas);
        Paint paint = new Paint();
        if (this.intArray != null) {
            paint.setColor(-16711936);
            this.stateValue3 = this.intArray.length >= this.stateValue3 ? this.stateValue3 : this.intArray.length;
            this.stateValue4 = this.stateValue4 < this.stateValue3 ? this.stateValue4 : this.stateValue3 - 1;
            this.stateValue5 = this.stateValue4 + this.stateValue5 <= this.stateValue3 ? this.stateValue5 : this.stateValue3 - this.stateValue4;
            float f = this.stateValue / this.stateValue3;
            float f2 = 0.0f;
            float f3 = this.stateValue2;
            int i2 = 0;
            while (true) {
                int i3 = i;
                float f4 = f2;
                if (i2 < this.stateValue3) {
                    f2 = f4 + f;
                    canvas.drawRect(f4, f3 - (this.intArray[i2] * this.ratio), f2, f3, paint);
                    if (i2 >= this.stateValue4 && i2 < this.stateValue4 + this.stateValue5) {
                        i3 += this.intArray[i2];
                    }
                    i = i3;
                    i2++;
                } else {
                    paint.setColor(SupportMenu.CATEGORY_MASK);
                    float f5 = f3 - ((i3 * this.ratio) / this.stateValue5);
                    canvas.drawLine(this.stateValue4 * f, f5, (this.stateValue4 + this.stateValue5) * f, f5, paint);
                    return;
                }
            }
        }
    }
}
