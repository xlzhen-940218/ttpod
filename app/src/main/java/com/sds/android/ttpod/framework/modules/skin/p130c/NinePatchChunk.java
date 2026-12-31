package com.sds.android.ttpod.framework.modules.skin.p130c;

import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.c.h */
/* loaded from: classes.dex */
public class NinePatchChunk {

    /* renamed from: a */
    private final Rect rect = new Rect();

    /* renamed from: b */
    private int[] intArray;

    /* renamed from: c */
    private int[] intArray2;

    /* renamed from: d */
    private int[] intArray3;

    /* renamed from: a */
    private static void readIntArray(int[] iArr, ByteBuffer byteBuffer) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = byteBuffer.getInt();
        }
    }

    /* renamed from: a */
    private static void checkDivCount(int i) {
        if (i == 0 || (i & 1) != 0) {
            throw new RuntimeException("invalid nine-patch: " + i);
        }
    }

    /* renamed from: a */
    public Rect getPadding() {
        return this.rect;
    }

    /* renamed from: a */
    public static NinePatchChunk deserialize(byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (order.get() == 0) {
            return null;
        }
        NinePatchChunk ninePatchChunk = new NinePatchChunk();
        ninePatchChunk.intArray = new int[order.get()];
        ninePatchChunk.intArray2 = new int[order.get()];
        ninePatchChunk.intArray3 = new int[order.get()];
        checkDivCount(ninePatchChunk.intArray.length);
        checkDivCount(ninePatchChunk.intArray2.length);
        order.getInt();
        order.getInt();
        ninePatchChunk.rect.left = order.getInt();
        ninePatchChunk.rect.right = order.getInt();
        ninePatchChunk.rect.top = order.getInt();
        ninePatchChunk.rect.bottom = order.getInt();
        order.getInt();
        readIntArray(ninePatchChunk.intArray, order);
        readIntArray(ninePatchChunk.intArray2, order);
        readIntArray(ninePatchChunk.intArray3, order);
        return ninePatchChunk;
    }
}
