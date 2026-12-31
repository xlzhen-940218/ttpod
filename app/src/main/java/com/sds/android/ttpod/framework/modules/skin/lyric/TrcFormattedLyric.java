package com.sds.android.ttpod.framework.modules.skin.lyric;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.d.n */
/* loaded from: classes.dex */
public class TrcFormattedLyric extends LrcFormattedLyric {
    public TrcFormattedLyric(TrcLyric trcLyric, int i, OnMeasureTextListener onMeasureTextListener) {
        super(trcLyric, i, onMeasureTextListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.modules.skin.p132d.LrcFormattedLyric
    /* renamed from: a */
    public void formatSentence(LrcSentence lrcSentence, int i) {
        int a;
        TrcSentence trcSentence = (TrcSentence) lrcSentence;
        if (trcSentence.getTimeRegions() == null) {
            super.formatSentence(lrcSentence, i);
            return;
        }
        String g = trcSentence.getCurrentLrcText();
        long d = trcSentence.getTimeStamp();
        int f = trcSentence.getDuration();
        int mo3467a = this.onMeasureTextListener.measureLrcTextWidth(g);
        if (mo3467a <= this.width) {
            appendTrcSubLine(g, d, 0, i, f, true, mo3467a);
            return;
        }
        float f2 = mo3467a / this.width;
        int i2 = 0;
        String str = g;
        while (true) {
            if (f2 <= 2.0f) {
                a = findSplitIndex(str);
            } else {
                a = findWordBreakIndex(str);
            }
            String substring = str.substring(0, a);
            String substring2 = str.substring(a);
            int appendTrcSubLine = appendTrcSubLine(substring, d, i2, i, f, false, this.onMeasureTextListener.measureLrcTextWidth(substring));
            d += appendTrcSubLine;
            f -= appendTrcSubLine;
            i2 += a;
            int mo3467a2 = this.onMeasureTextListener.measureLrcTextWidth(substring2);
            if (mo3467a2 <= this.width) {
                appendTrcSubLine(substring2, d, i2, i, f, true, mo3467a2);
                return;
            } else {
                f2 = mo3467a2 / this.width;
                str = substring2;
            }
        }
    }

    /* renamed from: a */
    private int appendTrcSubLine(String str, long j, int i, int i2, int i3, boolean z, int i4) {
        int i5;
        TrcSentence trcSentence = new TrcSentence(j, str, 0, i2, i4);
        int[] splitTimeRegions = ((TrcSentence) this.lrcLyric.getLrcLine(i2)).splitTimeRegions(trcSentence, i, str.length());
        if (z) {
            i5 = i3;
        } else if (splitTimeRegions[0] >= i3) {
            i5 = i3 >> 1;
        } else {
            i5 = splitTimeRegions[0];
        }
        if (i5 <= 0) {
            i5 = 1;
        }
        trcSentence.setDuration(i5);
        if (splitTimeRegions[1] > 0) {
            trcSentence.setLrcText(str.substring(1));
        }
        trcSentence.measureRegionWidths(this.onMeasureTextListener);
        this.lrcLineList.add(trcSentence);
        return i5;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p132d.LrcFormattedLyric
    /* renamed from: a */
    protected void addFormattedLine(String str, long j, int i, int i2, int i3) {
        this.lrcLineList.add(new TrcSentence(j, str, i, i2, i3));
    }
}
