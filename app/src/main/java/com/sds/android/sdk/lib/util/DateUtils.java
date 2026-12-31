package com.sds.android.sdk.lib.util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {

    private static final String[] DATE_FORMATS = new String[]{
            "yyyy-MM-dd",
            "yyyy-MM-dd-HH",
            "yyyy-MM-dd-HH-mm",
            "yyyy-MM-dd-HH-mm-ss"
    };

    public static String formatCurrentDate(int formatIndex) {
        return formatDate(new Date(), formatIndex, "");
    }

    public static String formatCurrentDate(int formatIndex, String separator) {
        return formatDate(new Date(), formatIndex, separator);
    }

    private static String formatDate(Date date, int formatIndex, String separator) {
        return getDateFormat(formatIndex, separator).format(date);
    }

    private static SimpleDateFormat getDateFormat(int formatIndex, String separator) {
        if (formatIndex >= 0 && formatIndex < DATE_FORMATS.length) {
            String pattern = DATE_FORMATS[formatIndex];
            if (separator != null) {
                pattern = pattern.replace("-", separator);
            }
            return new SimpleDateFormat(pattern);
        }
        throw new AssertionError();
    }

    public static String formatDuration(long durationMillis) {
        String minuteStr;
        String secondStr;
        int minutes = 0;
        int seconds = (int) (durationMillis / 1000);
        if (seconds > 60) {
            minutes = seconds / 60;
            seconds %= 60;
        }
        if (minutes / 10 == 0) {
            minuteStr = "0" + minutes;
        } else {
            minuteStr = "" + minutes;
        }
        if (seconds / 10 == 0) {
            secondStr = "0" + seconds;
        } else if (seconds == 60) {
            minuteStr = "" + minutes + 1;
            secondStr = "00";
        } else {
            secondStr = "" + seconds;
        }
        return minuteStr + ":" + secondStr;
    }
}
