package com.sds.android.sdk.lib.p064d;

import java.io.ByteArrayOutputStream;

public class OriginalByteArrayOutputStream extends ByteArrayOutputStream {
    public OriginalByteArrayOutputStream() {
    }

    public OriginalByteArrayOutputStream(int size) {
        super(size);
    }

    public byte[] getBuffer() {
        return this.buf;
    }
}
