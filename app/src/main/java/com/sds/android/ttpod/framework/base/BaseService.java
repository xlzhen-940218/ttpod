package com.sds.android.ttpod.framework.base;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.pm.ServiceInfo;
import android.os.Build;

/* loaded from: classes.dex */
public abstract class BaseService extends Service {

    private NotificationManager notificationManager;

    private void initNotificationManager() {
        this.notificationManager = (NotificationManager) getSystemService("notification");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void startForegroundNotification(int i, Notification notification) {
        if (notification == null) {
            return;
        }
        notification.flags |= 2;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                startForeground(i, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
            } else {
                startForeground(i, notification);
            }
        } catch (Throwable e) {
            e.printStackTrace();
            try {
                if (this.notificationManager != null) {
                    this.notificationManager.notify(i, notification);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void cancelNotification(int i) {
        try {
            stopForeground(true);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        initNotificationManager();
    }
}
