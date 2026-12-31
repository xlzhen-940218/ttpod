package com.sds.android.ttpod.framework.modules.skin;

import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.storage.p133a.Cache;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.k */
/* loaded from: classes.dex */
public class SkinCacheCreator extends SkinReader implements Runnable {

    /* renamed from: a */
    private String f6654a;

    /* renamed from: c */
    private String f6655c;

    /* renamed from: d */
    private CommandID f6656d;

    public SkinCacheCreator(String str, String str2, CommandID commandID) {
        this.f6654a = str;
        this.f6655c = str2;
        this.f6656d = commandID;
    }

    @Override // java.lang.Runnable
    public void run() {
        SkinCache createSkinCache = createSkinCache(this.f6654a);
        if (createSkinCache != null) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SET_SKIN_PROTOCOL_PATH, this.f6654a));
            Cache.getInstance().setSkinCache(createSkinCache);
            CommandCenter.getInstance().executeOnModule(new Command(this.f6656d, createSkinCache), ModuleID.SKIN);
        } else if (this.f6655c != null) {
            CommandCenter.getInstance().executeOnModule(new Command(CommandID.LOAD_SKIN_ERROR, new Object[0]), ModuleID.SKIN);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SET_SKIN_PROTOCOL_PATH, this.f6655c));
            SkinCache m3577a2 = createSkinCache(this.f6655c);
            if (m3577a2 != null) {
                Cache.getInstance().setSkinCache(m3577a2);
                CommandCenter.getInstance().executeOnModule(new Command(this.f6656d, m3577a2), ModuleID.SKIN);
            }
        }
    }

    /* renamed from: a */
    private SkinCache createSkinCache(String str) {
        SkinCache skinCache = new SkinCache(str);
        skinCache.loadSkinInfoIfNeeded();
        if (skinCache.getSerializableSkin() != null) {
            skinCache.handleClose();
            return skinCache;
        }
        skinCache.clear();
        return null;
    }
}
