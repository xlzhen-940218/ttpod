package com.sds.android.ttpod.share.p137b;

import android.app.Activity;
import android.content.Intent;

/* renamed from: com.sds.android.ttpod.share.b.d */
/* loaded from: classes.dex */
public class NoneAuthHandler extends AuthHandler {
    public NoneAuthHandler(Activity activity) {
        super(activity);
    }

    @Override // com.sds.android.ttpod.share.p137b.AuthHandler
    /* renamed from: a */
    public String buildText3() {
        return null;
    }

    @Override // com.sds.android.ttpod.share.p137b.AuthHandler
    /* renamed from: c */
    public void showToastMessage(AuthCallback authCallback) {
        handleAuthCallback(authCallback, "ssoAuth() not support");
    }

    @Override // com.sds.android.ttpod.share.p137b.AuthHandler
    /* renamed from: a */
    public void updateContent(int i, int i2, Intent intent) {
    }
}
