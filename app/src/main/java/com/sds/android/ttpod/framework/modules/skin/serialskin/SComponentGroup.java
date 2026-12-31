package com.sds.android.ttpod.framework.modules.skin.serialskin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.b.k */
/* loaded from: classes.dex */
public class SComponentGroup extends SComponent<ViewGroup> implements Container<SComponent> {

    /* renamed from: c */
    private SComponent[] sComponentArray;

    public SComponentGroup(KXmlParser kXmlParser, HashMap<String, SBitmap> hashMap, int i) {
        super(kXmlParser, hashMap, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SComponent
    /* renamed from: a */
    public ViewGroup getIcon(Context context, SkinCache skinCache) {
        return new SkinAbsoluteLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint("ResourceType")
    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SComponent
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void setBackground(Context context, ViewGroup viewGroup, SkinCache skinCache) {
        super.setBackground(context, viewGroup, skinCache);
        SkinAbsoluteLayout skinAbsoluteLayout = (SkinAbsoluteLayout) viewGroup;
        if (this.sComponentArray != null) {
            for (SComponent sComponent : this.sComponentArray) {
                View buildView = sComponent.buildView(context, skinCache);
                if (buildView != null) {
                    int id = buildView.getId();
                    int childCount = skinAbsoluteLayout.getChildCount() - 1;
                    while (childCount >= 0) {
                        skinAbsoluteLayout.getChildAt(childCount);
                        if (id > skinAbsoluteLayout.getChildAt(childCount).getId()) {
                            break;
                        }
                        childCount--;
                    }
                    skinAbsoluteLayout.addView(buildView, childCount + 1);
                }
            }
        }
        if (skinAbsoluteLayout.getBackground() == null) {
            skinAbsoluteLayout.setWillNotDraw(true);
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.Container
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void setSkinViews(SComponent[] sComponentArr) {
        this.sComponentArray = sComponentArr;
    }
}
