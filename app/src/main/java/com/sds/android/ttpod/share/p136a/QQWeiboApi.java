package com.sds.android.ttpod.share.p136a;

import android.os.Bundle;
import com.sds.android.cloudapi.ttpod.data.FeedbackItem;
import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.p139d.ShareHttpUtil;

import java.util.ArrayList;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.share.a.f */
/* loaded from: classes.dex */
public class QQWeiboApi extends BaseApi {

    /* renamed from: a */
    private String text3;

    /* renamed from: b */
    private int stateValue2;

    public QQWeiboApi(String str) {
        super(str);
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    public ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        String buildText2;
        List<NameValuePair> getNameValuePairList4 = getNameValuePairList4(shareInfo);
        if (StringUtils.isEmpty(shareInfo.getText2())) {
            buildText2 = ShareHttpUtil.buildText3("https://open.t.qq.com/api/t/add_pic", getNameValuePairList4);
        } else {
            buildText2 = ShareHttpUtil.buildText2("https://open.t.qq.com/api/t/add_pic", getNameValuePairList4, (NameValuePair[]) getNameValuePairList3(shareInfo).toArray(new NameValuePair[0]));
        }
        ShareResult shareResult = new ShareResult();
        if (StringUtils.isEmpty(buildText2)) {
            shareResult.setTextValue("result is empty");
        } else {
            try {
                this.stateValue2 = new JSONObject(buildText2).optInt("ret");
                if (this.stateValue2 == 0) {
                    shareResult.setStateValue(1);
                    shareResult.setTextValue(buildText2);
                } else {
                    shareResult.setTextValue(buildText2);
                }
            } catch (JSONException e) {
                shareResult.setTextValue(e.getMessage());
            }
        }
        return shareResult;
    }

    /* renamed from: a */
    private List<NameValuePair> getNameValuePairList4(ShareInfo shareInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("oauth_version", "2.a"));
        arrayList.add(new BasicNameValuePair("scope", "all"));
        arrayList.add(new BasicNameValuePair("access_token", getText2()));
        arrayList.add(new BasicNameValuePair("oauth_consumer_key", getTextValue()));
        arrayList.add(new BasicNameValuePair("openid", getText3()));
        arrayList.add(new BasicNameValuePair("format", "json"));
        arrayList.add(new BasicNameValuePair("syncflag", "0"));
        arrayList.add(new BasicNameValuePair("content", shareInfo.getText3()));
        arrayList.add(new BasicNameValuePair("compatibleflag", "0"));
        return arrayList;
    }

    /* renamed from: b */
    private List<NameValuePair> getNameValuePairList3(ShareInfo shareInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair(User.KEY_AVATAR, shareInfo.getText2()));
        return arrayList;
    }

    /* renamed from: f */
    public String getText3() {
        return this.text3;
    }

    /* renamed from: b */
    public void setText3(String str) {
        this.text3 = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: a */
    public void handleBundle(Bundle bundle) {
        super.handleBundle(bundle);
        setText3(bundle.getString("openid"));
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: e */
    public boolean checkCondition6() {
        if (this.stateValue2 < 1 || this.stateValue2 > 4) {
            return super.checkCondition6();
        }
        return true;
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: d */
    public String buildText3() {
        return "TENTCANT_WEIBO_TTPOD_TOKEN";
    }
}
