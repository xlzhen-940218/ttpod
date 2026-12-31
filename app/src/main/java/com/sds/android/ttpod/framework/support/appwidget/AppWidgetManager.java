package com.sds.android.ttpod.framework.support.appwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.Action;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.environment.PreferencesID;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.framework.support.p134a.Player;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;

/* loaded from: classes.dex */
public final class AppWidgetManager {

    /* renamed from: a */
    private static AppWidgetManager instance = null;

    /* renamed from: b */
    private Monitor monitor = null;

    /* renamed from: c */
    private Preferences.OnPreferenceChangeListener preferenceChangeListener = new Preferences.OnPreferenceChangeListener() { // from class: com.sds.android.ttpod.framework.support.appwidget.AppWidgetManager.1
        @Override // com.sds.android.ttpod.framework.storage.environment.Preferences.OnPreferenceChangeListener
        /* renamed from: a */
        public void onPreferenceChanged(PreferencesID preferencesID) {
            if (preferencesID == PreferencesID.CURRENT_ARTIST_BITMAP_PATH) {
                LogUtils.debug("AppWidgetManager", "CURRENT_ARTIST_BITMAP_PATH");
                AppWidgetPreference.getInstance().setCurrentArtistBitmapPath(Preferences.getCurrentArtistBitmapPath(Player.getInstance().getMediaItem()));
                AppWidgetProviderBase.updateWidgetContent();
            } else if (preferencesID == PreferencesID.PLAY_MODE) {
                AppWidgetPreference.getInstance().setPlayMode(Preferences.getPlayMode());
                AppWidgetProviderBase.updateWidgetContent();
            } else if (preferencesID == PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED) {
                AppWidgetPreference.getInstance().setShowDesktopLyricEnabled(Preferences.isShowDesktopLyricEnabled());
                AppWidgetProviderBase.updateWidgetContent();
            }
        }
    };

    /* renamed from: a */
    public static AppWidgetManager getInstance() {
        synchronized (AppWidgetManager.class) {
            if (instance == null) {
                instance = new AppWidgetManager();
            }
        }
        return instance;
    }

    /* renamed from: b */
    public void init() {
        Preferences.registerPreferenceChangeListener(PreferencesID.CURRENT_ARTIST_BITMAP_PATH, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.PLAY_MODE, this.preferenceChangeListener);
        Preferences.registerPreferenceChangeListener(PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.preferenceChangeListener);
        this.monitor = new Monitor();
        com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(BaseApplication.getApplication(), this.monitor, Monitor.createIntentFilter());
    }

    /* renamed from: c */
    public void release() {
        Preferences.unregisterPreferenceChangeListener(PreferencesID.CURRENT_ARTIST_BITMAP_PATH, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.PLAY_MODE, this.preferenceChangeListener);
        Preferences.unregisterPreferenceChangeListener(PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED, this.preferenceChangeListener);
        AppWidgetProviderBase.updateAllWidgets();
        com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(BaseApplication.getApplication(), this.monitor);
    }

    /* renamed from: a */
    public boolean handleIntent(Intent intent) {
        if (intent == null) {
            throw new NullPointerException("intent should not be null!");
        }
        String stringExtra = intent.getStringExtra("command");
        if ("switch_play_mode_command".equals(stringExtra)) {
            Preferences.setPlayMode(PlayMode.values()[(Preferences.getPlayMode().ordinal() + 1) % PlayMode.values().length]);
        } else if (!"switch_desktop_lyric_hide_show_command".equals(stringExtra)) {
            return false;
        } else {
            Preferences.setShowDesktopLyricEnabled(Preferences.isShowDesktopLyricEnabled() ? false : true);
        }
        return true;
    }

    /* loaded from: classes.dex */
    public static class Monitor extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            LogUtils.debug("AppWidgetManager", action);
            if (Action.PLAY_STATUS_CHANGED.equals(action)) {
                PlayStatus getPlayStatus = Player.getInstance().getPlayStatus();
                AppWidgetPreference.getInstance().setPlayStatus(getPlayStatus);
                AppWidgetProviderBase.updateProgressStatus(getPlayStatus);
                AppWidgetProviderBase.updatePlayStatus(getPlayStatus);
            } else if (Action.PLAY_MEDIA_CHANGED.equals(action)) {
                LogUtils.debug("AppWidgetManager", "PLAY_MEDIA_CHANGED");
                MediaItem m2606g = Player.getInstance().getMediaItem();
                AppWidgetPreference getInstance = AppWidgetPreference.getInstance();
                if (m2606g != null && !m2606g.isNull()) {
                    getInstance.setMediaArtist(m2606g.getArtist());
                    getInstance.setMediaAlbum(m2606g.getAlbum());
                    getInstance.setMediaTitle(m2606g.getTitle());
                    try {
                        AppWidgetProviderBase.updateWidgetContent();
                    } catch (NoClassDefFoundError e) {
                        e.printStackTrace();
                    }
                }
            } else if (Action.APP_WIDGET_QUERY.equals(action)) {
                LogUtils.debug("AppWidgetManager", "APP_WIDGET_QUERY");
                AppWidgetProviderBase.updateWidgetContent();
            } else if (Action.APP_WIDGET_ENABLE_CHANGED.equals(action)) {
                LogUtils.debug("AppWidgetManager", "APP_WIDGET_ENABLE_CHANGED");
                AppWidgetPreference.getInstance().setAppWidgetEnabled(intent.getBooleanExtra("app_widget_enable", false));
                AppWidgetProviderBase.updateProgressStatus(Player.getInstance().getPlayStatus());
            }
        }

        /* renamed from: a */
        static IntentFilter createIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(Action.APP_WIDGET_QUERY);
            intentFilter.addAction(Action.PLAY_STATUS_CHANGED);
            intentFilter.addAction(Action.PLAY_MEDIA_CHANGED);
            intentFilter.addAction(Action.APP_WIDGET_ENABLE_CHANGED);
            return intentFilter;
        }
    }
}
