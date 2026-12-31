package com.sds.android.ttpod.component.landscape;

import android.content.Context;
import android.text.TextPaint;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.modules.skin.lyric.FormattedLyric;
import com.sds.android.ttpod.framework.modules.skin.lyric.Lyric;
import com.sds.android.ttpod.framework.modules.skin.lyric.OnMeasureTextListener;
import com.sds.android.ttpod.framework.modules.skin.lyric.Sentence;

/* renamed from: com.sds.android.ttpod.component.landscape.g */
/* loaded from: classes.dex */
public class LyricProvider {

    /* renamed from: a */
    private Lyric lyric;

    /* renamed from: b */
    private FormattedLyric formattedLyric;

    /* renamed from: c */
    private ActionCallback10 actionCallback10;

    /* renamed from: d */
    private float ratio11;

    /* renamed from: e */
    private int stateValue5;

    /* renamed from: f */
    private int stateValue6;

    /* renamed from: g */
    private TextPaint textPaint = new TextPaint();

    /* renamed from: h */
    private OnMeasureTextListener onMeasureTextListener = new OnMeasureTextListener() { // from class: com.sds.android.ttpod.component.landscape.g.1
        @Override // com.sds.android.ttpod.framework.modules.skin.p132d.OnMeasureTextListener
        /* renamed from: a */
        public int measureLrcTextWidth(String str) {
            return (int) (LyricProvider.this.textPaint.measureText(str) + 0.96f);
        }

        @Override // com.sds.android.ttpod.framework.modules.skin.p132d.OnMeasureTextListener
        /* renamed from: a */
        public float getMinTextSize() {
            return LyricProvider.this.ratio11;
        }
    };

    /* compiled from: LyricProvider.java */
    /* renamed from: com.sds.android.ttpod.component.landscape.g$a */
    /* loaded from: classes.dex */
    public interface ActionCallback10 {
        /* renamed from: a */
        void updateContent11(String str, String str2, boolean z);
    }

    public LyricProvider(Context context, float f, int i) {
        this.ratio11 = f;
        this.stateValue5 = i;
        this.textPaint.setTextSize(this.ratio11);
        this.stateValue6 = -1;
    }

    /* renamed from: a */
    public void setActionCallback10(ActionCallback10 interfaceC1273a) {
        this.actionCallback10 = interfaceC1273a;
    }

    /* renamed from: a */
    public ActionCallback10 getActionCallback10() {
        return this.actionCallback10;
    }

    /* renamed from: a */
    public void handleLyric(Lyric lyric) {
        this.lyric = lyric;
        performAction2();
    }

    /* renamed from: b */
    private void performAction2() {
        this.formattedLyric = null;
        if (this.lyric != null && this.stateValue5 > 10 && this.ratio11 > 5.0f) {
            this.formattedLyric = this.lyric.getFormatterLyric(1, this.stateValue5, this.onMeasureTextListener);
        }
    }

    /* renamed from: a */
    private void updateContent(String str, String str2, float f, boolean z) {
        if (this.actionCallback10 != null) {
            this.actionCallback10.updateContent11(str, str2, z);
        }
    }

    /* renamed from: a */
    public void updateContent2(long j) {
        if (this.formattedLyric != null && j >= 0) {
            int mo3628a = this.formattedLyric.getIndexByLrcTime(j);
            Sentence mo3629a = this.formattedLyric.getCurrentIndex(mo3628a);
            String mo3635g = mo3629a == null ? "" : mo3629a.getCurrentLrcText();
            if (this.stateValue6 != mo3628a) {
                updateContent(mo3635g, null, (float) j, true);
            } else {
                LogUtils.verbose("LyricProvider", "setPlayPos");
            }
            this.stateValue6 = mo3628a;
        } else if (this.stateValue6 != -1) {
            if (this.actionCallback10 != null) {
                this.actionCallback10.updateContent11(null, null, true);
            }
            this.stateValue6 = -1;
        }
    }
}
