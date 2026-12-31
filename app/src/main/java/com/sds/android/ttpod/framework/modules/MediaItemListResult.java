package com.sds.android.ttpod.framework.modules;

import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.Extra;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.modules.b */
/* loaded from: classes.dex */
public class MediaItemListResult extends BaseResult {

    /* renamed from: a */
    private Extra extra2;

    /* renamed from: b */
    private ArrayList<MediaItem> mediaItemList;

    /* renamed from: a */
    public void setExtra(Extra extra) {
        this.extra2 = extra;
    }

    /* renamed from: a */
    public void setDataList(ArrayList<MediaItem> arrayList) {
        this.mediaItemList = arrayList;
    }

    /* renamed from: a */
    public ArrayList<MediaItem> getDataList() {
        return this.mediaItemList;
    }

    /* renamed from: b */
    public Extra getExtra() {
        return this.extra2;
    }
}
