package com.sds.android.ttpod.framework.modules.skin;

import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.p106a.SkinUtils;
import java.io.File;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.e */
/* loaded from: classes.dex */
public class DownloadedSkinListCreator implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        createDownloadedSkinList();
    }

    /* renamed from: a */
    private void createDownloadedSkinList() {
        ArrayList arrayList = null;
        File[] listLocalSkinFiles = SkinUtils.listLocalSkinFiles();
        if (listLocalSkinFiles != null && listLocalSkinFiles.length > 0) {
            arrayList = new ArrayList();
            for (File file : listLocalSkinFiles) {
                SkinItem skinItem = new SkinItem(file.getAbsolutePath(), 0);
                skinItem.setSkinInfo(new SkinInfoLoader(skinItem.getPath()).loadSkinInfo());
                arrayList.add(skinItem);
            }
        }
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_DOWNLOADED_SKIN_LIST, arrayList), ModuleID.SKIN);
    }
}
