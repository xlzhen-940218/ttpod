package com.sds.android.ttpod.activities.musiccircle.p068a;

import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.api.PostAPI;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.ttpod.framework.storage.environment.Preferences;

/* renamed from: com.sds.android.ttpod.activities.musiccircle.a.e */
/* loaded from: classes.dex */
public final class MusicCircleChecker extends Checker {
    /* JADX INFO: Access modifiers changed from: protected */
    public MusicCircleChecker(Checker.ActionCallback interfaceC0796a) {
        super(interfaceC0796a);
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.p068a.Checker
    /* renamed from: e */
    protected void savePreferenceValue() {
        TTPodUser getUserInfo = Preferences.getUserInfo();
        if (getUserInfo != null) {
            PostAPI.checkUpdate(getUserInfo.getAccessToken()).executeAsync((RequestCallback<BaseResult>) this);
        }
    }

    @Override // com.sds.android.ttpod.activities.musiccircle.p068a.Checker
    /* renamed from: a */
    protected boolean checkCondition(BaseResult baseResult) {
        return true;
    }
}
