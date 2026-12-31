package com.sds.android.sdk.core.p058b;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Debug;
import com.sds.android.sdk.lib.request.BaseResult;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.LogUtils;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

public class ExceptionReporter {

    public interface ReportCallback {
        void onReportFinished(boolean success);
    }

    public static void setDefaultUncaughtExceptionHandler(final Context context, final String action) {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable th) {
                th.printStackTrace();
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                String stackTrace = stringWriter.toString();
                android.util.Log.e("ExceptionReporter", "TTPod_Crash_Exception:\n" + stackTrace);
                if (context != null && EnvironmentUtils.DeviceConfig.isConnected()) {
                    Intent intent = new Intent(action);
                    intent.putExtra("android.intent.extra.SUBJECT", th.toString());
                    intent.putExtra("android.intent.extra.TEXT", stackTrace);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
                System.exit(0);
            }
        });
    }

    public static void reportException(String name, String message, final ReportCallback callback) {
        try {
            ExceptionReportAPI.createReportRequest(buildReportParams(name, message)).executeAsync(new RequestCallback<BaseResult>() {
                @Override
                public void onRequestSuccess(BaseResult baseResult) {
                    callback.onReportFinished(baseResult.isSuccess());
                }

                @Override
                public void onRequestFailure(BaseResult baseResult) {
                    callback.onReportFinished(baseResult.isSuccess());
                }
            });
        } catch (Exception e) {
            callback.onReportFinished(false);
            e.printStackTrace();
        }
    }

    private static HashMap<String, Object> buildReportParams(String name, String message) {
        HashMap<String, Object> params = new HashMap<>();
        params.put("time", getCurrentTime());
        params.put("package", EnvironmentUtils.getAppPackageName());
        params.put("v", EnvironmentUtils.AppConfig.getAppVersion());
        params.put("f", "f" + EnvironmentUtils.AppConfig.getChannelType());
        params.put("mid", Build.MANUFACTURER + "#" + Build.MODEL);
        params.put("splus", Build.VERSION.RELEASE);
        params.put("s", EnvironmentUtils.UUIDConfig.getUuidMaps().get("s"));
        params.put("rom", Build.PRODUCT);
        params.put("build", "#" + EnvironmentUtils.AppConfig.getBuild());
        params.put("memory", getMemoryInfo());
        params.put("message", message);
        params.put("name", name);
        return params;
    }

    private static String getMemoryInfo() {
        DecimalFormat decimalFormat = new DecimalFormat("0.000");
        return "Runtime:{total:" + decimalFormat.format(Runtime.getRuntime().totalMemory() / 1048576.0d) + ",free:" + decimalFormat.format(Runtime.getRuntime().freeMemory() / 1048576.0d) + ",max:" + decimalFormat.format(Runtime.getRuntime().maxMemory() / 1048576.0d) + "},HeapAllocated:" + decimalFormat.format(Debug.getNativeHeapAllocatedSize() / 1048576.0d);
    }

    private static String getCurrentTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
}
