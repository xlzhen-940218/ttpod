package com.sds.android.ttpod.activities.ktv;

import android.content.Context;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;


import com.sds.android.sdk.lib.request.PostContentRequest;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.WaitingDialog;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.utils.MD5Tools;


import java.io.File;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.activities.ktv.f */
/* loaded from: classes.dex */
public class KtvSongControl {

    /* renamed from: g */
    private static KtvSongControl ktvSongControl;

    /* renamed from: a */
    private WaitingDialog waitingDialog;

    /* renamed from: b */
    private String text;

    /* renamed from: c */
    private String text2;

    /* renamed from: d */
    private String text3;

    /* renamed from: e */
    private long timeMs;

    /* renamed from: f */
    private KtvConnectCallback ktvConnectCallback;

    /* renamed from: a */
    public static KtvSongControl getKtvSongControl() {
        if (ktvSongControl == null) {
            ktvSongControl = new KtvSongControl();
        }
        return ktvSongControl;
    }

    /* renamed from: a */
    public void setKtvConnectCallback(KtvConnectCallback ktvConnectCallback) {
        this.ktvConnectCallback = ktvConnectCallback;
    }

    /* renamed from: a */
    public void savePreferenceValue4(Context context, String str) {
        handleContext(context, "正在连接ktv,请等待...");
        KtvApi.getRequest2(str).executeAsync(new RequestCallback<KtvResult>() { // from class: com.sds.android.ttpod.activities.ktv.f.1
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(KtvResult ktvResult) {
                KtvSongControl.this.text2 = ktvResult.getText2();
                KtvSongControl.this.text = ktvResult.getText3();
                LogUtils.debug("KtvSongControl", "mRoomInfo: " + KtvSongControl.this.text2 + " mUrlDomain:" + KtvSongControl.this.text);
                Preferences.setKtvRoomInfo(KtvSongControl.this.text2);
                Preferences.setKtvUrlDomain(KtvSongControl.this.text);
                KtvSongControl.this.savePreferenceValue();
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(KtvResult ktvResult) {
                KtvSongControl.this.performAction();
                if (ktvResult.getCode() == 5) {
                    PopupsUtils.showPopup2("请到服务中心，开台吧！");
                } else {
                    PopupsUtils.showPopup2(ktvResult.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void savePreferenceValue() {
        int computeValue = computeValue();
        this.timeMs = loadPreferenceValue3();
        HashMap hashMap = new HashMap();
        hashMap.put("appid", "D6A10423AD08459E8E384604C56E6836");
        hashMap.put("userid", Long.valueOf(this.timeMs));
        hashMap.put("username", loadPreferenceValue2());
        hashMap.put("userpic", loadPreferenceValue());
        hashMap.put("bindType", 2);
        hashMap.put("roominfo", this.text2);
        hashMap.put("time", Integer.valueOf(computeValue));
        hashMap.put("sign", buildText(this.text2, null, computeValue));
        KtvApi.getRequest(this.text + "/room", hashMap).executeAsync(new RequestCallback<KtvResult>() { // from class: com.sds.android.ttpod.activities.ktv.f.2
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(KtvResult ktvResult) {
                KtvSongControl.this.text3 = ktvResult.getTextValue();
                LogUtils.debug("KtvSongControl", "mCheckCode: " + KtvSongControl.this.text3);
                Preferences.setKtvCheckCode(KtvSongControl.this.text3);
                Preferences.setKtvUserId(KtvSongControl.this.timeMs);
                if (KtvSongControl.this.ktvConnectCallback != null) {
                    KtvSongControl.this.ktvConnectCallback.success();
                }
                KtvSongControl.this.performAction();
                PopupsUtils.showPopup2("连接KTV成功，可以点歌啦！");
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(KtvResult ktvResult) {
                KtvSongControl.this.performAction();
                LogUtils.debug("KtvSongControl", "bindKtvRoom fail: " + ktvResult.getCode());
                KtvSongControl.this.savePreferenceValue2();
                if (KtvSongControl.this.ktvConnectCallback != null) {
                    KtvSongControl.this.ktvConnectCallback.fail();
                }
                PopupsUtils.showPopup2(ktvResult.getMessage());
            }
        });
    }

    /* renamed from: a */
    public void savePreferenceValue3(Context context, final List<KtvSongInfo> list) {
        if (list != null) {
            if (loadPreferenceValue4()) {
                //StatisticUtils.m4917a(169, (int) 65537, 1L);
                handleContext(context, "正在点歌,请等待...");
                String str = this.text + "/song/vod";
                int computeValue = computeValue();
                this.timeMs = this.timeMs <= 0 ? Preferences.getKtvUserId() : this.timeMs;
                getPostContentRequest(str, "D6A10423AD08459E8E384604C56E6836", this.text2, JSONUtils.toJson(list), String.valueOf(this.timeMs), computeValue, buildText(this.text2, this.text3, computeValue)).executeAsync(new RequestCallback<KtvSongListResult>() { // from class: com.sds.android.ttpod.activities.ktv.f.3
                    @Override // com.sds.android.sdk.lib.request.RequestCallback
                    /* renamed from: a */
                    public void onRequestSuccess(KtvSongListResult ktvSongListResult) {
                        StringBuffer stringBuffer;
                        KtvSongControl.this.performAction();
                        //StatisticUtils.m4909a("ktv", "click", "play-song", 1L);
                        //StatisticUtils.m4917a(170, (int) 65537, 1L);
                        if (list.size() == 1 && list.size() == ktvSongListResult.getKtvSongInfoList().size()) {
                            stringBuffer = new StringBuffer("歌曲不能匹配");
                        } else {
                            stringBuffer = new StringBuffer("点歌成功");
                            if (ktvSongListResult.getKtvSongInfoList().size() > 0) {
                                stringBuffer.append(",有" + ktvSongListResult.getKtvSongInfoList().size() + "首歌曲不能匹配!");
                            }
                        }
                        PopupsUtils.showPopup2(stringBuffer.toString());
                    }

                    @Override // com.sds.android.sdk.lib.request.RequestCallback
                    /* renamed from: b */
                    public void onRequestFailure(KtvSongListResult ktvSongListResult) {
                        KtvSongControl.this.performAction();
                        //StatisticUtils.m4909a("ktv", "click", "play-song", -1L);
                        if (ktvSongListResult.getCode() == 6 || ktvSongListResult.getCode() == 3) {
                            KtvSongControl.this.savePreferenceValue2();
                            if (KtvSongControl.this.ktvConnectCallback != null) {
                                KtvSongControl.this.ktvConnectCallback.fail();
                            }
                            PopupsUtils.showPopup2("请重新连接KTV!");
                            return;
                        }
                        PopupsUtils.showPopup2(ktvSongListResult.getMessage());
                    }
                });
                return;
            }
            handleContext2(context);
        }
    }

    /* renamed from: b */
    public void savePreferenceValue2() {
        Preferences.setKtvCheckCode((String) null);
        Preferences.setKtvRoomInfo((String) null);
    }

    /* renamed from: c */
    public boolean loadPreferenceValue4() {
        this.text = Preferences.getKtvUrlDomain();
        this.text2 = Preferences.getKtvRoomInfo();
        this.text3 = Preferences.getKtvCheckCode();
        return (StringUtils.isEmpty(this.text) || StringUtils.isEmpty(this.text2) || StringUtils.isEmpty(this.text3)) ? false : true;
    }

    /* renamed from: e */
    private long loadPreferenceValue3() {
        long currentTimeMillis = System.currentTimeMillis();
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            return getUserInfo.getUserId();
        }
        return currentTimeMillis;
    }

    /* renamed from: f */
    private String loadPreferenceValue2() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo == null) {
            return "ttpod_ktv";
        }
        return getUserInfo.getUserName();
    }

    /* renamed from: g */
    private String loadPreferenceValue() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        return getUserInfo != null ? getUserInfo.getAvatarUrl() : "";
    }

    /* renamed from: h */
    private int computeValue() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    /* renamed from: a */
    private String buildText(String str, String str2, int i) {
        if (i <= 0) {
            i = computeValue();
        }
        StringBuffer stringBuffer = new StringBuffer("32433A3F98F34716A5D663B4D5AFF7D5");
        if (!StringUtils.isEmpty(str2)) {
            stringBuffer.append(str2);
        }
        stringBuffer.append(str);
        stringBuffer.append(i);
        LogUtils.debug("KtvSongControl", "sing:" + stringBuffer.toString());
        return MD5Tools.toMD5(stringBuffer.toString()).toLowerCase();
    }

    /* renamed from: b */
    private void handleContext(Context context, String str) {
        try {
            if (this.waitingDialog == null) {
                this.waitingDialog = new WaitingDialog(context);
                if (!StringUtils.isEmpty(str)) {
                    this.waitingDialog.setText((CharSequence) str);
                }
            }
            if (!this.waitingDialog.isShowing()) {
                this.waitingDialog.show();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void performAction() {
        if (this.waitingDialog != null && this.waitingDialog.isShowing()) {
            this.waitingDialog.dismiss();
            this.waitingDialog = null;
        }
    }

    /* renamed from: a */
    public static PostContentRequest<KtvSongListResult> getPostContentRequest(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", str2);
            jSONObject.put("roominfo", str3);
            jSONObject.put("musicinfo", new JSONArray(str4));
            jSONObject.put("userid", str5);
            jSONObject.put("sign", str6);
            jSONObject.put("time", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        PostContentRequest<KtvSongListResult> postContentRequest = new PostContentRequest<>(KtvSongListResult.class, str, jSONObject.toString());
        postContentRequest.putHeader("Content-Type", "application/json");
        postContentRequest.putHeader("Accept-Gzip", "not-gzip");
        return postContentRequest;
    }

    /* renamed from: a */
    public static void handleContext2(Context context) {
        if (!checkCondition(context)) {
            if (context instanceof KtvActivity) {
                ((KtvActivity) context).showDownloadDialog();
                return;
            }
            return;
        }
        //StatisticUtils.m4910a("ktv", "click", "camera");
        FragmentLoaderActivity.startFragmentLoaderActivity(context, 8);
    }

    /* renamed from: b */
    public static boolean checkCondition(Context context) {
        return new File(context.getFilesDir(), "apk/Ktv.apk").exists();
    }
}
