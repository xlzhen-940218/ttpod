package com.sds.android.ttpod.framework.modules.core.p116d.p118b;


import com.sds.android.sdk.lib.util.LogUtils;



import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.TimeZone;

/* renamed from: com.sds.android.ttpod.framework.modules.core.d.b.c */
/* loaded from: classes.dex */
class HttpSession implements Runnable {

    /* renamed from: c */
    private static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.CHINESE);

    /* renamed from: a */
    private Socket socket;

    /* renamed from: b */
    private HttpServer httpServer;

    /* renamed from: d */
    private FileOutputStream fileOutputStream = null;

    /* renamed from: e */
    private boolean isEnabled = true;

    static {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
    }

    public HttpSession(Socket socket, HttpServer httpServer) {
        this.socket = socket;
        this.httpServer = httpServer;
        Thread thread = new Thread(this);
        thread.setPriority(10);
        thread.setDaemon(true);
        thread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                InputStream inputStream = this.socket.getInputStream();
                if (inputStream == null) {
                    if (this.fileOutputStream != null) {
                        try {
                            this.fileOutputStream.close();
                            this.fileOutputStream = null;
                            return;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                byte[] bArr = new byte[32768];
                int read = inputStream.read(bArr, 0, 32768);
                if (read <= 0) {
                    if (this.fileOutputStream != null) {
                        try {
                            this.fileOutputStream.close();
                            this.fileOutputStream = null;
                            return;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                LogUtils.debug("HttpSession", "header read:" + read + "bytes");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, read)));
                Properties properties = new Properties();
                Properties properties2 = new Properties();
                Properties properties3 = new Properties();
                decodeRequestHeader(bufferedReader, properties, properties2, properties3);
                String property = properties.getProperty("method");
                String property2 = properties.getProperty("uri");
                long j = Long.MAX_VALUE;
                String property3 = properties3.getProperty("content-length");
                if (property3 != null) {
                    try {
                        j = Integer.parseInt(property3);
                    } catch (NumberFormatException e3) {
                        e3.printStackTrace();
                    }
                }
                int findHeaderEnd = findHeaderEnd(bArr, 0);
                int i = findHeaderEnd < read ? read - findHeaderEnd : 0;
                long j2 = (-1 == findHeaderEnd || j == Long.MAX_VALUE) ? 0L : j;
                if (property.equalsIgnoreCase("POST")) {
                    String extractQuotedFileName = extractQuotedFileName(properties3.getProperty("content-type"));
                    long j3 = 0;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(32768);
                    if (i > 0) {
                        byteArrayOutputStream.write(bArr, findHeaderEnd, i);
                        j3 = 0 + i;
                    }
                    boolean z = ((long) i) == j2 && j2 > 0;
                    while (true) {
                        if (!z && byteArrayOutputStream.size() < 32768) {
                            int read2 = inputStream.read(bArr, 0, 32768 - byteArrayOutputStream.size());
                            if (read2 > 0) {
                                byteArrayOutputStream.write(bArr, 0, read2);
                                j3 += read2;
                            }
                            if (j3 == j2 || -1 == read2) {
                                z = true;
                            }
                        }
                        handleMultipartUpload(byteArrayOutputStream.toByteArray(), extractQuotedFileName);
                        byteArrayOutputStream.reset();
                        if (z) {
                            break;
                        }
                    }
                    if (this.fileOutputStream != null) {
                        this.fileOutputStream.close();
                        this.fileOutputStream = null;
                    }
                }
                HttpResponse serveRequest = this.httpServer.serveRequest(property2, property, properties3, properties2);
                if (serveRequest == null) {
                    sendErrorResponse("500 Internal Server Error", "SERVER INTERNAL ERROR: Serve() returned a null response.");
                } else {
                    sendResponse(serveRequest.getStatus(), serveRequest.getMimeType(), serveRequest.getHeaders(), serveRequest.getData());
                }
                inputStream.close();
                if (this.fileOutputStream != null) {
                    try {
                        this.fileOutputStream.close();
                        this.fileOutputStream = null;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (IOException e5) {
                try {
                    closeUploadStream();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
                sendErrorResponse("500 Internal Server Error", "SERVER INTERNAL ERROR: IOException: " + e5.getMessage());
                if (this.fileOutputStream != null) {
                    try {
                        this.fileOutputStream.close();
                        this.fileOutputStream = null;
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
            } catch (InterruptedException e8) {
                try {
                    closeUploadStream();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
                if (this.fileOutputStream != null) {
                    try {
                        this.fileOutputStream.close();
                        this.fileOutputStream = null;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            if (this.fileOutputStream != null) {
                try {
                    this.fileOutputStream.close();
                    this.fileOutputStream = null;
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            //throw th;
        }
    }

    /* renamed from: a */
    private void closeUploadStream() throws IOException {
        File file;
        this.socket.close();
        if (this.fileOutputStream != null && (file = new File(this.fileOutputStream.getFD().toString())) != null) {
            file.delete();
        }
    }

    /* renamed from: a */
    private void handleMultipartUpload(byte[] bArr, String str) throws IOException {
        byte[] bytes = ("--" + str + "\r\n").getBytes();
        long indexOf = KmpMatch.indexOf(bArr, 0, bytes);
        if (-1 == indexOf) {
            writeUploadChunk(bArr, 0, bArr.length, bytes);
            return;
        }
        int i = 0;
        while (-1 != indexOf) {
            if (!this.isEnabled) {
                writeUploadChunk(bArr, i, (int) ((indexOf - i) - 2), bytes);
                this.isEnabled = true;
            }
            long m4181a2 = KmpMatch.indexOf(bArr, ((int) indexOf) + bytes.length, bytes);
            if (m4181a2 == -1) {
                writeUploadChunk(bArr, (int) indexOf, (int) (bArr.length - (indexOf - 0)), bytes);
                this.isEnabled = false;
                return;
            }
            this.isEnabled = true;
            writeUploadChunk(bArr, (int) indexOf, (int) ((m4181a2 - indexOf) - 2), bytes);
            i = (int) m4181a2;
            indexOf = m4181a2;
        }
    }

    /* renamed from: a */
    private void writeUploadChunk(byte[] bArr, int i, int i2, byte[] bArr2) throws IOException {
        String extractBoundary;
        int findHeaderEnd;
        int i3;
        if (!this.isEnabled) {
            if (this.fileOutputStream != null) {
                this.fileOutputStream.write(bArr, i, i2);
                this.fileOutputStream.flush();
                return;
            }
            return;
        }
        if (this.fileOutputStream != null) {
            try {
                this.fileOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.fileOutputStream = null;
            this.isEnabled = true;
        }
        if (findContentDisposition(bArr, i) != -1 && (extractBoundary = extractBoundary(extractUploadFileName(bArr, i))) != null) {
            String getServerUrl = this.httpServer.getServerUrl();
            if (getServerUrl == null) {
                getServerUrl = System.getProperty("java.io.tmpdir");
            }
            try {
                this.fileOutputStream = new FileOutputStream(new File(getServerUrl, extractBoundary));
                if (this.fileOutputStream != null && -1 != (findHeaderEnd = findHeaderEnd(bArr, i))) {
                    long indexOf = KmpMatch.indexOf(bArr, findHeaderEnd, bArr2);
                    if (indexOf == -1) {
                        i3 = bArr.length - findHeaderEnd;
                    } else {
                        i3 = ((int) indexOf) - findHeaderEnd;
                    }
                    this.fileOutputStream.write(bArr, findHeaderEnd, i3);
                    this.fileOutputStream.flush();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private int findHeaderEnd(byte[] bArr, int i) {
        boolean z;
        while (true) {
            if (i >= bArr.length - 4) {
                z = false;
                break;
            }
            if (bArr[i] == 13) {
                i++;
                if (bArr[i] == 10) {
                    i++;
                    if (bArr[i] == 13) {
                        i++;
                        if (bArr[i] == 10) {
                            z = true;
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
        int i2 = i + 1;
        if (z) {
            return i2;
        }
        return -1;
    }

    /* renamed from: b */
    private long findContentDisposition(byte[] bArr, int i) {
        return KmpMatch.indexOf(bArr, i, "Content-Disposition:".getBytes());
    }

    /* renamed from: c */
    private String extractUploadFileName(byte[] bArr, int i) {
        int findContentDisposition = (int) findContentDisposition(bArr, i);
        if (-1 == findContentDisposition) {
            return null;
        }
        int i2 = findContentDisposition;
        while (i2 < bArr.length && bArr[i2] != 13) {
            i2++;
        }
        if (bArr[i2] == 13) {
            return new String(bArr, findContentDisposition, i2 - findContentDisposition);
        }
        return null;
    }

    /* renamed from: a */
    private String extractBoundary(String str) {
        int indexOf;
        if (str.length() == 0 || str.indexOf("Content-Disposition") != 0 || -1 == (indexOf = str.indexOf("filename="))) {
            return null;
        }
        return str.substring("filename=".length() + indexOf).replace("\"", "");
    }

    /* renamed from: b */
    private String extractQuotedFileName(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf("boundary=")) < 0) {
            return null;
        }
        return str.substring(indexOf + "boundary=".length());
    }

    /* renamed from: a */
    private void decodeRequestHeader(BufferedReader bufferedReader, Properties properties, Properties properties2, Properties properties3) throws InterruptedException {
        String percentDecode;
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                if (!stringTokenizer.hasMoreTokens()) {
                    sendErrorResponse("400 Bad Request", "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
                properties.put("method", stringTokenizer.nextToken());
                if (!stringTokenizer.hasMoreTokens()) {
                    sendErrorResponse("400 Bad Request", "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(63);
                if (indexOf >= 0) {
                    decodeQueryParams(nextToken.substring(indexOf + 1), properties2);
                    percentDecode = percentDecode(nextToken.substring(0, indexOf));
                } else {
                    percentDecode = percentDecode(nextToken);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    String readLine2 = bufferedReader.readLine();
                    while (readLine2 != null && readLine2.trim().length() > 0) {
                        int indexOf2 = readLine2.indexOf(58);
                        if (indexOf2 >= 0) {
                            properties3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(), readLine2.substring(indexOf2 + 1).trim());
                        }
                        readLine2 = bufferedReader.readLine();
                    }
                }
                properties.put("uri", percentDecode);
            }
        } catch (IOException e) {
            sendErrorResponse("500 Internal Server Error", "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
        }
    }

    /* renamed from: c */
    private String percentDecode(String str) throws InterruptedException {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            int i = 0;
            while (i < str.length()) {
                char charAt = str.charAt(i);
                switch (charAt) {
                    case '%':
                        stringBuffer.append((char) Integer.parseInt(str.substring(i + 1, i + 3), 16));
                        i += 2;
                        break;
                    case '+':
                        stringBuffer.append(' ');
                        break;
                    default:
                        stringBuffer.append(charAt);
                        break;
                }
                i++;
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            sendErrorResponse("400 Bad Request", "BAD REQUEST: Bad percent-encoding.");
            return null;
        }
    }

    /* renamed from: a */
    private void decodeQueryParams(String str, Properties properties) throws InterruptedException {
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                if (indexOf >= 0) {
                    properties.put(percentDecode(nextToken.substring(0, indexOf)).trim(), percentDecode(nextToken.substring(indexOf + 1)));
                }
            }
        }
    }

    /* renamed from: a */
    private void sendErrorResponse(String str, String str2) throws InterruptedException {
        sendResponse(str, "text/plain", (Properties) null, new ByteArrayInputStream(str2.getBytes()));
        throw new InterruptedException();
    }

    /* renamed from: a */
    private void sendResponse(String str, String str2, Properties properties, InputStream inputStream) {
        try {
            try {
                if (str == null) {
                    throw new Error("sendResponse: Status can't be null.");
                }
                OutputStream outputStream = this.socket.getOutputStream();
                PrintWriter printWriter = new PrintWriter(outputStream);
                printWriter.print("HTTP/1.1 " + str + " \r\n");
                if (str2 != null) {
                    printWriter.print("Content-Type: " + str2 + "\r\n");
                }
                if (properties == null || properties.getProperty("Date") == null) {
                    printWriter.print("Date: " + simpleDateFormat.format(new Date()) + "\r\n");
                }
                if (properties != null) {
                    printWriter.print("Connection: close\r\n");
                    Enumeration keys = properties.keys();
                    while (keys.hasMoreElements()) {
                        String str3 = (String) keys.nextElement();
                        printWriter.print(str3 + ": " + properties.getProperty(str3) + "\r\n");
                    }
                }
                printWriter.print("\r\n");
                printWriter.flush();
                if (inputStream != null) {
                    int available = inputStream.available();
                    byte[] bArr = new byte[32768];
                    while (available > 0) {
                        int read = inputStream.read(bArr, 0, available > 32768 ? 32768 : available);
                        if (read <= 0) {
                            break;
                        }
                        outputStream.write(bArr, 0, read);
                        available -= read;
                    }
                }
                outputStream.flush();
                outputStream.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                try {
                    this.socket.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (IOException e) {
                LogUtils.debug("HttpSession", "Message:" + e.getMessage());
            }
        } finally {
            try {
                this.socket.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
