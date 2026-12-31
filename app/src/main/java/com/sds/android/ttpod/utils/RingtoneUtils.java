package com.sds.android.ttpod.utils;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;

import java.io.File;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: com.sds.android.ttpod.a.q */
/* loaded from: classes.dex */
public final class RingtoneUtils {

    /* renamed from: a */
    private static HashMap<String, String> EXTRA_MIME_TYPES = new HashMap<>();

    static {
        EXTRA_MIME_TYPES.put("flac", "audio/flac");
        EXTRA_MIME_TYPES.put("ape", "audio/ape");
        EXTRA_MIME_TYPES.put("ogg", "audio/ogg");
    }

    /* renamed from: a */
    private static boolean isSupportedMimeType(String str) {
        return str != null && (str.startsWith("audio") || str.startsWith("video/3gpp"));
    }

    /* renamed from: a */
    public static int setRingtone(Context context, String str, int i) {
        LogUtils.info("RingtoneUtils", "setRingtone mediaPath=%s type=%d", str, Integer.valueOf(i));
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            String absolutePath = file.getAbsolutePath();
            String lowerCase = FileUtils.getSuffix(absolutePath).toLowerCase();
            String mimeTypeFromExtension = EXTRA_MIME_TYPES.get(lowerCase) != null ? EXTRA_MIME_TYPES.get(lowerCase) : MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
            LogUtils.info("RingtoneUtils", "setRingtone absPath=%s mimeType=%s", absolutePath, mimeTypeFromExtension);
            if (isSupportedMimeType(mimeTypeFromExtension)) {
                long queryMediaId = queryMediaId(context, str);
                LogUtils.info("RingtoneUtils", "setRingtone id=%d", Long.valueOf(queryMediaId));
                if (queryMediaId > 0) {
                    return updateRingtoneMedia(context, i, absolutePath, queryMediaId);
                }
                return insertRingtoneMedia(context, file, i);
            }
        }
        LogUtils.info("RingtoneUtils", "setRingtone fail");
        return 2;
    }

    /* renamed from: a */
    private static int updateRingtoneMedia(Context context, int i, String str, long j) {
        Uri contentUriForPath = MediaStore.Audio.Media.getContentUriForPath(str);
        LogUtils.info("RingtoneUtils", "updateMedia uri=%s", contentUriForPath.toString());
        int update = context.getContentResolver().update(contentUriForPath, buildMediaContentValues(i, new File(str)), "_data=?", new String[]{str});
        Uri withAppendedId = ContentUris.withAppendedId(contentUriForPath, j);
        LogUtils.info("RingtoneUtils", "updateMedia uriWithId=%s updatedRows=%d", withAppendedId.toString(), Integer.valueOf(update));
        RingtoneManager.setActualDefaultRingtoneUri(context, i, withAppendedId);
        Ringtone ringtone = RingtoneManager.getRingtone(context, withAppendedId);
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(ringtone != null);
        objArr[1] = ringtone != null ? ringtone.getTitle(context) : "_null_";
        LogUtils.info("RingtoneUtils", "updateMedia ringtone!=null_%b title=%s", objArr);
        return ringtone != null ? 1 : 2;
    }

    /* renamed from: a */
    private static int insertRingtoneMedia(Context context, File file, int i) {
        try {
            Uri insert = context.getContentResolver().insert(MediaStore.Audio.Media.getContentUriForPath(file.getAbsolutePath()), buildMediaContentValues(i, file));
            RingtoneManager.setActualDefaultRingtoneUri(context, i, insert);
            Ringtone ringtone = RingtoneManager.getRingtone(context, insert);
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(ringtone != null);
            LogUtils.info("RingtoneUtils", "insertMedia ringtone!=null_%b", objArr);
            return ringtone != null ? 1 : 3;
        } catch (Exception e) {
            LogUtils.info("RingtoneUtils", "insertMedia exception=%s", e.toString());
            e.printStackTrace();
            return 3;
        }
    }

    /* renamed from: a */
    private static ContentValues buildMediaContentValues(int i, File file) {
        ContentValues contentValues = new ContentValues();
        switch (i) {
            case 2:
                contentValues.put("is_notification", (Boolean) true);
                break;
            case 3:
            case 5:
            case 6:
            default:
                contentValues.put("is_ringtone", (Boolean) true);
                break;
            case 4:
                contentValues.put("is_alarm", (Boolean) true);
                break;
            case 7:
                contentValues.put("is_ringtone", (Boolean) true);
                contentValues.put("is_notification", (Boolean) true);
                contentValues.put("is_alarm", (Boolean) true);
                break;
        }
        String name = file.getName();
        contentValues.put("_data", file.getAbsolutePath());
        contentValues.put("title", name.substring(0, name.lastIndexOf(".")));
        contentValues.put("_size", Long.valueOf(file.length()));
        contentValues.put("mime_type", "audio/" + name.substring(name.lastIndexOf(".") + 1));
        return contentValues;
    }

    /* renamed from: a */
    private static long queryMediaId(Context context, String str) {
        long j;
        Cursor query = context.getContentResolver().query(MediaStore.Audio.Media.getContentUriForPath(str), new String[]{"_id"}, "Upper(_data)=?", new String[]{str.toUpperCase(Locale.US)}, "_id");
        if (query == null) {
            return 0L;
        }
        if (!query.moveToFirst()) {
            j = 0;
        } else {
            j = query.getLong(0);
        }
        query.close();
        return j;
    }
}
