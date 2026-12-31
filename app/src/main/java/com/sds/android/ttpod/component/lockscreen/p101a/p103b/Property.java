package com.sds.android.ttpod.component.lockscreen.p101a.p103b;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.b.c */
/* loaded from: classes.dex */
public abstract class Property<T, V> {

    /* renamed from: a */
    private final String text;

    /* renamed from: b */
    private final Class<V> fieldVal;

    /* renamed from: a */
    public abstract V getInteger(T t);

    public Property(Class<V> cls, String str) {
        this.text = str;
        this.fieldVal = cls;
    }

    /* renamed from: a */
    public void handleT3(T t, V v) {
        throw new UnsupportedOperationException("Property " + getTextValue() + " is read-only");
    }

    /* renamed from: a */
    public String getTextValue() {
        return this.text;
    }
}
