package com.sds.android.ttpod.component.p091g.p093b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController;
import com.sds.android.ttpod.framework.modules.skin.view.LyricView;

/* renamed from: com.sds.android.ttpod.component.g.b.d */
/* loaded from: classes.dex */
public class PanelViewController extends ViewEventController {

    /* renamed from: a */
    private PlayerPortraitViewController playerPortraitViewController;

    public PanelViewController(Context context, String str) {
        super(context, str);
    }

    /* renamed from: a */
    public void setPlayerPortraitViewController(PlayerPortraitViewController playerPortraitViewController) {
        this.playerPortraitViewController = playerPortraitViewController;
    }

    /* renamed from: c */
    public PlayerPortraitViewController getPlayerPortraitViewController() {
        return this.playerPortraitViewController;
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewController
    /* renamed from: a */
    public View getViewValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.lastIndexOf(46) > 0) {
            if (this.playerPortraitViewController == null) {
                return null;
            }
            return this.playerPortraitViewController.getViewValue(str);
        }
        return super.getViewValue(str);
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController
    /* renamed from: b */
    public void updateContent10(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.lastIndexOf(46) > 0) {
                if (this.playerPortraitViewController != null) {
                    this.playerPortraitViewController.updateContent10(str);
                    return;
                }
                return;
            }
            super.updateContent10(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void performAction7() {
        if (this.lyricShowView != null && !this.lyricShowView.getMtvOrSingle()) {
            this.lyricShowView.setDisplayMode(LyricView.LyricDisplayEnum.Single);
            this.lyricShowView.setSlowScroll(false);
        }
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController
    /* renamed from: e */
    public int computeValue3() {
        if (this.playerPortraitViewController == null) {
            return 0;
        }
        return this.playerPortraitViewController.computeValue3();
    }

    @Override // com.sds.android.ttpod.component.p091g.p093b.p094a.ViewEventController
    /* renamed from: f */
    public int computeValue2() {
        if (this.playerPortraitViewController == null) {
            return 0;
        }
        return this.playerPortraitViewController.computeValue2();
    }
}
