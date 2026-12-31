package com.mradar.sdk.record;

import android.Manifest;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

import androidx.core.app.ActivityCompat;

import com.sds.android.cloudapi.ttpod.data.FeedbackItem;


import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mradar.sdk.record.c */
/* loaded from: classes.dex */
public class DoresoUtils {
    /* renamed from: a */
    public static Map<String, String> m8993a(Context context) {
        HashMap hashMap = new HashMap();
        switch (computeValue(context)) {
            case 0:
                hashMap.put("compress_quality", "10");
                hashMap.put("network_type", "wifi");
                break;
            case 1:
                hashMap.put("compress_quality", "8");
                hashMap.put("network_type", "2g");
                break;
            case 2:
                hashMap.put("compress_quality", "8");
                hashMap.put("network_type", "3g");
                break;
            default:
                hashMap.put("compress_quality", "8");
                break;
        }
        hashMap.put("deviceId", buildText(context));
        hashMap.put("device_model", buildText6());
        hashMap.put("device_os", buildText5());
        hashMap.put("pre_recorder", MRadarSdk.IsAdvance ? "1" : "0");
        hashMap.put("app_version", buildText2(context));
        if (MRadarSdk.IsLocation) {
            hashMap.put("coordinate", buildText4(context));
        }
        return hashMap;
    }

    /* renamed from: b */
    public static boolean checkCondition(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE)).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
    }

    /* renamed from: c */
    protected static int computeValue(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE)).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.getType() != 1) {
            return (activeNetworkInfo.getSubtype() == 1 || activeNetworkInfo.getSubtype() == 4 || activeNetworkInfo.getSubtype() == 2) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: f */
    private static String buildText2(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: g */
    private static String buildText(Context context) {
        return ((TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE)).getDeviceId();
    }

    /* renamed from: a */
    private static String buildText6() {
        return Build.MODEL.replaceAll(" ", "_");
    }

    /* renamed from: b */
    private static String buildText5() {
        return Build.VERSION.RELEASE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static double computeValue2(byte[] bArr, int i) {
        int i2 = 0;
        float f = 0.0f;
        int i3 = i >> 3;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < i3; i4++) {
            short s = (short) (((short) (bArr[(i4 << 3) + 1] << 8)) | (bArr[i4 << 3] & 255));
            f2 += i2 * i2;
            f += ((s >> 15) ^ s) - (s >> 15);
        }
        float f3 = f / i3;
        return Math.min(Math.log10(((f2 / i3) - (f3 * f3)) + 1.0f), 8.0d) / 8.0d;
    }

    /* renamed from: d */
    public static String buildText4(Context context) {
        Location lastKnownLocation;
        LocationManager locationManager = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        Criteria criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_FINE);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setCostAllowed(false);
        criteria.setPowerRequirement(Criteria.POWER_LOW);
        String bestProvider = locationManager.getBestProvider(criteria, true);
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            return  "(-1,-1)";
        }
        if (bestProvider != null && (lastKnownLocation = locationManager.getLastKnownLocation(bestProvider)) != null) {
            double latitude = lastKnownLocation.getLatitude();
            double longitude = lastKnownLocation.getLongitude();
            return "(" + computeValue3(latitude, 2) + "," + computeValue3(longitude, 2) + ")";
        }
        return "(-1,-1)";
    }

    /* renamed from: a */
    public static double computeValue3(double d, int i) {
        if (i >= 0) {
            int i2 = 1;
            for (int i3 = 0; i3 < i; i3++) {
                i2 *= 10;
            }
            return Math.round(i2 * d) / i2;
        }
        return d;
    }

    /* renamed from: e */
    public static String buildText3(Context context) {
        return "http://" + context.getSharedPreferences("ip", 0).getString("default", MRadarSdk.ip);
    }

    /* renamed from: a */
    public static boolean loadPreferenceValue(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("ip", 0).edit();
        edit.putString("default", str);
        MRadarSdk.IsLocation = true;

        return edit.commit();
    }
}