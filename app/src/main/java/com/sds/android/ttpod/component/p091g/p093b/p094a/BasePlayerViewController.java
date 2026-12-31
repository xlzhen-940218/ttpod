package com.sds.android.ttpod.component.p091g.p093b.p094a;

import android.content.Context;
import android.os.Process;
import android.view.View;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.skin.view.LineVisualization;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.player.PlayStatus;

/* renamed from: com.sds.android.ttpod.component.g.b.a.a */
/* loaded from: classes.dex */
public abstract class BasePlayerViewController extends ViewEventController {

    /* renamed from: ab */
    private static final int[] CONST_INT_ARRAY = new int[0];

    /* renamed from: Y */
    private boolean isEnabled2;

    /* renamed from: Z */
    private boolean isEnabled3;

    /* renamed from: a */
    private final Object data;

    /* renamed from: aa */
    private boolean isShowing;

    /* renamed from: ac */
    private int[] intArray;

    /* renamed from: b */
    private CustomThread customThread;

    /* renamed from: c */
    protected LineVisualization lineVisualization;

    /* renamed from: a */
    public abstract View getMultiScreenLayout();

    public BasePlayerViewController(Context context, String str) {
        super(context, str);
        this.data = new Object();
        this.isEnabled2 = false;
        this.isEnabled3 = false;
        this.isShowing = false;
    }

    /* renamed from: x */
    public void performAction10() {
        this.isShowing = true;
    }

    /* renamed from: y */
    public void performAction9() {
        this.isShowing = false;
        performAction11();
    }

    /* renamed from: z */
    public boolean isEnabled3() {
        return this.isEnabled3;
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void savePreferenceValue() {
        synchronized (this.data) {
            if (this.customThread != null) {
                this.customThread.interrupt();
                this.customThread = null;
            }
        }
        this.menuButton = null;
        this.listButton = null;
        this.playerButton = null;
        this.visualizationView = null;
        super.savePreferenceValue();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: r */
    public void onPanelShow() {
        if (!isEnabled3()) {
            this.isEnabled3 = true;
            super.onPanelShow();
            performAction12();
        }
    }

    /* renamed from: A */
    protected void performAction12() {
        if (this.lineVisualization == null) {
            this.lineVisualization = this.visualizationView;
        }
        if (this.lineVisualization != null) {
            if (this.customThread == null || this.customThread.isInterrupted()) {
                this.lineVisualization.setOnActiveListener(new LineVisualization.OnActiveListener() { // from class: com.sds.android.ttpod.component.g.b.a.a.1
                    @Override // com.sds.android.ttpod.framework.modules.skin.view.LineVisualization.InterfaceC2008a
                    /* renamed from: a */
                    public void active() {
                        BasePlayerViewController.this.performAction11();
                    }

                    @Override // com.sds.android.ttpod.framework.modules.skin.view.LineVisualization.InterfaceC2008a
                    /* renamed from: b */
                    public void inactive() {
                    }
                });
                this.customThread = new CustomThread();
                this.customThread.start();
                return;
            }
            performAction11();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public final void performAction11() {
        if (isEnabled3() && checkCondition()) {
            synchronized (this.data) {
                this.data.notifyAll();
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: q */
    public void onPanelDisappear() {
        if (isEnabled3()) {
            this.isEnabled3 = false;
            super.onPanelDisappear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: C */
    public boolean checkCondition() {
        return !this.isShowing && viewVisible(this.lineVisualization) && this.lineVisualization.isEnabled();
    }

    /* renamed from: c */
    public void setIsEnabled2(boolean z) {
        this.isEnabled2 = z;
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController
    /* renamed from: e */
    public int computeValue3() {
        View mo6461a = getMultiScreenLayout();
        if (mo6461a == null) {
            return 0;
        }
        return mo6461a.getWidth();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController
    /* renamed from: f */
    public int computeValue2() {
        View mo6461a = getMultiScreenLayout();
        if (mo6461a == null) {
            return 0;
        }
        return mo6461a.getHeight();
    }

    /* renamed from: c */
    public void showActionPopup2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BasePlayerViewController.java */
    /* renamed from: com.sds.android.ttpod.component.g.b.a.a$a */
    /* loaded from: classes.dex */
    public final class CustomThread extends Thread {

        /* renamed from: b */
        private boolean isEnabled4;

        public CustomThread() {
            super("visualization thread");
            this.isEnabled4 = false;
            Process.setThreadPriority(0);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.isEnabled4) {
                long currentTimeMillis = System.currentTimeMillis();
                if (BasePlayerViewController.this.isEnabled3() && BasePlayerViewController.this.checkCondition()) {
                    int numberOfLine = BasePlayerViewController.this.lineVisualization.getNumberOfLine();
                    if (BasePlayerViewController.this.intArray == null || BasePlayerViewController.this.intArray.length != numberOfLine) {
                        BasePlayerViewController.this.intArray = new int[numberOfLine];
                    }
                    if (BasePlayerViewController.this.playStatus != PlayStatus.STATUS_PLAYING || !SupportFactory.getInstance(BaseApplication.getApplication()).getCurrentFreq(BasePlayerViewController.this.intArray, numberOfLine)) {
                        BasePlayerViewController.this.lineVisualization.updateSpectrumData(BasePlayerViewController.CONST_INT_ARRAY);
                    } else {
                        BasePlayerViewController.this.lineVisualization.updateSpectrumData(BasePlayerViewController.this.intArray);
                    }
                    try {
                        Thread.sleep(Math.max(50 - (System.currentTimeMillis() - currentTimeMillis), 20L));
                    } catch (InterruptedException e) {
                        return;
                    }
                } else {
                    try {
                        Thread.sleep(50L);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    synchronized (BasePlayerViewController.this.data) {
                        if (!BasePlayerViewController.this.checkCondition()) {
                            try {
                                BasePlayerViewController.this.data.wait();
                            } catch (InterruptedException e3) {
                                return;
                            }
                        }
                    }
                }
            }
        }

        @Override // java.lang.Thread
        public void interrupt() {
            this.isEnabled4 = true;
            super.interrupt();
        }

        @Override // java.lang.Thread
        public boolean isInterrupted() {
            return this.isEnabled4 || super.isInterrupted();
        }
    }
}
