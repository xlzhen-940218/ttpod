package com.sds.android.ttpod.framework.p106a;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RemoteViews;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.media.player.PlayStatus;

/* renamed from: com.sds.android.ttpod.framework.a.k */
/* loaded from: classes.dex */
public class NotificationUtils {

    public static final String CHANNEL_ID_PLAYBACK = "ttpod_playback_channel";

    public static void initNotificationChannels(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                NotificationManager nm = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
                if (nm != null && nm.getNotificationChannel(CHANNEL_ID_PLAYBACK) == null) {
                    NotificationChannel channel = new NotificationChannel(
                            CHANNEL_ID_PLAYBACK,
                            "Playback",
                            NotificationManager.IMPORTANCE_LOW
                    );
                    channel.setDescription("Music playback controls");
                    channel.setSound(null, null);
                    channel.enableVibration(false);
                    nm.createNotificationChannel(channel);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static long lastNotifyTime = 0;

    /* renamed from: b */
    private static final SparseIntArray notificationIds = new SparseIntArray();

    static {
        notificationIds.put(0, 0);
        notificationIds.put(1, 1);
        notificationIds.put(-1, -1);
        notificationIds.put(2, 2);
        notificationIds.put(-2, -2);
    }

    /* renamed from: a */
    public static Notification createNotification(Context context, int i, CharSequence charSequence, CharSequence charSequence2, Bitmap bitmap, PendingIntent pendingIntent) {
        return createNotification(context, i, charSequence, charSequence2, bitmap, 0L, pendingIntent);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Notification createNotification(Context context, int i, CharSequence charSequence, CharSequence charSequence2, Bitmap bitmap, long j, PendingIntent pendingIntent) {
        Bitmap bitmap2 = null;
        NotificationBuilder notificationBuilder = new NotificationBuilder(context);
        if (bitmap != null) {
            try {
                bitmap2 = BitmapUtils.blurBitmap(bitmap, DisplayUtils.dp2px(64));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (bitmap2 == null && i != 0) {
                bitmap2 = BitmapFactory.decodeResource(context.getResources(), i);
            }
            if (!SDKVersionUtils.sdkThan11()) {
                notificationBuilder.setContentTitle(charSequence);
                notificationBuilder.setContentText(charSequence2);
                notificationBuilder.setLargeIcon(bitmap2);
            } else {
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notification_default);
                remoteViews.setTextViewText(R.id.textview_title, charSequence);
                remoteViews.setTextColor(R.id.textview_title, NotificationBuilder.getNotificationTextColor());
                remoteViews.setTextViewText(R.id.textview_sub_title, charSequence2);
                remoteViews.setTextColor(R.id.textview_sub_title, NotificationBuilder.getNotificationTextColor());
                remoteViews.setImageViewBitmap(R.id.imgview_largeicon, bitmap2);
                notificationBuilder.setContent(remoteViews);
            }
            notificationBuilder.setSmallIcon(i);
            notificationBuilder.setContentIntent(pendingIntent);
            notificationBuilder.setWhen(j);
            return notificationBuilder.build();
        }
        bitmap2 = bitmap;
        if (bitmap2 == null) {
            bitmap2 = BitmapFactory.decodeResource(context.getResources(), i);
        }
        if (!SDKVersionUtils.sdkThan11()) {
        }
        notificationBuilder.setSmallIcon(i);
        notificationBuilder.setContentIntent(pendingIntent);
        notificationBuilder.setWhen(j);
        return notificationBuilder.build();
    }

    /* renamed from: a */
    public static Notification createPlayerNotification(Context context, PlayStatus playStatus, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, PendingIntent pendingIntent5) {
        NotificationBuilder notificationBuilder = new NotificationBuilder(context);
        notificationBuilder.setSmallIcon(R.drawable.img_notification_tickericon);
        notificationBuilder.setContentIntent(pendingIntent);
        if (lastNotifyTime <= 0) {
            lastNotifyTime = System.currentTimeMillis();
        }
        notificationBuilder.setWhen(lastNotifyTime);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notification_play);
        remoteViews.setTextViewText(R.id.title, charSequence);
        if (NotificationBuilder.getNotificationTitleColor() != 0) {
            remoteViews.setTextColor(R.id.title, NotificationBuilder.getNotificationTitleColor());
        }
        remoteViews.setTextViewText(R.id.text, charSequence2);
        if (NotificationBuilder.getNotificationTextColor() != 0) {
            remoteViews.setTextColor(R.id.text, NotificationBuilder.getNotificationTextColor());
        }
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(R.id.imageview_notification_play, bitmap);
        }
        notificationBuilder.setContent(remoteViews);
        if (SDKVersionUtils.sdkThan14()) {
            remoteViews.setViewVisibility(R.id.control_bar, View.VISIBLE);
            remoteViews.setViewVisibility(R.id.button_previous_notification_play, Preferences.isShowPreviousInNotificationEnabled() ? View.VISIBLE : View.GONE);
            remoteViews.setViewVisibility(R.id.button_exit_notification_play, Preferences.isShowCloseInNotificationEnabled() ? View.VISIBLE : View.GONE);
            if (playStatus == PlayStatus.STATUS_PLAYING) {
                remoteViews.setViewVisibility(R.id.button_play_notification_play, View.GONE);
                remoteViews.setViewVisibility(R.id.button_pause_notification_play, View.VISIBLE);
                remoteViews.setOnClickPendingIntent(R.id.button_pause_notification_play, pendingIntent3);
            } else {
                remoteViews.setViewVisibility(R.id.button_pause_notification_play, View.GONE);
                remoteViews.setViewVisibility(R.id.button_play_notification_play, View.VISIBLE);
                remoteViews.setOnClickPendingIntent(R.id.button_play_notification_play, pendingIntent3);
            }
            remoteViews.setOnClickPendingIntent(R.id.button_previous_notification_play, pendingIntent2);
            remoteViews.setOnClickPendingIntent(R.id.button_next_notification_play, pendingIntent4);
            remoteViews.setOnClickPendingIntent(R.id.button_exit_notification_play, pendingIntent5);
        }
        RemoteViews remoteViews2 = null;
        if (SDKVersionUtils.sdkThan16()) {
            remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.notification_play_hasjellybean);
            if (charSequence != null) {
                remoteViews2.setTextViewText(R.id.title, charSequence);
                if (NotificationBuilder.getNotificationTitleColor() != 0) {
                    remoteViews2.setTextColor(R.id.title, NotificationBuilder.getNotificationTitleColor());
                }
                remoteViews2.setTextViewText(R.id.text, charSequence2);
                if (NotificationBuilder.getNotificationTextColor() != 0) {
                    remoteViews2.setTextColor(R.id.text, NotificationBuilder.getNotificationTextColor());
                }
                remoteViews2.setTextViewText(R.id.text2, charSequence3);
                if (NotificationBuilder.getNotificationTextColor() != 0) {
                    remoteViews2.setTextColor(R.id.text2, NotificationBuilder.getNotificationTextColor());
                }
            }
            if (bitmap != null) {
                remoteViews2.setImageViewBitmap(R.id.imageview_notification_play_hasjellybean, bitmap);
            }
            if (playStatus == PlayStatus.STATUS_PLAYING) {
                remoteViews2.setViewVisibility(R.id.button_play_notification_play_hasjellybean, View.GONE);
                remoteViews2.setViewVisibility(R.id.button_pause_notification_play_hasjellybean, View.VISIBLE);
                remoteViews2.setOnClickPendingIntent(R.id.button_pause_notification_play_hasjellybean, pendingIntent3);
            } else {
                remoteViews2.setViewVisibility(R.id.button_pause_notification_play_hasjellybean, View.GONE);
                remoteViews2.setViewVisibility(R.id.button_play_notification_play_hasjellybean, View.VISIBLE);
                remoteViews2.setOnClickPendingIntent(R.id.button_play_notification_play_hasjellybean, pendingIntent3);
            }
            remoteViews2.setOnClickPendingIntent(R.id.button_previous_notification_play_hasjellybean, pendingIntent2);
            remoteViews2.setOnClickPendingIntent(R.id.button_next_notification_play_hasjellybean, pendingIntent4);
            remoteViews2.setOnClickPendingIntent(R.id.button_exit_notification_play_hasjellybean, pendingIntent5);
            remoteViews2.setViewVisibility(R.id.button_previous_notification_play_hasjellybean, Preferences.isShowPreviousInNotificationEnabled() ? View.VISIBLE : View.GONE);
            remoteViews2.setViewVisibility(R.id.button_exit_notification_play_hasjellybean, Preferences.isShowCloseInNotificationEnabled() ? View.VISIBLE : View.GONE);
            notificationBuilder.setTickerContent(remoteViews2);
        }
        Notification build = notificationBuilder.build();
        if (SDKVersionUtils.sdkThan16()) {
            build.priority = notificationIds.get(Preferences.getNotificationPriority());
            if (build.bigContentView == null) {
                build.bigContentView = remoteViews2;
            }
        }
        return build;
    }

    /* renamed from: a */
    public static void notify(int i, Notification notification) {
        ((NotificationManager) BaseApplication.getApplication().getSystemService(Context.NOTIFICATION_SERVICE)).notify(i, notification);
    }

    /* renamed from: a */
    public static void cancel(int i) {
        try {
            ((NotificationManager) BaseApplication.getApplication().getSystemService(Context.NOTIFICATION_SERVICE)).cancel(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void cancelPlayerNotification() {
        cancel(15121750);
        cancel(15121730);
        cancel(15121740);
    }
}
