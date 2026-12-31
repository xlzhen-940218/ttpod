package com.sds.android.ttpod.framework.modules.skin.serialskin;

import android.content.Context;
import android.view.ViewGroup;
import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.p130c.ValueParser;
import com.sds.android.ttpod.framework.modules.skin.view.SkinAbsoluteLayout;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.b.u */
/* loaded from: classes.dex */
public class SPlaylistView extends SComponentView {

    /* renamed from: j */
    private int stateValue8;

    /* renamed from: k */
    private int stateValue9;

    public SPlaylistView(KXmlParser kXmlParser, HashMap<String, SBitmap> hashMap, int i) {
        super(kXmlParser, hashMap, i);
        this.stateValue8 = ValueParser.parseInt(kXmlParser.getAttributeValue(null, "AnimationInStyle"), 0);
        this.stateValue9 = ValueParser.parseInt(kXmlParser.getAttributeValue(null, "AnimationOutStyle"), 0);
    }

    /* renamed from: e */
    public int getTextColor() {
        return this.stateValue9;
    }

    /* renamed from: f */
    public int getHighlightColor() {
        return this.stateValue8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SComponentView, com.sds.android.ttpod.framework.modules.skin.p129b.SComponent
    /* renamed from: a */
    public ViewGroup getIcon(Context context, SkinCache skinCache) {
        return new SkinAbsoluteLayout(context);
    }
}
