package com.sds.android.ttpod.activities.musiccircle.p068a;

import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.RequestCallback;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.a.b */
/* loaded from: classes.dex */
public abstract class Checker implements RequestCallback {

    /* renamed from: a */
    private ActionCallback actionCallback;

    /* renamed from: b */
    private boolean isEnabled = false;

    /* renamed from: c */
    private BaseResult baseResult;

    /* compiled from: Checker.java */
    /* renamed from: com.sds.android.ttpod.activities.musiccircle.a.b$a */
    /* loaded from: classes.dex */
    protected interface ActionCallback {
        /* renamed from: a */
        void handleChecker2(Checker checker, boolean z, BaseResult baseResult);
    }

    /* renamed from: a */
    protected abstract boolean checkCondition(BaseResult baseResult);

    /* renamed from: e */
    protected abstract void savePreferenceValue();

    /* JADX INFO: Access modifiers changed from: protected */
    public Checker(ActionCallback interfaceC0796a) {
        this.actionCallback = interfaceC0796a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean isEnabledState() {
        return this.isEnabled;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public BaseResult getBaseResult() {
        return this.baseResult;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void performAction7() {
        this.isEnabled = false;
        this.baseResult = null;
    }

    @Override // com.sds.android.sdk.lib.request.RequestCallback
    public void onRequestSuccess(BaseResult baseResult) {
        this.baseResult = baseResult;
        this.isEnabled = checkCondition(baseResult);
        this.actionCallback.handleChecker2(this, this.isEnabled, baseResult);
    }

    @Override // com.sds.android.sdk.lib.request.RequestCallback
    public void onRequestFailure(BaseResult baseResult) {
        this.baseResult = baseResult;
        this.isEnabled = false;
        this.actionCallback.handleChecker2(this, this.isEnabled, baseResult);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void performAction6() {
        if (this.isEnabled) {
            this.actionCallback.handleChecker2(this, this.isEnabled, this.baseResult);
        } else {
            savePreferenceValue();
        }
    }
}
