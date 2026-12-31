package com.sds.android.ttpod.framework.p106a;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* renamed from: com.sds.android.ttpod.framework.a.c */
/* loaded from: classes.dex */
public class CodeIdentifyInputStreamReader extends Reader {

    /* renamed from: b */
    private InputStream inputStream;

    /* renamed from: c */
    private CharsetDecoder charsetDecoder;

    /* renamed from: a */
    private final ByteBuffer byteBuffer = ByteBuffer.allocate(8192);

    /* renamed from: d */
    private boolean endOfInput = false;

    public CodeIdentifyInputStreamReader(InputStream inputStream) {
        int i;
        this.byteBuffer.limit(this.byteBuffer.capacity());
        try {
            i = inputStream.read(this.byteBuffer.array(), this.byteBuffer.arrayOffset(), this.byteBuffer.capacity());
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        if (i > 0) {
            String detectCharset = detectCharset(this.byteBuffer);
            this.inputStream = inputStream;
            try {
                initReader(inputStream, detectCharset);
            } catch (UnsupportedEncodingException e2) {
                this.charsetDecoder = Charset.defaultCharset().newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
            }
            this.byteBuffer.limit(i);
        }
    }

    /* renamed from: a */
    private void initReader(InputStream inputStream, String str) throws UnsupportedEncodingException {
        if (str == null) {
            throw new NullPointerException("charsetName == null");
        }
        this.inputStream = inputStream;
        try {
            this.charsetDecoder = Charset.forName(str).newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        } catch (IllegalArgumentException e) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e));
        }
    }

    /* renamed from: a */
    private String detectCharset(ByteBuffer byteBuffer) {
        byteBuffer.mark();
        if (byteBuffer.get() == -1 && byteBuffer.get() == -2) {
            return "UTF-16LE";
        }
        byteBuffer.reset();
        if (byteBuffer.get() == -2 && byteBuffer.get() == -1) {
            return "UTF-16BE";
        }
        byteBuffer.reset();
        if (byteBuffer.get() == -17 && byteBuffer.get() == -69 && byteBuffer.get() == -65) {
            return "UTF-8";
        }
        byteBuffer.reset();
        if (CodeUtils.isValidUtf8(byteBuffer.array())) {
            return "UTF-8";
        }
        return "GBK";
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
        if (r3.inputStream.available() > 0) goto L17;
     */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ready() throws IOException {
        boolean z = false;
        synchronized (this.lock) {
            if (this.inputStream == null) {
                throw new IOException("InputStreamReader is closed");
            }
            if (!this.byteBuffer.hasRemaining()) {
            }
            z = true;
        }
        return z;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        CoderResult coderResult;
        int r0 = 0;
        synchronized (this.lock) {
            if (!isOpen()) {
                throw new IOException("CodeIdentifyInputStreamReader is closed");
            }
            checkBounds(cArr.length, i, i2);
            if (i2 != 0) {
                CharBuffer wrap = CharBuffer.wrap(cArr, i, i2);
                CoderResult coderResult2 = CoderResult.UNDERFLOW;
                r0= this.byteBuffer.hasRemaining() ? 0 : 1;
                while (true) {
                    if (!wrap.hasRemaining()) {
                        coderResult = coderResult2;
                        break;
                    }
                    if (r0 != 0) {
                        try {
                            if (this.inputStream.available() == 0 && wrap.position() > i) {
                                coderResult = coderResult2;
                                break;
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        int read = this.inputStream.read(this.byteBuffer.array(), this.byteBuffer.arrayOffset() + this.byteBuffer.limit(), this.byteBuffer.capacity() - this.byteBuffer.limit());
                        if (read == -1) {
                            this.endOfInput = true;
                            coderResult = coderResult2;
                            break;
                        } else if (read == 0) {
                            coderResult = coderResult2;
                            break;
                        } else {
                            this.byteBuffer.limit(read + this.byteBuffer.limit());
                        }
                    }
                    coderResult = this.charsetDecoder.decode(this.byteBuffer, wrap, false);
                    if (!coderResult.isUnderflow()) {
                        break;
                    }
                    if (this.byteBuffer.limit() == this.byteBuffer.capacity()) {
                        this.byteBuffer.compact();
                        this.byteBuffer.limit(this.byteBuffer.position());
                        this.byteBuffer.position(0);
                    }
                    coderResult2 = coderResult;
                    r0 = 1;
                }
                if (coderResult == CoderResult.UNDERFLOW && this.endOfInput) {
                    coderResult = this.charsetDecoder.decode(this.byteBuffer, wrap, true);
                    this.charsetDecoder.flush(wrap);
                    this.charsetDecoder.reset();
                }
                if (coderResult.isMalformed() || coderResult.isUnmappable()) {
                    coderResult.throwException();
                }
                r0 = wrap.position() - i == 0 ? -1 : wrap.position() - i;
            }
            return r0;
        }
    }

    /* renamed from: a */
    private boolean isOpen() {
        return this.inputStream != null;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.lock) {
            if (this.charsetDecoder != null) {
                this.charsetDecoder.reset();
            }
            this.charsetDecoder = null;
            if (this.inputStream != null) {
                this.inputStream.close();
                this.inputStream = null;
            }
        }
    }

    /* renamed from: a */
    private void checkBounds(int i, int i2, int i3) {
        if ((i2 | i3) < 0 || i2 > i || i - i2 < i3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }
}
