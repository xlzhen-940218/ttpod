package com.sds.android.ttpod.component.landscape.p098b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.component.landscape.LandscapeData;
import com.sds.android.ttpod.component.landscape.LandscapeGestureHelper;
import com.sds.android.ttpod.component.landscape.LandscapeMediaHelper;
import com.sds.android.ttpod.component.landscape.LyricProvider;
import com.sds.android.ttpod.component.landscape.SizeChange;
import com.sds.android.ttpod.component.landscape.p097a.Action;
import com.sds.android.ttpod.component.landscape.p097a.ActionFadeIn;
import com.sds.android.ttpod.component.landscape.p097a.ActionFadeOut;
import com.sds.android.ttpod.component.landscape.p097a.ActionInstant;
import com.sds.android.ttpod.component.landscape.p097a.ActionMoveTo;
import com.sds.android.ttpod.component.landscape.p097a.ActionScaleTo;
import com.sds.android.ttpod.component.landscape.p097a.ActionSequence;
import com.sds.android.ttpod.component.landscape.p097a.ActionSpawn;
import com.sds.android.ttpod.component.landscape.p097a.ActionYRotateTo;
import com.sds.android.ttpod.component.landscape.p097a.ActionZRotateTo;
import com.sds.android.ttpod.framework.p106a.BitmapUtils;

/* renamed from: com.sds.android.ttpod.component.landscape.b.d */
/* loaded from: classes.dex */
public class MainScene extends Scene implements ActionInstant.ActionCallback, NextEffect, LandscapeGestureHelper.ActionCallback7, LandscapeGestureHelper.ActionCallback8, LandscapeGestureHelper.ActionCallback9, LandscapeMediaHelper.ActionCallback2, LandscapeMediaHelper.ActionCallback3, LandscapeMediaHelper.ActionCallback4, LandscapeMediaHelper.ActionCallback5, LandscapeMediaHelper.ActionCallback6, LyricProvider.ActionCallback10, SizeChange {

    /* renamed from: A */
    private ActionSequence actionSequence;

    /* renamed from: B */
    private ActionInstant actionInstant;

    /* renamed from: C */
    private Bitmap bitmap2;

    /* renamed from: D */
    private Bitmap bitmap3;

    /* renamed from: E */
    private Bitmap bitmap4;

    /* renamed from: F */
    private boolean isEnabled16;

    /* renamed from: G */
    private String text2;

    /* renamed from: b */
    private Context context;

    /* renamed from: c */
    private int stateValue12;

    /* renamed from: d */
    private int stateValue13;

    /* renamed from: g */
    private Background background;

    /* renamed from: h */
    private BaseParticleSystem baseParticleSystem;

    /* renamed from: i */
    private Torus torus;

    /* renamed from: j */
    private Scene scene3;

    /* renamed from: k */
    private PhotoFrame photoFrame;

    /* renamed from: n */
    private Scene scene4;

    /* renamed from: o */
    private Scene scene5;

    /* renamed from: p */
    private Scene scene6;

    /* renamed from: q */
    private LyricSentence lyricSentence;

    /* renamed from: r */
    private ShowMusicInfoSimple showMusicInfoSimple;

    /* renamed from: s */
    private ActionSequence actionSequence2;

    /* renamed from: t */
    private ActionInstant actionInstant2;

    /* renamed from: u */
    private ActionSequence actionSequence3;

    /* renamed from: v */
    private ActionSequence actionSequence4;

    /* renamed from: w */
    private ActionInstant actionInstant3;

    /* renamed from: x */
    private ActionZRotateTo actionZRotateTo;

    /* renamed from: y */
    private ActionSequence actionSequence5;

    /* renamed from: z */
    private ActionInstant actionInstant4;

    /* renamed from: a */
    private int stateValue14 = 3;

    /* renamed from: H */
    private long timeMs3 = 0;

    @Override // com.sds.android.ttpod.component.landscape.p098b.Scene, com.sds.android.ttpod.component.landscape.p098b.Node
    /* renamed from: a */
    public void performAction27() {
        super.performAction27();
        this.background.performAction27();
        this.baseParticleSystem.performAction27();
        this.torus.performAction27();
        this.scene3.performAction27();
        this.photoFrame.performAction27();
        this.scene4.performAction27();
        this.scene5.performAction27();
        this.scene6.performAction27();
        this.lyricSentence.performAction27();
        this.showMusicInfoSimple.performAction27();
        this.bitmap2.recycle();
    }

    public MainScene(Context context) {
        this.context = context;
        performAction17();
        performAction16();
        this.isEnabled16 = true;
    }

    /* renamed from: f */
    private void performAction17() {
        BitmapUtils c1780b = new BitmapUtils();
        c1780b.getNewOptions().inScaled = false;
        int m7225c = DisplayUtils.getWidth();
        int m7224d = DisplayUtils.getHeight();
        this.background = new Background();
        Bitmap decodeResource = c1780b.decodeResource(this.context.getResources(), R.raw.background, m7225c, m7224d);
        if (decodeResource != null) {
            LogUtils.debug("MainScene", "initChildren background bmpWidth=" + decodeResource.getWidth() + " bmpHeight=" + decodeResource.getHeight());
        }
        this.background.handleBitmap5(decodeResource);
        handleNode(this.background, 0);
        if (this.stateValue14 == 1) {
            this.baseParticleSystem = new BaseParticleSystem(null);
            m7224d = m7225c <= 320 ? 32 : 64;
            this.baseParticleSystem.handleBitmap4(c1780b.decodeResource(this.context.getResources(), R.raw.torus, m7224d, m7224d), true);
        } else if (this.stateValue14 == 2) {
            this.baseParticleSystem = new ParticleSystemWithConfig(this.context);
        } else {
            this.baseParticleSystem = new TTPodParticleSystem(this.context);
        }
        this.torus = new Torus();
        this.torus.handleBitmap2(c1780b.decodeResource(this.context.getResources(), R.raw.torus, m7224d, m7224d));
        this.scene3 = new Scene();
        if (this.baseParticleSystem != null) {
            this.scene3.handleNode(this.baseParticleSystem, 0);
        }
        if (this.torus != null) {
            this.scene3.handleNode(this.torus, 10);
        }
        this.scene3.getItemHolder3().handleRatio9(-90.0f);
        this.photoFrame = new PhotoFrame();
        int i = m7225c <= 320 ? 128 : 256;
        this.bitmap2 = c1780b.decodeResource(this.context.getResources(), R.raw.landscape_default, i, i);
        this.scene4 = new Scene();
        this.scene4.handleNode(this.scene3, 0);
        if (this.photoFrame != null) {
            this.scene4.handleNode(this.photoFrame, 10);
        }
        this.scene5 = new Scene();
        this.scene5.handleNode(this.scene4, 0);
        this.scene5.getItemHolder3().handleRatio9(10.0f);
        this.scene6 = new Scene();
        this.scene6.handleNode(this.scene5, 0);
        handleNode(this.scene6, 10);
        this.lyricSentence = new LyricSentence();
        handleNode(this.lyricSentence, 20);
        this.showMusicInfoSimple = new ShowMusicInfoSimple();
        handleNode(this.showMusicInfoSimple, 30);
    }

    /* renamed from: g */
    private void performAction16() {
        if (this.showMusicInfoSimple != null) {
            this.actionInstant2 = new ActionInstant();
            this.actionInstant2.setActionCallback6((ActionInstant.ActionCallback) this);
            this.actionSequence2 = ActionSequence.getActionSequence(new ActionSpawn(new ActionFadeIn(0.001f), new ActionScaleTo(0.001f, 1.0f)), new ActionSpawn(new ActionFadeOut(2.0f), new ActionScaleTo(2.0f, 1.6f)), this.actionInstant2);
        }
        this.actionInstant3 = new ActionInstant();
        this.actionInstant3.setActionCallback6((ActionInstant.ActionCallback) this);
        this.actionZRotateTo = new ActionZRotateTo(0.001f, 0.0f);
        if (this.photoFrame != null) {
            this.actionInstant4 = new ActionInstant();
            this.actionInstant4.setActionCallback6((ActionInstant.ActionCallback) this);
            this.actionSequence5 = ActionSequence.getActionSequence(new ActionYRotateTo(0.001f, 0.0f), new ActionYRotateTo(0.5f, -90.0f), new ActionYRotateTo(0.001f, 90.0f), this.actionInstant4, new ActionYRotateTo(0.5f, 0.0f));
        }
        if (this.lyricSentence != null) {
            this.actionInstant = new ActionInstant();
            this.actionInstant.setActionCallback6((ActionInstant.ActionCallback) this);
            this.actionSequence = ActionSequence.getActionSequence(new ActionSpawn(new ActionFadeOut(0.25f), new ActionScaleTo(0.25f, 0.7f)), this.actionInstant, new ActionSpawn(new ActionFadeIn(0.25f), new ActionScaleTo(0.25f, 1.0f)));
        }
    }

    /* renamed from: h */
    private void performAction15() {
        PointF getPointF = this.scene4.getItemHolder3().getPointF();
        PointF pointF = new PointF(getPointF.x - 1000.0f, getPointF.y + 200.0f);
        PointF pointF2 = new PointF(getPointF.x + 1000.0f, getPointF.y + 200.0f);
        this.actionSequence3 = ActionSequence.getActionSequence(new ActionSpawn(new ActionMoveTo(0.001f, getPointF), new ActionScaleTo(0.001f, 1.0f)), new ActionSpawn(new ActionMoveTo(0.5f, pointF), new ActionScaleTo(0.5f, 0.5f)), this.actionInstant3, new ActionMoveTo(0.001f, pointF2), this.actionZRotateTo, new ActionSpawn(new ActionMoveTo(0.5f, getPointF), new ActionScaleTo(0.5f, 1.0f)));
        this.actionSequence4 = ActionSequence.getActionSequence(new ActionSpawn(new ActionMoveTo(0.001f, getPointF), new ActionScaleTo(0.001f, 1.0f)), new ActionSpawn(new ActionMoveTo(0.5f, pointF2), new ActionScaleTo(0.5f, 0.5f)), this.actionInstant3, new ActionMoveTo(0.001f, pointF), this.actionZRotateTo, new ActionSpawn(new ActionMoveTo(0.5f, getPointF), new ActionScaleTo(0.5f, 1.0f)));
    }

    @Override // com.sds.android.ttpod.component.landscape.SizeChange
    /* renamed from: a */
    public void updateContent10(int i, int i2) {
        if (i != this.stateValue12) {
            if (this.baseParticleSystem != null && this.stateValue14 == 3) {
                ((TTPodParticleSystem) this.baseParticleSystem).updateContent5(i);
            }
            if (this.torus != null) {
                this.torus.updateContent4(i);
            }
        }
        if (i2 != this.stateValue13 && this.photoFrame != null) {
            this.photoFrame.handleRatio12(i2 * 0.4f);
            this.bitmap3 = this.bitmap2;
            this.photoFrame.handleBitmap3(this.bitmap3);
            this.bitmap4 = this.bitmap3;
        }
        if (i != this.stateValue12 || i2 != this.stateValue13) {
            if (this.background != null) {
                this.background.updateContent9(i, i2);
            }
            this.scene6.getItemHolder3().handleRatio10(i * 0.5f, i2 * 0.36f);
            if (this.lyricSentence != null) {
                this.lyricSentence.getItemHolder3().handleRatio10(i * 0.5f, i2 * LandscapeData.getRatio2());
            }
            if (this.showMusicInfoSimple != null) {
                this.showMusicInfoSimple.getItemHolder3().handleRatio10(i * 0.5f, i2 * LandscapeData.getRatio3());
            }
            performAction15();
        }
        this.stateValue12 = i;
        this.stateValue13 = i2;
    }

    /* renamed from: i */
    private void performAction14() {
        if (this.bitmap4 != this.bitmap3 && this.photoFrame != null && !this.bitmap3.isRecycled()) {
            this.photoFrame.handleBitmap3(this.bitmap3);
            this.bitmap4 = this.bitmap3;
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.p097a.ActionInstant.InterfaceC1253a
    /* renamed from: a */
    public void handleAction2(Action action) {
        if (action == this.actionInstant3) {
            performAction14();
            this.isEnabled16 = true;
        } else if (action == this.actionInstant4) {
            performAction14();
        } else if (action == this.actionInstant) {
            this.lyricSentence.updateContent8(this.text2 == null ? "" : this.text2);
        } else if (action == this.actionInstant2) {
            this.showMusicInfoSimple.itemHolder.setIsEnabled18(false);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeMediaHelper.InterfaceC1265a
    /* renamed from: d */
    public void performAction24() {
        this.bitmap3 = this.bitmap2;
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeMediaHelper.InterfaceC1266b
    /* renamed from: a */
    public void updateContent13(String str, String str2) {
        if (this.showMusicInfoSimple != null) {
            this.showMusicInfoSimple.updateContent6(str, str2);
            this.showMusicInfoSimple.itemHolder.setIsEnabled18(true);
            this.showMusicInfoSimple.handleAction(this.actionSequence2);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeMediaHelper.InterfaceC1267c
    /* renamed from: a */
    public void updateContent12(int i) {
        if (i != 12) {
            this.isEnabled16 = false;
        }
        if (i == 10) {
            this.actionZRotateTo.setRatio15((float) (((Math.random() * 2.0d) - 1.0d) * 10.0d));
            this.scene4.handleAction(this.actionSequence4);
        } else if (i == 11) {
            this.actionZRotateTo.setRatio15((float) (((Math.random() * 2.0d) - 1.0d) * 10.0d));
            this.scene4.handleAction(this.actionSequence3);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeMediaHelper.InterfaceC1268d
    /* renamed from: a */
    public void handleBitmap6(Bitmap bitmap) {
        if (bitmap == null) {
            bitmap = this.bitmap2;
        }
        this.bitmap3 = bitmap;
        if (this.photoFrame != null && this.bitmap3 != this.bitmap4 && this.isEnabled16) {
            this.photoFrame.handleAction(this.actionSequence5);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.LyricProvider.InterfaceC1273a
    /* renamed from: a */
    public void updateContent11(String str, String str2, boolean z) {
        this.text2 = str;
        if (this.lyricSentence != null) {
            this.lyricSentence.handleAction(this.actionSequence);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeMediaHelper.InterfaceC1269e
    /* renamed from: a */
    public void handleIntArray(int[] iArr) {
        float f;
        float f2;
        float f3 = 0.0f;
        if (iArr == null || iArr.length < 10) {
            f = 0.0f;
            f2 = 0.0f;
        } else {
            float f4 = 0.0f;
            for (int i = 0; i < 32; i++) {
                f4 += iArr[i];
                if (i < 4) {
                    f3 += iArr[i];
                }
            }
            f2 = f4 / 32.0f;
            f = f3 / 4.0f;
        }
        if (this.baseParticleSystem != null && this.stateValue14 == 3) {
            ((TTPodParticleSystem) this.baseParticleSystem).handleRatio3(f);
        }
        if (this.torus != null) {
            this.torus.handleRatio2(f2);
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeGestureHelper.InterfaceC1263d
    /* renamed from: c_ */
    public Scene[] getSceneArray2() {
        return new Scene[]{this.scene5};
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeGestureHelper.InterfaceC1264e
    /* renamed from: c */
    public Scene[] getSceneArray() {
        return new Scene[]{this.scene6};
    }

    @Override // com.sds.android.ttpod.component.landscape.LandscapeGestureHelper.InterfaceC1262c
    /* renamed from: d_ */
    public void performAction25() {
        performAction28();
    }

    @Override // com.sds.android.ttpod.component.landscape.p098b.NextEffect
    /* renamed from: f_ */
    public void performAction28() {
        if (System.currentTimeMillis() - this.timeMs3 >= 1000) {
            this.timeMs3 = System.currentTimeMillis();
            if (this.baseParticleSystem != null && (this.baseParticleSystem instanceof ParticleSystemWithConfig)) {
                ((ParticleSystemWithConfig) this.baseParticleSystem).performAction28();
            }
        }
    }
}
