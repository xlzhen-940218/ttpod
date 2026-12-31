package com.sds.android.ttpod.activities.share;

import android.app.Activity;

import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.utils.ScreenShotUtils;
import com.sds.android.ttpod.share.IShareAction;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.ShareType;
import com.sds.android.ttpod.share.p136a.ShareResult;
import java.io.File;

/* renamed from: com.sds.android.ttpod.activities.share.a */
/* loaded from: classes.dex */
public class ShareAction implements IShareAction {

    /* renamed from: a */
    private static final String CONST_TEXT = TTPodConfig.getCacheTmpPath() + File.separator + "Player.jpg";

    /* renamed from: b */
    private static Activity activity;

    /* renamed from: c */
    private static String text;

    public ShareAction(Activity activity, String str) {
        activity = activity;
        text = str;
    }

    @Override // com.sds.android.ttpod.share.IShareAction
    /* renamed from: a */
    public void handleShareType2(ShareType shareType, ShareInfo shareInfo) {
        int computeValue;
     if ((ShareType.QQ_WEIBO == shareType || ShareType.SINA_WEIBO == shareType || ShareType.OTHER == shareType) && StringUtils.isEmpty(shareInfo.getText2())) {
            ScreenShotUtils.captureActivity(activity, CONST_TEXT);
            shareInfo.setText2(CONST_TEXT);
        }
    }

    @Override // com.sds.android.ttpod.share.IShareAction
    /* renamed from: a */
    public void handleShareType(ShareType shareType, ShareInfo shareInfo, ShareResult shareResult) {
        //StatisticUtils.m4907a("share", "share", shareType.name().toLowerCase(), shareResult.m2092a() ? 1 : -1, shareInfo.m1942p() ? 1 : 0, shareInfo.m1956f(), shareInfo.m1942p() ? shareInfo.m1958e() : shareInfo.m1954g());
    }

    /* renamed from: a */
    private static int computeValue(ShareType shareType) {
        switch (shareType) {
            case MUSIC_CYCLE:
                return 261;
            case SINA_WEIBO:
                return 266;
            case QQ_WEIBO:
                return 267;
            case QZONE:
                return 263;
            case QQ:
                return 262;
            case WECHAT:
                return 264;
            case WECHAT_FRIENDS:
                return 265;
            case OTHER:
                return 268;
            default:
                return 0;
        }
    }
}
