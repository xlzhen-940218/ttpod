package com.sds.android.ttpod.component.lockscreen.p101a.p103b;

/* renamed from: com.sds.android.ttpod.component.lockscreen.a.b.a */
/* loaded from: classes.dex */
public abstract class FloatProperty<T> extends Property<T, Float> {
    /* renamed from: a */
    public abstract void handleView2(T t, float f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.sds.android.ttpod.component.lockscreen.p101a.p103b.Property
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void handleT3(Object obj, Float f) {
        handleT2((T) obj, f);
    }

    public FloatProperty(String str) {
        super(Float.class, str);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void handleT2(T t, Float f) {
        handleView2( t, f.floatValue());
    }
}
