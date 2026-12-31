package com.sds.android.ttpod.cmmusic.p079c;

import com.sds.android.ttpod.cmmusic.p081e.BaseDeviceGetInfo;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.cmmusic.c.c */
/* loaded from: classes.dex */
public class CaiLingFuctionOpenAndCancel {
    /* renamed from: a */
    public static BaseDeviceGetInfo getBaseDeviceGetInfo3() {
        try {
            return getBaseDeviceGetInfo2(BaseNameValue.buildText("http://open.ttpod.com/api/cl/query", BaseNameValue.getNameValuePairList3(), "/1.0/crbt/open"));
        } catch (Exception e) {
            e.printStackTrace();
            return new BaseDeviceGetInfo();
        }
    }

    /* renamed from: b */
    public static BaseDeviceGetInfo getBaseDeviceGetInfo() {
        try {
            return getBaseDeviceGetInfo2(BaseNameValue.buildText("http://open.ttpod.com/api/cl/query", BaseNameValue.getNameValuePairList3(), "/1.0/crbt/open/check"));
        } catch (Exception e) {
            e.printStackTrace();
            return new BaseDeviceGetInfo();
        }
    }

    /* renamed from: a */
    private static BaseDeviceGetInfo getBaseDeviceGetInfo2(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new BaseDeviceGetInfo(jSONObject.getString("resCode"), jSONObject.getString("resMsg"), "5");
        } catch (Exception e) {
            e.printStackTrace();
            return new BaseDeviceGetInfo();
        }
    }
}
