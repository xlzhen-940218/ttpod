package com.sds.android.ttpod.share;


import com.google.gson.annotations.SerializedName;

/* renamed from: com.sds.android.ttpod.share.g */
/* loaded from: classes.dex */
public class SinaWeiboFriendShipShowData {
    @SerializedName(value = "target")

    /* renamed from: a */
    private ItemHolder itemHolder;

    /* renamed from: a */
    public ItemHolder getItemHolder() {
        return this.itemHolder;
    }

    /* compiled from: SinaWeiboFriendShipShowData.java */
    /* renamed from: com.sds.android.ttpod.share.g$a */
    /* loaded from: classes.dex */
    public static class ItemHolder {
        @SerializedName(value = "followed_by")

        /* renamed from: a */
        private boolean isEnabled;

        /* renamed from: a */
        public boolean isEnabledState() {
            return this.isEnabled;
        }
    }
}
