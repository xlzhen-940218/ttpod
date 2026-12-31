package com.sds.android.ttpod.framework.support.appwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetProvider;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.RemoteViews;
import com.sds.android.cloudapi.ttpod.data.FeedbackItem;
import com.sds.android.sdk.lib.util.BitmapUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.ReceiverUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportService;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.framework.support.p134a.Player;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;
import com.sds.android.ttpod.media.text.TTTextUtils;
import java.io.File;

/* loaded from: classes.dex */
public abstract class AppWidgetProviderBase extends AppWidgetProvider {

    /* renamed from: a */
    private static volatile boolean isProgressUpdating;

    /* renamed from: c */
    private static final WidgetInfo[] WIDGET_INFOS = {new WidgetInfo(R.layout.appwidget_main_4x1, "com.sds.android.ttpod.component.appwidget.DesktopPlayer1"), new WidgetInfo(R.layout.appwidget_main_4x2, "com.sds.android.ttpod.component.appwidget.DesktopPlayer2"), new WidgetInfo(R.layout.appwidget_main_4x4, "com.sds.android.ttpod.component.appwidget.DesktopPlayer4"), new WidgetInfo(R.layout.appwidget_main_5x1, "com.sds.android.ttpod.component.appwidget.DesktopPlayer5x1"), new WidgetInfo(R.layout.appwidget_main_5x2, "com.sds.android.ttpod.component.appwidget.DesktopPlayer5x2")};

    /* renamed from: d */
    private static Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private static Runnable progressRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.appwidget.AppWidgetProviderBase.2
        @Override // java.lang.Runnable
        public void run() {
            Player m2611e = Player.getInstance();
            if (m2611e.getPlayStatus() != PlayStatus.STATUS_PLAYING) {
                boolean unused = AppWidgetProviderBase.isProgressUpdating = false;
                return;
            }
            MediaItem m2606g = m2611e.getMediaItem();
            if (m2606g == null || m2606g.isNull()) {
                boolean unused2 = AppWidgetProviderBase.isProgressUpdating = false;
                return;
            }
            AppWidgetProviderBase.updateProgress(m2611e.getPlayPosition(), m2606g.getDuration().intValue(), m2611e.getBufferPercent());
            boolean unused3 = AppWidgetProviderBase.isProgressUpdating = true;
            AppWidgetProviderBase.mainHandler.postDelayed(this, 1000L);
        }
    };

    /* renamed from: b */
    private Handler widgetHandler = new Handler(Looper.myLooper()) { // from class: com.sds.android.ttpod.framework.support.appwidget.AppWidgetProviderBase.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Process.killProcess(Process.myPid());
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.framework.support.appwidget.AppWidgetProviderBase$a */
    /* loaded from: classes.dex */
    public static final class WidgetInfo {

        /* renamed from: a */
        private int layoutResId;

        /* renamed from: b */
        private ComponentName componentName;

        private WidgetInfo(int i, String str) {
            this.layoutResId = i;
            this.componentName = new ComponentName("com.sds.android.ttpod", str);
        }
    }

    /* renamed from: a */
    public static void updateAllWidgets() {
        WidgetInfo[] c2060aArr;
        LogUtils.debug("AppWidgetProviderBase", "updateAppWidgetStop");
        android.appwidget.AppWidgetManager appWidgetManager = android.appwidget.AppWidgetManager.getInstance(BaseApplication.getApplication());
        for (WidgetInfo c2060a : WIDGET_INFOS) {
            RemoteViews remoteViews = new RemoteViews(BaseApplication.getApplication().getPackageName(), c2060a.layoutResId);
            bindPlayPauseButton(remoteViews, PlayStatus.STATUS_STOPPED);
            bindClickIntents(remoteViews);
            try {
                appWidgetManager.updateAppWidget(c2060a.componentName, remoteViews);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static void updateWidgetContent() {
        WidgetInfo[] c2060aArr;
        android.appwidget.AppWidgetManager appWidgetManager = android.appwidget.AppWidgetManager.getInstance(BaseApplication.getApplication());
        MediaItem m2606g = Player.getInstance().getMediaItem();
        Bitmap m8445a = BitmapUtils.decodeSquareBitmap(Preferences.getCurrentArtistBitmapPath(m2606g), DisplayUtils.dp2px(200));
        for (WidgetInfo c2060a : WIDGET_INFOS) {
            RemoteViews remoteViews = new RemoteViews(BaseApplication.getApplication().getPackageName(), c2060a.layoutResId);
            try {
                bindAlbumBitmap(remoteViews, m8445a);
            } catch (Exception e) {
                String saveTempAlbumCover = saveTempAlbumCover(Preferences.getCurrentArtistBitmapPath(m2606g));
                LogUtils.error("AppWidgetProviderBase", "setAlbumCoverToRemoteView e albumCoverFile = " + saveTempAlbumCover);
                bindAlbumPath(remoteViews, saveTempAlbumCover);
            }
            bindMediaInfo(remoteViews);
            bindClickIntents(remoteViews);
            try {
                appWidgetManager.updateAppWidget(c2060a.componentName, remoteViews);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static void bindMediaInfo(RemoteViews remoteViews) {
        MediaItem m2606g = Player.getInstance().getMediaItem();
        if (m2606g != null && !m2606g.isNull()) {
            bindMediaText(remoteViews, m2606g.getArtist(), m2606g.getAlbum(), m2606g.getTitle());
        }
        bindPlayPauseButton(remoteViews, Player.getInstance().getPlayStatus());
        bindPlayMode(remoteViews, Preferences.getPlayMode());
        bindMiniLyricButton(remoteViews, Preferences.isShowDesktopLyricEnabled());
    }

    /* renamed from: a */
    public static void updatePlayStatus(PlayStatus playStatus) {
        WidgetInfo[] c2060aArr;
        LogUtils.error("AppWidgetProviderBase", "updatePlayStatus");
        android.appwidget.AppWidgetManager appWidgetManager = android.appwidget.AppWidgetManager.getInstance(BaseApplication.getApplication());
        for (WidgetInfo c2060a : WIDGET_INFOS) {
            RemoteViews remoteViews = new RemoteViews(BaseApplication.getApplication().getPackageName(), c2060a.layoutResId);
            bindPlayPauseButton(remoteViews, playStatus);
            bindClickIntents(remoteViews);
            try {
                appWidgetManager.updateAppWidget(c2060a.componentName, remoteViews);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static void bindMediaText(RemoteViews remoteViews, String str, String str2, String str3) {
        int layoutId = remoteViews.getLayoutId();
        if (R.layout.appwidget_main_4x1 != layoutId && R.layout.appwidget_main_5x1 != layoutId) {
            remoteViews.setTextViewText(R.id.text_artist, TTTextUtils.validateString(BaseApplication.getApplication(), str));
        }
        if (R.layout.appwidget_main_4x2 == layoutId || R.layout.appwidget_main_5x2 == layoutId) {
            remoteViews.setTextViewText(R.id.text_album, TTTextUtils.validateString(BaseApplication.getApplication(), str2));
        }
        remoteViews.setTextViewText(R.id.text_title, TTTextUtils.validateString(BaseApplication.getApplication(), str3));
        if (R.layout.appwidget_main_4x1 == layoutId || R.layout.appwidget_main_5x1 == layoutId) {
            remoteViews.setTextViewText(R.id.text_title, ((Object) TTTextUtils.validateString(BaseApplication.getApplication(), str)) + " - " + ((Object) TTTextUtils.validateString(BaseApplication.getApplication(), str3)));
        }
    }

    /* renamed from: a */
    private static void bindAlbumBitmap(RemoteViews remoteViews, Bitmap bitmap) throws Exception {
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(R.id.image_album_cover, bitmap);
        } else {
            remoteViews.setImageViewResource(R.id.image_album_cover, R.drawable.img_appwidget_album_cover_normal);
        }
    }

    /* renamed from: a */
    private static void bindAlbumPath(RemoteViews remoteViews, String str) {
        File m8407e = FileUtils.createFile(str);
        if (m8407e != null && m8407e.exists()) {
            remoteViews.setImageViewUri(R.id.image_album_cover, Uri.fromFile(m8407e));
        } else {
            remoteViews.setImageViewResource(R.id.image_album_cover, R.drawable.img_appwidget_album_cover_normal);
        }
    }

    /* renamed from: a */
    private static void bindPlayMode(RemoteViews remoteViews, PlayMode playMode) {
        int layoutId = remoteViews.getLayoutId();
        if (R.layout.appwidget_main_4x1 != layoutId && R.layout.appwidget_main_5x1 != layoutId) {
            remoteViews.setImageViewResource(R.id.button_playmode, getPlayModeDrawableRes(playMode.ordinal()));
        }
    }

    /* renamed from: a */
    private static void bindPlayPauseButton(RemoteViews remoteViews, PlayStatus playStatus) {
        remoteViews.setImageViewResource(R.id.button_play_pause, PlayStatus.STATUS_PLAYING == playStatus ? R.drawable.img_appwidget_pause : R.drawable.img_appwidget_play);
    }

    /* renamed from: a */
    private static void bindMiniLyricButton(RemoteViews remoteViews, boolean z) {
        remoteViews.setImageViewResource(R.id.button_minilyric, z ? R.drawable.img_appwidget_minilyric_on : R.drawable.img_appwidget_minilyric_off);
    }

    /* renamed from: a */
    private static String saveTempAlbumCover(String str) {
        String str2 = TTPodConfig.getCacheTmpPath() + File.separator + "albumCoverFileTmp";
        Bitmap m8445a = BitmapUtils.decodeSquareBitmap(str, DisplayUtils.dp2px(200));
        if (m8445a != null) {
            BitmapUtils.saveBitmapToFile(m8445a, str2);
            m8445a.recycle();
        }
        return str2;
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, android.appwidget.AppWidgetManager appWidgetManager, int[] iArr) {
        LogUtils.error("AppWidgetProviderBase", "onUpdate");
        AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(iArr[0]);
        if (appWidgetInfo != null) {
            initAppWidget(context, appWidgetManager, appWidgetInfo.provider, appWidgetInfo.initialLayout);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(Context context, android.appwidget.AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(i);
        if (appWidgetInfo != null) {
            initAppWidget(context, appWidgetManager, appWidgetInfo.provider, appWidgetInfo.initialLayout);
        }
    }

    /* renamed from: a */
    private static void initAppWidget(Context context, android.appwidget.AppWidgetManager appWidgetManager, ComponentName componentName, int i) {
        LogUtils.error("AppWidgetProviderBase", "initAppWidget");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i);
        AppWidgetPreference getInstance = AppWidgetPreference.getInstance();
        try {
            bindAlbumBitmap(remoteViews, BitmapUtils.decodeSquareBitmap(getInstance.getCurrentArtistBitmapPath(), DisplayUtils.dp2px(200)));
        } catch (Exception e) {
            String saveTempAlbumCover = saveTempAlbumCover(getInstance.getCurrentArtistBitmapPath());
            LogUtils.error("AppWidgetProviderBase", "setAlbumCoverToRemoteView e albumCoverFile = " + saveTempAlbumCover);
            bindAlbumPath(remoteViews, saveTempAlbumCover);
        }
        bindMediaText(remoteViews, getInstance.getMediaArtist(), getInstance.getMediaAlbum(), getInstance.getMediaTitle());
        bindPlayPauseButton(remoteViews, PlayStatus.STATUS_STOPPED);
        bindPlayMode(remoteViews, getInstance.getPlayMode());
        bindMiniLyricButton(remoteViews, getInstance.isShowDesktopLyricEnabled());
        bindClickIntents(remoteViews);
        try {
            appWidgetManager.updateAppWidget(componentName, remoteViews);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        ReceiverUtils.sendBroadcast(context, new Intent(Action.APP_WIDGET_QUERY));
    }

    /* renamed from: a */
    private static int getPlayModeDrawableRes(int i) {
        return new int[]{R.drawable.img_appwidget_playmode_repeat, R.drawable.img_appwidget_playmode_repeatone, R.drawable.img_appwidget_playmode_sequence, R.drawable.img_appwidget_playmode_shuffle}[i];
    }

    /* renamed from: b */
    private static void bindClickIntents(RemoteViews remoteViews) {
        setActivityClickIntent(remoteViews, 0, R.id.image_album_cover, Action.START_ENTRY);
        setServiceClickIntent(remoteViews, 1, R.id.button_play_pause, "play_pause_command");
        setServiceClickIntent(remoteViews, 2, R.id.button_play_prev, "previous_command");
        setServiceClickIntent(remoteViews, 3, R.id.button_play_next, "next_command");
        setServiceClickIntent(remoteViews, 4, R.id.button_playmode, "switch_play_mode_command");
        setServiceClickIntent(remoteViews, 5, R.id.button_minilyric, "switch_desktop_lyric_hide_show_command");
    }

    /* renamed from: a */
    private static void setServiceClickIntent(RemoteViews remoteViews, int i, int i2, String str) {
        remoteViews.setOnClickPendingIntent(i2, PendingIntent.getService(BaseApplication.getApplication()
                , i, new Intent(BaseApplication.getApplication(), SupportService.class).putExtra("command", str)
                        .setAction(str), PendingIntent.FLAG_IMMUTABLE));
    }

    /* renamed from: b */
    private static void setActivityClickIntent(RemoteViews remoteViews, int i, int i2, String str) {
        Context context = BaseApplication.getApplication();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        remoteViews.setOnClickPendingIntent(i2, PendingIntent.getActivity(context, i, intent, PendingIntent.FLAG_IMMUTABLE));
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        LogUtils.error("AppWidgetProviderBase", intent.getAction());
        this.widgetHandler.removeMessages(0);
        this.widgetHandler.sendEmptyMessageDelayed(0, 30000L);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        super.onEnabled(context);
        LogUtils.error("AppWidgetProviderBase", "onEnabled");
        AppWidgetPreference.getInstance().setAppWidgetEnabled(true);
        ReceiverUtils.sendBroadcast(context, new Intent(Action.APP_WIDGET_ENABLE_CHANGED).putExtra("app_widget_enable", true));
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        super.onDisabled(context);
        LogUtils.error("AppWidgetProviderBase", "onDisabled");
        AppWidgetPreference.getInstance().setAppWidgetEnabled(false);
        ReceiverUtils.sendBroadcast(context, new Intent(Action.APP_WIDGET_ENABLE_CHANGED).putExtra("app_widget_enable", false));
    }

    /* renamed from: b */
    public static void updateProgressStatus(PlayStatus playStatus) {
        LogUtils.error("AppWidgetProviderBase", "updateProcessStatus");
        boolean isAppWidgetEnabled = AppWidgetPreference.getInstance().isAppWidgetEnabled();
        if (playStatus == PlayStatus.STATUS_PLAYING) {
            if (isAppWidgetEnabled) {
                isProgressUpdating = true;
                mainHandler.postDelayed(progressRunnable, 1000L);
                return;
            }
            isProgressUpdating = false;
            mainHandler.removeCallbacks(progressRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void updateProgress(int i, int i2, float f) {
        WidgetInfo[] c2060aArr;
        LogUtils.error("AppWidgetProviderBase", "refreshProcess");
        int i3 = (int) (i2 * f);
        if (i3 < 0) {
            i3 = 0;
        }
        android.appwidget.AppWidgetManager appWidgetManager = android.appwidget.AppWidgetManager.getInstance(BaseApplication.getApplication());
        for (WidgetInfo c2060a : WIDGET_INFOS) {
            RemoteViews remoteViews = new RemoteViews(BaseApplication.getApplication().getPackageName(), c2060a.layoutResId);
            bindProgressViews(remoteViews, i, i2, i3);
            bindMediaInfo(remoteViews);
            bindClickIntents(remoteViews);
            try {
                appWidgetManager.updateAppWidget(c2060a.componentName, remoteViews);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private static void bindProgressViews(RemoteViews remoteViews, int i, int i2, int i3) {
        remoteViews.setTextViewText(R.id.text_time_current, formatDuration(i));
        remoteViews.setTextViewText(R.id.text_time_duration, formatDuration(i2));
        remoteViews.setProgressBar(R.id.seekbar_progress, i2, i, false);
        remoteViews.setInt(R.id.seekbar_progress, "setSecondaryProgress", i3);
    }

    /* renamed from: b */
    private static String formatDuration(int i) {
        int i2 = i / 1000;
        return formatTimeSegment(i2 / 60) + ":" + formatTimeSegment(i2 % 60);
    }

    /* renamed from: c */
    private static String formatTimeSegment(int i) {
        if (i < 0) {
            return "00";
        }
        if (i >= 0 && i < 10) {
            return "0" + i;
        }
        return "" + i;
    }
}
