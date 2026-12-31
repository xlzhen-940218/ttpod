package com.sds.android.ttpod.component.p091g.p093b;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.sds.android.ttpod.component.p091g.p092a.EventHandler;
import com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SComponentView;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SEvent;
import com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout;

/* renamed from: com.sds.android.ttpod.component.g.b.a */
/* loaded from: classes.dex */
public class AbsolutePlayerViewController extends BasePlayerViewController {

    /* renamed from: a */
    private ViewGroup viewGroup;

    public AbsolutePlayerViewController(Context context, SkinCache skinCache, SComponentView sComponentView) {
        super(context, null);
        handleContext2(context, skinCache, sComponentView);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.BasePlayerViewController
    /* renamed from: a */
    public View getMultiScreenLayout() {
        return this.viewGroup;
    }

    /* renamed from: a */
    private void handleContext2(Context context, SkinCache skinCache, SComponentView sComponentView) {
        if (skinCache == null) {
            throw new IllegalArgumentException("illegal SkinCache");
        }
        skinCache.isValidSkin();
        if (sComponentView != null) {
            SkinAbsoluteLayout skinAbsoluteLayout = (SkinAbsoluteLayout) sComponentView.buildView(context, skinCache);
            setIsEnabled2(sComponentView.getFullScreen());
            for (int childCount = skinAbsoluteLayout.getChildCount() - 1; childCount >= 0; childCount--) {
                handleView4(skinAbsoluteLayout.getChildAt(childCount));
            }
            SEvent[] m3805d = sComponentView.getSEvents();
            if (m3805d != null) {
                EventHandler eventHandler = new EventHandler(Looper.myLooper());
                for (SEvent sEvent : m3805d) {
                    handleStringArray(sEvent.getTriggers(), eventHandler.getEventExecutor(sEvent));
                }
            }
            handleViewGroup((ViewGroup) skinAbsoluteLayout, false);
        }
        skinCache.handleClose();
    }

    /* renamed from: a */
    private void handleViewGroup(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            if (viewGroup != this.viewGroup || z) {
                this.viewGroup = viewGroup;
                performAction8();
                performAction13();
            }
        }
    }
}
