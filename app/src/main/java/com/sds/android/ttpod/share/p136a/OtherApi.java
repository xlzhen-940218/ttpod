package com.sds.android.ttpod.share.p136a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.share.ShareInfo;

import java.io.File;

/* renamed from: com.sds.android.ttpod.share.a.d */
/* loaded from: classes.dex */
public class OtherApi extends BaseApi {

    /* renamed from: a */
    private Context context;

    public OtherApi(Context context) {
        this.context = context;
        setTimeMs(Long.MAX_VALUE);
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    public ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        handleContext(this.context, "image/*", shareInfo.getText3(), shareInfo.getText2(), shareInfo.isEnabledState() ? this.context.getString(R.string.forward_to) : this.context.getString(R.string.share_to));
        return null;
    }

    /* renamed from: a */
    public void handleContext(Context context, String str, String str2, String str3, String str4) {
        Intent type = new Intent("android.intent.action.SEND").setType(str);
        String string = this.context.getString(R.string.share);
        if (!StringUtils.isEmpty(str3)) {
            type.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
        }
        type.putExtra("sms_body", str2);
        type.putExtra("android.intent.extra.SUBJECT", string);
        type.putExtra("android.intent.extra.TEXT", str2);
        type.setFlags(805306368);
        ((Activity) context).startActivityForResult(Intent.createChooser(type, str4), 1);
    }
}
