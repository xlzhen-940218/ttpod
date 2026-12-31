package com.sds.android.ttpod.framework.support.appwidget;

import android.content.SharedPreferences;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.player.PlayStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.sds.android.ttpod.framework.support.appwidget.a */
/* loaded from: classes.dex */
public final class AppWidgetPreference {

    /* renamed from: b */
    private static AppWidgetPreference instance = null;

    /* renamed from: a */
    private SharedPreferences sharedPreferences;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AppWidgetPreference getInstance() {
        if (instance == null) {
            instance = new AppWidgetPreference();
        }
        return instance;
    }

    AppWidgetPreference() {
        this.sharedPreferences = null;
        this.sharedPreferences = BaseApplication.getApplication().getSharedPreferences("appwidget_preference", 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setMediaArtist(String str) {
        this.sharedPreferences.edit().putString("media_artist", str).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String getMediaArtist() {
        return this.sharedPreferences.getString("media_artist", BaseApplication.getApplication().getString(R.string.unknown));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void setMediaAlbum(String str) {
        this.sharedPreferences.edit().putString("media_album", str).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String getMediaAlbum() {
        return this.sharedPreferences.getString("media_album", BaseApplication.getApplication().getString(R.string.unknown));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void setMediaTitle(String str) {
        this.sharedPreferences.edit().putString("media_title", str).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public String getMediaTitle() {
        return this.sharedPreferences.getString("media_title", BaseApplication.getApplication().getString(R.string.unknown));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void setCurrentArtistBitmapPath(String str) {
        this.sharedPreferences.edit().putString("current_artist_bitmap_path", str).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public String getCurrentArtistBitmapPath() {
        return this.sharedPreferences.getString("current_artist_bitmap_path", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setShowDesktopLyricEnabled(boolean z) {
        this.sharedPreferences.edit().putBoolean("is_show_desktop_lyric_enabled", z).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean isShowDesktopLyricEnabled() {
        return this.sharedPreferences.getBoolean("is_show_desktop_lyric_enabled", true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void setAppWidgetEnabled(boolean z) {
        this.sharedPreferences.edit().putBoolean("appwidget_enabled", z).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean isAppWidgetEnabled() {
        return this.sharedPreferences.getBoolean("appwidget_enabled", false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setPlayMode(PlayMode playMode) {
        this.sharedPreferences.edit().putInt("play_mode", playMode.ordinal()).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public PlayMode getPlayMode() {
        return PlayMode.values()[this.sharedPreferences.getInt("play_mode", PlayMode.REPEAT.ordinal())];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void setPlayStatus(PlayStatus playStatus) {
        this.sharedPreferences.edit().putInt("play_status", playStatus.ordinal()).commit();
    }
}
