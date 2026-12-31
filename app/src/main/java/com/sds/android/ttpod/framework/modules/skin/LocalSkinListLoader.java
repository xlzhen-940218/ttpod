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

/* renamed from: com.sds.android.ttpod.framework.modules.skin.f */
/* loaded from: classes.dex */
public class LocalSkinListLoader implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        loadLocalSkins();
    }

    /* renamed from: a */
    public void loadLocalSkins() {
        String m5294n = TTPodConfig.getSkinPath();
        String readCachedJsonOrDefault = CachedOnlineListReader.readCachedJsonOrDefault(m5294n, SkinUtils.findSkinFile(m5294n, "list_"), "skin_list");
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_RECOMMEND_SKIN_LIST, SkinUtils.convertToSkinItems(TextUtils.isEmpty(readCachedJsonOrDefault) ? null : (OnlineSkinListResult) JSONUtils.fromJson(readCachedJsonOrDefault, OnlineSkinListResult.class))), ModuleID.SKIN);
    }
}
