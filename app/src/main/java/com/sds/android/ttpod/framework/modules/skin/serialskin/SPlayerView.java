package com.sds.android.ttpod.framework.modules.skin.serialskin;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.p130c.ValueParser;
import com.sds.android.ttpod.framework.modules.skin.view.MultiScreenLayout;
import java.util.HashMap;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.b.t */
/* loaded from: classes.dex */
public class SPlayerView extends SBaseView<MultiScreenLayout, SPanel> {

    /* renamed from: j */
    private boolean isEnabled;

    /* renamed from: k */
    private boolean isEnabled2;

    /* renamed from: l */
    private boolean isEnabled3;

    /* renamed from: m */
    private int stateValue7;

    public SPlayerView(KXmlParser kXmlParser, HashMap<String, SBitmap> hashMap, int i) {
        super(kXmlParser, hashMap, i);
        this.isEnabled = true;
        this.isEnabled2 = false;
        this.isEnabled3 = false;
        this.stateValue7 = 0;
        this.isEnabled = ValueParser.stringToBoolean(kXmlParser.getAttributeValue(null, "EnableBounce"), this.isEnabled);
        this.isEnabled2 = ValueParser.stringToBoolean(kXmlParser.getAttributeValue(null, "EnableArtistBackground"), this.isEnabled2);
        this.isEnabled3 = ValueParser.stringToBoolean(kXmlParser.getAttributeValue(null, "EnableBackgroundOffset"), this.isEnabled3);
        this.stateValue7 = ValueParser.parseInt(kXmlParser.getAttributeValue(null, "ArtistBackgroundRadius"), this.stateValue7);
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SComponent
    /* renamed from: a */
    public MultiScreenLayout getIcon(Context context, SkinCache skinCache) {
        return new MultiScreenLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SBaseView, com.sds.android.ttpod.framework.modules.skin.p129b.SComponent
    /* renamed from: a */
    public void setBackground(Context context, MultiScreenLayout multiScreenLayout, SkinCache skinCache) {
        multiScreenLayout.setTag(this.id);
        multiScreenLayout.setEnableBackgroundOffset(this.isEnabled3);
        multiScreenLayout.setEnableBoundaryBounce(this.isEnabled);
        multiScreenLayout.setEnableSecondBackground(this.isEnabled2);
        multiScreenLayout.setSecondBackgroundBlurRadius(this.stateValue7);
        Drawable d = getDrawable(context, skinCache);
        multiScreenLayout.setBackground(d);
        if (d != null) {
            if (!(d instanceof ColorDrawable)) {
                multiScreenLayout.setDrawingCacheBackgroundColor(0xff000000);
                return;
            }
            return;
        }
        multiScreenLayout.setWillNotDraw(true);
    }
}
