package com.sds.android.ttpod.framework.modules.skin;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandle;
import com.sds.android.ttpod.framework.modules.skin.p130c.p131a.PackHandleProxy;
import com.sds.android.ttpod.framework.modules.skin.p130c.p131a.RandomAccessFileInputStream;
import com.sds.android.ttpod.framework.p106a.CodeIdentifyInputStreamReader;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.p */
/* loaded from: classes.dex */
public class SkinReader {

    /* renamed from: b */
    protected PackHandle packHandle = null;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean openStream(InputStream inputStream) {
        boolean z = this.packHandle == null;
        if (this.packHandle == null) {
            this.packHandle = new PackHandleProxy();
        }
        try {
            this.packHandle.initTskPackHandle(inputStream, z);
        } catch (Exception e) {
            closeStream(inputStream);
        }
        return this.packHandle != null && this.packHandle.streamNotNull();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public boolean openSkinFile(String str) {
        if (this.packHandle == null) {
            this.packHandle = new PackHandleProxy();
        }
        try {
            this.packHandle.initTskPackHandleByFile(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.packHandle != null && this.packHandle.streamNotNull();
    }

    /* renamed from: b */
    private void closeStream(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e) {
                LogUtils.error(SkinModule.TAG, "BaseCreator.openSkinPackInputStream crate unPacker failed");
            }
        }
    }

    /* renamed from: j */
    public void handleClose() {
        if (this.packHandle != null) {
            try {
                this.packHandle.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public BufferedReader openXmlReader() {
        byte[] readXmlBytes = readXmlBytes();
        if (readXmlBytes != null) {
            return new BufferedReader(new CodeIdentifyInputStreamReader(new ByteArrayInputStream(readXmlBytes)));
        }
        return null;
    }

    /* renamed from: l */
    protected byte[] readXmlBytes() {
        byte[] bArr;
        IOException e;
        bArr = null;
        for (String str : getDpiCandidatePaths(File.separatorChar + "skin")) {
            try {
                bArr = this.packHandle.loadTskResource(str);
                if (bArr != null) {
                    break;
                }
            } catch (IOException e2) {
                e = e2;
                e.printStackTrace();
                return bArr;
            }
        }
        return bArr;
    }

    /* renamed from: a */
    private String[] getDpiCandidatePaths(String str) {
        String m7221g = DisplayUtils.getDpiName();
        return new String[]{str + DisplayUtils.getWidth() + "x" + DisplayUtils.getHeight() + ".xml", str + DisplayUtils.getDensityDpi() + ".xml", str + m7221g + ".xml", File.separatorChar + m7221g + File.separatorChar + "skin.xml", File.separatorChar + "skin.xml"};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public InputStream openResourceStream(int i, String str) {
        BaseApplication application = BaseApplication.getApplication();
        switch (i) {
            case 1:
                return openSkin(application.getAssets(), str);
            case 2:
                return openApkAssetStream(application, str);
            default:
                return openFileStream(str);
        }
    }

    /* renamed from: a */
    private InputStream openApkAssetStream(Context context, String str) {
        Resources resourcesForApplication;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                resourcesForApplication = packageManager.getResourcesForApplication(str);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            resourcesForApplication = null;
        }
        if (resourcesForApplication != null) {
            return openSkin(resourcesForApplication.getAssets(), "skin/skin.tsk");
        }
        return null;
    }

    /* renamed from: a */
    private InputStream openSkin(AssetManager assetManager, String name) {
        try {
            return assetManager.open(name, 1);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private InputStream openFileStream(String str) {
        try {
            return new RandomAccessFileInputStream(str, "r");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
