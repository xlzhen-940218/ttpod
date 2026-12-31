package com.sds.android.ttpod.share.p137b;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.sds.android.ttpod.share.p138c.AuthDialog;

/* renamed from: com.sds.android.ttpod.share.b.b */
/* loaded from: classes.dex */
public abstract class AuthHandler {

    /* renamed from: a */
    protected Activity activity;

    /* renamed from: a */
    public abstract String buildText3();

    /* renamed from: a */
    public abstract void updateContent(int i, int i2, Intent intent);

    /* renamed from: c */
    public abstract void showToastMessage(AuthCallback authCallback);

    public AuthHandler(Activity activity) {
        this.activity = activity;
    }

    /* renamed from: a */
    public final void handleAuthCallback3(final AuthCallback authCallback) {
        showToastMessage(new AuthCallback() { // from class: com.sds.android.ttpod.share.b.b.1
            @Override // com.sds.android.ttpod.share.p137b.AuthCallback
            /* renamed from: a */
            public void onSuccess(Bundle bundle) {
                AuthHandler.this.handleAuthCallback2(authCallback, bundle);
            }

            @Override // com.sds.android.ttpod.share.p137b.AuthCallback
            /* renamed from: a */
            public void onError(String errorMessage) {
                AuthHandler.this.showPopup(authCallback);
            }
        });
    }

    /* renamed from: b */
    public void showPopup(AuthCallback authCallback) {
        if (!this.activity.isFinishing()) {
            new AuthDialog(this.activity, buildText3(), authCallback).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleAuthCallback(AuthCallback authCallback, String str) {
        if (authCallback != null) {
            authCallback.onError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleAuthCallback2(AuthCallback authCallback, Bundle bundle) {
        if (authCallback != null) {
            authCallback.onSuccess(bundle);
        }
    }
}
