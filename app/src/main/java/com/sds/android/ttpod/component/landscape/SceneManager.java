package com.sds.android.ttpod.component.landscape;

import android.opengl.GLES10;
import android.opengl.GLU;
import com.sds.android.ttpod.component.landscape.p098b.Scene;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.sds.android.ttpod.component.landscape.h */
/* loaded from: classes.dex */
public final class SceneManager {

    /* renamed from: a */
    private static SceneManager sceneManager = null;

    /* renamed from: b */
    private Scene scene;

    /* renamed from: c */
    private long timeMs;

    /* renamed from: d */
    private boolean isEnabled = true;

    /* renamed from: a */
    public static SceneManager getSceneManager() {
        if (sceneManager == null) {
            sceneManager = new SceneManager();
        }
        return sceneManager;
    }

    private SceneManager() {
    }

    /* renamed from: b */
    public Scene getScene() {
        return this.scene;
    }

    /* renamed from: c */
    public void performAction4() {
        GLES10.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES10.glEnable(3553);
        GLES10.glEnable(3042);
        GLES10.glBlendFunc(770, 771);
        GLES10.glEnableClientState(32884);
        GLES10.glEnableClientState(32888);
    }

    /* renamed from: a */
    public void handleGL10(GL10 gl10, int i, int i2) {
        GLES10.glViewport(0, 0, i, i2);
        GLES10.glMatrixMode(5889);
        GLES10.glLoadIdentity();
        GLU.gluPerspective(gl10, 60.0f, i / i2, 100.0f, 5000.0f);
        GLES10.glMatrixMode(5888);
        GLES10.glLoadIdentity();
        float f = i * 0.5f;
        float f2 = i2 * 0.5f;
        float tan = (float) ((i2 * 0.5f) / Math.tan(Math.toRadians(30.0d)));
        LandscapeData.setRatio4(tan);
        GLU.gluLookAt(gl10, f, f2, tan, f, f2, 0.0f, 0.0f, 1.0f, 0.0f);
        if (this.scene instanceof SizeChange) {
            ((SizeChange) this.scene).updateContent10(i, i2);
        }
    }

    /* renamed from: d */
    public void performAction3() {
        Scheduler.getScheduler().handleRatio(computeValue());
        GLES10.glClear(16640);
        GLES10.glPushMatrix();
        if (this.scene != null) {
            this.scene.performAction29();
        }
        GLES10.glPopMatrix();
    }

    /* renamed from: g */
    private float computeValue() {
        float f = 0.0f;
        long currentTimeMillis = System.currentTimeMillis();
        if (this.isEnabled) {
            this.isEnabled = false;
        } else {
            f = Math.max(0.0f, ((float) (currentTimeMillis - this.timeMs)) * 0.001f);
        }
        this.timeMs = currentTimeMillis;
        return f;
    }

    /* renamed from: e */
    public void performAction2() {
        this.isEnabled = true;
    }

    /* renamed from: f */
    public void performAction() {
        if (this.scene != null) {
            this.scene.performAction27();
        }
        ActionManager.getActionManager().performAction21();
        Scheduler.getScheduler().performAction();
        sceneManager = null;
    }

    /* renamed from: a */
    public void setScene(Scene scene) {
        this.scene = scene;
    }
}
