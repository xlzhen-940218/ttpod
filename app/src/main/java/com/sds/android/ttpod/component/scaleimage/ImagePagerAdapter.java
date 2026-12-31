package com.sds.android.ttpod.component.scaleimage;

import android.os.Parcelable;
import android.view.View;

/* renamed from: com.sds.android.ttpod.component.scaleimage.a */
/* loaded from: classes.dex */
public abstract class ImagePagerAdapter {

    /* renamed from: a */
    private ActionCallback2 actionCallback24;

    /* compiled from: ImagePagerAdapter.java */
    /* renamed from: com.sds.android.ttpod.component.scaleimage.a$a */
    /* loaded from: classes.dex */
    interface ActionCallback2 {
    }

    /* renamed from: a */
    public abstract int computeValue4();

    /* renamed from: a */
    public abstract Object resolveResult(View view, int i);

    /* renamed from: a */
    public abstract void handleParcelable(Parcelable parcelable, ClassLoader classLoader);

    /* renamed from: a */
    public abstract void handleView5(View view);

    /* renamed from: a */
    public abstract void handleView4(View view, int i, Object obj);

    /* renamed from: a */
    public abstract boolean checkCondition12(View view, Object obj);

    /* renamed from: b */
    public abstract Parcelable getNull();

    /* renamed from: b */
    public abstract void handleView3(View view);

    /* renamed from: b */
    public void handleView(View view, int i, Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setActionCallback24(ActionCallback2 interfaceC1329a) {
        this.actionCallback24 = interfaceC1329a;
    }
}
