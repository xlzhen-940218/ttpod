package com.sds.android.ttpod.share.p139d;

import android.text.TextUtils;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.share.ShareInfo;
import com.sds.android.ttpod.share.ShareType;

import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* renamed from: com.sds.android.ttpod.share.d.b */
/* loaded from: classes.dex */
public class ShareContentUtil {

    /* renamed from: a */
    private static boolean isEnabled;

    static {
        isEnabled = false;
        try {
            isEnabled = new Date().before(new SimpleDateFormat("yyyy-MM-dd").parse("2014-10-15"));
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String buildText5(ShareInfo shareInfo) {
        String str = "";
        if (checkCondition(shareInfo.getText5())) {
            str = shareInfo.getText5() + " - ";
        }
        if (!TextUtils.isEmpty(shareInfo.getText4())) {
            return str + shareInfo.getText4();
        }
        return str;
    }

    /* renamed from: b */
    public static String buildText2(ShareInfo shareInfo) {
        if (shareInfo.getFieldVal().longValue() > 0) {
            return "http://www.dongting.com/?song_id=" + shareInfo.getFieldVal();
        }
        return "http://www.dongting.com/#a=searchlist&q=" + URLEncoder.encode(shareInfo.getText4());
    }

    /* renamed from: a */
    public static String buildText7(long j) {
        return "http://pic.ttpod.cn/singerpic" + "/" + (j / 255) + "/" + (j / 7) + "/" + j + "_320.jpg";
    }

    /* renamed from: a */
    public static String buildText4(ShareInfo shareInfo, ShareType shareType) {
        String buildText5 = buildText5(shareInfo);
        if (shareInfo.isEnabledState()) {
            return shareInfo.getText4() + BaseApplication.getApplication().getString(R.string.share_audition) + shareInfo.getText7();
        }
        return BaseApplication.getApplication().getString(R.string.share_info_prefix) + buildText5 + BaseApplication.getApplication().getString(R.string.share_info_end) + buildText(shareInfo, shareType);
    }

    /* renamed from: b */
    public static String buildText(ShareInfo shareInfo, ShareType shareType) {
        StringBuffer stringBuffer = new StringBuffer();
        String buildText2 = buildText2(shareInfo);
        if (shareType == ShareType.SINA_WEIBO && shareInfo.getFieldVal().longValue() <= 0) {
            buildText2 = URLEncoder.encode(buildText2);
        }
        if (!StringUtils.isEmpty(buildText2)) {
            stringBuffer.append(BaseApplication.getApplication().getString(R.string.share_audition) + buildText2);
        }
        if (shareType == ShareType.SINA_WEIBO) {
            if (isEnabled) {
                stringBuffer.append(BaseApplication.getApplication().getString(R.string.share_china_voice_message));
            } else {
                stringBuffer.append(BaseApplication.getApplication().getString(R.string.share_download_message));
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String buildText3(String str, String str2, ShareInfo shareInfo, ShareType shareType) {
        StringBuilder sb = new StringBuilder();
        if (!StringUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(" //");
        }
        sb.append(buildText4(shareInfo, shareType));
        sb.append(" ");
        if (!isEnabled) {
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String buildText6(OnlineMediaItem onlineMediaItem) {
        List<OnlineMediaItem.Url> downloadUrls;
        if (onlineMediaItem == null || (downloadUrls = onlineMediaItem.getDownloadUrls()) == null || downloadUrls.size() <= 0) {
            return "";
        }
        return downloadUrls.get(0).getUrl();
    }

    /* renamed from: a */
    public static boolean checkCondition(String str) {
        return (TextUtils.isEmpty(str) || "<unknown>".equalsIgnoreCase(str) || "<unknown>".equalsIgnoreCase(str)) ? false : true;
    }
}
