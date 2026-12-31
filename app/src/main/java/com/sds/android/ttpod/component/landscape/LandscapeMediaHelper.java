package com.sds.android.ttpod.component.landscape;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;

import com.sds.android.ttpod.component.landscape.p098b.Scene;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;

/* renamed from: com.sds.android.ttpod.component.landscape.d */
/* loaded from: classes.dex */
public class LandscapeMediaHelper implements Scheduler.ActionCallback11 {

    /* renamed from: b */
    private boolean isEnabled9;

    /* renamed from: c */
    private boolean isEnabled10;

    /* renamed from: d */
    private MediaItem mediaItem;

    /* renamed from: e */
    private boolean isEnabled11;

    /* renamed from: h */
    private boolean isEnabled12;

    /* renamed from: i */
    private Bitmap bitmap;

    /* renamed from: j */
    private boolean isEnabled13;

    /* renamed from: k */
    private long timeMs2;

    /* renamed from: l */
    private LyricProvider lyricProvider;

    /* renamed from: a */
    private int[] intArray = new int[64];

    /* renamed from: g */
    private int stateValue = -1;

    /* renamed from: f */
    private int stateValue2 = 12;

    /* compiled from: LandscapeMediaHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.d$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: d */
        void performAction24();
    }

    /* compiled from: LandscapeMediaHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.d$b */
    /* loaded from: classes.dex */
    public interface ActionCallback3 {
        /* renamed from: a */
        void updateContent13(String str, String str2);
    }

    /* compiled from: LandscapeMediaHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.d$c */
    /* loaded from: classes.dex */
    public interface ActionCallback4 {
        /* renamed from: a */
        void updateContent12(int i);
    }

    /* compiled from: LandscapeMediaHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.d$d */
    /* loaded from: classes.dex */
    public interface ActionCallback5 {
        /* renamed from: a */
        void handleBitmap6(Bitmap bitmap);
    }

    /* compiled from: LandscapeMediaHelper.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.d$e */
    /* loaded from: classes.dex */
    public interface ActionCallback6 {
        /* renamed from: a */
        void handleIntArray(int[] iArr);
    }

    public LandscapeMediaHelper(Context context) {
        this.lyricProvider = new LyricProvider(context, TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, LandscapeData.getStateValue3(), context.getResources().getDisplayMetrics()), LandscapeData.getStateValue());
        Scheduler.getScheduler().handleInterfaceC1275a(this, 10);
    }

    /* renamed from: a */
    public void handleMediaItem(MediaItem mediaItem, int i) {
        if (mediaItem != null) {
            synchronized (this) {
                this.isEnabled9 = true;
                this.isEnabled10 = true;
                this.mediaItem = mediaItem;
                this.isEnabled11 = true;
                if (this.stateValue != -1) {
                    if (i == this.stateValue) {
                        this.stateValue2 = 12;
                    } else if (i > this.stateValue) {
                        this.stateValue2 = 11;
                    } else {
                        this.stateValue2 = 10;
                    }
                }
                this.stateValue = i;
            }
        }
    }

    /* renamed from: a */
    public void handleBitmap(Bitmap bitmap) {
        synchronized (this) {
            if (bitmap != this.bitmap) {
                this.isEnabled12 = true;
                this.bitmap = bitmap;
            }
        }
    }

    /* renamed from: a */
    public void handleLyric2(Lyric lyric) {
        this.lyricProvider.handleLyric(lyric);
    }

    /* renamed from: a */
    public void updateContent3(long j) {
        synchronized (this) {
            this.isEnabled13 = true;
            this.timeMs2 = j;
        }
    }

    @Override // com.sds.android.ttpod.component.landscape.Scheduler.InterfaceC1275a
    /* renamed from: a */
    public void handleRatio13(float f) {
        Scene getScene = SceneManager.getSceneManager().getScene();
        synchronized (this) {
            if (this.isEnabled9 && (getScene instanceof ActionCallback2)) {
                ((ActionCallback2) getScene).performAction24();
                this.isEnabled9 = false;
            }
            if (this.isEnabled10 && (getScene instanceof ActionCallback3)) {
                ((ActionCallback3) getScene).updateContent13(this.mediaItem.getTitle(), this.mediaItem.getArtist());
                this.isEnabled10 = false;
            }
            if (this.isEnabled11 && (getScene instanceof ActionCallback4)) {
                ((ActionCallback4) getScene).updateContent12(this.stateValue2);
                this.isEnabled11 = false;
            }
            if (this.isEnabled12 && (getScene instanceof ActionCallback5)) {
                ((ActionCallback5) getScene).handleBitmap6(this.bitmap);
                this.isEnabled12 = false;
            }
            if (this.isEnabled13 && (getScene instanceof LyricProvider.ActionCallback10)) {
                if (this.lyricProvider.getActionCallback10() == null) {
                    this.lyricProvider.setActionCallback10((LyricProvider.ActionCallback10) getScene);
                }
                this.lyricProvider.updateContent2(this.timeMs2);
                this.isEnabled13 = false;
            }
            if (getScene instanceof ActionCallback6) {
                if (SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus() == PlayStatus.STATUS_PLAYING && SupportFactory.getInstance(BaseApplication.getApplication()).getCurrentFreq(this.intArray, 64)) {
                    ((ActionCallback6) getScene).handleIntArray(this.intArray);
                } else {
                    ((ActionCallback6) getScene).handleIntArray(null);
                }
            }
        }
    }
}
