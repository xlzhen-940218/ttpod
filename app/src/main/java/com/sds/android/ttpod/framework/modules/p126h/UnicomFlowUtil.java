package com.sds.android.ttpod.framework.modules.p126h;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.telephony.TelephonyManager;
import android.util.Base64;

import androidx.core.app.ActivityCompat;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.TTPodApplication;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.storage.p133a.Cache;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.sds.android.ttpod.framework.modules.h.e */
/* loaded from: classes.dex */
public class UnicomFlowUtil {

    /* renamed from: a */
    private static final String TAG = UnicomFlowModule.class.getSimpleName();

    /* renamed from: a */
    public static boolean isUnicomFlowEnabled() {
        boolean isUnicomFlowEnable = Cache.getInstance().isUnicomFlowEnable();
        boolean isUnicomFlowUsable = Cache.getInstance().isUnicomFlowUsable();
        boolean isUnicomSimCard = isUnicomSimCard();
        LogUtils.debug(TAG, "unicom flow isUnicomFlowEnable enable:" + isUnicomFlowEnable + "  usable:" + isUnicomFlowUsable + "  is unicom sdcard:" + isUnicomSimCard);
        return isUnicomFlowEnable && isUnicomFlowUsable && isUnicomSimCard;
    }

    /* renamed from: b */
    public static boolean isUnicomFlowNotOpened() {
        return Cache.getInstance().getUnicomFlowOpen() != UnicomFlowStatus.OPEN.ordinal() && isUnicomFlowEnabled();
    }

    /* renamed from: c */
    public static boolean isUnicomFlowActive() {
        int getUnicomFlowOpen = Cache.getInstance().getUnicomFlowOpen();
        int getUnicomFlowTrial = Cache.getInstance().getUnicomFlowTrial();
        LogUtils.debug(TAG, "is need use proxy open status:" + getUnicomFlowOpen + "  trial status:" + getUnicomFlowTrial);
        return getUnicomFlowOpen == UnicomFlowStatus.OPEN.ordinal() || getUnicomFlowOpen == UnicomFlowStatus.UNSUBSCRIBE.ordinal() || getUnicomFlowTrial == FlowTrialStatus.TRIAL.ordinal();
    }

    /* renamed from: a */
    public static String encryptParam(String str, String str2) {
        try {
            if (!SDKVersionUtils.sdkThan8()) {
                return "MzAwMDAwNDU1MDpCREFBQUQ5QjczOUQzQjNG";
            }
            return Base64.encodeToString((str + ":" + str2).getBytes(), 0).trim();
        } catch (Exception e) {
            e.printStackTrace();
            return "MzAwMDAwNDU1MDpCREFBQUQ5QjczOUQzQjNG";
        }
    }

    /* renamed from: a */
    public static double bytesToMB(long j) {
        return roundTwoDecimals(j / 1048576.0d);
    }

    /* renamed from: a */
    public static double roundTwoDecimals(double d) {
        return new BigDecimal(d).setScale(2, 4).doubleValue();
    }

    /* renamed from: d */
    public static boolean shouldUseUnicomProxy() {
        return isUnicomNetworkAvailable() && isUnicomFlowActive();
    }

    /* renamed from: e */
    public static boolean isWap() {
        return EnvironmentUtils.DeviceConfig.getNetworkType() == 1;
    }

    /* renamed from: f */
    public static boolean isUnicomSimCard() {
        LogUtils.debug(TAG, "imsi" + EnvironmentUtils.DeviceConfig.getSubscriberId());
        return EnvironmentUtils.DeviceConfig.getSubscriberId().startsWith("46001") || EnvironmentUtils.DeviceConfig.getSubscriberId().startsWith("46006");
    }

    /* renamed from: g */
    public static boolean hasNetwork() {
        LogUtils.debug(TAG, "is use gprs network type:" + EnvironmentUtils.DeviceConfig.getNetworkType());
        return EnvironmentUtils.DeviceConfig.getNetworkType() == 0 || 3 == EnvironmentUtils.DeviceConfig.getNetworkType() || 1 == EnvironmentUtils.DeviceConfig.getNetworkType();
    }

    /* renamed from: h */
    public static boolean isUnicomNetworkAvailable() {
        return isUnicomFlowEnabled() && hasNetwork();
    }

    /* renamed from: i */
    public static int getCurrentDayOfMonth() {
        Calendar calendar = Calendar.getInstance();
        return calendar.getActualMaximum(5) - calendar.get(5);
    }

    /* renamed from: j */
    public static boolean isLateMonth() {
        return Calendar.getInstance().get(5) >= 20;
    }

    /* renamed from: k */
    public static boolean isEarlyMonth() {
        return Calendar.getInstance().get(5) < 15;
    }

    /* renamed from: l */
    public static String getMaskedPhone() {
        String getPhone = Cache.getInstance().getPhone();
        if (StringUtils.isEmpty(getPhone)) {
            return getStatusDescription();
        }
        return getPhone;
    }

    /* renamed from: m */
    public static String getStatusDescription() {
        String str;
        TelephonyManager telephonyManager = (TelephonyManager) BaseApplication.getApplication().getSystemService(Context.TELEPHONY_SERVICE);
        if (telephonyManager == null) {
            str = "";
        } else {
            if (ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.READ_SMS) != PackageManager.PERMISSION_GRANTED
                    && ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.READ_PHONE_NUMBERS)
                    != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(TTPodApplication.getApplication(), Manifest.permission.READ_PHONE_STATE)
                    != PackageManager.PERMISSION_GRANTED) {

                return "";
            }
            str = telephonyManager.getLine1Number();
            if (!StringUtils.isEmpty(str) && str.length() > 11) {
                str = str.substring(str.length() - 11);
            }
        }
        return StringUtils.isEmpty(str) ? "" : str;
    }

    /* renamed from: a */
    public static void showProxyNotification(boolean z, String str) {
        BaseApplication m4635c = BaseApplication.getApplication();
        final NotificationManager notificationManager = (NotificationManager) m4635c.getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.cancel(1000);
        Notification notification = new Notification();
        PendingIntent activity = PendingIntent.getActivity(m4635c, 0, new Intent(), PendingIntent.FLAG_IMMUTABLE);
        if (z) {
            notification.icon = R.drawable.img_notification_unicom_open;
        } else {
            notification.icon = R.drawable.img_notification_unicom_close;
        }
        notification.tickerText = str;
        notification.when = System.currentTimeMillis();
        //notification.setLatestEventInfo(m4635c, "联通流量畅听", str, activity);
        notification.flags |= 16;
        notificationManager.notify(1000, notification);
        new Handler().postDelayed(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.h.e.1
            @Override // java.lang.Runnable
            public void run() {
                notificationManager.cancel(1000);
            }
        }, 5000L);
    }

    /* renamed from: n */
    public static void cancelProxyNotification() {
        ((NotificationManager) BaseApplication.getApplication().getSystemService(Context.NOTIFICATION_SERVICE)).cancel(1000);
    }

    /* renamed from: a */
    public static void startProxyIfNeeded(Context context) {
        if (shouldUseUnicomProxy()) {
            showProxyNotification(HttpRequest.isProxy(), context.getString(HttpRequest.isProxy() ? R.string.unicom_flow_open : R.string.unicom_flow_close));
        }
    }

    /* renamed from: b */
    public static void stopProxyIfActive(Context context) {
        if (HttpRequest.isProxy()) {
            showProxyNotification(HttpRequest.isProxy(), context.getString(R.string.unicom_flow_close));
        }
    }

    /* renamed from: o */
    public static Date getNextMonthFirstDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, 2100);
        return calendar.getTime();
    }

    /* renamed from: p */
    public static void recordBeginMonthDialogDate() {
        Cache.getInstance().setUnicomFlowBeginMonthDialogDate(getTodayDate());
    }

    /* renamed from: q */
    public static void recordPopupDialogDate() {
        Cache.getInstance().setUnicomFlowIsPopupDialogDate(getTodayDate());
    }

    /* renamed from: r */
    private static Date getTodayDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, 1);
        calendar.set(5, 1);
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        return calendar.getTime();
    }
}
