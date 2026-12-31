package com.sds.android.ttpod.framework.modules.skin.p130c.p131a;

import android.text.TextUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.c.a.e */
/* loaded from: classes.dex */
public class ZipPackHandle extends PackHandle {

    /* renamed from: a */
    private String text2;

    /* renamed from: b */
    private long timeMs2;

    /* renamed from: c */
    private ZipFile zipFile;

    /* renamed from: d */
    private HashMap<String, ZipEntry> zipEntryMap = new HashMap<>();

    public ZipPackHandle() {
    }

    public ZipPackHandle(String str) throws IOException {
        initTskPackHandleByFile(str);
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.zipFile != null) {
            this.zipFile.close();
            this.zipFile = null;
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle
    /* renamed from: a */
    public void initTskPackHandleByFile(String str) throws IOException {
        File file = new File(str);
        this.zipFile = new ZipFile(file);
        long lastModified = file.lastModified();
        if (this.zipEntryMap.isEmpty() || !TextUtils.equals(this.text2, str) || lastModified != this.timeMs2) {
            loadZipEntries();
        }
        this.text2 = str;
        this.timeMs2 = lastModified;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle
    /* renamed from: a */
    public void initTskPackHandle(InputStream inputStream, boolean loadStream) throws IOException {
        throw new UnsupportedOperationException("zip pack cannot open in input stream");
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle
    /* renamed from: a */
    public boolean streamNotNull() {
        return this.zipFile != null;
    }

    /* renamed from: b */
    private void loadZipEntries() {
        if (streamNotNull()) {
            this.zipEntryMap.clear();
            Enumeration<? extends ZipEntry> entries = this.zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                if (!nextElement.isDirectory()) {
                    this.zipEntryMap.put("/" + nextElement.getName(), nextElement);
                }
            }
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle, java.lang.Iterable
    public Iterator<String> iterator() {
        return this.zipEntryMap.keySet().iterator();
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle
    /* renamed from: b */
    public byte[] loadTskResource(String str) throws IOException {
        int size;
        byte[] bArr = null;
        ZipEntry findZipEntry = findZipEntry(str);
        if (findZipEntry != null && (size = (int) findZipEntry.getSize()) > 0) {
            bArr = new byte[size];
            InputStream inputStream = this.zipFile.getInputStream(findZipEntry);
            int i = 0;
            do {
                try {
                    int read = inputStream.read(bArr, i, bArr.length - i);
                    i += read;
                    if (read >= bArr.length) {
                        break;
                    }
                } finally {
                    inputStream.close();
                }
            } while (inputStream.available() > 0);
        }
        return bArr;
    }

    /* renamed from: c */
    private ZipEntry findZipEntry(String str) {
        return this.zipEntryMap.get(str.toLowerCase(Locale.US));
    }
}
