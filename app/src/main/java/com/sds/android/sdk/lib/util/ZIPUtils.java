package com.sds.android.sdk.lib.util;

import com.sds.android.sdk.lib.p064d.OriginalByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ZIPUtils {
    public static OriginalByteArrayOutputStream gzipCompress(String content) throws IOException {
        OriginalByteArrayOutputStream outputStream = new OriginalByteArrayOutputStream(content.length());
        GZIPOutputStream gzipOutputStream = new GZIPOutputStream(outputStream);
        byte[] bytes = content.getBytes();
        gzipOutputStream.write(bytes, 0, bytes.length);
        gzipOutputStream.close();
        return outputStream;
    }

    public static InputStream gzipDecompress(InputStream inputStream) throws IOException {
        return new GZIPInputStream(inputStream);
    }

    public static void unzip(InputStream inputStream, String destDir) throws Exception {
        ZipInputStream zipInputStream = new ZipInputStream(inputStream);
        while (true) {
            ZipEntry entry = zipInputStream.getNextEntry();
            if (entry != null) {
                String name = entry.getName();
                if (entry.isDirectory()) {
                    new File(destDir + File.separator + name.substring(0, name.length() - 1)).mkdirs();
                } else {
                    File file = new File(destDir + File.separator + name);
                    if (file.getParentFile() != null && !file.exists()) {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] buffer = new byte[1024];
                    while (true) {
                        int read = zipInputStream.read(buffer);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(buffer, 0, read);
                        fileOutputStream.flush();
                    }
                    fileOutputStream.close();
                }
            } else {
                zipInputStream.close();
                return;
            }
        }
    }
}
