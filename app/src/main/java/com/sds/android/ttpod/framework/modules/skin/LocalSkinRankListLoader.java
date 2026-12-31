package com.sds.android.ttpod.framework.modules.skin;

import android.text.TextUtils;
import com.sds.android.cloudapi.ttpod.result.OnlineSkinListResult;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.SkinUtils;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.g */
/* loaded from: classes.dex */
public class LocalSkinRankListLoader implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        loadLocalSkinRanks();
    }

    /* renamed from: a */
    public void loadLocalSkinRanks() {
        String readJsonFile = CachedOnlineListReader.readJsonFile(SkinUtils.findSkinFile(TTPodConfig.getSkinPath(), "rank_"));
        OnlineSkinListResult onlineSkinListResult = TextUtils.isEmpty(readJsonFile) ? null : (OnlineSkinListResult) JSONUtils.fromJson(readJsonFile, OnlineSkinListResult.class);
        new ArrayList();
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SKIN_RANK_LIST, SkinUtils.convertToSkinItems(onlineSkinListResult)), ModuleID.SKIN);
    }
}
