package com.sds.android.ttpod.share.p136a;

import android.app.Activity;
import android.graphics.Bitmap;
import com.sds.android.sdk.lib.util.BitmapUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.share.ShareInfo;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;

import com.tencent.mm.opensdk.openapi.WXAPIFactory;


import java.io.ByteArrayOutputStream;

/* renamed from: com.sds.android.ttpod.share.a.j */
/* loaded from: classes.dex */
public class WeChatApi extends BaseApi {

    /* renamed from: c */
    private IWXAPI iwxapi;

    /* renamed from: d */
    private ShareInfo shareInfo2;

    /* renamed from: e */
    private Activity activity3;

    /* renamed from: b */
    private BitmapUtils bitmapUtils = new BitmapUtils();

    /* renamed from: a */
    protected boolean isEnabled = false;

    public WeChatApi(String str, Activity activity) {
        this.activity3 = activity;
        setTimeMs(Long.MAX_VALUE);
        this.iwxapi = WXAPIFactory.createWXAPI(activity.getApplicationContext(), str, true);
        this.iwxapi.registerApp(str);
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    public ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        this.shareInfo2 = shareInfo;
        return null;
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: a */
    protected void showToastMessage(ApiCallback apiCallback, ShareResult shareResult) {
        String getText7 = this.shareInfo2.getText7();
        String getText6 = this.shareInfo2.getText6();
        String getText4 = this.shareInfo2.getText4();
        String getText2 = this.shareInfo2.getText2();
        String getText5 = this.shareInfo2.getText5();
        String getText3 = this.shareInfo2.getText3();
        if (this.shareInfo2.isEnabled3()) {
            checkCondition2(getText3, getText4, getText2, this.shareInfo2.getText9());
        } else {
            updateContent(getText7, getText6, getText4, getText5, getText2);
        }
    }

    /* renamed from: f */
    public boolean checkCondition5() {
        return true;
    }

    /* renamed from: g */
    public boolean checkCondition() {
        return this.iwxapi.isWXAppInstalled();
    }

    /* renamed from: h */
    public IWXAPI getIwxapi() {
        return this.iwxapi;
    }

    /* renamed from: a */
    private boolean checkCondition2(String str, String str2, String str3, String str4) {
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = str4;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        checkCondition3(wXMediaMessage, str3);
        wXMediaMessage.title = str2;
        wXMediaMessage.description = str;
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = String.valueOf(System.currentTimeMillis());
        req.message = wXMediaMessage;
        req.scene = this.isEnabled ? 1 : 0;
        return this.iwxapi.sendReq(req);
    }

    /* renamed from: a */
    private void updateContent(String str, String str2, String str3, String str4, String str5) {
        WXMusicObject wXMusicObject = new WXMusicObject();
        wXMusicObject.musicUrl = str;
        wXMusicObject.musicDataUrl = str2;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXMusicObject;
        wXMediaMessage.title = str3;
        wXMediaMessage.description = str4;
        checkCondition3(wXMediaMessage, str5);
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = String.valueOf(System.currentTimeMillis());
        req.scene = 1;
        req.message = wXMediaMessage;
        req.scene = this.isEnabled ? 1 : 0;
        this.iwxapi.sendReq(req);
    }

    /* renamed from: a */
    private boolean checkCondition3(WXMediaMessage wXMediaMessage, String str) {
        if (FileUtils.exists(str)) {
            wXMediaMessage.thumbData = getByteArray(this.bitmapUtils.decodeBitmap(str, 60, 100), true);
        } else {
            wXMediaMessage.thumbData = getByteArray(this.bitmapUtils.decodeResource(this.activity3.getResources(), R.drawable.share_ttpod), true);
        }
        return true;
    }

    /* renamed from: a */
    private static byte[] getByteArray(Bitmap bitmap, boolean z) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        if (z) {
            bitmap.recycle();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e) {
            e.printStackTrace();
            return byteArray;
        }
    }
}
