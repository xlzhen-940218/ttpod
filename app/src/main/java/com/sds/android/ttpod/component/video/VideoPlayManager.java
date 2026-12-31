package com.sds.android.ttpod.component.video;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;


import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.component.p087d.p088a.MessageDialog;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.player.PlayStatus;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import org.apache.http.client.methods.HttpGet;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class VideoPlayManager {

    /* renamed from: d */
    private static JSONObject jsonObject;

    /* renamed from: e */
    private static WeakReference<Context> contextRef;

    /* renamed from: f */
    private static MediaPlayer mediaPlayer;

    /* renamed from: g */
    private static ActionCallback actionCallback;

    /* renamed from: a */
    private static boolean isPlaying = false;

    /* renamed from: b */
    private static int stateValue = 0;

    /* renamed from: c */
    private static VideoPlayerInterface videoPlayerInterface = null;

    /* renamed from: h */
    private static boolean isEnabled = true;

    /* renamed from: i */
    private static BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.PACKAGE_ADDED")) {
                String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                VideoPlayManager.performAction();
                if (!StringUtils.isEmpty(schemeSpecificPart)) {
                    if ("com.storm.smart".equals(schemeSpecificPart)) {
                        //MVStatistic.m5071c(true);
                    }
                    if (StringUtils.equals(Cache.getInstance().getMvPluginInstalledName(), "waiting_intall")) {
                        Cache.getInstance().setMvPluginInstalledName(schemeSpecificPart);
                    }
                }
            }
        }
    };

    /* renamed from: j */
    private static MediaPlayer.OnErrorListener onErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.7
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            Preferences.setMvCheckType(2);
            if (VideoPlayManager.actionCallback != null) {
                VideoPlayManager.actionCallback.updateContent(false);
            }
            if (VideoPlayManager.mediaPlayer != null) {
                VideoPlayManager.mediaPlayer.stop();
                VideoPlayManager.mediaPlayer.release();
                return true;
            }
            return true;
        }
    };

    /* renamed from: k */
    private static MediaPlayer.OnCompletionListener onCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.8
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            Preferences.setMvCheckType(1);
            if (VideoPlayManager.actionCallback != null) {
                VideoPlayManager.actionCallback.updateContent(true);
            }
            if (VideoPlayManager.mediaPlayer != null) {
                VideoPlayManager.mediaPlayer.stop();
                VideoPlayManager.mediaPlayer.release();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.sds.android.ttpod.component.video.VideoPlayManager$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void updateContent(boolean z);
    }

    /* renamed from: a */
    public static MessageDialog getMessageDialog(final Context context, int i, final String str, final String str2, final boolean z, final DialogInterface.OnClickListener onClickListener) {
        //MVStatistic.m5077a();
        MessageDialog messageDialog = new MessageDialog(context, i, (BaseDialog.OnClickListener<MessageDialog>) null, (BaseDialog.OnClickListener<MessageDialog>) null);
        messageDialog.setOKCancelButton(R.string.download_experience, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MessageDialog messageDialog2) {
                messageDialog2.dismiss();
                if (onClickListener != null) {
                    onClickListener.onClick(messageDialog2, -1);
                }
                if (VideoPlayManager.videoPlayerInterface != null) {
                    Cache.getInstance().setMvPluginInstalledName("waiting_intall");
                    WeakReference unused = VideoPlayManager.contextRef = new WeakReference(context);
                    VideoPlayManager.handleContext4(context);
                    VideoPlayManager.videoPlayerInterface.executeAddDownloadTask2();
                    if (VideoPlayManager.videoPlayerInterface instanceof StormPlayer) {

                        //MVStatistic.m5075a(true);
                        return;
                    }
                }
            }
        }, R.string.cancel, new BaseDialog.OnClickListener<MessageDialog>() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.2
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MessageDialog messageDialog2) {
                messageDialog2.dismiss();
                if (onClickListener != null) {
                    onClickListener.onClick(messageDialog2, -2);
                }
                if (VideoPlayManager.videoPlayerInterface instanceof StormPlayer) {
                    //UmengStatisticUtils.m4866a(context, "storm", "uninstall_count");
                    //StatisticUtils.m4917a(219, (int) 65537, 1L);
                }
                if (z) {
                    //MVStatistic.m5075a(false);
                    VideoPlayerInterface unused = VideoPlayManager.videoPlayerInterface = new SystemVideoPlayer();
                    VideoPlayManager.videoPlayerInterface.handleContext(context, str, str2);
                    //StatisticUtils.m4917a(215, (int) 65537, 1L);
                }
            }
        });
        messageDialog.setTitle(R.string.prompt_title);
        messageDialog.show();
        return messageDialog;
    }

    /* renamed from: a */
    public static void playVideo(Context context, MediaItem mediaItem) {
        List<OnlineMediaItem.Url> mVUrls;
        if (context != null && mediaItem != null && !StringUtils.isEmpty(mediaItem.getExtra()) && (mVUrls = ((OnlineMediaItem) JSONUtils.fromJson(mediaItem.getExtra(), OnlineMediaItem.class)).getMVUrls()) != null && mVUrls.size() > 0) {
            showActionPopup(context, mVUrls.get(0).getUrl(), mediaItem.getTitle());
        }
    }

    /* renamed from: a */
    public static void showActionPopup(Context context, String str, String str2) {
        LogUtils.debug("VideoPlayManager", "tryToPlayVideo url=%s title=%s", str, str2);
        if (StringUtils.isEmpty(str)) {
            PopupsUtils.updateContent((int) R.string.mv_url_illegal);
        } else if (videoPlayerInterface != null) {
            handleContext2(context, str, str2);
        } else {
            handleContext5(context, str, str2, EnvironmentUtils.DeviceConfig.getNetworkType() == 2);
        }
    }

    /* renamed from: c */
    private static void handleContext3(Context context, String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            if (StringUtils.isEmpty(str2)) {
                str2 = "";
            }
            videoPlayerInterface = new SystemVideoPlayer();
            videoPlayerInterface.handleContext(context, str, str2);
            executePause();
            //MVStatistic.m5074b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void handleContext2(Context context, String str, String str2) {
        if (videoPlayerInterface != null && ((videoPlayerInterface instanceof SystemVideoPlayer) || checkCondition(context, videoPlayerInterface.buildText2()))) {
            videoPlayerInterface.handleContext(context, str, str2);
            executePause();
            //MVStatistic.m5074b();
        } else if (isEnabled) {
            isEnabled = false;
            handleContext(context, str, str2);
        } else if (StringUtils.equals(Cache.getInstance().getMvPluginInstalledName(), "tv.pps.mobile") || StringUtils.equals(Cache.getInstance().getMvPluginInstalledName(), "com.pplive.androidphone") || StringUtils.equals(Cache.getInstance().getMvPluginInstalledName(), "com.storm.smart")) {
            handleContext3(context, str, str2);
        } else {
            handleContext(context, str, str2);
        }
    }

    /* renamed from: e */
    private static void handleContext(final Context context, final String str, final String str2) {
        loadPreferenceValue(context, new ActionCallback() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.3
            @Override // com.sds.android.ttpod.component.video.VideoPlayManager.InterfaceC1344a
            /* renamed from: a */
            public void updateContent(boolean z) {
                VideoPlayManager.getMessageDialog(context, z ? R.string.mv_player_install_hint : R.string.system_codec_not_support, str, str2, z, null);
            }
        });
    }

    /* loaded from: classes.dex */
    public static class VideoBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            LogUtils.info("VideoPlayManager", action);
            if (action.equals("com.storm.smart.action.TTPOD_VIDEO_FINISH") || action.equals("com.sds.android.ttpod.video_finished")) {
                VideoPlayManager.executeResume();
            }
        }
    }

    /* renamed from: a */
    public static void handleContext5(final Context context, final String str, final String str2, final boolean z) {
        String getMvPluginInstalledName = Cache.getInstance().getMvPluginInstalledName();
        if ("tv.pps.mobile".equals(getMvPluginInstalledName)) {
            videoPlayerInterface = checkCondition(context, getMvPluginInstalledName) ? new PPSPlayer() : new SystemVideoPlayer();
        } else if ("com.pplive.androidphone".equals(getMvPluginInstalledName)) {
            videoPlayerInterface = checkCondition(context, getMvPluginInstalledName) ? new PPTVPlayer() : new SystemVideoPlayer();
        } else if ("com.storm.smart".equals(getMvPluginInstalledName)) {
            videoPlayerInterface = checkCondition(context, getMvPluginInstalledName) ? new StormPlayer() : new SystemVideoPlayer();
        } else {
            loadPreferenceValue(context, new ActionCallback() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.4
                @Override // com.sds.android.ttpod.component.video.VideoPlayManager.InterfaceC1344a
                /* renamed from: a */
                public void updateContent(final boolean z2) {
                    if (z2 && !z) {
                        VideoPlayerInterface unused = VideoPlayManager.videoPlayerInterface = new SystemVideoPlayer();
                        if (!StringUtils.isEmpty(str)) {
                            VideoPlayManager.handleContext2(context, str, str2);
                            return;
                        }
                        return;
                    }
                    TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Object[] objArr = new Object[4];
                            objArr[0] = "f" + EnvironmentUtils.AppConfig.getChannelType();
                            objArr[1] = Integer.valueOf(EnvironmentUtils.DeviceConfig.getNetworkType());
                            objArr[2] = EnvironmentUtils.AppConfig.getAppVersion();
                            objArr[3] = Integer.valueOf(z2 ? 1 : 0);
                            String format = String.format("http://api.busdh.com/market-api/splash/app?f=%s&net=%s&v=%s&type=2&local_play=%d", objArr);
                            HttpRequest.Response m8708a = HttpRequest.executeGetRequest(new HttpGet(format), (HashMap<String, Object>) null, (HashMap<String, Object>) null);
                            JSONObject m8393a = m8708a == null ? null : JSONUtils.create(m8708a.getInputStream());
                            if (m8393a != null) {
                                JSONObject unused2 = VideoPlayManager.jsonObject = m8393a;
                                return;
                            }
                            //ErrorStatistic.m5235d(format);
                            //ErrorStatistic.m5239a("ad_sdk", format);
                        }
                    }, new Runnable() { // from class: com.sds.android.ttpod.component.video.VideoPlayManager.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            VideoPlayerInterface unused2 = VideoPlayManager.videoPlayerInterface = VideoPlayManager.getVideoPlayerInterface(context, VideoPlayManager.jsonObject, z2);
                            if (!StringUtils.isEmpty(str)) {
                                VideoPlayManager.handleContext2(context, str, str2);
                            }
                        }
                    });
                }
            });
        }
    }

    /* renamed from: a */


    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static VideoPlayerInterface getVideoPlayerInterface(Context context, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return new SystemVideoPlayer();
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("data");
            int i = z ? 1 : 0;
            if (jSONArray != null && jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    if (jSONObject2 != null) {
                        String string = jSONObject2.getString("package_name");
                        String string2 = jSONObject2.getString("down_apk_url");
                        stateValue = jSONObject2.getInt("app_id");
                        int i3 = jSONObject2.getInt("local_paly");
                        boolean checkCondition = checkCondition(context, string);
                        if (!z) {
                            //m5810a(m5815a ? //MVStatistic.EnumC1771a.ALL_INSTALL : //MVStatistic.EnumC1771a.REQUEST_SUCCESS);
                            return new StormPlayer(string2);
                        } else if (i3 != i && !StringUtils.isEmpty(string2) && !StringUtils.isEmpty(string) && !checkCondition) {
                            if (StringUtils.equals(string, "tv.pps.mobile")) {
                                //m5810a(//MVStatistic.EnumC1771a.REQUEST_SUCCESS);
                                return new PPSPlayer(string2);
                            } else if (StringUtils.equals(string, "com.pplive.androidphone")) {
                                //m5810a(//MVStatistic.EnumC1771a.REQUEST_SUCCESS);
                                return new PPTVPlayer(string2);
                            } else if (StringUtils.equals(string, "com.storm.smart")) {
                               // m5810a(//MVStatistic.EnumC1771a.REQUEST_SUCCESS);
                                return new StormPlayer(string2);
                            }
                        }
                    }
                }
               // m5810a(//MVStatistic.EnumC1771a.ALL_INSTALL);
            } else {
               // m5810a(//MVStatistic.EnumC1771a.DATA_NULL);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new SystemVideoPlayer();
    }

    /* renamed from: a */
    private static boolean loadPreferenceValue(Context context, ActionCallback interfaceC1344a) {
        int getMvCheckType = 0;
        try {
            getMvCheckType = Preferences.getMvCheckType();
        } catch (Exception e) {
            e.printStackTrace();
            interfaceC1344a.updateContent(false);
        }
        if (getMvCheckType == 2) {
            interfaceC1344a.updateContent(false);
            return false;
        } else if (getMvCheckType == 1) {
            interfaceC1344a.updateContent(true);
            return true;
        } else {
            if (getMvCheckType == 0) {
                mediaPlayer = new MediaPlayer();
                mediaPlayer.setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MOVIE)
                        .build());
                AssetFileDescriptor openFd = null;
                try {
                    openFd = context.getAssets().openFd("mv_support_check.mp4");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                try {
                    mediaPlayer.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                actionCallback = interfaceC1344a;
                mediaPlayer.setOnErrorListener(onErrorListener);
                mediaPlayer.setOnCompletionListener(onCompletionListener);
                try {
                    mediaPlayer.prepare();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                if (mediaPlayer.getVideoWidth() <= 0) {
                    interfaceC1344a.updateContent(false);
                    Preferences.setMvCheckType(2);
                    return false;
                }
                mediaPlayer.start();
            }
            return false;
        }
    }

    /* renamed from: g */
    private static void executePause() {
        isPlaying = SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus() == PlayStatus.STATUS_PLAYING;
        if (isPlaying) {
            CommandCenter.getInstance().execute(new Command(CommandID.PAUSE, new Object[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void executeResume() {
        if (isPlaying) {
            CommandCenter.getInstance().execute(new Command(CommandID.RESUME, new Object[0]));
        }
    }

    /* renamed from: a */
    private static boolean checkCondition(Context context, String str) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        for (ApplicationInfo applicationInfo : context.getPackageManager().getInstalledApplications(8192)) {
            if (StringUtils.equals(applicationInfo.packageName, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void handleContext4(Context context) {
        if (context != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            com.sds.android.ttpod.framework.base.ReceiverUtils.registerReceiver(context, broadcastReceiver, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void performAction() {
        if (contextRef != null && contextRef.get() != null) {
            com.sds.android.ttpod.framework.base.ReceiverUtils.unregisterReceiver(contextRef.get(), broadcastReceiver);
        }
    }
}
