package com.sds.android.ttpod.share.p136a;

import com.sds.android.cloudapi.ttpod.api.PostAPI;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.ttpod.share.ShareInfo;


/* renamed from: com.sds.android.ttpod.share.a.c */
/* loaded from: classes.dex */
public class MusicCircleApi extends BaseApi {
    public MusicCircleApi() {
        setTimeMs(Long.MAX_VALUE);
    }

    @Override // com.sds.android.ttpod.share.p136a.BaseApi
    /* renamed from: b */
    public ShareResult getShareResult(ShareInfo shareInfo, ApiCallback apiCallback) {
        BaseResult m8531f = PostAPI.repost(getText2(), shareInfo.getTimeMs2(), shareInfo.getTimeMs3(), shareInfo.getText3()).execute();
        ShareResult shareResult = new ShareResult();
        if (m8531f == null) {
            shareResult.setTextValue("error");
        } else {
            shareResult.setStateValue(m8531f.getCode());
            shareResult.setTextValue(m8531f.getMessage());
        }
        return shareResult;
    }
}
