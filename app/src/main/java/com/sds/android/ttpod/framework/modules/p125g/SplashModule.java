package com.sds.android.ttpod.framework.modules.p125g;

import android.graphics.Bitmap;

import com.sds.android.cloudapi.ttpod.data.SplashItem;
import com.sds.android.cloudapi.ttpod.api.SplashAPI;
import com.sds.android.cloudapi.ttpod.result.SplashDataResult;
import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.BitmapUtils;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.sdk.lib.util.ZIPUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.apache.http.client.methods.HttpGet;

/* renamed from: com.sds.android.ttpod.framework.modules.g.d */
/* loaded from: classes.dex */
public final class SplashModule extends BaseModule {

    /* renamed from: a */
    private long timeMs2;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.SPLASH;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public long timeOutInMills() {
        return 15000L;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.LOAD_SPLASH, ReflectUtils.loadMethod(cls, "loadSplash", Integer.class, Integer.class));
        map.put(CommandID.SET_AUDIO_ENABLED, ReflectUtils.loadMethod(cls, "setAudioEnabled", Boolean.class));
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
    }

    public void loadSplash(final Integer num, final Integer num2) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.g.d.1
            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmap;
                int i;
                String str;
                long j;
                long j2 = 1500;
                SplashModule.this.createHelpFileIfNeeded(num2);
                SplashDataResult getSplashConfig = Cache.getInstance().getSplashConfig();
                if (getSplashConfig == null) {
                    bitmap = null;
                    i = 0;
                    str = null;
                    j = 1500;
                } else {
                    SplashInfoParser parse = SplashInfoParser.parse(getSplashConfig);
                    int getVersion = parse.getVersion();
                    SplashItem getActiveSplashItem = parse.getActiveSplashItem();
                    if (getActiveSplashItem != null) {
                        String getSplashFilePath = SplashModule.this.getSplashFilePath(getActiveSplashItem.getSuitFile(DisplayUtils.getDpi()));
                        if (!FileUtils.isDir(getSplashFilePath)) {
                            getVersion = 0;
                        }
                        String str2 = getSplashFilePath + File.separator + "background.jpg";
                        String str3 = getSplashFilePath + File.separator + "index.html";
                        Bitmap decodeSplashFile = SplashModule.this.decodeSplashFile(str2);
                        if (FileUtils.isFile(str3)) {
                            j2 = 4000;
                        }
                        if (decodeSplashFile != null && FileUtils.exists((String) null) && Preferences.isSplashAudioEnabled()) {
                            SplashModule.this.timeMs2 = System.currentTimeMillis();
                            SplashModule.this.playSplashAudio((String) null);
                            i = getVersion;
                            bitmap = decodeSplashFile;
                            str = str3;
                            j = 10000;
                        } else {
                            j = j2;
                            i = getVersion;
                            str = str3;
                            bitmap = decodeSplashFile;
                        }
                    } else {
                        bitmap = null;
                        j = 1500;
                        str = null;
                        i = getVersion;
                    }
                }
                if (bitmap == null) {
                    bitmap = SplashModule.this.loadSplashBitmap(num.intValue());
                }
                Bitmap m4000b = SplashModule.this.loadChannelsBitmap();
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_SPLASH, m4000b, bitmap, str, false), ModuleID.SPLASH);
                if (bitmap == null) {
                    j = m4000b != null ? 200L : 0L;
                }
                CommandCenter.getInstance().executeDelayed(new Command(CommandID.FINISH_SPLASH, new Object[0]), ModuleID.SPLASH, (int) j);
                //StartupStatistic.m4919d();
                try {
                    Thread.sleep(20000L);
                    SplashModule.this.requestSplashData(i);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Bitmap loadSplashBitmap(int i) {
        Bitmap loadCustomSplashBitmap = loadCustomSplashBitmap();
        return loadCustomSplashBitmap != null ? loadCustomSplashBitmap : decodeSplashResource(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void requestSplashData(int i) {
        SplashDataResult m8531f;
        if (EnvironmentUtils.DeviceConfig.getNetworkType() == 2 && (m8531f = SplashAPI.getSplashes(i).execute()) != null && 1 == m8531f.getCode()) {
            List<SplashItem> getSplashItems = SplashInfoParser.parse(m8531f).getSplashItems();
            if (downloadSplashResources(getSplashItems)) {
                Cache.getInstance().setSplashConfig(m8531f);
                cleanExpiredSplashFiles(getSplashItems);
            }
        }
    }

    /* renamed from: a */
    private boolean downloadSplashResources(List<SplashItem> list) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        Exception e;
        Throwable th;
        if (list != null) {
            int m7220h = DisplayUtils.getDpi();
            for (SplashItem splashItem : list) {
                String suitFile = splashItem.getSuitFile(m7220h);
                String getLocalResourcePath = getLocalResourcePath(suitFile);
                if (!downloadFile(suitFile, getLocalResourcePath)) {
                    return false;
                }
                try {
                    fileInputStream2 = new FileInputStream(getLocalResourcePath);
                } catch (Exception e1) {
                    e = e1;
                    fileInputStream = null;
                } catch (Throwable th1) {
                    th = th1;
                    fileInputStream = null;
                }
                try {
                    ZIPUtils.unzip(fileInputStream2, getSplashFilePath(suitFile));
                    FileUtils.exists(getLocalResourcePath);
                    try {
                        fileInputStream2.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    try {
                        LogUtils.error("SplashModule", "downloadNewSplashInfo doUnZipFolder exception=%s", e.toString());
                        FileUtils.exists(getLocalResourcePath);
                        try {
                            fileInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        FileUtils.exists(getLocalResourcePath);
                        try {
                            fileInputStream.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        //throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    FileUtils.exists(getLocalResourcePath);
                    try {
                        fileInputStream.close();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                    //throw th;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void createHelpFileIfNeeded(Integer num) {
        String str = TTPodConfig.getSplashPath() + File.separator + "帮助.txt";
        if (!FileUtils.exists(str)) {
            FileUtils.writeStringToFile(BaseApplication.getApplication().getString(num.intValue()), str);
        }
    }

    /* renamed from: a */
    private boolean downloadFile(String str, String str2) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            String str3 = str2 + ".tmp";
            HttpRequest.Response m8708a = HttpRequest.executeGetRequest(new HttpGet(str), (HashMap<String, Object>) null, (HashMap<String, Object>) null);
            if (m8708a != null && 200 == m8708a.getStatusCode()) {
                if (FileUtils.writeInputStreamToFile(m8708a.getInputStream(), str3)) {
                    return FileUtils.renameFile(str3, str2);
                }
                FileUtils.exists(str3);
            }
        }
        return false;
    }

    /* renamed from: b */
    private void cleanExpiredSplashFiles(List<SplashItem> list) {
        String str = TTPodConfig.getSplashPath() + File.separator;
        String[] list2 = new File(str).list();
        if (list2 != null) {
            HashSet hashSet = new HashSet();
            if (list != null) {
                for (SplashItem splashItem : list) {
                    hashSet.add(getResourceFileName(splashItem.getSuitFile(DisplayUtils.getDpi())));
                }
            }
            hashSet.add("帮助.txt");
            hashSet.add(".nomedia");
            for (String str2 : SplashConstant.SPLASH_FILE_NAMES) {
                hashSet.add(str2);
            }
            for (String str3 : list2) {
                String lowerCase = str3.toLowerCase();
                if (!hashSet.contains(lowerCase)) {
                    String str4 = str + lowerCase;
                    if (!lowerCase.startsWith(SplashConstant.SPLASH_FILE_NAMES[0]) || FileUtils.isDir(str4)) {
                        FileUtils.exists(str4);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void playSplashAudio(String str) {
        MediaPlayerWrapper.getInstance().setOnPlaybackCompleteListener(new MediaPlayerWrapper.OnPlaybackCompleteListener() { // from class: com.sds.android.ttpod.framework.modules.g.d.2
            @Override // com.sds.android.ttpod.framework.modules.p125g.MediaPlayerWrapper.OnPlaybackCompleteListener
            /* renamed from: a */
            public void onPlaybackComplete() {
                long currentTimeMillis = System.currentTimeMillis() - SplashModule.this.timeMs2;
                if (currentTimeMillis < 1500) {
                    CommandCenter.getInstance().executeDelayed(new Command(CommandID.FINISH_SPLASH, new Object[0]), ModuleID.SPLASH, (int) (1500 - currentTimeMillis));
                } else {
                    CommandCenter.getInstance().execute(new Command(CommandID.FINISH_SPLASH, new Object[0]));
                }
            }
        });
        MediaPlayerWrapper.getInstance().playAudio(str);
    }

    /* renamed from: a */
    private Bitmap loadCustomSplashBitmap() {
        String[] strArr = SplashConstant.SPLASH_FILE_NAMES;
        int length = SplashConstant.SPLASH_FILE_NAMES.length;
        Bitmap bitmap = null;
        for (int i = 0; i < length; i++) {
            String str = TTPodConfig.getSplashPath() + File.separator + strArr[i];
            if (FileUtils.exists(str) && (bitmap = decodeSplashFile(str)) != null) {
                break;
            }
        }
        return bitmap;
    }

    /* renamed from: b */
    private String getLocalResourcePath(String str) {
        String m8402j = FileUtils.getFilename(str);
        if (StringUtils.isEmpty(m8402j)) {
            return null;
        }
        return TTPodConfig.getSplashPath() + File.separator + m8402j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String getSplashFilePath(String str) {
        return TTPodConfig.getSplashPath() + File.separator + getResourceFileName(str);
    }

    /* renamed from: d */
    private String getResourceFileName(String str) {
        String m8401k = FileUtils.getFilenameWithoutExtension(str);
        if (StringUtils.isEmpty(m8401k)) {
            return null;
        }
        return m8401k + "dir";
    }

    public void setAudioEnabled(Boolean bool) {
        Preferences.setSplashAudioEnabled(bool.booleanValue());
        if (!bool.booleanValue() && MediaPlayerWrapper.getInstance().isPlaying()) {
            MediaPlayerWrapper.getInstance().setVolume(0.0f, 0.0f);
            MediaPlayerWrapper.getInstance().stopAndRelease();
        }
    }

    /* renamed from: c */
    private Bitmap decodeSplashResource(int i) {
        if (i == 0) {
            return null;
        }
        return new BitmapUtils().decodeResource(BaseApplication.getApplication().getResources(), i, DisplayUtils.getWidth(), DisplayUtils.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public Bitmap decodeSplashFile(String str) {
        return BitmapUtils.decodeSampledBitmap(str, DisplayUtils.getWidth(), DisplayUtils.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Bitmap loadChannelsBitmap() {
        return null;
        /*try {
            return BitmapFactory.decodeStream(BaseApplication.getApplication().getResources().getAssets().open("channel_logo.png"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }*/
    }
}
