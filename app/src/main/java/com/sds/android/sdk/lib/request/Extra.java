package com.sds.android.sdk.lib.request;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Extra implements Serializable {
    @SerializedName(value = "version")
    private Object version;

    @SerializedName(value = "all_page")
    private int allPage;

    @SerializedName(value = "curr_page")
    private int currPage;

    @SerializedName(value = "size")
    private int size;

    @SerializedName(value = "is_update")
    private String isUpdate = "";

    @SerializedName(value = "all_count")
    private int allCount;

    public Extra() {
    }

    public Extra(int allPage, int allCount) {
        this.allPage = allPage;
        this.allCount = allCount;
    }

    public String getIsUpdate() {
        return this.isUpdate;
    }

    public int getAllPage() {
        return this.allPage;
    }

    public Object getVersion() {
        return this.version;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Extra extra = (Extra) obj;
        return this.allPage == extra.allPage && this.currPage == extra.currPage && this.size == extra.size;
    }

    public int hashCode() {
        return (((this.allPage * 31) + this.currPage) * 31) + this.size;
    }
}
