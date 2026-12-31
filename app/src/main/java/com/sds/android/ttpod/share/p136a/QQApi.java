package com.sds.android.ttpod.share.p136a;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.p137b.BaseIUiListener;
import com.sds.android.ttpod.share.p139d.ShareContentUtil;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.share.a.e */
/* loaded from: classes.dex */
public class QQApi extends BaseApi {

    /* renamed from: a */
    private Tencent tencent;

    /* renamed from: b */
    private Activity activity;

    /* renamed from: c */
    private ShareInfo shareInfo;

    /* renamed from: d */
    private int stateValue;

    public QQApi(String str, Activity activity) {
        super(str);
        this.stateValue = 0;
        this.activity = activity;
        try {
            this.tencent = Tencent.createInstance("100240447", this.activity.getApplicationContext());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    public ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        this.shareInfo = shareInfo;
        return null;
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: a */
    protected void showToastMessage(final ApiCallback apiCallback, ShareResult shareResult) {
        if (this.tencent == null) {
            Toast.makeText(this.activity, "当前系统不支持QQ分享", Toast.LENGTH_SHORT).show();
        } else {
            this.tencent.shareToQQ(this.activity, getBundle2(this.shareInfo), new BaseIUiListener() { // from class: com.sds.android.ttpod.share.a.e.1
                @Override // com.sds.android.ttpod.share.p137b.BaseIUiListener
                /* renamed from: a */
                public void complete(JSONObject jSONObject) {
                    QQApi.this.handleApiCallback(apiCallback, new ShareResult(1, jSONObject.toString()));
                }

                @Override // com.sds.android.ttpod.share.p137b.BaseIUiListener, com.tencent.tauth.IUiListener
                public void onError(UiError uiError) {
                    QQApi.this.handleApiCallback(apiCallback, new ShareResult(0, uiError.errorMessage));
                }

                @Override // com.sds.android.ttpod.share.p137b.BaseIUiListener, com.tencent.tauth.IUiListener
                public void onCancel() {
                }

                @Override
                public void onWarning(int i) {

                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void handleApiCallback(final ApiCallback apiCallback, final ShareResult shareResult) {
        if (apiCallback != null) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.sds.android.ttpod.share.a.e.2
                @Override // java.lang.Runnable
                public void run() {
                    apiCallback.handleShareResult(shareResult);
                }
            });
        }
    }

    /* renamed from: a */
    private Bundle getBundle2(ShareInfo shareInfo) {
        Bundle bundle = new Bundle();
        String string = this.activity.getString(R.string.ttpod);
        bundle.putString("title", shareInfo.getText4());
        bundle.putString("imageUrl", shareInfo.buildText());
        bundle.putString("site", string);
        if (shareInfo.isEnabled3()) {
            bundle.putInt("req_type", 1);
            bundle.putString("summary", shareInfo.getText3());
            bundle.putString("targetUrl", shareInfo.getText9());
        } else {
            String getText5 = shareInfo.getText5();
            if (!ShareContentUtil.checkCondition(getText5)) {
                getText5 = "未知";
            }
            bundle.putInt("req_type", 2);
            bundle.putString("summary", getText5);
            bundle.putString("targetUrl", shareInfo.getText7());
            bundle.putString("audio_url", shareInfo.getText6());
            bundle.putInt("cflag", this.stateValue);
            bundle.putString("appName", string);
        }
        return bundle;
    }
}
