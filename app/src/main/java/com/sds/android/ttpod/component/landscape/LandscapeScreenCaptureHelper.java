package com.sds.android.ttpod.component.landscape;

import android.graphics.Bitmap;
import android.opengl.GLES10;
import android.os.Handler;
import com.sds.android.ttpod.component.landscape.Scheduler;
import java.nio.IntBuffer;

/* renamed from: com.sds.android.ttpod.component.landscape.f */
/* loaded from: classes.dex */
public class LandscapeScreenCaptureHelper implements Scheduler.ActionCallback11 {

    /* renamed from: a */
    private ActionCallback actionCallback5;

    /* renamed from: b */
    private Handler handler;

    /* renamed from: c */
    private boolean isEnabled14;

    /* renamed from: d */
    private int stateValue3;

    /* renamed from: e */
    private int stateValue4;

    /* compiled from: LandscapeScreenCaptureHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.f$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void showActionPopup2(Bitmap bitmap);
    }

    public LandscapeScreenCaptureHelper(ActionCallback interfaceC1271a) {
        if (interfaceC1271a != null) {
            this.actionCallback5 = interfaceC1271a;
            this.handler = new Handler();
            Scheduler.getScheduler().handleInterfaceC1275a(this, 20);
            this.stateValue3 = LandscapeData.getStateValue();
            this.stateValue4 = LandscapeData.getStateValue2();
        }
    }

    /* renamed from: a */
    public void performAction4() {
        this.isEnabled14 = true;
    }

    /* renamed from: b */
    private void performAction3() {
        int[] iArr = new int[this.stateValue3 * this.stateValue4];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        GLES10.glReadPixels(0, 0, this.stateValue3, this.stateValue4, 6408, 5121, wrap);
        int[] iArr2 = new int[this.stateValue3 * this.stateValue4];
        for (int i = 0; i < this.stateValue4; i++) {
            for (int i2 = 0; i2 < this.stateValue3; i2++) {
                int i3 = iArr[(this.stateValue3 * i) + i2];
                iArr2[(((this.stateValue4 - 1) - i) * this.stateValue3) + i2] = (i3 & (-16711936)) | ((i3 << 16) & 16711680) | ((i3 >> 16) & 255);
            }
        }
        final Bitmap createBitmap = Bitmap.createBitmap(iArr2, this.stateValue3, this.stateValue4, Bitmap.Config.ARGB_8888);
        this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.landscape.f.1
            @Override // java.lang.Runnable
            public void run() {
                LandscapeScreenCaptureHelper.this.actionCallback5.showActionPopup2(createBitmap);
            }
        });
    }

    @Override // com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
    /* renamed from: a */
    public void handleRatio13(float f) {
        if (this.isEnabled14) {
            performAction3();
            this.isEnabled14 = false;
        }
    }
}
