package com.sds.android.ttpod.framework.modules.skin.lyric;

import com.sds.android.ttpod.framework.modules.skin.p130c.DateTimeUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.d.e */
/* loaded from: classes.dex */
public class LrcParser extends LyricParser {

    /* renamed from: a */
    private static final Pattern PATTERN = Pattern.compile("\\[(.+?)\\]");

    @Override // com.sds.android.ttpod.framework.modules.skin.p132d.LyricParser
    /* renamed from: a */
    protected Lyric getLyric(String lyricPath) {
        return new LrcLyric(lyricPath);
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p132d.LyricParser
    /* renamed from: a */
    protected void parseLine(Lyric lyric, String lyricLine) {
        LrcLyric lrcLyric = (LrcLyric) lyric;
        int i = 0;
        ArrayList<Long> arrayList = new ArrayList<>();
        ArrayList<LrcSentence> lrcLineList = lrcLyric.getLrcLineList();
        Matcher matcher = PATTERN.matcher(lyricLine);
        while (matcher.find()) {
            if (!arrayList.isEmpty()) {
                String trim = lyricLine.substring(i, matcher.start()).trim();
                if (trim.length() > 0) {
                    addLrcSentences(lrcLineList, arrayList, trim);
                    arrayList.clear();
                }
            }
            String group = matcher.group(1);
            if (!parseTagHeader(lrcLyric.getLyricInfo(), group)) {
                long parseDateTimeMillis = DateTimeUtils.parseDateTimeMillis(group);
                if (parseDateTimeMillis != Long.MIN_VALUE) {
                    arrayList.add(Long.valueOf(parseDateTimeMillis));
                }
            }
            i = matcher.end();
        }
        if (!arrayList.isEmpty()) {
            addLrcSentences(lrcLineList, arrayList, lyricLine.substring(i).trim());
        }
    }

    /* renamed from: a */
    private boolean parseTagHeader(LyricInfo lyricInfo, String str) {
        int indexOf = str.indexOf(":");
        if (indexOf <= 0) {
            return true;
        }
        String trim = str.substring(0, indexOf).trim();
        String trim2 = str.substring(indexOf + 1).trim();
        if (trim.equalsIgnoreCase("ti")) {
            lyricInfo.setTitle(trim2);
            return true;
        } else if (trim.equalsIgnoreCase("ar")) {
            lyricInfo.setSinger(trim2);
            return true;
        } else if (trim.equalsIgnoreCase("al")) {
            lyricInfo.setAlbum(trim2);
            return true;
        } else if (trim.equalsIgnoreCase("by")) {
            lyricInfo.setByName(trim2);
            return true;
        } else if (trim.equalsIgnoreCase("offset")) {
            try {
                long parseLong = Long.parseLong(trim2);
                lyricInfo.setOffsetTime(parseLong);
                lyricInfo.setCurrentTime(parseLong);
                return true;
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return true;
            }
        } else if (trim.equalsIgnoreCase("total")) {
            try {
                lyricInfo.setTotalTime(Math.max(0L, Long.parseLong(trim2)));
                return true;
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
                return true;
            }
        } else {
            return false;
        }
    }

    /* renamed from: a */
    private void addLrcSentences(ArrayList<LrcSentence> arrayList, ArrayList<Long> arrayList2, String str) {
        Iterator<Long> it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(createSentence(it.next().longValue(), str));
        }
    }

    /* renamed from: a */
    protected LrcSentence createSentence(long j, String str) {
        LrcSentence lrcSentence = new LrcSentence();
        lrcSentence.setStartTime(j);
        lrcSentence.setLrcText(str);
        return lrcSentence;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p132d.LyricParser
    /* renamed from: a */
    protected void finishParse(Lyric lyric) {
        long computeSentenceDuration;
        LrcLyric lrcLyric = (LrcLyric) lyric;
        ArrayList<LrcSentence> mo3667h = lrcLyric.getLrcLineList();
        int size = mo3667h.size() - 1;
        LyricInfo mo3668g = lrcLyric.getLyricInfo();
        for (int i = 0; i <= size; i++) {
            LrcSentence lrcSentence = mo3667h.get(i);
            long m3676d = lrcSentence.getTimeStamp();
            if (i < size) {
                computeSentenceDuration = mo3667h.get(i + 1).getTimeStamp() - m3676d;
            } else {
                computeSentenceDuration = computeSentenceDuration(lrcSentence, lyric.getLrcLastTime());
            }
            lrcSentence.setDuration(computeSentenceDuration > 0 ? (int) computeSentenceDuration : 1);
            lrcSentence.setLyricInfo(mo3668g);
        }
    }

    /* renamed from: a */
    protected long computeSentenceDuration(LrcSentence lrcSentence, long j) {
        long m3676d = lrcSentence.getTimeStamp();
        if (m3676d > j) {
            return 5000L;
        }
        return j - m3676d;
    }
}
