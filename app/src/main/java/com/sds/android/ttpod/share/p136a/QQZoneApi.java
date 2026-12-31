package com.sds.android.ttpod.share.p136a;

import android.app.Activity;
import android.os.Bundle;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.ShareType;
import com.sds.android.ttpod.share.p137b.BaseIUiListener;
import com.sds.android.ttpod.share.p139d.ShareContentUtil;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.share.a.g */
/* loaded from: classes.dex */
public class QQZoneApi extends BaseApi {

    /* renamed from: a */
    private String text4;

    /* renamed from: b */
    private int stateValue3;

    /* renamed from: c */
    private Activity activity2;

    /* renamed from: d */
    private Tencent tencent2;

    public QQZoneApi(Activity activity, String str) {
        super(str);
        this.activity2 = activity;
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: a */
    public void handleShareInfo(ShareInfo shareInfo, final ApiCallback apiCallback) {
        final ShareResult shareResult = new ShareResult();
        this.tencent2 = Tencent.createInstance("100240447", this.activity2);
        final Bundle getBundle = getBundle(shareInfo);
        new Thread(new Runnable() { // from class: com.sds.android.ttpod.share.a.g.1
            @Override // java.lang.Runnable
            public void run() {
                QQZoneApi.this.tencent2.shareToQzone(QQZoneApi.this.activity2, getBundle, new BaseIUiListener() { // from class: com.sds.android.ttpod.share.a.g.1.1
                    @Override // com.sds.android.ttpod.share.p137b.BaseIUiListener
                    /* renamed from: a */
                    public void complete(JSONObject jSONObject) {
                        QQZoneApi.this.stateValue3 = jSONObject.optInt("ret");
                        if (QQZoneApi.this.stateValue3 == 0) {
                            shareResult.setStateValue(1);
                            shareResult.setTextValue(jSONObject.toString());
                        } else {
                            shareResult.setTextValue(jSONObject.toString());
                        }
                        QQZoneApi.this.showToastMessage(apiCallback, shareResult);
                    }

                    @Override // com.sds.android.ttpod.share.p137b.BaseIUiListener, com.tencent.tauth.IUiListener
                    public void onError(UiError uiError) {
                        shareResult.setTextValue(uiError.errorMessage);
                        QQZoneApi.this.showToastMessage(apiCallback, shareResult);
                    }

                    @Override // com.sds.android.ttpod.share.p137b.BaseIUiListener, com.tencent.tauth.IUiListener
                    public void onCancel() {
                    }

                    @Override
                    public void onWarning(int i) {

                    }
                });
            }
        }).start();
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: a */
    protected void showToastMessage(final ApiCallback apiCallback, final ShareResult shareResult) {
        this.activity2.runOnUiThread(new Runnable() { // from class: com.sds.android.ttpod.share.a.g.2
            @Override // java.lang.Runnable
            public void run() {
                if (apiCallback != null && shareResult != null) {
                    apiCallback.handleShareResult(shareResult);
                }
            }
        });
    }

    /* renamed from: b */
    public void setText4(String str) {
        this.text4 = str;
    }

    /* renamed from: a */
    private Bundle getBundle(ShareInfo shareInfo) {
        Bundle bundle = new Bundle();
        if (shareInfo.isEnabled3()) {
            bundle.putString("targetUrl", shareInfo.getText9());
        } else {
            shareInfo.setText3(ShareContentUtil.buildText3("", this.activity2.getString(R.string.share_text_tail_info), shareInfo, ShareType.QZONE));
            shareInfo.setText4(ShareContentUtil.buildText5(shareInfo));
            bundle.putString("targetUrl", shareInfo.getText7());
        }
        bundle.putInt("req_type", 1);
        bundle.putString("title", shareInfo.getText4());
        bundle.putString("summary", shareInfo.getText3());
        bundle.putString("site", "天天动听");
        if (!StringUtils.isEmpty(shareInfo.buildText())) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(shareInfo.buildText());
            bundle.putStringArrayList("imageUrl", arrayList);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: a */
    public void handleBundle(Bundle bundle) {
        super.handleBundle(bundle);
        setText4(bundle.getString("openid"));
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: d */
    public String buildText3() {
        return "TENTCANT_TTPOD_TOKEN";
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: e */
    public boolean checkCondition6() {
        if (this.stateValue3 < 100013 || this.stateValue3 > 100016) {
            return super.checkCondition6();
        }
        return true;
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    protected ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        return null;
    }
}
