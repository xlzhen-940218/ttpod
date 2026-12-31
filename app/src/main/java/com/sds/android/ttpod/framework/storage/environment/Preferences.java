package com.sds.android.ttpod.framework.storage.environment;

import android.content.Context;

import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.cloudapi.ttpod.data.User;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.modules.core.p113b.AutoDownloadNetworkType;
import com.sds.android.ttpod.framework.modules.core.p113b.p114a.ShakeSensitivityType;
import com.sds.android.ttpod.framework.modules.skin.AllLocalSkinListLoader;
import com.sds.android.ttpod.framework.support.p134a.PlayMode;
import com.sds.android.ttpod.media.mediastore.AudioQuality;
import com.sds.android.ttpod.media.mediastore.GroupType;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.sds.android.ttpod.framework.storage.environment.b */
/* loaded from: classes.dex */
public class Preferences {

    /* renamed from: a */
    private static final String preferencesContent = EnvironmentContentProvider.preferencesContent;

    /* renamed from: b */
    private static Context context = null;

    /* compiled from: Preferences.java */
    /* renamed from: com.sds.android.ttpod.framework.storage.environment.b$a */
    /* loaded from: classes.dex */
    public interface OnPreferenceChangeListener {
        /* renamed from: a */
        void onPreferenceChanged(PreferencesID preferencesID);
    }

    /* renamed from: a */
    public static void setContext(Context context) {
        Preferences.context = context;
        AccessHelper.setContext(context);
    }

    /* renamed from: a */
    public static boolean isSplashAudioEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SPLASH_AUDIO_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: b */
    public static String getKtvUrlDomain() {
        return AccessHelper.query(preferencesContent, PreferencesID.KTV_URL_DOMAIN.name(), (String) null);
    }

    /* renamed from: a */
    public static void setKtvUrlDomain(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.KTV_URL_DOMAIN.name(), str);
    }

    /* renamed from: c */
    public static String getKtvCheckCode() {
        return AccessHelper.query(preferencesContent, PreferencesID.KTV_CHECK_CODE.name(), (String) null);
    }

    /* renamed from: b */
    public static void setKtvCheckCode(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.KTV_CHECK_CODE.name(), str);
    }

    /* renamed from: d */
    public static String getKtvRoomInfo() {
        return AccessHelper.query(preferencesContent, PreferencesID.KTV_ROOM_INFO.name(), (String) null);
    }

    /* renamed from: a */
    public static void setKtvUserId(long j) {
        AccessHelper.putLong(preferencesContent, PreferencesID.KTV_USER_ID.name(), Long.valueOf(j));
    }

    /* renamed from: e */
    public static long getKtvUserId() {
        return AccessHelper.getLong(preferencesContent, PreferencesID.KTV_USER_ID.name(), 0L);
    }

    /* renamed from: c */
    public static void setKtvRoomInfo(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.KTV_ROOM_INFO.name(), str);
    }

    /* renamed from: a */
    public static void setSplashAudioEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SPLASH_AUDIO_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: b */
    public static void setLyricPicMatchBanner(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.LYRIC_PIC_MATCH_BANNER.name(), Boolean.valueOf(z));
    }

    /* renamed from: f */
    public static boolean isLyricPicMatchBanner() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.LYRIC_PIC_MATCH_BANNER.name(), (Boolean) true);
    }

    /* renamed from: g */
    public static Set<String> getMediaScanExcludeFolderSet() {
        Set<String> getStringSet = AccessHelper.getStringSet(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_FOLDER_SET.name(), (Set<String>) null);
        String m8467b = EnvironmentUtils.StorageConfig.getSdcardPath();
        if (getStringSet == null) {
            getStringSet = new HashSet<>();
            getStringSet.add("/system");
            getStringSet.add(m8467b + "/media/audio/Ringtones");
            getStringSet.add(m8467b + "/media/audio/Notifications");
            getStringSet.add(m8467b + "/Ringtones");
            getStringSet.add(m8467b + "/Notifications");
            getStringSet.add(m8467b + "/NaviOne");
            getStringSet.add(m8467b + "/Android");
            getStringSet.add(m8467b + "/gameloft");
            getStringSet.add(m8467b + "/gameloft");
            getStringSet.add(m8467b + "/mj fairy land");
            getStringSet.add(m8467b + "/recordings");
            getStringSet.add(m8467b + "/My Documents/My Recordings");
            getStringSet.add(m8467b + "/glu");
            getStringSet.add(m8467b + "/sf_iv_data");
            getStringSet.add(m8467b + "/miliao/audio");
            getStringSet.add(m8467b + "/yy");
            getStringSet.add(m8467b + "/weichang");
            getStringSet.add(m8467b + "/MIUI/sound_recorder");
            getStringSet.add(m8467b + "/Tencent/MicroMsg");
            getStringSet.add(m8467b + "/Tencent/MobileQQ");
        }
        if (!getStringSet.contains(m8467b + "/µUTONAVI")) {
            getStringSet.add(m8467b + "/µUTONAVI");
            getStringSet.add(m8467b + "/µAIDU");
            if (!m8467b.equals("/storage/extSdCard")) {
                getStringSet.add("/storage/extSdCard/media/audio/Ringtones");
                getStringSet.add("/storage/extSdCard/media/audio/Notifications");
                getStringSet.add("/storage/extSdCard/Ringtones");
                getStringSet.add("/storage/extSdCard/Notifications");
                getStringSet.add("/storage/extSdCard/NaviOne");
                getStringSet.add("/storage/extSdCard/Android");
                getStringSet.add("/storage/extSdCard/gameloft");
                getStringSet.add("/storage/extSdCard/gameloft");
                getStringSet.add("/storage/extSdCard/mj fairy land");
                getStringSet.add("/storage/extSdCard/recordings");
                getStringSet.add("/storage/extSdCard/My Documents/My Recordings");
                getStringSet.add("/storage/extSdCard/glu");
                getStringSet.add("/storage/extSdCard/sf_iv_data");
                getStringSet.add("/storage/extSdCard/miliao/audio");
                getStringSet.add("/storage/extSdCard/yy");
                getStringSet.add("/storage/extSdCard/weichang");
                getStringSet.add("/storage/extSdCard/MIUI/sound_recorder");
                getStringSet.add("/storage/extSdCard/Tencent/MicroMsg");
                getStringSet.add("/storage/extSdCard/Tencent/MobileQQ");
                getStringSet.add("/storage/extSdCard/µUTONAVI");
                getStringSet.add("/storage/extSdCard/µAIDU");
            }
        }
        return getStringSet;
    }

    /* renamed from: a */
    public static void setMediaScanExcludeFolderSet(Set<String> set) {
        AccessHelper.putStringSet(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_FOLDER_SET.name(), set);
    }

    /* renamed from: h */
    public static boolean durationLessThan60() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_DURATION_LESS_THAN_60.name(), (Boolean) true);
    }

    /* renamed from: c */
    public static void setMediaScanExcludeDurationLessThan60(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_DURATION_LESS_THAN_60.name(), Boolean.valueOf(z));
    }

    /* renamed from: i */
    public static boolean excludeAmrMid() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_AMR_MID.name(), (Boolean) true);
    }

    /* renamed from: d */
    public static void setMediaScanExcludeAmrMid(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_AMR_MID.name(), Boolean.valueOf(z));
    }

    /* renamed from: j */
    public static boolean excludeHiddenFolder() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_HIDDEN_FOLDER.name(), (Boolean) true);
    }

    /* renamed from: e */
    public static void setMediaScanExcludeHiddenFolder(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.MEDIA_SCAN_EXCLUDE_HIDDEN_FOLDER.name(), Boolean.valueOf(z));
    }

    /* renamed from: k */
    public static Set<String> getMediaScanAutoFolderSet() {
        return AccessHelper.getStringSet(preferencesContent, PreferencesID.MEDIA_SCAN_AUTO_FOLDER_SET.name(), (Set<String>) null);
    }

    /* renamed from: b */
    public static void setMediaScanAutoFolderSet(Set<String> set) {
        AccessHelper.putStringSet(preferencesContent, PreferencesID.MEDIA_SCAN_AUTO_FOLDER_SET.name(), set);
    }

    /* renamed from: l */
    public static PlayMode getPlayMode() {
        return PlayMode.values()[AccessHelper.queryId(preferencesContent, PreferencesID.PLAY_MODE.name(), PlayMode.REPEAT.ordinal())];
    }

    /* renamed from: a */
    public static void setPlayMode(PlayMode playMode) {
        AccessHelper.putInt(preferencesContent, PreferencesID.PLAY_MODE.name(), Integer.valueOf(playMode.ordinal()));
    }

    /* renamed from: m */
    public static String getLocalGroupId() {
        return AccessHelper.query(preferencesContent, PreferencesID.PLAYING_GROUPID.name(), MediaStorage.GROUP_ID_ALL_LOCAL);
    }

    /* renamed from: d */
    public static void setPlayingGroupid(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.PLAYING_GROUPID.name(), str);
    }

    /* renamed from: n */
    public static String getMediaId() {
        return AccessHelper.query(preferencesContent, PreferencesID.PLAYING_MEDIAID.name(), (String) null);
    }

    /* renamed from: e */
    public static void getMediaId(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.PLAYING_MEDIAID.name(), str);
    }

    /* renamed from: o */
    public static String getPositionInfo() {
        return AccessHelper.query(preferencesContent, PreferencesID.LAST_PLAY_POSITION_INFO.name(), "");
    }

    /* renamed from: f */
    public static void getPositionInfo(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.LAST_PLAY_POSITION_INFO.name(), str);
    }

    /* renamed from: a */
    public static void setSleepDelayTime(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.SLEEP_DELAY_TIME.name(), Integer.valueOf(i));
    }

    /* renamed from: p */
    public static int getSleepDelayTime() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.SLEEP_DELAY_TIME.name(), 30);
    }

    /* renamed from: f */
    public static void setAutoOrientateEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_AUTO_ORIENTATE_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: q */
    public static boolean isAutoOrientateEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_AUTO_ORIENTATE_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: g */
    public static void setShowDesktopLyricEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: r */
    public static boolean isShowDesktopLyricEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_DESKTOP_LYRIC_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: h */
    public static void setShowLockScreenEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_LOCK_SCREEN_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: i */
    public static boolean isShowLockScreenEnabled(boolean z) {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_LOCK_SCREEN_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: j */
    public static void setHeadsetUnplugAutoStopEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_HEADSET_UNPLUG_AUTO_STOP_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: s */
    public static boolean isHeadsetUnplugAutoStopEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_HEADSET_UNPLUG_AUTO_STOP_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: k */
    public static void setHeadsetPlugAutoPlayEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_HEADSET_PLUG_AUTO_PLAY_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: t */
    public static boolean isHeadsetPlugAutoPlayEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_HEADSET_PLUG_AUTO_PLAY_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: l */
    public static void setHeadsetControlEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_HEADSET_CONTROL_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: u */
    public static boolean isHeadsetControlEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_HEADSET_CONTROL_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: m */
    public static void setHeadsetExchangeLongClickDoubleClickEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_HEADSET_EXCHANGE_LONG_CLICK_DOUBLE_CLICK_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: v */
    public static boolean isHeadsetExchangeLongClickDoubleClickEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_HEADSET_EXCHANGE_LONG_CLICK_DOUBLE_CLICK_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: n */
    public static void setShakeSwitchSongEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHAKE_SWITCH_SONG_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: w */
    public static boolean isShakeSwitchSongEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHAKE_SWITCH_SONG_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: a */
    public static void setShakePlaySensitivity(ShakeSensitivityType shakeSensitivityType) {
        AccessHelper.putInt(preferencesContent, PreferencesID.SHAKE_PLAY_SENSITIVITY.name(), Integer.valueOf(shakeSensitivityType.ordinal()));
    }

    /* renamed from: x */
    public static ShakeSensitivityType getShakePlaySensitivity() {
        return ShakeSensitivityType.values()[AccessHelper.queryId(preferencesContent, PreferencesID.SHAKE_PLAY_SENSITIVITY.name(), ShakeSensitivityType.EASY_SHAKE.ordinal())];
    }

    /* renamed from: o */
    public static void setBacklightListEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_LIST_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: y */
    public static boolean isBacklightListEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_LIST_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: p */
    public static void setBacklightPlayerEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_PLAYER_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: z */
    public static boolean isBacklightPlayerEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_PLAYER_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: q */
    public static void setBacklightLockscreenEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_LOCKSCREEN_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: A */
    public static boolean isBacklightLockscreenEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_LOCKSCREEN_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: r */
    public static void setBacklightLandscapeEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_LANDSCAPE_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: B */
    public static boolean isBacklightLandscapeEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_BACKLIGHT_LANDSCAPE_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: s */
    public static void setPlayWhileStartingEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_PLAY_WHILE_STARTING_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: C */
    public static boolean isPlayWhileStartingEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_PLAY_WHILE_STARTING_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: t */
    public static void setAirplaneWhileSleepingEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_AIRPLANE_WHILE_SLEEPING_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: D */
    public static boolean isAirplaneWhileSleepingEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_AIRPLANE_WHILE_SLEEPING_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: u */
    public static void setShowInnerPictureEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_INNER_PICTURE_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: E */
    public static boolean isShowInnerPictureEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_INNER_PICTURE_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: v */
    public static void setHideNoticeBarWhileLockscreenEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_HIDE_NOTICE_BAR_WHILE_LOCKSCREEN_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: F */
    public static boolean isHideNoticeBarWhileLockscreenEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_HIDE_NOTICE_BAR_WHILE_LOCKSCREEN_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: w */
    public static void setReceivePushMessageEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_RECEIVE_PUSH_MESSAGE_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: G */
    public static boolean isReceivePushMessageEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_RECEIVE_PUSH_MESSAGE_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: x */
    public static void setOnlyUseWifi(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_ONLY_USE_WIFI.name(), Boolean.valueOf(z));
    }

    /* renamed from: H */
    public static boolean isOnlyUseWifi() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_ONLY_USE_WIFI.name(), (Boolean) false);
    }

    /* renamed from: a */
    public static void setAuditionQuality2g(AudioQuality audioQuality) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDITION_QUALITY_2G.name(), Integer.valueOf(audioQuality.ordinal()));
    }

    /* renamed from: I */
    public static AudioQuality getAuditionQuality2g() {
        int m3098a = AccessHelper.queryId(preferencesContent, PreferencesID.AUDITION_QUALITY_2G.name(), AudioQuality.COMPRESSED.ordinal());
        if (m3098a == AudioQuality.LOSSLESS.ordinal()) {
            m3098a--;
        }
        return AudioQuality.values()[m3098a];
    }

    /* renamed from: b */
    public static void setAuditionQuality3g(AudioQuality audioQuality) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDITION_QUALITY_3G.name(), Integer.valueOf(audioQuality.ordinal()));
    }

    /* renamed from: J */
    public static AudioQuality getAuditionQuality3g() {
        int m3098a = AccessHelper.queryId(preferencesContent, PreferencesID.AUDITION_QUALITY_3G.name(), AudioQuality.STANDARD.ordinal());
        if (m3098a == AudioQuality.LOSSLESS.ordinal()) {
            m3098a--;
        }
        return AudioQuality.values()[m3098a];
    }

    /* renamed from: c */
    public static void setAuditionQualityWifi(AudioQuality audioQuality) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDITION_QUALITY_WIFI.name(), Integer.valueOf(audioQuality.ordinal()));
    }

    /* renamed from: K */
    public static AudioQuality getAuditionQualityWifi() {
        int m3098a = AccessHelper.queryId(preferencesContent, PreferencesID.AUDITION_QUALITY_WIFI.name(), AudioQuality.STANDARD.ordinal());
        return (m3098a == AudioQuality.COMPRESSED.ordinal() || m3098a == AudioQuality.STANDARD.ordinal() || m3098a == AudioQuality.SUPER.ordinal()) ? AudioQuality.values()[m3098a] : AudioQuality.STANDARD;
    }

    /* renamed from: d */
    public static void setAutoDownloadAudioQuality(AudioQuality audioQuality) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUTO_DOWNLOAD_AUDIO_QUALITY.name(), Integer.valueOf(audioQuality.ordinal()));
    }

    /* renamed from: L */
    public static AudioQuality getAutoDownloadAudioQuality() {
        int m3098a = AccessHelper.queryId(preferencesContent, PreferencesID.AUTO_DOWNLOAD_AUDIO_QUALITY.name(), AudioQuality.UNDEFINED.ordinal());
        return (m3098a == AudioQuality.UNDEFINED.ordinal() || m3098a == AudioQuality.COMPRESSED.ordinal() || m3098a == AudioQuality.STANDARD.ordinal() || m3098a == AudioQuality.SUPER.ordinal() || m3098a == AudioQuality.LOSSLESS.ordinal()) ? AudioQuality.values()[m3098a] : AudioQuality.STANDARD;
    }

    /* renamed from: e */
    public static void setAlbumDownloadAudioQuality(AudioQuality audioQuality) {
        AccessHelper.putInt(preferencesContent, PreferencesID.ALBUM_DOWNLOAD_AUDIO_QUALITY.name(), Integer.valueOf(audioQuality.ordinal()));
    }

    /* renamed from: M */
    public static AudioQuality getAlbumDownloadAudioQuality() {
        int m3098a = AccessHelper.queryId(preferencesContent, PreferencesID.ALBUM_DOWNLOAD_AUDIO_QUALITY.name(), AudioQuality.LOSSLESS.ordinal());
        return (m3098a == AudioQuality.COMPRESSED.ordinal() || m3098a == AudioQuality.STANDARD.ordinal() || m3098a == AudioQuality.SUPER.ordinal() || m3098a == AudioQuality.LOSSLESS.ordinal()) ? AudioQuality.values()[m3098a] : AudioQuality.LOSSLESS;
    }

    /* renamed from: a */
    public static void setAutoDownloadAudioNetwork(AutoDownloadNetworkType autoDownloadNetworkType) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUTO_DOWNLOAD_AUDIO_NETWORK.name(), Integer.valueOf(autoDownloadNetworkType.ordinal()));
    }

    /* renamed from: g */
    public static void setAudioDownloadFolderPath(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.AUDIO_DOWNLOAD_FOLDER_PATH.name(), str);
    }

    /* renamed from: N */
    public static String getAudioDownloadFolderPath() {
        return AccessHelper.query(preferencesContent, PreferencesID.AUDIO_DOWNLOAD_FOLDER_PATH.name(), TTPodConfig.getSongPath());
    }

    /* renamed from: b */
    public static void setAutoDownloadLyricNetwork(AutoDownloadNetworkType autoDownloadNetworkType) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUTO_DOWNLOAD_LYRIC_NETWORK.name(), Integer.valueOf(autoDownloadNetworkType.ordinal()));
    }

    /* renamed from: O */
    public static AutoDownloadNetworkType getDownloadLyricNetWorkType() {
        return AutoDownloadNetworkType.values()[AccessHelper.queryId(preferencesContent, PreferencesID.AUTO_DOWNLOAD_LYRIC_NETWORK.name(), AutoDownloadNetworkType.ALL.ordinal())];
    }

    /* renamed from: b */
    public static void setLyricHighlightColor(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.LYRIC_HIGHLIGHT_COLOR.name(), Integer.valueOf(i));
    }

    /* renamed from: P */
    public static int getLyricHighlightColor() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.LYRIC_HIGHLIGHT_COLOR.name(), -1);
    }

    /* renamed from: c */
    public static void setLyricFontSize(int lyricFontSize) {
        AccessHelper.putString(preferencesContent, PreferencesID.LYRIC_FONT_SIZE.name(), lyricFontSize + "");
    }

    /* renamed from: Q */
    public static int getLyricFontSize() {
        String fontSize = AccessHelper.query(preferencesContent, PreferencesID.LYRIC_FONT_SIZE.name(), "");
        if (fontSize == null || fontSize.length() <= 0) {
            return 0;
        }
        try {
            return Integer.parseInt(fontSize);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: R */
    public static boolean kalaOkEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.LYRIC_KALA_OK_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: y */
    public static void setLyricKalaOkEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.LYRIC_KALA_OK_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: S */
    public static int getLyricAlignment() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.LYRIC_ALIGNMENT.name(), -1);
    }

    /* renamed from: T */
    public static boolean isLyricFade() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.LYRIC_FADE.name(), (Boolean) true);
    }

    /* renamed from: U */
    public static int getPlayLastDisplayPanelId() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.PLAYER_LAST_DISPLAY_PANEL.name(), 1);
    }

    /* renamed from: d */
    public static void setPlayerLastDisplayPanel(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.PLAYER_LAST_DISPLAY_PANEL.name(), Integer.valueOf(i));
    }

    /* renamed from: h */
    public static void setSkinPath(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.SKIN_PATH.name(), str);
    }

    /* renamed from: V */
    public static String getSkinPath() {
        return AccessHelper.query(preferencesContent, PreferencesID.SKIN_PATH.name(), (String) null);
    }

    /* renamed from: W */
    public static String getFirstSkinItemPath() {
        return "assets://" + AllLocalSkinListLoader.getFirstSkinItem().getPath();
    }

    /* renamed from: i */
    public static void setBackgroundPath(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.BACKGROUND_PATH.name(), str);
    }

    /* renamed from: X */
    public static String getBackgroundPath() {
        return AccessHelper.query(preferencesContent, PreferencesID.BACKGROUND_PATH.name(), "follow_skin");
    }

    /* renamed from: Y */
    public static boolean isFollowSkinBackground() {
        return getBackgroundPath().startsWith("follow_skin");
    }

    /* renamed from: Z */
    public static int getMiniLyricFontSize() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.MINI_LYRIC_FONT_SIZE.name(), 20);
    }

    /* renamed from: e */
    public static void setMiniLyricFontSize(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.MINI_LYRIC_FONT_SIZE.name(), Integer.valueOf(i));
    }

    /* renamed from: aa */
    public static boolean isMiniLyricLockedEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_MINI_LYRIC_LOCKED_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: z */
    public static void setMiniLyricLockedEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_MINI_LYRIC_LOCKED_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: ab */
    public static int getMiniLyricColorStyle() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.MINI_LYRIC_COLOR_STYLE.name(), 20);
    }

    /* renamed from: f */
    public static void setMiniLyricColorStyle(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.MINI_LYRIC_COLOR_STYLE.name(), Integer.valueOf(i));
    }

    /* renamed from: g */
    public static void setMiniLyricYPosition(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.MINI_LYRIC_Y_POSITION.name(), Integer.valueOf(i));
    }

    /* renamed from: ac */
    public static int getMiniLyricYPosition() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.MINI_LYRIC_Y_POSITION.name(), DisplayUtils.getHeight() >> 2);
    }

    /* renamed from: ad */
    public static boolean isCloudAudioEffectEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_CLOUD_AUDIO_EFFECT_ENABLED.name(), (Boolean) false);
    }

    /* renamed from: A */
    public static void setCloudAudioEffectEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_CLOUD_AUDIO_EFFECT_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: B */
    public static void setForceRequestAudioEffect(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.FORCE_REQUEST_AUDIO_EFFECT.name(), Boolean.valueOf(z));
    }

    /* renamed from: ae */
    public static boolean isForceRequestAudioEffect() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.FORCE_REQUEST_AUDIO_EFFECT.name(), (Boolean) false);
    }

    /* renamed from: h */
    public static void setCurrentReverbNum(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.CURRENT_REVERB_NUM.name(), Integer.valueOf(i));
    }

    /* renamed from: af */
    public static int getCurrentReverbNum() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.CURRENT_REVERB_NUM.name(), 0);
    }

    /* renamed from: ag */
    public static String getEqualizerSetting() {
        return AccessHelper.query(preferencesContent, PreferencesID.EQUALIZER_SETTING.name(), (String) null);
    }

    /* renamed from: j */
    public static void setEqualizerSetting(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.EQUALIZER_SETTING.name(), str);
    }

    /* renamed from: ah */
    public static String getCustomEqualizerSetting() {
        return AccessHelper.query(preferencesContent, PreferencesID.CUSTOM_EQUALIZER_SETTING.name(), (String) null);
    }

    /* renamed from: k */
    public static void setCustomEqualizerSetting(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.CUSTOM_EQUALIZER_SETTING.name(), str);
    }

    /* renamed from: ai */
    public static int getReverbPreset() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.REVERB_PRESET.name(), 0);
    }

    /* renamed from: i */
    public static void setReverbPreset(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.REVERB_PRESET.name(), Integer.valueOf(i));
    }

    /* renamed from: aj */
    public static int getBassboostStrength() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.BASSBOOST_STRENGTH.name(), 0);
    }

    /* renamed from: j */
    public static void setBassboostStrength(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.BASSBOOST_STRENGTH.name(), Integer.valueOf(i));
    }

    /* renamed from: C */
    public static void setEffectIsEdit(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.EFFECT_IS_EDIT.name(), Boolean.valueOf(z));
    }

    /* renamed from: ak */
    public static boolean isEffectIsEdit() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.EFFECT_IS_EDIT.name(), (Boolean) false);
    }

    /* renamed from: al */
    public static boolean isBoostlimitEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_BOOSTLIMIT_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: D */
    public static void setBoostlimitEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_BOOSTLIMIT_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: am */
    public static int getTrebleboostStrength() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.TREBLEBOOST_STRENGTH.name(), 0);
    }

    /* renamed from: k */
    public static void setTrebleboostStrength(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.TREBLEBOOST_STRENGTH.name(), Integer.valueOf(i));
    }

    /* renamed from: an */
    public static int getVirtualizerStrength() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.VIRTUALIZER_STRENGTH.name(), 0);
    }

    /* renamed from: l */
    public static void setVirtualizerStrength(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.VIRTUALIZER_STRENGTH.name(), Integer.valueOf(i));
    }

    /* renamed from: ao */
    public static float getChannelBalance() {
        return AccessHelper.getFloat(preferencesContent, PreferencesID.CHANNEL_BALANCE.name(), 0.0f);
    }

    /* renamed from: a */
    public static void setChannelBalance(float f) {
        AccessHelper.putFloat(preferencesContent, PreferencesID.CHANNEL_BALANCE.name(), Float.valueOf(f));
    }

    /* renamed from: a */
    public static void setSortOrderPrefix(String str, String str2) {
        if (str.startsWith(MediaStorage.GROUP_ID_ARTIST_PREFIX)) {
            str = MediaStorage.GROUP_ID_ARTIST_PREFIX;
        } else if (str.startsWith(MediaStorage.GROUP_ID_FOLDER_PREFIX)) {
            str = MediaStorage.GROUP_ID_FOLDER_PREFIX;
        } else if (str.startsWith(MediaStorage.GROUP_ID_GENRE_PREFIX)) {
            str = MediaStorage.GROUP_ID_GENRE_PREFIX;
        }
        AccessHelper.putString(preferencesContent, PreferencesID.SORT_ORDER_PREFIX.name() + str, str2);
    }

    /* renamed from: l */
    public static String getSortOrderPrefix(String str) {
        String str2 = "title_key";
        if (MediaStorage.GROUP_ID_RECENTLY_ADD.equals(str)) {
            str2 = MediaStorage.MEDIA_ORDER_BY_ADD_TIME_DESC;
        } else if (MediaStorage.GROUP_ID_RECENTLY_PLAY.equals(str)) {
            str2 = MediaStorage.MEDIA_ORDER_BY_PLAY_TIME_DESC;
        } else if (MediaStorage.GROUP_ID_FAV_LOCAL.equals(str) || str.startsWith(MediaStorage.GROUP_ID_ONLINE_FAV_PREFIX) || MediaStorage.GROUP_ID_EFFECT_LOCAL.equals(str) || str.startsWith(MediaStorage.GROUP_ID_EFFECT_ONLINE) || MediaStorage.GROUP_ID_FAV.equals(str)) {
            str2 = MediaStorage.MEDIA_ORDER_BY_ADD_CUSTOM_GROUP_TIME_DESC;
        } else if (str.equals(MediaStorage.GROUP_ID_DOWNLOAD)) {
            str2 = MediaStorage.MEDIA_ORDER_BY_ADD_TIME_DESC;
        } else if (str.startsWith(MediaStorage.GROUP_ID_CUSTOM_PREFIX) && !MediaStorage.GROUP_ID_ALL_LOCAL.equals(str)) {
            str2 = MediaStorage.MEDIA_ORDER_BY_CUSTOM;
        } else if (str.startsWith(MediaStorage.GROUP_ID_ARTIST_PREFIX)) {
            str = MediaStorage.GROUP_ID_ARTIST_PREFIX;
        } else if (str.startsWith(MediaStorage.GROUP_ID_FOLDER_PREFIX)) {
            str = MediaStorage.GROUP_ID_FOLDER_PREFIX;
        } else if (str.startsWith(MediaStorage.GROUP_ID_GENRE_PREFIX)) {
            str = MediaStorage.GROUP_ID_GENRE_PREFIX;
        } else if (str.startsWith(MediaStorage.GROUP_ID_ALBUM_PREFIX)) {
            str2 = "track";
        }
        return AccessHelper.query(preferencesContent, PreferencesID.SORT_ORDER_PREFIX.name() + str, str2);
    }

    /* renamed from: ap */
    public static boolean isFirstUseAudioEffect() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_FIRST_USE_AUDIO_EFFECT.name(), (Boolean) true);
    }

    /* renamed from: E */
    public static void setFirstUseAudioEffect(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_FIRST_USE_AUDIO_EFFECT.name(), Boolean.valueOf(z));
    }

    /* renamed from: aq */
    public static TTPodUser getUserInfo() {
        String m3092a = AccessHelper.query(preferencesContent, PreferencesID.USER_INFO.name(), (String) null);
        if (StringUtils.isEmpty(m3092a)) {
            return null;
        }
        return (TTPodUser) JSONUtils.fromJson(m3092a, TTPodUser.class);
    }

    /* renamed from: a */
    public static void setUserInfo(User user) {
        AccessHelper.putString(preferencesContent, PreferencesID.USER_INFO.name(), user == null ? null : JSONUtils.toJson(user));
    }

    /* renamed from: a */
    public static void setLatestUpdateVersionTime(Long l) {
        AccessHelper.putLong(preferencesContent, PreferencesID.LATEST_UPDATE_VERSION_TIME.name(), l);
    }

    /* renamed from: ar */
    public static Long getLatestUpdateVersionTime() {
        return Long.valueOf(AccessHelper.getLong(preferencesContent, PreferencesID.LATEST_UPDATE_VERSION_TIME.name(), 0L));
    }

    /* renamed from: as */
    public static String getIgnoreUpdateVersion() {
        return AccessHelper.query(preferencesContent, PreferencesID.IGNORE_UPDATE_VERSION.name(), "1.0.0");
    }

    /* renamed from: at */
    public static boolean isHeadsetPlugTipDone() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.HEADSET_PLUG_TIP_DONE.name(), (Boolean) false);
    }

    /* renamed from: F */
    public static void setHeadsetPlugTipDone(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.HEADSET_PLUG_TIP_DONE.name(), Boolean.valueOf(z));
    }

    /* renamed from: au */
    public static int getLandscapeEffectIndex() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.LANDSCAPE_EFFECT_INDEX.name(), 0);
    }

    /* renamed from: m */
    public static void setLandscapeEffectIndex(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.LANDSCAPE_EFFECT_INDEX.name(), Integer.valueOf(i));
    }

    /* renamed from: av */
    public static boolean isShowNewLandscape() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_NEW_LANDSCAPE.name(), (Boolean) false);
    }

    /* renamed from: G */
    public static void setShowNewLandscape(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_NEW_LANDSCAPE.name(), Boolean.valueOf(z));
    }

    /* renamed from: aw */
    public static boolean isFollowedTtpodSinaWeibo() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_FOLLOWED_TTPOD_SINA_WEIBO.name(), (Boolean) false);
    }

    /* renamed from: H */
    public static void setFollowedTtpodSinaWeibo(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_FOLLOWED_TTPOD_SINA_WEIBO.name(), Boolean.valueOf(z));
    }

    /* renamed from: ax */
    public static boolean isNeedResumePlayStatusFromSoundSeach() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_NEED_RESUME_PLAY_STATUS_FROM_SOUND_SEACH.name(), (Boolean) false);
    }

    /* renamed from: I */
    public static void setNeedResumePlayStatusFromSoundSeach(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_NEED_RESUME_PLAY_STATUS_FROM_SOUND_SEACH.name(), Boolean.valueOf(z));
    }

    /* renamed from: ay */
    public static String getPushClientIdLastRecordedTime() {
        return AccessHelper.query(preferencesContent, PreferencesID.PUSH_CLIENT_ID_LAST_RECORDED_TIME.name(), (String) null);
    }

    /* renamed from: m */
    public static void setPushClientIdLastRecordedTime(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.PUSH_CLIENT_ID_LAST_RECORDED_TIME.name(), str);
    }

    /* renamed from: az */
    public static String getPushClientId() {
        return AccessHelper.query(preferencesContent, PreferencesID.PUSH_CLIENT_ID.name(), (String) null);
    }

    /* renamed from: n */
    public static void setPushClientId(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.PUSH_CLIENT_ID.name(), str);
    }

    /* renamed from: J */
    public static void setShowDesktopLyricSettingTipShow(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_DESKTOP_LYRIC_SETTING_TIP_SHOW.name(), Boolean.valueOf(z));
    }

    /* renamed from: aA */
    public static boolean isShowDesktopLyricSettingTipShow() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_DESKTOP_LYRIC_SETTING_TIP_SHOW.name(), (Boolean) true);
    }

    /* renamed from: K */
    public static void setShowMusiccircleFindFriendGuide(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_MUSICCIRCLE_FIND_FRIEND_GUIDE.name(), Boolean.valueOf(z));
    }

    /* renamed from: aB */
    public static int getImageDownAmountWifi() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.IMAGE_DOWN_AMOUNT_WIFI.name(), 5);
    }

    /* renamed from: aC */
    public static int getImageDownAmount2g() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.IMAGE_DOWN_AMOUNT_2G.name(), 2);
    }

    /* renamed from: n */
    public static void setImageDownAmountWifi(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.IMAGE_DOWN_AMOUNT_WIFI.name(), Integer.valueOf(i));
    }

    /* renamed from: o */
    public static void setImageDownAmount2g(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.IMAGE_DOWN_AMOUNT_2G.name(), Integer.valueOf(i));
    }

    /* renamed from: aD */
    public static boolean isArtistPicPlay() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.ARTIST_PIC_PLAY.name(), (Boolean) true);
    }

    /* renamed from: L */
    public static void setArtistPicPlay(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.ARTIST_PIC_PLAY.name(), Boolean.valueOf(z));
    }

    /* renamed from: aE */
    public static String getLatestUpdateVersion() {
        return AccessHelper.query(preferencesContent, PreferencesID.LATEST_UPDATE_VERSION.name(), "0");
    }

    /* renamed from: o */
    public static void setLatestUpdateVersion(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.LATEST_UPDATE_VERSION.name(), str);
    }

    /* renamed from: p */
    public static void setAppVersion(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.APP_VERSION.name(), str);
    }

    /* renamed from: aF */
    public static String getAppVersion() {
        return AccessHelper.query(preferencesContent, PreferencesID.APP_VERSION.name(), "");
    }

    /* renamed from: aG */
    public static boolean isAppVersionChanged() {
        return !EnvironmentUtils.AppConfig.getAppVersion().equals(getAppVersion());
    }

    /* renamed from: q */
    public static void setInstallInfo(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.INSTALL_INFO.name(), str);
    }

    /* renamed from: aH */
    public static String getInstallInfo() {
        return AccessHelper.query(preferencesContent, PreferencesID.INSTALL_INFO.name(), "");
    }

    /* renamed from: M */
    public static void setIpSupport(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_IP_SUPPORT.name(), Boolean.valueOf(z));
    }

    /* renamed from: aI */
    public static boolean isIpSupport() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_IP_SUPPORT.name(), (Boolean) true);
    }

    /* renamed from: N */
    public static void setSearchRestricted(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SEARCH_RESTRICTED.name(), Boolean.valueOf(z));
    }

    /* renamed from: aJ */
    public static boolean isSearchRestricted() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SEARCH_RESTRICTED.name(), (Boolean) true);
    }

    /* renamed from: O */
    public static void setShow360Guide(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_360_GUIDE.name(), Boolean.valueOf(z));
    }

    /* renamed from: P */
    public static void setShow360Union(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_360_UNION.name(), Boolean.valueOf(z));
    }

    /* renamed from: Q */
    public static void setShowViewPagerGuideEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_VIEW_PAGER_GUIDE_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: aK */
    public static boolean isShowViewPagerGuideEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_VIEW_PAGER_GUIDE_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: R */
    public static void setShowSlidingGuideEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_SLIDING_GUIDE_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: aL */
    public static boolean isShowSlidingGuideEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_SLIDING_GUIDE_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: aM */
    public static boolean isShowDownloadHighlight() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_DOWNLOAD_HIGHLIGHT.name(), (Boolean) false);
    }

    /* renamed from: S */
    public static void setShowDownloadHighlight(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_DOWNLOAD_HIGHLIGHT.name(), Boolean.valueOf(z));
    }

    /* renamed from: T */
    public static void setShowMvDownloadHighlight(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_MV_DOWNLOAD_HIGHLIGHT.name(), Boolean.valueOf(z));
    }

    /* renamed from: U */
    public static void setShowAppDownloadHighlight(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_APP_DOWNLOAD_HIGHLIGHT.name(), Boolean.valueOf(z));
    }

    /* renamed from: aN */
    public static boolean isShowAppDownloadHighlight() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_APP_DOWNLOAD_HIGHLIGHT.name(), (Boolean) false);
    }

    /* renamed from: aO */
    public static boolean isShowEffectHighlight() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_EFFECT_HIGHLIGHT.name(), (Boolean) true);
    }

    /* renamed from: V */
    public static void setShowEffectHighlight(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_EFFECT_HIGHLIGHT.name(), Boolean.valueOf(z));
    }

    /* renamed from: aP */
    public static boolean isShowFavoriteHighlight() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_FAVORITE_HIGHLIGHT.name(), (Boolean) false);
    }

    /* renamed from: W */
    public static void setShowFavoriteHighlight(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_FAVORITE_HIGHLIGHT.name(), Boolean.valueOf(z));
    }

    /* renamed from: aQ */
    public static boolean isBackgroundState() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_BACKGROUND_STATE.name(), (Boolean) false);
    }

    /* renamed from: X */
    public static void setBackgroundState(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_BACKGROUND_STATE.name(), Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static void registerPreferenceChangeListener(PreferencesID preferencesID, OnPreferenceChangeListener interfaceC2031a) {
        registerPreferenceChangeListener(context, preferencesID, interfaceC2031a);
    }

    /* renamed from: a */
    public static void registerPreferenceChangeListener(Context context, PreferencesID preferencesID, OnPreferenceChangeListener interfaceC2031a) {
        DebugUtils.assertNotNull(preferencesID, "preferencesID");
        DebugUtils.assertPair(Boolean.valueOf(preferencesID.isNotifyChanged()), preferencesID.name() + ".mSendChangedNotify", Boolean.TRUE, "Boolean.TRUE");
        AccessHelper.registerPreferenceListener(context, preferencesID, interfaceC2031a);
    }

    /* renamed from: b */
    public static void unregisterPreferenceChangeListener(PreferencesID preferencesID, OnPreferenceChangeListener interfaceC2031a) {
        unregisterPreferenceChangeListener(context, preferencesID, interfaceC2031a);
    }

    /* renamed from: b */
    public static void unregisterPreferenceChangeListener(Context context, PreferencesID preferencesID, OnPreferenceChangeListener interfaceC2031a) {
        DebugUtils.assertNotNull(preferencesID, "preferencesID");
        DebugUtils.assertPair(Boolean.valueOf(preferencesID.isNotifyChanged()), preferencesID.name() + ".mSendChangedNotify", Boolean.TRUE, "Boolean.TRUE");
        AccessHelper.unregisterPreferenceListener(context, preferencesID, interfaceC2031a);
    }

    /* renamed from: a */
    public static void setCurrentArtistBitmapPath(String str, MediaItem mediaItem) {
        if (mediaItem != null && !mediaItem.isNull()) {
            AccessHelper.putString(preferencesContent, PreferencesID.CURRENT_ARTIST_BITMAP_PATH.name(), mediaItem.getID() + str);
        }
    }

    /* renamed from: a */
    public static String getCurrentArtistBitmapPath(MediaItem mediaItem) {
        if (mediaItem != null && !mediaItem.isNull()) {
            String m3092a = AccessHelper.query(preferencesContent, PreferencesID.CURRENT_ARTIST_BITMAP_PATH.name(), "");
            if (m3092a.startsWith(mediaItem.getID())) {
                return m3092a.substring(mediaItem.getID().length());
            }
        }
        return "";
    }

    /* renamed from: b */
    public static void setCurrentLyricPath(String str, MediaItem mediaItem) {
        if (mediaItem != null && !mediaItem.isNull()) {
            AccessHelper.putString(preferencesContent, PreferencesID.CURRENT_LYRIC_PATH.name(), mediaItem.getID() + str);
        }
    }

    /* renamed from: b */
    public static String getCurrentLyricPath(MediaItem mediaItem) {
        if (mediaItem != null && !mediaItem.isNull()) {
            String m3092a = AccessHelper.query(preferencesContent, PreferencesID.CURRENT_LYRIC_PATH.name(), "");
            if (m3092a.startsWith(mediaItem.getID())) {
                return m3092a.substring(mediaItem.getID().length());
            }
        }
        return "";
    }

    /* renamed from: aR */
    public static int getNotificationPriority() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.NOTIFICATION_PRIORITY.name(), 0);
    }

    /* renamed from: p */
    public static void setNotificationPriority(int i) {
        if (i < -2 || i > 2) {
            throw new IllegalArgumentException("priority should be <= NotificationUtils.NOTIFICATION_PRIORITY_MAXor >= NotificationUtils.NOTIFICATION_PRIORITY_MIN");
        }
        AccessHelper.putInt(preferencesContent, PreferencesID.NOTIFICATION_PRIORITY.name(), Integer.valueOf(i));
    }

    /* renamed from: aS */
    public static boolean isShowPreviousInNotificationEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_PREVIOUS_IN_NOTIFICATION_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: Y */
    public static void setShowPreviousInNotificationEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_PREVIOUS_IN_NOTIFICATION_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: aT */
    public static boolean isShowCloseInNotificationEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_CLOSE_IN_NOTIFICATION_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: Z */
    public static void setShowCloseInNotificationEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_CLOSE_IN_NOTIFICATION_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: aU */
    public static boolean isShowNotificationWhilePausedEnabled() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_NOTIFICATION_WHILE_PAUSED_ENABLED.name(), (Boolean) true);
    }

    /* renamed from: aa */
    public static void setShowNotificationWhilePausedEnabled(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_NOTIFICATION_WHILE_PAUSED_ENABLED.name(), Boolean.valueOf(z));
    }

    /* renamed from: q */
    public static void setAudioFadeLength(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDIO_FADE_LENGTH.name(), Integer.valueOf(i));
    }

    /* renamed from: aV */
    public static int getAudioFadeLength() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.AUDIO_FADE_LENGTH.name(), 500);
    }

    /* renamed from: r */
    public static void setAudioFadePalyPauseLength(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDIO_FADE_PALY_PAUSE_LENGTH.name(), Integer.valueOf(i));
    }

    /* renamed from: aW */
    public static int getAudioFadePalyPauseLength() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.AUDIO_FADE_PALY_PAUSE_LENGTH.name(), 500);
    }

    /* renamed from: r */
    public static void setCacheMediaFolderPath(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.CACHED_MEDIA_FOLDER_PATH.name(), str);
    }

    /* renamed from: aX */
    public static String getCacheMediaFolderPath() {
        return AccessHelper.query(preferencesContent, PreferencesID.CACHED_MEDIA_FOLDER_PATH.name(), TTPodConfig.getCacheMediaPath());
    }

    /* renamed from: s */
    public static void setAudioFadeSeekLength(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDIO_FADE_SEEK_LENGTH.name(), Integer.valueOf(i));
    }

    /* renamed from: aY */
    public static int getAudioFadeSeekLength() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.AUDIO_FADE_SEEK_LENGTH.name(), 500);
    }

    /* renamed from: aZ */
    public static int getAudioSessionId() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.AUDIO_SESSION_ID.name(), 0);
    }

    /* renamed from: t */
    public static void setAudioSessionId(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.AUDIO_SESSION_ID.name(), Integer.valueOf(i));
    }

    /* renamed from: s */
    public static void setOnlineOrigin(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.ONLINE_ORIGIN.name(), str);
    }

    /* renamed from: ba */
    public static String getOnlineOrigin() {
        return AccessHelper.query(preferencesContent, PreferencesID.ONLINE_ORIGIN.name(), "");
    }

    /* renamed from: bb */
    public static Long getValidStartupTime() {
        return Long.valueOf(AccessHelper.getLong(preferencesContent, PreferencesID.VALID_STARTUP_TIME.name(), 0L));
    }

    /* renamed from: b */
    public static void setValidStartupTime(Long l) {
        AccessHelper.putLong(preferencesContent, PreferencesID.VALID_STARTUP_TIME.name(), l);
    }

    /* renamed from: t */
    public static void setOnlineMediaListGroupName(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.ONLINE_MEDIA_LIST_GROUP_NAME.name(), str);
    }

    /* renamed from: bc */
    public static String getOnlineMediaListGroupName() {
        return AccessHelper.query(preferencesContent, PreferencesID.ONLINE_MEDIA_LIST_GROUP_NAME.name(), "");
    }

    /* renamed from: bd */
    public static int getAppRuningState() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.APP_RUNNING_STATE.name(), 0);
    }

    /* renamed from: u */
    public static void setAppRunningState(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.APP_RUNNING_STATE.name(), Integer.valueOf(i));
    }

    /* renamed from: b */
    public static void setAppStartupTime(long j) {
        AccessHelper.putLong(preferencesContent, PreferencesID.APP_STARTUP_TIME.name(), Long.valueOf(j));
    }

    /* renamed from: be */
    public static long getAppStartupTime() {
        return AccessHelper.getLong(preferencesContent, PreferencesID.APP_STARTUP_TIME.name(), 0L);
    }

    /* renamed from: c */
    public static void setAppExitTime(long j) {
        AccessHelper.putLong(preferencesContent, PreferencesID.APP_EXIT_TIME.name(), Long.valueOf(j));
    }

    /* renamed from: bf */
    public static long getAppExitTime() {
        return AccessHelper.getLong(preferencesContent, PreferencesID.APP_EXIT_TIME.name(), 0L);
    }

    /* renamed from: bg */
    public static String getHomepageElementSetting() {
        return AccessHelper.query(preferencesContent, PreferencesID.HOMEPAGE_ELEMENT_SETTING.name(), "");
    }

    /* renamed from: u */
    public static void setHomepageElementSetting(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.HOMEPAGE_ELEMENT_SETTING.name(), str);
    }

    /* renamed from: bh */
    public static boolean isShowUnicomFlowHighlight() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_SHOW_UNICOM_FLOW_HIGHLIGHT.name(), (Boolean) true);
    }

    /* renamed from: ab */
    public static void setShowUnicomFlowHighlight(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_SHOW_UNICOM_FLOW_HIGHLIGHT.name(), Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static void setUnicomFlowCheckLastTime(Date date) {
        AccessHelper.putLong(preferencesContent, PreferencesID.UNICOM_FLOW_CHECK_LAST_TIME.name(), Long.valueOf(date.getTime()));
    }

    /* renamed from: b */
    public static void setUnicomFlowConfigLastTime(Date date) {
        AccessHelper.putLong(preferencesContent, PreferencesID.UNICOM_FLOW_CONFIG_LAST_TIME.name(), Long.valueOf(date.getTime()));
    }

    /* renamed from: bi */
    public static Date getUnicomFlowConfigLastTime() {
        return new Date(AccessHelper.getLong(preferencesContent, PreferencesID.UNICOM_FLOW_CONFIG_LAST_TIME.name(), 0L));
    }

    /* renamed from: ac */
    public static void setUnicomFlowProxyMvDialog(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.UNICOM_FLOW_PROXY_MV_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: bj */
    public static boolean isUnicomFlowProxyMvDialog() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.UNICOM_FLOW_PROXY_MV_DIALOG.name(), (Boolean) true);
    }

    /* renamed from: bk */
    public static boolean isUnicomFlowSongMvDialog() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.UNICOM_FLOW_SONG_MV_DIALOG.name(), (Boolean) true);
    }

    /* renamed from: ad */
    public static void setUnicomFlowSongMvDialog(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.UNICOM_FLOW_SONG_MV_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: bl */
    public static float getUnicomUnopenFlowSize() {
        return AccessHelper.getFloat(preferencesContent, PreferencesID.UNICOM_UNOPEN_FLOW_SIZE.name(), 30.0f);
    }

    /* renamed from: b */
    public static void setUnicomUnopenFlowSize(float f) {
        AccessHelper.putFloat(preferencesContent, PreferencesID.UNICOM_UNOPEN_FLOW_SIZE.name(), Float.valueOf(f));
    }

    /* renamed from: ae */
    public static void setUnicomFlow2g3gMvDialog(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.UNICOM_FLOW_2G_3G_MV_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: bm */
    public static boolean isUnicomFlow2g3gMvDialog() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.UNICOM_FLOW_2G_3G_MV_DIALOG.name(), (Boolean) true);
    }

    /* renamed from: af */
    public static void setPopupMonthendDialog(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.IS_POPUP_MONTHEND_DIALOG.name(), Boolean.valueOf(z));
    }

    /* renamed from: bn */
    public static boolean isPopupMonthendDialog() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.IS_POPUP_MONTHEND_DIALOG.name(), (Boolean) true);
    }

    /* renamed from: v */
    public static void setMvCheckType(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.MV_CHECK_TYPE.name(), Integer.valueOf(i));
    }

    /* renamed from: bo */
    public static int getMvCheckType() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.MV_CHECK_TYPE.name(), 0);
    }

    /* renamed from: bp */
    public static boolean isAppRecommendMenuVisible() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.APP_RECOMMEND_MENU_VISIBLE.name(), (Boolean) true);
    }

    /* renamed from: ag */
    public static void setAppRecommendMenuVisible(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.APP_RECOMMEND_MENU_VISIBLE.name(), Boolean.valueOf(z));
    }

    /* renamed from: bq */
    public static boolean isRecommendEnable() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.RECOMMEND_ENABLE.name(), (Boolean) true);
    }

    /* renamed from: ah */
    public static void setRecommendEnable(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.RECOMMEND_ENABLE.name(), Boolean.valueOf(z));
    }

    /* renamed from: ai */
    public static void setDownloadChoseDialogEnable(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.DOWNLOAD_CHOSE_DIALOG_ENABLE.name(), Boolean.valueOf(z));
    }

    /* renamed from: br */
    public static boolean isDownloadChoseDialogEnable() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.DOWNLOAD_CHOSE_DIALOG_ENABLE.name(), (Boolean) true);
    }

    /* renamed from: bs */
    public static boolean isShowBackgroundMore() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.SHOW_BACKGROUND_MORE.name(), (Boolean) false);
    }

    /* renamed from: aj */
    public static void setShowBackgroundMore(boolean z) {
        AccessHelper.putBoolean(preferencesContent, PreferencesID.SHOW_BACKGROUND_MORE.name(), Boolean.valueOf(z));
    }

    /* renamed from: bt */
    public static long getBackgroundMoreCreateTime() {
        return AccessHelper.getLong(preferencesContent, PreferencesID.BACKGROUND_MORE_CREATE_TIME.name(), 0L);
    }

    /* renamed from: d */
    public static void setBackgroundMoreCreateTime(long j) {
        AccessHelper.putLong(preferencesContent, PreferencesID.BACKGROUND_MORE_CREATE_TIME.name(), Long.valueOf(j));
    }

    /* renamed from: e */
    public static void setFeedbackLastUpdateTime(long j) {
        AccessHelper.putLong(preferencesContent, PreferencesID.FEEDBACK_LAST_UPDATE_TIME.name(), Long.valueOf(j));
    }

    /* renamed from: bu */
    public static long getFeedbackLastUpdateTime() {
        return AccessHelper.getLong(preferencesContent, PreferencesID.FEEDBACK_LAST_UPDATE_TIME.name(), 0L);
    }

    /* renamed from: bv */
    public static boolean isFeedbackHasUpdate() {
        return AccessHelper.getBoolean(preferencesContent, PreferencesID.FEEDBACK_HAS_UPDATE.name(), (Boolean) false);
    }

    /* renamed from: w */
    public static void setLastOpenRecommendPageTime(int i) {
        AccessHelper.putInt(preferencesContent, PreferencesID.LAST_OPEN_RECOMMEND_PAGE_TIME.name(), Integer.valueOf(i));
    }

    /* renamed from: bw */
    public static int getLastOpenRecommendPageTime() {
        return AccessHelper.queryId(preferencesContent, PreferencesID.LAST_OPEN_RECOMMEND_PAGE_TIME.name(), 0);
    }

    /* renamed from: a */
    public static void setGroupSortOrderPrefix(GroupType groupType, String str) {
        String getSortOrderByGroupType = getSortOrderByGroupType(groupType);
        if (getSortOrderByGroupType != null) {
            AccessHelper.putString(preferencesContent, PreferencesID.GROUP_SORT_ORDER_PREFIX.name() + getSortOrderByGroupType, str);
        }
    }

    /* renamed from: b */
    private static String getSortOrderByGroupType(GroupType groupType) {
        if (groupType == GroupType.DEFAULT_ARTIST) {
            return MediaStorage.GROUP_ID_ARTIST_PREFIX;
        }
        if (groupType == GroupType.DEFAULT_ALBUM) {
            return MediaStorage.GROUP_ID_ALBUM_PREFIX;
        }
        if (groupType != GroupType.DEFAULT_FOLDER) {
            return null;
        }
        return MediaStorage.GROUP_ID_FOLDER_PREFIX;
    }

    /* renamed from: a */
    public static String getGroupSortOrderPrefix(GroupType groupType) {
        String getSortOrderByGroupType = getSortOrderByGroupType(groupType);
        return getSortOrderByGroupType != null ? AccessHelper.query(preferencesContent, PreferencesID.GROUP_SORT_ORDER_PREFIX.name() + getSortOrderByGroupType, "") : "";
    }

    /* renamed from: bx */
    public static String getLastCmmusicInitSuccessImsi() {
        return AccessHelper.query(preferencesContent, PreferencesID.LAST_CMMUSIC_INIT_SUCCESS_IMSI.name(), "");
    }

    /* renamed from: v */
    public static void setLastCmmusicInitSuccessImsi(String str) {
        AccessHelper.putString(preferencesContent, PreferencesID.LAST_CMMUSIC_INIT_SUCCESS_IMSI.name(), str);
    }
}
