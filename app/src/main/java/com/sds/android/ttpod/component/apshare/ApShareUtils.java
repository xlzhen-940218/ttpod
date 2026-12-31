package com.sds.android.ttpod.component.apshare;

import android.os.SystemClock;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.ttpod.adapter.p069a.Velocity;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.List;
import java.util.Properties;

/* renamed from: com.sds.android.ttpod.component.apshare.a */
/* loaded from: classes.dex */
public class ApShareUtils {

    /* renamed from: a */
    private static boolean isEnabled = false;

    /* renamed from: b */
    private static boolean isEnabled2 = false;

    /* renamed from: c */
    private static String text;

    /* renamed from: a */
    public static String buildText4(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    /* renamed from: a */
    public static String buildText3(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(63);
        if (lastIndexOf > 0) {
            str = str.substring(0, lastIndexOf);
        }
        int lastIndexOf2 = str.lastIndexOf(File.separatorChar);
        return lastIndexOf2 >= 0 ? str.substring(lastIndexOf2 + 1) : str;
    }

    /* renamed from: b */
    public static String buildText(String str) {
        int lastIndexOf;
        String buildText3 = buildText3(str);
        return (buildText3.length() <= 0 || (lastIndexOf = buildText3.lastIndexOf(46)) < 0) ? "" : buildText3.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    public static String buildText2(String str, String str2) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("([{/\\\\:*?\"<>|}\\u0000-\\u001f\\uD7B0-\\uFFFF]+)", str2);
    }

    /* renamed from: a */
    public static void handleOutputStream(OutputStream outputStream, TransmittableMediaItem transmittableMediaItem) {
        transmittableMediaItem.getMediaItem();
        PrintWriter printWriter = new PrintWriter(outputStream);
        printWriter.println(JSONUtils.toJson(new ExchangedItem(transmittableMediaItem)));
        printWriter.flush();
    }

    /* renamed from: a */
    public static TransmittableMediaItem getTransmittableMediaItem2(BufferedReader bufferedReader) {
        new Properties();
        try {
            return ((ExchangedItem) JSONUtils.fromJson(bufferedReader.readLine(), ExchangedItem.class)).getTransmittableMediaItem();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static void handleTransmittableMediaItemList(List<TransmittableMediaItem> list, TransmittableMediaItem transmittableMediaItem, long j) {
        TransmittableMediaItem getTransmittableMediaItem = getTransmittableMediaItem(list, transmittableMediaItem.getMediaItem().getID());
        if (getTransmittableMediaItem != null) {
            Velocity getVelocity = getTransmittableMediaItem.getVelocity();
            if (getVelocity == null) {
                getVelocity = new Velocity(SystemClock.uptimeMillis());
                getTransmittableMediaItem.setVelocity(getVelocity);
            }
            getTransmittableMediaItem.setStateType(TransmittableMediaItem.StateType.TRANSMITTING);
            getTransmittableMediaItem.setStateValue((int) ((100 * j) / getTransmittableMediaItem.getMediaItem().getSize()));
            getVelocity.buildText(j, SystemClock.uptimeMillis());
        }
    }

    /* renamed from: a */
    public static TransmittableMediaItem getTransmittableMediaItem(List<TransmittableMediaItem> list, String str) {
        if (list != null) {
            for (TransmittableMediaItem transmittableMediaItem : list) {
                if (transmittableMediaItem.getMediaItem().getID().equals(str)) {
                    return transmittableMediaItem;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static MediaItem getMediaItem(MediaItem mediaItem) {
        MediaItem mediaItem2 = new MediaItem(mediaItem.getID(), 0L, mediaItem.getLocalDataSource(), "", mediaItem.getTitle(), mediaItem.getArtist(), mediaItem.getAlbum(), "", "", mediaItem.getMimeType(), 0, mediaItem.getDuration(), 0, 0, 0, 0, 0, 0, "", 0, 0, 0L, 0L, 0L, false, "", "");
        mediaItem2.setSize(mediaItem.getSize());
        return mediaItem2;
    }

    /* renamed from: a */
    public static void setIsEnabled(boolean z) {
        isEnabled = z;
    }

    /* renamed from: b */
    public static void setIsEnabled2(boolean z) {
        isEnabled2 = z;
    }

    /* renamed from: a */
    public static void handleWifiAPManager(WifiAPManager wifiAPManager) {
        if (wifiAPManager != null) {
            if (isEnabled) {
                wifiAPManager.performAction2();
            } else {
                wifiAPManager.performAction3();
            }
            wifiAPManager.updateContent2(isEnabled2);
        }
    }

    /* renamed from: c */
    public static void setTextValue(String str) {
        text = str;
    }

    /* renamed from: a */
    public static String getTextValue() {
        return text;
    }
}
