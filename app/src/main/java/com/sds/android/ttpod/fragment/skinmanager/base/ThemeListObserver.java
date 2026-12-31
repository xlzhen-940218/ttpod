package com.sds.android.ttpod.fragment.skinmanager.base;

import com.sds.android.ttpod.framework.modules.skin.SkinItem;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.fragment.skinmanager.base.c */
/* loaded from: classes.dex */
public class ThemeListObserver {

    /* renamed from: a */
    private static ThemeListObserver instance;

    /* renamed from: b */
    private static ArrayList<SkinOperateListener> skinOperateListeners = new ArrayList<>();

    /* renamed from: a */
    public static synchronized ThemeListObserver getInstance() {
        ThemeListObserver themeListObserver;
        synchronized (ThemeListObserver.class) {
            if (instance == null) {
                instance = new ThemeListObserver();
            }
            themeListObserver = instance;
        }
        return themeListObserver;
    }

    /* renamed from: a */
    public void handleSkinItem4(SkinItem skinItem) {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onSkinDownloaded(skinItem);
            }
        }
    }

    /* renamed from: b */
    public void handleSkinItem3(SkinItem skinItem) {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onSkinDownloadError(skinItem);
            }
        }
    }

    /* renamed from: c */
    public void handleSkinItem2(SkinItem skinItem) {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onSkinDownloading(skinItem);
            }
        }
    }

    /* renamed from: d */
    public void handleSkinItem(SkinItem skinItem) {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onSkinDeleted(skinItem);
            }
        }
    }

    /* renamed from: a */
    public void updateContent2(String str) {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onCurrentSkinChanged(str);
            }
        }
    }

    /* renamed from: b */
    public void performAction() {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onSkinInfoLoaded();
            }
        }
    }

    /* renamed from: a */
    public void updateContent(String str, int i) {
        Iterator<SkinOperateListener> it = skinOperateListeners.iterator();
        while (it.hasNext()) {
            SkinOperateListener next = it.next();
            if (next != null) {
                next.onSkinItemStateChange(str, i);
            }
        }
    }

    /* renamed from: a */
    public void handleSkinOperateListener2(SkinOperateListener skinOperateListener) {
        if (!skinOperateListeners.contains(skinOperateListener)) {
            skinOperateListeners.add(skinOperateListener);
        }
    }

    /* renamed from: b */
    public void handleSkinOperateListener(SkinOperateListener skinOperateListener) {
        skinOperateListeners.remove(skinOperateListener);
    }
}
