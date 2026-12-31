package com.sds.android.ttpod.component.landscape;

import android.content.Context;
import android.opengl.GLSurfaceView;
import com.sds.android.ttpod.component.landscape.p098b.MainScene;
import com.sds.android.ttpod.component.landscape.temporary.ShowFrame;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.sds.android.ttpod.component.landscape.e */
/* loaded from: classes.dex */
public class LandscapeRenderer implements GLSurfaceView.Renderer {

    /* renamed from: a */
    private Context context;

    public LandscapeRenderer(Context context) {
        this.context = context;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        ShowFrame.getShowFrame().performAction2();
        SceneManager.getSceneManager().performAction4();
        SceneManager.getSceneManager().setScene(new MainScene(this.context));
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        ShowFrame.getShowFrame().performAction();
        SceneManager.getSceneManager().performAction3();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        SceneManager.getSceneManager().handleGL10(gl10, i, i2);
    }
}
