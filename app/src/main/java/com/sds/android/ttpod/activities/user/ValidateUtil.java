package com.sds.android.ttpod.activities.user;

import android.view.View;
import android.view.animation.AnimationUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.media.text.TTTextUtils;
import java.util.regex.Pattern;

/* renamed from: com.sds.android.ttpod.activities.user.e */
/* loaded from: classes.dex */
public class ValidateUtil {

    /* renamed from: a */
    public static final ActionCallback CONST_ACTION_CALLBACK = new ActionCallback() { // from class: com.sds.android.ttpod.activities.user.e.1
        @Override // com.sds.android.ttpod.activities.user.ValidateUtil.InterfaceC0940a
        /* renamed from: a */
        public boolean checkCondition2(String str) {
            return StringUtils.emailVerify(str);
        }
    };

    /* renamed from: b */
    public static final ActionCallback CONST_ACTION_CALLBACK2 = new ActionCallback() { // from class: com.sds.android.ttpod.activities.user.e.2
        @Override // com.sds.android.ttpod.activities.user.ValidateUtil.InterfaceC0940a
        /* renamed from: a */
        public boolean checkCondition2(String str) {
            return StringUtils.isLooseEmail(str);
        }
    };

    /* renamed from: c */
    public static final ActionCallback CONST_ACTION_CALLBACK3 = new ActionCallback() { // from class: com.sds.android.ttpod.activities.user.e.3
        @Override // com.sds.android.ttpod.activities.user.ValidateUtil.InterfaceC0940a
        /* renamed from: a */
        public boolean checkCondition2(String str) {
            boolean z = true;
            if (Pattern.compile("[=<>!'@\"*?]").matcher(str).find()) {
                return false;
            }
            int i = 0;
            for (int length = str.length() - 1; length >= 0; length--) {
                char charAt = str.charAt(length);
                i += (TTTextUtils.isLetterOrDigit(charAt) || charAt == ' ' || charAt == '-' || charAt == '_') ? 1 : 2;
            }
            return (i < 1 || i > 30) ? false : false;
        }
    };

    /* renamed from: d */
    public static final ActionCallback CONST_ACTION_CALLBACK4 = new ActionCallback() { // from class: com.sds.android.ttpod.activities.user.e.4
        @Override // com.sds.android.ttpod.activities.user.ValidateUtil.InterfaceC0940a
        /* renamed from: a */
        public boolean checkCondition2(String str) {
            return StringUtils.lengthVerify(str, 4, 20);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ValidateUtil.java */
    /* renamed from: com.sds.android.ttpod.activities.user.e$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        boolean checkCondition2(String str);
    }

    /* renamed from: a */
    public static boolean checkCondition(String str, int i, int i2, View view, int i3, ActionCallback interfaceC0940a) {
        if (interfaceC0940a == null) {
            return true;
        }
        if (StringUtils.isEmpty(str)) {
            handleView(view, i3);
            PopupsUtils.updateContent(i);
            return false;
        } else if (interfaceC0940a.checkCondition2(str)) {
            return true;
        } else {
            handleView(view, i3);
            PopupsUtils.updateContent(i2);
            return false;
        }
    }

    /* renamed from: a */
    private static void handleView(View view, int i) {
        if (view != null) {
            view.requestFocus();
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), i));
        }
    }
}
