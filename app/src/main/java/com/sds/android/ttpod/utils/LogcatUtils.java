package com.sds.android.ttpod.utils;

import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.sds.android.ttpod.a.n */
/* loaded from: classes.dex */
public class LogcatUtils {

    /* renamed from: a */
    private static String logFilePath;

    /* renamed from: a */
    public static void startLogcat() {
        List<String> buildLogcatCommand = buildLogcatCommand();
        try {
            Runtime.getRuntime().exec((String[]) buildLogcatCommand.toArray(new String[buildLogcatCommand.size()]));
        } catch (IOException e) {
            LogUtils.debug("LOGCAT", "something wrong with logcat");
        }
    }

    /* renamed from: d */
    private static List<String> buildLogcatCommand() {
        logFilePath = FilenameUtils.generateLogFilePath();
        ArrayList arrayList = new ArrayList(Arrays.asList("logcat", "-dv", "time", "-f"));
        arrayList.add(logFilePath);
        arrayList.add("&");
        return arrayList;
    }

    /* renamed from: b */
    public static String getLogFilePath() {
        return logFilePath;
    }

    /* renamed from: c */
    public static void clearLogs() {
        String m5309a = TTPodConfig.getTTPodLog();
        String[] list = new File(m5309a).list();
        int length = list != null ? list.length : 0;
        for (int i = 0; i < length; i++) {
            FileUtils.exists(m5309a + File.separator + list[i]);
        }
    }
}
