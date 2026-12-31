package com.sds.android.ttpod.share.p136a;

import android.content.Context;
import android.os.Bundle;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.p139d.AccessTokenUtil;


/* renamed from: com.sds.android.ttpod.share.a.b */
/* loaded from: classes.dex */
public abstract class BaseApi {

    /* renamed from: a */
    private String text;

    /* renamed from: b */
    private String text2;

    /* renamed from: c */
    private long timeMs;

    /* renamed from: b */
    protected abstract ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback);

    public BaseApi() {
    }

    public BaseApi(String str) {
        this.text = str;
    }

    /* renamed from: a */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: b */
    public String getText2() {
        return this.text2;
    }

    /* renamed from: a */
    public void setText2(String str) {
        this.text2 = str;
    }

    /* renamed from: a */
    public void setTimeMs(long j) {
        this.timeMs = j;
    }

    /* renamed from: c */
    public boolean checkCondition4() {
        return System.currentTimeMillis() + (this.timeMs * 1000) <= System.currentTimeMillis();
    }

    /* renamed from: a */
    public void handleContext2(Context context, Bundle bundle) {
        handleBundle(bundle);
        AccessTokenUtil.savePreferenceValue2(context, buildText3(), bundle);
    }

    /* renamed from: a */
    public void handleContext3(Context context) {
        Bundle bundle = new Bundle();
        AccessTokenUtil.savePreferenceValue(context, buildText3(), bundle);
        handleBundle(bundle);
    }

    /* renamed from: d */
    public String buildText3() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleBundle(Bundle bundle) {
        String string = bundle.getString("access_token");
        String string2 = bundle.getString("expires_in");
        setText2(string);
        try {
            setTimeMs(Long.parseLong(string2));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void handleShareInfo(final ShareInfo shareInfo, final ApiCallback apiCallback) {
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask(null) { // from class: com.sds.android.ttpod.share.a.b.1
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            protected Object inBackground(Object obj) {
                return BaseApi.this.getShareResult(shareInfo, apiCallback);
            }

            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: b */
            protected void postExecute(Object obj) {
                BaseApi.this.showToastMessage(apiCallback, (ShareResult) obj);
            }
        });
    }

    /* renamed from: e */
    public boolean checkCondition6() {
        return false;
    }

    /* renamed from: a */
    protected void showToastMessage(ApiCallback apiCallback, ShareResult shareResult) {
        if (apiCallback != null && shareResult != null) {
            apiCallback.handleShareResult(shareResult);
        }
    }
}
