package com.sds.android.ttpod.cmmusic.p079c;

import com.sds.android.ttpod.cmmusic.p081e.BaseDeviceGetInfo;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.cmmusic.c.f */
/* loaded from: classes.dex */
public class ListenOrderInfo {
    /* renamed from: a */
    public static BaseDeviceGetInfo getBaseDeviceGetInfo(String str, String str2, String str3) {
        try {
            List<NameValuePair> getNameValuePairList3 = BaseNameValue.getNameValuePairList3();
            getNameValuePairList3.add(new BasicNameValuePair("musicId", str));
            JSONObject jSONObject = new JSONObject(BaseNameValue.buildText("http://open.ttpod.com/api/cl/query", getNameValuePairList3, "/1.0/crbt/prelisten"));
            String string = jSONObject.getString("resCode");
            String string2 = jSONObject.getString("resMsg");
            String string3 = jSONObject.getString("price");
            String string4 = jSONObject.getString("invalidDate");
            BaseDeviceGetInfo baseDeviceGetInfo = new BaseDeviceGetInfo();
            baseDeviceGetInfo.setText8(string);
            baseDeviceGetInfo.setText9(string2);
            baseDeviceGetInfo.setText14(str2);
            baseDeviceGetInfo.setText15(str3);
            baseDeviceGetInfo.setText10(str);
            baseDeviceGetInfo.setText13(string3);
            baseDeviceGetInfo.setText12(string4);
            return baseDeviceGetInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static BaseDeviceGetInfo getBaseDeviceGetInfo2(BaseDeviceGetInfo baseDeviceGetInfo) {
        try {
            List<NameValuePair> getNameValuePairList3 = BaseNameValue.getNameValuePairList3();
            getNameValuePairList3.add(new BasicNameValuePair("musicId", baseDeviceGetInfo.getText10()));
            JSONObject jSONObject = new JSONObject(BaseNameValue.buildText("http://open.ttpod.com/api/cl/query", getNameValuePairList3, "/1.0/crbt/order"));
            String string = jSONObject.getString("resCode");
            String string2 = jSONObject.getString("resMsg");
            BaseDeviceGetInfo baseDeviceGetInfo2 = new BaseDeviceGetInfo();
            baseDeviceGetInfo2.setText8(string);
            baseDeviceGetInfo2.setText9(string2);
            return baseDeviceGetInfo2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
