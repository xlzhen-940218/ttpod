package com.sds.android.ttpod.fragment.main;

import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.ttpod.framework.base.ILoadFinished;

/* renamed from: com.sds.android.ttpod.fragment.main.c */
/* loaded from: classes.dex */
public class ResultHelper {

    /* compiled from: ResultHelper.java */
    /* renamed from: com.sds.android.ttpod.fragment.main.c$a */
    /* loaded from: classes.dex */
    public interface ActionCallback<CallbackResult extends BaseResult> {
        /* renamed from: a */
        void handleFindSongModuleResult(CallbackResult callbackresult);
    }

    /* renamed from: a */
    public static <T extends BaseResult> void handleILoadFinished(ILoadFinished iLoadFinished, T t, ActionCallback interfaceC1510a) {
        DebugUtils.assertNotNull(iLoadFinished, "LoadFinished");
        DebugUtils.assertNotNull(interfaceC1510a, "Callback");
        if (iLoadFinished.isLoadFinished()) {
            interfaceC1510a.handleFindSongModuleResult(t);
        }
    }
}
