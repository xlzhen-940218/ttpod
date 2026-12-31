package com.sds.android.ttpod.framework.modules.core.p121g;

import android.content.Context;
import android.content.SharedPreferences;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.core.p113b.AutoDownloadNetworkType;
import com.sds.android.ttpod.framework.modules.core.p113b.p114a.ShakeSensitivityType;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.AudioQuality;

/* renamed from: com.sds.android.ttpod.framework.modules.core.g.a */
/* loaded from: classes.dex */
public class OldPreferenceCompact {
    /* renamed from: a */
    public static boolean hasOldPreferences() {
        SharedPreferences sharedPreferences = BaseApplication.getApplication().getSharedPreferences("com.sds.android.ttpod_preferences", 4);
        return sharedPreferences == null || !sharedPreferences.contains("play_on_headset_plug");
    }

    /* renamed from: b */
    public static void migrateOldPreferences() {
        BaseApplication m4635c = BaseApplication.getApplication();
        SharedPreferences sharedPreferences = m4635c.getSharedPreferences("com.sds.android.ttpod_preferences", 4);
        migratePlaybackPreferences(m4635c);
        migrateLandscapePreferences(m4635c);
        migrateMiniLyricPreferences(m4635c);
        if (sharedPreferences != null && sharedPreferences.contains("play_on_headset_plug")) {
            migrateGeneralPreferences(sharedPreferences);
        }
    }

    /* renamed from: a */
    private static void migratePlaybackPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("playback", 4);
        if (sharedPreferences != null && sharedPreferences.contains("playingmode")) {
            Preferences.setPlayMode(PlayMode.values()[sharedPreferences.getInt("playingmode", 0)]);
            Preferences.setShowNotificationWhilePausedEnabled(sharedPreferences.getBoolean("show_notification_when_paused", true));
            Preferences.setShowPreviousInNotificationEnabled(sharedPreferences.getBoolean("show_previous_in_notification", true));
            sharedPreferences.edit().clear().commit();
        }
    }

    /* renamed from: a */
    private static void migrateGeneralPreferences(SharedPreferences sharedPreferences) {
        migrateHeadsetPreference(sharedPreferences);
        migrateLockScreenPreference(sharedPreferences);
        migrateShakePreference(sharedPreferences);
        migrateBacklightPreference(sharedPreferences);
        migrateAudioQualityPreference(sharedPreferences);
        migrateAutoPlayPreference(sharedPreferences);
        sharedPreferences.edit().clear().commit();
    }

    /* renamed from: b */
    private static void migrateLandscapePreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("landscape", 4);
        if (sharedPreferences != null && sharedPreferences.contains("enable_landscape")) {
            Preferences.setAutoOrientateEnabled(sharedPreferences.getBoolean("enable_landscape", false));
            Preferences.setLandscapeEffectIndex(sharedPreferences.getInt("landscape_effect_index", 0));
            sharedPreferences.edit().clear().commit();
        }
    }

    /* renamed from: c */
    private static void migrateMiniLyricPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("minilyric", 4);
        if (sharedPreferences != null && sharedPreferences.contains("enable_mini_lyric")) {
            Preferences.setShowDesktopLyricEnabled(sharedPreferences.getBoolean("enable_mini_lyric", true));
            sharedPreferences.edit().clear().commit();
        }
    }

    /* renamed from: b */
    private static void migrateLockScreenPreference(SharedPreferences sharedPreferences) {
        Preferences.setShowLockScreenEnabled(sharedPreferences.getBoolean("lock_screen_flag", true));
    }

    /* renamed from: c */
    private static void migrateHeadsetPreference(SharedPreferences sharedPreferences) {
        Preferences.setHeadsetPlugAutoPlayEnabled(Boolean.valueOf(sharedPreferences.getBoolean("play_on_headset_plug", false)).booleanValue());
        Preferences.setHeadsetUnplugAutoStopEnabled(Boolean.valueOf(sharedPreferences.getBoolean("pause_on_headset_draw", true)).booleanValue());
        Preferences.setHeadsetControlEnabled(Boolean.valueOf(sharedPreferences.getBoolean("headset_flag", true)).booleanValue());
        Preferences.setHeadsetExchangeLongClickDoubleClickEnabled(Boolean.valueOf(sharedPreferences.getBoolean("switch_headset_action", false)).booleanValue());
    }

    /* renamed from: d */
    private static void migrateShakePreference(SharedPreferences sharedPreferences) {
        ShakeSensitivityType shakeSensitivityType;
        Preferences.setShakeSwitchSongEnabled(Boolean.valueOf(sharedPreferences.getBoolean("shake_song_flag", false)).booleanValue());
        int i = sharedPreferences.getInt("sensor_sensitivity_item_index", 1);
        if (i == 0) {
            shakeSensitivityType = ShakeSensitivityType.SMOOTH_SHAKE;
        } else if (i == 1) {
            shakeSensitivityType = ShakeSensitivityType.EASY_SHAKE;
        } else if (i == 2) {
            shakeSensitivityType = ShakeSensitivityType.NORMAL_SHAKE;
        } else if (i == 3) {
            shakeSensitivityType = ShakeSensitivityType.HARD_SHAKE;
        } else {
            shakeSensitivityType = ShakeSensitivityType.EXTREME_SHAKE;
        }
        Preferences.setShakePlaySensitivity(shakeSensitivityType);
    }

    /* renamed from: e */
    private static void migrateBacklightPreference(SharedPreferences sharedPreferences) {
        Preferences.setBacklightListEnabled(sharedPreferences.getBoolean("light_list", false));
        Preferences.setBacklightPlayerEnabled(sharedPreferences.getBoolean("light_play", true));
        Preferences.setBacklightLockscreenEnabled(sharedPreferences.getBoolean("light_lockscreen", false));
        Preferences.setBacklightLandscapeEnabled(sharedPreferences.getBoolean("light_landscape", true));
    }

    /* renamed from: f */
    private static void migrateAudioQualityPreference(SharedPreferences sharedPreferences) {
        AudioQuality audioQuality = AudioQuality.values()[sharedPreferences.getInt("key_online_media_audition_quality", 0)];
        Preferences.setAuditionQuality2g(audioQuality);
        Preferences.setAuditionQuality3g(audioQuality);
        Preferences.setAuditionQualityWifi(audioQuality);
        Preferences.setAutoDownloadAudioQuality(AudioQuality.values()[sharedPreferences.getInt("key_favorite_download_quality", 2)]);
        int i = sharedPreferences.getInt("key_favorite_download_network", 1);
        AutoDownloadNetworkType autoDownloadNetworkType = AutoDownloadNetworkType.DISABLE;
        if (i == 1) {
            autoDownloadNetworkType = AutoDownloadNetworkType.WIFI;
        } else if (i == 2) {
            autoDownloadNetworkType = AutoDownloadNetworkType.ALL;
        }
        Preferences.setAutoDownloadAudioNetwork(autoDownloadNetworkType);
        migrateDownloadFolderPreference();
        AutoDownloadNetworkType autoDownloadNetworkType2 = AutoDownloadNetworkType.DISABLE;
        String string = sharedPreferences.getString("lyric_download", "always");
        if ("always".equals(string)) {
            autoDownloadNetworkType2 = AutoDownloadNetworkType.ALL;
        } else if ("wifi".equals(string)) {
            autoDownloadNetworkType2 = AutoDownloadNetworkType.WIFI;
        }
        Preferences.setAutoDownloadLyricNetwork(autoDownloadNetworkType2);
        Preferences.setArtistPicPlay(sharedPreferences.getBoolean("prefer_artist_pic_play", true));
        Preferences.setShowInnerPictureEnabled(sharedPreferences.getBoolean("prefer_show_embed_art", false));
    }

    /* renamed from: c */
    private static void migrateDownloadFolderPreference() {
        String string = BaseApplication.getApplication().getSharedPreferences("mediascan", 4).getString("download_media_folder", "");
        if (!StringUtils.isEmpty(string)) {
            Preferences.setAudioDownloadFolderPath(string);
        }
    }

    /* renamed from: g */
    private static void migrateAutoPlayPreference(SharedPreferences sharedPreferences) {
        Preferences.setPlayWhileStartingEnabled(sharedPreferences.getBoolean("auto_play", false));
        Preferences.setAirplaneWhileSleepingEnabled(sharedPreferences.getBoolean("auto_airplane", false));
        Preferences.setReceivePushMessageEnabled(sharedPreferences.getBoolean("enable_push", true));
        Preferences.setHideNoticeBarWhileLockscreenEnabled(sharedPreferences.getBoolean("enable_notification_bar", true));
    }
}
