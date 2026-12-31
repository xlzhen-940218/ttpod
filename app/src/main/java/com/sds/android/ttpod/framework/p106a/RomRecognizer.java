package com.sds.android.ttpod.framework.p106a;

import com.sds.android.sdk.lib.util.EnvironmentUtils;

/* renamed from: com.sds.android.ttpod.framework.a.p */
/* loaded from: classes.dex */
public class RomRecognizer {
    /* renamed from: a */
    public static boolean isXiaomiRom() {
        return isRomContains("xiaomi");
    }

    /* renamed from: a */
    private static boolean isRomContains(String str) {
        return ((String) EnvironmentUtils.UUIDConfig.getUuidMaps().get("rom")).toLowerCase().contains(str);
    }
}
