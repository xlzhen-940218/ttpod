package com.sds.android.ttpod.component.landscape;

import android.view.View;
import com.sds.android.ttpod.component.landscape.GestureView;
import com.sds.android.ttpod.component.landscape.Scheduler;
import com.sds.android.ttpod.component.landscape.p097a.ActionXDecelerateRotateTo;
import com.sds.android.ttpod.component.landscape.p097a.ActionZDecelerateMoveTo;
import com.sds.android.ttpod.component.landscape.p098b.Scene;

/* renamed from: com.sds.android.ttpod.component.landscape.c */
/* loaded from: classes.dex */
public class LandscapeGestureHelper implements View.OnClickListener, View.OnLongClickListener, GestureView.ActionCallback, GestureView.ActionCallback2, GestureView.ActionCallback3, GestureView.ActionCallback4, Scheduler.ActionCallback11 {

    /* renamed from: a */
    private float ratio7 = 0.0f;

    /* renamed from: b */
    private float ratio8 = 0.0f;

    /* renamed from: c */
    private boolean isEnabled4 = false;

    /* renamed from: d */
    private float ratio9 = 0.0f;

    /* renamed from: e */
    private float ratio10 = 0.0f;

    /* renamed from: f */
    private boolean isEnabled5 = false;

    /* renamed from: g */
    private boolean isEnabled6;

    /* renamed from: h */
    private boolean isEnabled7;

    /* renamed from: i */
    private boolean isEnabled8;

    /* compiled from: LandscapeGestureHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.c$a */
    /* loaded from: classes.dex */
    public interface ActionCallback5 {
        /* renamed from: a */
        void performAction6();
    }

    /* compiled from: LandscapeGestureHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.c$b */
    /* loaded from: classes.dex */
    public interface ActionCallback6 {
        /* renamed from: a */
        void performAction5();
    }

    /* compiled from: LandscapeGestureHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.c$c */
    /* loaded from: classes.dex */
    public interface ActionCallback7 {
        /* renamed from: d_ */
        void performAction25();
    }

    /* compiled from: LandscapeGestureHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.c$d */
    /* loaded from: classes.dex */
    public interface ActionCallback8 {
        /* renamed from: c_ */
        Scene[] getSceneArray2();
    }

    /* compiled from: LandscapeGestureHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.c$e */
    /* loaded from: classes.dex */
    public interface ActionCallback9 {
        /* renamed from: c */
        Scene[] getSceneArray();
    }

    public LandscapeGestureHelper() {
        Scheduler.getScheduler().handleInterfaceC1275a(this, 15);
    }

    /* renamed from: a */
    private void handleSceneArray4(Scene[] sceneArr) {
        float getRatio4;
        for (int i = 0; i < sceneArr.length; i++) {
            Scene scene = sceneArr[i];
            float getRatio68 = scene.getItemHolder3().getRatio68();
            switch (i) {
                case 0:
                    float m6326j2 = LandscapeData.getRatio4() * 0.4f;
                    getRatio4 = LandscapeData.getRatio4() * (-0.5f);
                    if (getRatio68 <= m6326j2) {
                        m6326j2 = 10000.0f;
                    }
                    if (getRatio68 >= getRatio4) {
                        getRatio4 = m6326j2;
                        break;
                    }
                    break;
                default:
                    getRatio4 = 10000.0f;
                    break;
            }
            if (getRatio4 != 10000.0f) {
                scene.handleAction(new ActionZDecelerateMoveTo(0.4f, getRatio4));
            }
        }
    }

    /* renamed from: a */
    private void handleSceneArray3(Scene[] sceneArr, float f) {
        for (int i = 0; i < sceneArr.length; i++) {
            Scene scene = sceneArr[i];
            float getRatio68 = scene.getItemHolder3().getRatio68();
            switch (i) {
                case 0:
                    float f2 = getRatio68 + f;
                    float getRatio4 = 0.5f * LandscapeData.getRatio4();
                    getRatio68 = LandscapeData.getRatio4() * (-1.0f);
                    if (f2 <= getRatio4) {
                        getRatio4 = f2;
                    }
                    if (getRatio4 >= getRatio68) {
                        getRatio68 = getRatio4;
                        break;
                    } else {
                        break;
                    }
            }
            scene.getItemHolder3().handleRatio11(getRatio68);
        }
    }

    /* renamed from: b */
    private void handleSceneArray2(Scene[] sceneArr) {
        float f;
        for (int i = 0; i < sceneArr.length; i++) {
            Scene scene = sceneArr[i];
            float getRatio69 = scene.getItemHolder3().getRatio69();
            switch (i) {
                case 0:
                    if (getRatio69 < 10.0f) {
                        f = 10.0f;
                        break;
                    } else if (getRatio69 > 20.0f) {
                        f = 20.0f;
                        break;
                    }
                default:
                    f = 10000.0f;
                    break;
            }
            if (f != 10000.0f) {
                scene.handleAction(new ActionXDecelerateRotateTo(0.25f, f));
            }
        }
    }

    /* renamed from: b */
    private void handleSceneArray(Scene[] sceneArr, float f) {
        for (int i = 0; i < sceneArr.length; i++) {
            Scene scene = sceneArr[i];
            float getRatio69 = scene.getItemHolder3().getRatio69();
            switch (i) {
                case 0:
                    getRatio69 += 0.2f * f;
                    if (getRatio69 < 0.0f) {
                        getRatio69 = 0.0f;
                    }
                    if (getRatio69 > 30.0f) {
                        getRatio69 = 30.0f;
                        break;
                    } else {
                        break;
                    }
            }
            scene.getItemHolder3().handleRatio9(getRatio69);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        synchronized (this) {
            this.isEnabled7 = true;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        synchronized (this) {
            this.isEnabled8 = true;
        }
        return true;
    }

    @Override // com.sds.android.ttpod.component.landscape.GestureView.InterfaceC1238d
    /* renamed from: a */
    public void handleRatio14(float f, float f2, float f3, float f4) {
        synchronized (this) {
            this.ratio7 = (f2 + f4) / 2.0f;
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.GestureView.InterfaceC1235a
    /* renamed from: a */
    public void handleAmount2(double d) {
    }

    @Override // com.sds.android.ttpod.component.landscape.GestureView.InterfaceC1236b
    /* renamed from: b */
    public void handleAmount(double d) {
        synchronized (this) {
            this.ratio9 = (float) d;
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.GestureView.InterfaceC1237c
    /* renamed from: a */
    public void updateContent14(int i) {
        synchronized (this) {
            switch (i) {
                case 30:
                    this.ratio7 = 0.0f;
                    this.ratio8 = 0.0f;
                    this.ratio9 = 0.0f;
                    this.ratio10 = 0.0f;
                    break;
                case 32:
                    this.isEnabled4 = true;
                    this.isEnabled5 = true;
                    this.isEnabled6 = true;
                    break;
                case 33:
                    this.isEnabled4 = false;
                    this.isEnabled5 = false;
                    break;
            }
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
    /* renamed from: a */
    public void handleRatio13(float f) {
        synchronized (this) {
            Scene getScene = SceneManager.getSceneManager().getScene();
            if (getScene != null && (getScene instanceof ActionCallback8)) {
                float f2 = this.ratio7;
                if (f2 != this.ratio8) {
                    handleSceneArray(((ActionCallback8) getScene).getSceneArray2(), f2 - this.ratio8);
                    this.ratio8 = f2;
                } else if (this.isEnabled4) {
                    handleSceneArray2(((ActionCallback8) getScene).getSceneArray2());
                    this.isEnabled4 = false;
                }
            }
            if (getScene != null && (getScene instanceof ActionCallback9)) {
                float f3 = this.ratio9;
                if (f3 != this.ratio10) {
                    handleSceneArray3(((ActionCallback9) getScene).getSceneArray(), f3 - this.ratio10);
                    this.ratio10 = f3;
                } else if (this.isEnabled5) {
                    handleSceneArray4(((ActionCallback9) getScene).getSceneArray());
                    this.isEnabled5 = false;
                }
            }
            if (getScene != null && (getScene instanceof ActionCallback7) && this.isEnabled8) {
                ((ActionCallback7) getScene).performAction25();
                this.isEnabled8 = false;
            }
            if (getScene != null && (getScene instanceof ActionCallback6) && this.isEnabled7) {
                ((ActionCallback6) getScene).performAction5();
                this.isEnabled7 = false;
            }
            if (getScene != null && (getScene instanceof ActionCallback5) && this.isEnabled6) {
                ((ActionCallback5) getScene).performAction6();
                this.isEnabled6 = false;
            }
        }
    }
}
