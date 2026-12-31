package com.sds.android.cloudapi.ttpod.result;


import com.google.gson.annotations.SerializedName;
import com.sds.android.sdk.lib.request.Extra;
import com.sds.android.sdk.lib.request.ExtraDataListResult;
import com.sds.android.sdk.lib.util.StringUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class AppVersionResult extends ExtraDataListResult<AppVersionResult.UpdateData> {

    /* loaded from: classes.dex */
    public static class UpdateData {
        @SerializedName(value = "update_url")
        private String mUrl = "";
        @SerializedName(value = "update_info")
        private String mDescription = "";
    }

    public UpdateData getUpdateData() {
        ArrayList<UpdateData> dataList = getDataList();
        if (dataList.size() == 1) {
            return dataList.get(0);
        }
        return null;
    }

    public boolean isUpdateMandatory() {
        return (getExtra() == null || StringUtils.isEmpty(getExtra().getIsUpdate()) || Integer.parseInt(getExtra().getIsUpdate()) == 0) ? false : true;
    }

    public String getLatestVersion() {
        Object getVersion;
        Extra extra = getExtra();
        return (extra == null || (getVersion = extra.getVersion()) == null || !(getVersion instanceof String)) ? "" : (String) getVersion;
    }

    public String getUpdateUrl() {
        ArrayList<UpdateData> dataList = getDataList();
        return dataList.size() == 1 ? dataList.get(0).mUrl : "";
    }

    public String getUpdateDescription() {
        ArrayList<UpdateData> dataList = getDataList();
        return dataList.size() == 1 ? dataList.get(0).mDescription : "";
    }
}
