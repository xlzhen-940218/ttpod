package com.sds.android.ttpod.activities.audioeffect;

import android.graphics.Color;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.ActionBarController;
import com.sds.android.ttpod.framework.base.BaseApplication;

/* renamed from: com.sds.android.ttpod.activities.audioeffect.a */
/* loaded from: classes.dex */
public class ActionBarUtils {
    /* renamed from: a */
    public static void handleActionBarController2(ActionBarController actionBarController) {
        actionBarController.updateContent21(Color.parseColor("#1b1b1b"));
        actionBarController.updateContent16(-1);
        IconTextView getItvAvatar = actionBarController.getItvAvatar();
        getItvAvatar.setText(R.string.icon_arrow_left);
        getItvAvatar.setTextColor(-1);
    }

    /* renamed from: b */
    public static void handleActionBarController(ActionBarController actionBarController) {
        actionBarController.updateContent21(Color.parseColor("#f6fafb"));
        actionBarController.updateContent16(BaseApplication.getApplication().getResources().getColor(R.color.apshare_text_color_blue));
        actionBarController.getItvAvatar().setText(R.string.icon_arrow_left);
    }
}
