package com.sds.android.ttpod.framework.p106a;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import android.os.Build;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.R;

@SuppressLint({"NewApi"})
/* renamed from: com.sds.android.ttpod.framework.a.j */
/* loaded from: classes.dex */
public class NotificationBuilder {

    /* renamed from: a */
    private static boolean colorsInitialized = false;

    /* renamed from: b */
    private static int titleColor;

    /* renamed from: c */
    private static int textColor;

    /* renamed from: A */
    private final Object nativeBuilder;

    /* renamed from: d */
    private Context context;

    /* renamed from: f */
    private int icon;

    /* renamed from: g */
    private int iconLevel;

    /* renamed from: h */
    private int number;

    /* renamed from: i */
    private int flags;

    /* renamed from: j */
    private int defaults;

    /* renamed from: k */
    private CharSequence contentTitle;

    /* renamed from: l */
    private CharSequence contentText;

    /* renamed from: m */
    private PendingIntent contentIntent;

    /* renamed from: n */
    private RemoteViews contentView;

    /* renamed from: o */
    private PendingIntent deleteIntent;

    /* renamed from: p */
    private PendingIntent fullScreenIntent;

    /* renamed from: q */
    private CharSequence tickerText;

    /* renamed from: r */
    private RemoteViews tickerView;

    /* renamed from: s */
    private Uri sound;

    /* renamed from: u */
    private long[] vibrate;

    /* renamed from: v */
    private int ledARGB;

    /* renamed from: w */
    private int ledOnMS;

    /* renamed from: x */
    private int ledOffMS;

    /* renamed from: y */
    private int progressMax;

    /* renamed from: z */
    private int progress;

    /* renamed from: e */
    private long when = System.currentTimeMillis();

    /* renamed from: t */
    private int audioStreamType = -1;

    public NotificationBuilder(Context context) {
        this.context = context;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationUtils.initNotificationChannels(context);
            this.nativeBuilder = new Notification.Builder(context, NotificationUtils.CHANNEL_ID_PLAYBACK);
        } else if (SDKVersionUtils.sdkThan11()) {
            this.nativeBuilder = new Notification.Builder(context);
        } else {
            this.nativeBuilder = null;
        }
        initNotificationColors(context);
    }

    /* renamed from: a */
    public NotificationBuilder setWhen(long j) {
        this.when = j;
        if (this.nativeBuilder != null) {
            ((Notification.Builder) this.nativeBuilder).setWhen(j);
        }
        return this;
    }

    /* renamed from: a */
    public NotificationBuilder setSmallIcon(int i) {
        this.icon = i;
        if (this.nativeBuilder != null && i != 0) {
            ((Notification.Builder) this.nativeBuilder).setSmallIcon(i);
        }
        return this;
    }

    /* renamed from: a */
    public NotificationBuilder setContentTitle(CharSequence charSequence) {
        this.contentTitle = charSequence;
        if (this.nativeBuilder != null) {
            ((Notification.Builder) this.nativeBuilder).setContentTitle(charSequence);
        }
        return this;
    }

    /* renamed from: b */
    public NotificationBuilder setContentText(CharSequence charSequence) {
        this.contentText = charSequence;
        if (this.nativeBuilder != null) {
            ((Notification.Builder) this.nativeBuilder).setContentText(charSequence);
        }
        return this;
    }

    /* renamed from: a */
    public NotificationBuilder setContent(RemoteViews remoteViews) {
        this.contentView = remoteViews;
        if (this.nativeBuilder != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                ((Notification.Builder) this.nativeBuilder).setCustomContentView(remoteViews);
            } else {
                ((Notification.Builder) this.nativeBuilder).setContent(remoteViews);
            }
        }
        return this;
    }

    /* renamed from: b */
    public NotificationBuilder setTickerContent(RemoteViews remoteViews) {
        this.tickerView = remoteViews;
        if (this.nativeBuilder != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                ((Notification.Builder) this.nativeBuilder).setCustomBigContentView(remoteViews);
            }
        }
        return this;
    }

    /* renamed from: a */
    public NotificationBuilder setContentIntent(PendingIntent pendingIntent) {
        this.contentIntent = pendingIntent;
        if (this.nativeBuilder != null) {
            ((Notification.Builder) this.nativeBuilder).setContentIntent(pendingIntent);
        }
        return this;
    }

    /* renamed from: a */
    public NotificationBuilder setLargeIcon(Bitmap bitmap) {
        if (this.nativeBuilder != null) {
            ((Notification.Builder) this.nativeBuilder).setLargeIcon(bitmap);
        }
        return this;
    }

    /* renamed from: a */
    public Notification build() {
        Notification buildLegacyNotification;
        if (this.nativeBuilder != null) {
            if (this.icon != 0) {
                ((Notification.Builder) this.nativeBuilder).setSmallIcon(this.icon);
            } else {
                ((Notification.Builder) this.nativeBuilder).setSmallIcon(R.drawable.img_notification_tickericon);
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                buildLegacyNotification = ((Notification.Builder) this.nativeBuilder).build();
            } else {
                buildLegacyNotification = ((Notification.Builder) this.nativeBuilder).getNotification();
            }
        } else {
            buildLegacyNotification = buildLegacyNotification();
        }
        if (this.icon != 0) {
            buildLegacyNotification.icon = this.icon;
            buildLegacyNotification.iconLevel = this.iconLevel;
        }
        return buildLegacyNotification;
    }

    /* renamed from: d */
    private Notification buildLegacyNotification() {
        Notification notification = new Notification();
        //notification.setLatestEventInfo(this.context, this.contentTitle, this.contentText, this.contentIntent);
        notification.when = this.when;
        notification.number = this.defaults;
        notification.icon = this.number;
        notification.iconLevel = this.flags;
        notification.tickerText = this.tickerText;
        if (this.contentView != null) {
            notification.contentView = this.contentView;
        }
        if (this.tickerView != null) {
            notification.tickerView = this.tickerView;
        }
        notification.deleteIntent = this.deleteIntent;
        if (SDKVersionUtils.sdkThan9()) {
            notification.fullScreenIntent = this.fullScreenIntent;
        }
        notification.sound = this.sound;
        notification.audioStreamType = this.audioStreamType;
        notification.vibrate = this.vibrate;
        notification.ledARGB = this.ledARGB;
        notification.ledOnMS = this.ledOnMS;
        notification.ledOffMS = this.ledOffMS;
        notification.defaults = this.progressMax;
        notification.flags = this.progress;
        if (this.ledOnMS != 0 && this.ledOffMS != 0) {
            notification.flags |= 1;
        }
        if ((this.progressMax & 4) != 0) {
            notification.flags |= 1;
        }
        return notification;
    }

    /* renamed from: a */
    private static void extractNotificationColors(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (viewGroup.getChildAt(i) instanceof TextView) {
                TextView textView = (TextView) viewGroup.getChildAt(i);
                String obj = textView.getText().toString();
                if ("{notification_title_test_tag}".equals(obj)) {
                    titleColor = textView.getTextColors().getDefaultColor();
                } else if ("{notification_text_test_tag}".equals(obj)) {
                    textColor = textView.getTextColors().getDefaultColor();
                }
            } else if (viewGroup.getChildAt(i) instanceof ViewGroup) {
                extractNotificationColors((ViewGroup) viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: a */
    private static void initNotificationColors(Context context) {
        if (!colorsInitialized) {
            try {
                Notification notification = new Notification();
                //notification.setLatestEventInfo(context, "{notification_title_test_tag}", "{notification_text_test_tag}", null);
                LinearLayout linearLayout = new LinearLayout(context);
                if (notification.contentView != null) {
                    extractNotificationColors((ViewGroup) notification.contentView.apply(context, linearLayout));
                }
                linearLayout.removeAllViews();
                colorsInitialized = true;
            } catch (Exception e) {
                colorsInitialized = false;
            }
        }
    }

    /* renamed from: b */
    public static int getNotificationTitleColor() {
        return titleColor;
    }

    /* renamed from: c */
    public static int getNotificationTextColor() {
        return textColor;
    }
}
