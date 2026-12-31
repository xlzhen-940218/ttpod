package com.sds.android.ttpod.component.p091g.p093b;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.view.View;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.modules.skin.view.LyricView;
import com.sds.android.ttpod.framework.modules.skin.view.TTPodButton;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.mediastore.MediaItem;

/* renamed from: com.sds.android.ttpod.component.g.b.b */
/* loaded from: classes.dex */
public class LyricPanelViewController extends PanelViewController implements LyricView.TouchListener {

    /* renamed from: a */
    protected TTPodButton ttPodButton;

    /* renamed from: b */
    private Paint.Align align2;

    public LyricPanelViewController(Context context, String str) {
        super(context, str);
        this.align2 = Paint.Align.CENTER;
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b_ */
    public void performAction13() {
        super.performAction13();
        if (this.lyricShowView != null) {
            setRepeatListener((View) this.lyricShowView, true);
            this.align2 = this.lyricShowView.getAlign();
            this.lyricShowView.setEnabled(true);
            this.lyricShowView.setTouchListener(this);
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.view.LyricView.InterfaceC1998c
    /* renamed from: a */
    public void updateContent22(long j) {
        if (this.skinEventHandler != null) {
            this.skinEventHandler.requestSetPosition(14, Long.valueOf(j));
            this.skinEventHandler.requestSetPosition(4, null);
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.view.LyricView.InterfaceC1998c
    /* renamed from: a */
    public void updateContent23(int i) {
        if (this.skinEventHandler != null) {
            this.skinEventHandler.requestSetPosition(8, null);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: b */
    public void savePreferenceValue() {
        if (this.lyricShowView != null) {
            this.lyricShowView.setTouchListener(null);
        }
        super.savePreferenceValue();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void savePreferenceValue2(MediaItem mediaItem, Bitmap bitmap, Lyric lyric) {
        super.savePreferenceValue2(mediaItem, bitmap, lyric);
        updateContent3(Preferences.getLyricAlignment());
        updateContent4(Preferences.getLyricFontSize());
    }

    /* renamed from: b */
    private void updateContent3(int i) {
        if (this.lyricShowView != null) {
            if (i < 0) {
                this.lyricShowView.setAlign(this.align2);
            } else {
                this.lyricShowView.setAlign(Paint.Align.values()[i]);
            }
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController, com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void handleView6(View view) {
        PlayerPortraitViewController c = getPlayerPortraitViewController();
        if (view == this.ttPodButton && c != null) {
            c.performAction2();
        } else {
            super.handleView6(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public void initTTPodButtonView(Object obj, TTPodButton tTPodButton) {
        super.initTTPodButtonView(obj, tTPodButton);
        if ("LyricAdjustButton".equals(obj)) {
            this.ttPodButton = tTPodButton;
            this.ttPodButton.setContentDescription("play_page_lyric_adjust");
        }
    }
}
