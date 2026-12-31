package com.sds.android.ttpod.share.p136a;

import android.text.TextUtils;

import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.SinaWeiboFriendShipShowData;
import com.sds.android.ttpod.share.p139d.ShareHttpUtil;


import java.util.ArrayList;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.share.a.i */
/* loaded from: classes.dex */
public class SinaWeiboApi extends BaseApi {

    /* renamed from: a */
    private String text5;

    public SinaWeiboApi(String str) {
        super(str);
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    public ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        String buildText2;
        List<NameValuePair> getNameValuePairList2 = getNameValuePairList2(shareInfo);
        if (StringUtils.isEmpty(shareInfo.getText2())) {
            buildText2 = ShareHttpUtil.buildText3("https://upload.api.weibo.com/2/statuses/update.json", getNameValuePairList2);
        } else {
            buildText2 = ShareHttpUtil.buildText2("https://upload.api.weibo.com/2/statuses/upload.json", getNameValuePairList2, (NameValuePair[]) getNameValuePairList(shareInfo).toArray(new NameValuePair[0]));
        }
        ShareResult shareResult = new ShareResult();
        if (StringUtils.isEmpty(buildText2)) {
            shareResult.setTextValue("result is empty");
        } else {
            try {
                this.text5 = new JSONObject(buildText2).optString("error_code");
                if (!TextUtils.isEmpty(this.text5)) {
                    shareResult.setTextValue(buildText2);
                } else {
                    shareResult.setStateValue(1);
                    shareResult.setTextValue(buildText2);
                }
            } catch (JSONException e) {
                shareResult.setTextValue(e.getMessage());
            }
        }
        return shareResult;
    }

    /* renamed from: a */
    private List<NameValuePair> getNameValuePairList2(ShareInfo shareInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("status", shareInfo.getText3()));
        arrayList.add(new BasicNameValuePair("access_token", getText2()));
        return arrayList;
    }

    /* renamed from: b */
    private List<NameValuePair> getNameValuePairList(ShareInfo shareInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair(User.KEY_AVATAR, shareInfo.getText2()));
        return arrayList;
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: d */
    public String buildText3() {
        return "SINA_TTPOD_TOKEN";
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: e */
    public boolean checkCondition6() {
        if (!StringUtils.isEmpty(this.text5)) {
            try {
                int parseInt = Integer.parseInt(this.text5);
                if (parseInt >= 21314 && parseInt <= 21327) {
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: f */
    public void performAction() {
        TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask(null) { // from class: com.sds.android.ttpod.share.a.i.1
            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: a */
            protected Object inBackground(Object obj) {
                SinaWeiboFriendShipShowData sinaWeiboFriendShipShowData = (SinaWeiboFriendShipShowData) JSONUtils.fromJson(SinaWeiboApi.this.buildText(0L, null, 1766187712L, "天天动听"),  SinaWeiboFriendShipShowData.class);
                if (sinaWeiboFriendShipShowData == null || sinaWeiboFriendShipShowData.getItemHolder().isEnabledState()) {
                    return null;
                }
                return SinaWeiboApi.this.buildText2(1766187712L, "天天动听");
            }

            @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
            /* renamed from: b */
            protected void postExecute(Object obj) {
            }
        });
    }

    /* renamed from: a */
    public String buildText2(long j, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("source", getTextValue()));
        arrayList.add(new BasicNameValuePair("access_token", getText2()));
        if (j != 0) {
            arrayList.add(new BasicNameValuePair("uid", String.valueOf(j)));
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new BasicNameValuePair("screen_name", str));
        }
        return ShareHttpUtil.buildText3("https://api.weibo.com/2/friendships/create.json", arrayList);
    }

    /* renamed from: a */
    public String buildText(long j, String str, long j2, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("source", getTextValue()));
        arrayList.add(new BasicNameValuePair("access_token", getText2()));
        if (j != 0) {
            arrayList.add(new BasicNameValuePair("source_id", String.valueOf(j)));
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new BasicNameValuePair("source_screen_name", str));
        }
        if (j2 != 0) {
            arrayList.add(new BasicNameValuePair("target_id", String.valueOf(j2)));
        }
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(new BasicNameValuePair("target_screen_name", str2));
        }
        return ShareHttpUtil.buildText("https://api.weibo.com/2/friendships/show.json", arrayList);
    }
}
