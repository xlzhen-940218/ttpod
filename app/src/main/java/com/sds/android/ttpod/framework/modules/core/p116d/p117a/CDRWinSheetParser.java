package com.sds.android.ttpod.framework.modules.core.p116d.p117a;

import android.text.TextUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.framework.p106a.CodeIdentifyInputStreamReader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.a.b */
/* loaded from: classes.dex */
public class CDRWinSheetParser implements Iterator<CDRWinSheetEntry> {

    /* renamed from: a */
    private BufferedReader bufferedReader;

    /* renamed from: b */
    private CDRWinSheetEntry cdrWinSheetEntry;

    /* renamed from: c */
    private String text;

    /* renamed from: d */
    private String text2;

    /* renamed from: e */
    private String text3;

    /* renamed from: f */
    private String text4;

    /* renamed from: g */
    private String text5;

    public CDRWinSheetParser(String str) throws IOException {
        this.bufferedReader = new BufferedReader(new CodeIdentifyInputStreamReader(new FileInputStream(str)));
        try {
            parseHeader(str);
            this.cdrWinSheetEntry = parseNextTrack();
        } catch (IOException e) {
            close();
            throw e;
        }
    }

    /* renamed from: a */
    public String getAlbumTitle() {
        return this.text3;
    }

    /* renamed from: b */
    public String getAlbumPerformer() {
        return this.text2;
    }

    /* renamed from: c */
    public String getAudioFileName() {
        return this.text4;
    }

    /* renamed from: a */
    private void parseHeader(String str) throws IOException {
        String unquote = "";
        while (true) {
            String readLine = this.bufferedReader.readLine();
            this.text = readLine;
            if (readLine != null) {
                this.text = this.text.trim();
                String upperCase = this.text.toUpperCase(Locale.US);
                if (!upperCase.startsWith("TRACK ")) {
                    if (upperCase.startsWith("FILE ")) {
                        String str2 = FileUtils.getParentPath(str) + File.separatorChar;
                        this.text2 = str2 + unquote(this.text);
                        File file = new File(this.text2);
                        if (!file.isFile() || !file.exists()) {
                            this.text2 = str2 + FileUtils.getFilenameWithoutExtension(str) + '.' + FileUtils.getSuffix(unquote);
                            file = new File(this.text2);
                        }
                        if (!file.isFile() || !file.exists()) {
                            break;
                        }
                    } else if (upperCase.startsWith("TITLE ")) {
                        this.text3 = unquote(this.text);
                    } else if (upperCase.startsWith("PERFORMER ")) {
                        this.text4 = unquote(this.text);
                    } else if (upperCase.startsWith("SONGWRITER ")) {
                        this.text5 = unquote(this.text);
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        throw new FileNotFoundException("File " + this.text2 + " not found!");
    }

    /* renamed from: b */
    private String unquote(String str) {
        int i;
        int indexOf = str.indexOf(34);
        int lastIndexOf = str.lastIndexOf(34);
        if (indexOf >= 0 && lastIndexOf > (i = indexOf + 1)) {
            return str.substring(i, lastIndexOf);
        }
        return str;
    }

    /* renamed from: f */
    private CDRWinSheetEntry parseNextTrack() throws IOException {
        if (this.text == null) {
            return null;
        }
        String upperCase = this.text.toUpperCase(Locale.US);
        CDRWinSheetEntry cDRWinSheetEntry = new CDRWinSheetEntry();
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        do {
            if (upperCase.startsWith("TRACK ")) {
                String substring = this.text.substring("TRACK ".length());
                int indexOf = substring.indexOf(32);
                if (indexOf > 0) {
                    try {
                        cDRWinSheetEntry.setTrackNumber(Integer.parseInt(substring.substring(0, indexOf)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else if (upperCase.startsWith("INDEX ")) {
                this.text = this.text.substring("INDEX ".length());
                int indexOf2 = this.text.indexOf(32);
                if (indexOf2 > 0) {
                    try {
                        int i = indexOf2 + 1;
                        int parseInt = Integer.parseInt(this.text.substring(0, indexOf2));
                        simpleStringSplitter.setString(this.text.substring(i).trim());
                        if (simpleStringSplitter.hasNext()) {
                            int parseInt2 = Integer.parseInt(simpleStringSplitter.next()) * 60;
                            if (simpleStringSplitter.hasNext()) {
                                int parseInt3 = parseInt2 + Integer.parseInt(simpleStringSplitter.next());
                                if (simpleStringSplitter.hasNext()) {
                                    int parseInt4 = Integer.parseInt(simpleStringSplitter.next());
                                    if (parseInt == 0) {
                                        cDRWinSheetEntry.setIndex00(parseInt3);
                                        cDRWinSheetEntry.setIndex01(parseInt4);
                                    } else if (parseInt == 1) {
                                        cDRWinSheetEntry.setStartTime(parseInt3);
                                        cDRWinSheetEntry.setEndTime(parseInt4);
                                    } else {
                                        cDRWinSheetEntry.addIndex(new int[]{parseInt3, parseInt4});
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } else if (upperCase.startsWith("TITLE ")) {
                cDRWinSheetEntry.setTitle(unquote(this.text));
            } else if (upperCase.startsWith("PERFORMER ")) {
                cDRWinSheetEntry.setPerformer(unquote(this.text));
            }
            this.text = this.bufferedReader.readLine();
            if (this.text == null) {
                break;
            }
            this.text = this.text.trim();
            upperCase = this.text.toUpperCase(Locale.US);
        } while (!upperCase.startsWith("TRACK "));
        if (cDRWinSheetEntry.getIndex00() == cDRWinSheetEntry.getIndex01() && cDRWinSheetEntry.getIndex00() < 0) {
            cDRWinSheetEntry.setIndex00(cDRWinSheetEntry.getStartTime());
            cDRWinSheetEntry.setIndex01(cDRWinSheetEntry.getEndTime());
        }
        return cDRWinSheetEntry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.cdrWinSheetEntry != null;
    }

    @Override // java.util.Iterator
    /* renamed from: d */
    public CDRWinSheetEntry next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("has no more entry.");
        }
        CDRWinSheetEntry cDRWinSheetEntry = this.cdrWinSheetEntry;
        try {
            this.cdrWinSheetEntry = parseNextTrack();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cDRWinSheetEntry;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("cannot support remove operation.");
    }

    /* renamed from: e */
    public void close() {
        try {
            this.bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.bufferedReader = null;
    }
}
