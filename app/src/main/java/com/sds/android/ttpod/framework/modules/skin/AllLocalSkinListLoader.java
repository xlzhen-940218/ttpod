package com.sds.android.ttpod.framework.modules.skin;

import android.content.pm.ApplicationInfo;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SSkinInfo;
import com.sds.android.ttpod.framework.p106a.SkinUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.a */
/* loaded from: classes.dex */
public class AllLocalSkinListLoader implements Runnable {

    /* renamed from: a */
    private static ArrayList<SkinItem> skinItems = loadLocalSkinItems();

    /* renamed from: a */
    public static SkinItem getFirstSkinItem() {
        return skinItems.get(0);
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(loadBuiltInSkins());
        arrayList.addAll(loadDownloadedSkins());
        arrayList.addAll(loadInstalledApkSkins());
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_ALL_LOCAL_SKIN_LIST, arrayList), ModuleID.SKIN);
    }

    /* renamed from: b */
    private static ArrayList<SkinItem> loadLocalSkinItems() {
        ArrayList<SkinItem> arrayList = new ArrayList<>();
        try {
            String[] list = BaseApplication.getApplication().getAssets().list("skin");
            if (list.length > 0) {
                int length = list.length;
                for (int i = 0; i < length; i++) {
                    arrayList.add(new SkinItem("skin" + File.separator + list[i], 1));
                }
            }
        } catch (IOException e) {
            SkinModule.logE("SkinListLoader.readInternalSkinList read internal skin list error.");
            e.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: c */
    private ArrayList<SkinItem> loadBuiltInSkins() {
        ArrayList<SkinItem> arrayList = new ArrayList<>();
        Iterator<SkinItem> it = skinItems.iterator();
        while (it.hasNext()) {
            SkinItem next = it.next();
            SkinItem skinItem = new SkinItem(next.getPath(), 1);
            skinItem.setSkinInfo(new LocalSkinReader(next.getPath()).getSSKinInfo());
            arrayList.add(skinItem);
        }
        return arrayList;
    }

    /* renamed from: d */
    private ArrayList<SkinItem> loadDownloadedSkins() {
        ArrayList<SkinItem> arrayList = new ArrayList<>();
        List<ApplicationInfo> list = null;
        try {
            list = BaseApplication.getApplication().getPackageManager().getInstalledApplications(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (list != null && list.size() > 0) {
            for (ApplicationInfo applicationInfo : list) {
                if (applicationInfo != null && applicationInfo.packageName.startsWith("com.sds.android.ttpod.skin.")) {
                    arrayList.add(new SkinItem(applicationInfo.packageName, 2));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private ArrayList<SkinItem> loadInstalledApkSkins() {
        ArrayList<SkinItem> arrayList = new ArrayList<>();
        File[] listLocalSkinFiles = SkinUtils.listLocalSkinFiles();
        if (listLocalSkinFiles != null && listLocalSkinFiles.length > 0) {
            for (File file : listLocalSkinFiles) {
                SkinItem skinItem = new SkinItem(file.getAbsolutePath(), 0);
                skinItem.setSkinInfo(new SkinInfoLoader(skinItem.getPath()).loadSkinInfo());
                arrayList.add(skinItem);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AllLocalSkinListLoader.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.skin.a$a */
    /* loaded from: classes.dex */
    public class LocalSkinReader extends SkinReader {

        /* renamed from: c */
        private String path;

        public LocalSkinReader(String str) {
            this.path = str;
        }

        /* renamed from: a */
        public SSkinInfo getSSKinInfo() {
            SSkinInfo sSkinInfo = null;
            if (openStream(openResourceStream(1, this.path))) {
                KXmlParser kXmlParser = new KXmlParser();
                BufferedReader k = openXmlReader();
                if (k != null) {
                    try {
                        kXmlParser.setInput(k);
                        kXmlParser.nextTag();
                        kXmlParser.require(2, null, "Theme");
                        sSkinInfo = new SSkinInfo(kXmlParser);
                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (XmlPullParserException e2) {
                        e2.printStackTrace();
                        sSkinInfo = null;
                    }
                    handleClose();
                    return sSkinInfo;
                }
            }
            sSkinInfo = null;
            handleClose();
            return sSkinInfo;
        }
    }
}
