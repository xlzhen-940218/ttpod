package com.sds.android.ttpod.cmmusic.p079c;

import com.sds.android.ttpod.cmmusic.p081e.BaseDeviceGetInfo;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

/* renamed from: com.sds.android.ttpod.cmmusic.c.d */
/* loaded from: classes.dex */
public class GetPreListen {
    /* renamed from: a */
    public static BaseDeviceGetInfo getBaseDeviceGetInfo(String str) {
        BaseDeviceGetInfo baseDeviceGetInfo;
        try {
            List<NameValuePair> getNameValuePairList = BaseNameValue.getNameValuePairList();
            getNameValuePairList.add(new BasicNameValuePair("musicId", str));
            JSONObject jSONObject = new JSONObject(BaseNameValue.buildText("http://open.ttpod.com/api/cl/query", getNameValuePairList, "/1.0/crbt/prelisten"));
            String string = jSONObject.getString("resCode");
            if (string.equals("999011")) {
                String string2 = jSONObject.getString("resMsg");
                baseDeviceGetInfo = new BaseDeviceGetInfo();
                baseDeviceGetInfo.setText8(string);
                baseDeviceGetInfo.setText9(string2);
            } else {
                String string3 = jSONObject.getString("resMsg");
                String string4 = jSONObject.getString("streamUrl");
                baseDeviceGetInfo = new BaseDeviceGetInfo();
                baseDeviceGetInfo.setText8(string);
                baseDeviceGetInfo.setText9(string3);
                baseDeviceGetInfo.setText11(string4);
            }
            return baseDeviceGetInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return new BaseDeviceGetInfo();
        }
    }
}
