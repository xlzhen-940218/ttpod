package com.sds.android.ttpod.framework.modules.skin;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.sds.android.cloudapi.ttpod.api.SkinAPI;
import com.sds.android.cloudapi.ttpod.result.BackgroundCheckResult;
import com.sds.android.cloudapi.ttpod.result.SkinListCheckResult;
import com.sds.android.sdk.lib.p065e.ThreadPool;
import com.sds.android.sdk.lib.request.RequestCallback;
import com.sds.android.sdk.lib.util.DebugUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.skin.p130c.OnlineBackgroundListDownloader;
import com.sds.android.ttpod.framework.modules.skin.p130c.OnlineListDownloader;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.p106a.SkinUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.o */
/* loaded from: classes.dex */
public final class SkinModule extends BaseModule {
    public static final String TAG = "SkinModule";

    /* renamed from: a */
    private ThreadPool threadPool2 = new ThreadPool("skinWorkThreadPool", 4, 0);

    /* renamed from: b */
    private String filePath3;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        String getSkinPath = Preferences.getSkinPath();
        if (StringUtils.isEmpty(getSkinPath)) {
            getSkinPath = Preferences.getFirstSkinItemPath();
        }
        this.filePath3 = getSkinPath;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.SKIN;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public long timeOutInMills() {
        return 60000;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.SET_SKIN, ReflectUtils.loadMethod(cls, "setSkin", String.class, Integer.class));
        map.put(CommandID.GET_SKIN_PROTOCOL_PATH, ReflectUtils.loadMethod(cls, "getSkinProtocolPath", new Class[0]));
        map.put(CommandID.SET_SKIN_PROTOCOL_PATH, ReflectUtils.loadMethod(cls, "setSkinProtocolPath", String.class));
        map.put(CommandID.DELETE_SKIN, ReflectUtils.loadMethod(cls, "deleteSkin", String.class, Integer.class));
        map.put(CommandID.DECODE_SKIN_THUMBNAIL, ReflectUtils.loadMethod(cls, "decodeThumbNail", SkinItem.class));
        map.put(CommandID.LOAD_SKIN, ReflectUtils.loadMethod(cls, "loadSkin", new Class[0]));
        map.put(CommandID.LOAD_SKIN_WITH_PATH, ReflectUtils.loadMethod(cls, "loadSkinWithPath", String.class));
        map.put(CommandID.REQUEST_RECOMMEND_SKIN_LIST, ReflectUtils.loadMethod(cls, "loadRecommendSkinList", new Class[0]));
        map.put(CommandID.REQUEST_UPDATE_RECOMMEND_SKIN_LIST, ReflectUtils.loadMethod(cls, "updateRecommendSkinList", new Class[0]));
        map.put(CommandID.REQUEST_UPDATE_RECOMMEND_BACKGROUND_LIST, ReflectUtils.loadMethod(cls, "updateRecommendBackgroundList", new Class[0]));
        map.put(CommandID.REQUEST_UPDATE_SKIN_RANK_LIST, ReflectUtils.loadMethod(cls, "updateSkinRankList", new Class[0]));
        map.put(CommandID.REQUEST_SKIN_RANK_LIST, ReflectUtils.loadMethod(cls, "loadSkinRankList", Integer.class));
        map.put(CommandID.REQUEST_SKIN_INFO, ReflectUtils.loadMethod(cls, "loadSkinInfo", String.class));
        map.put(CommandID.REQUEST_DOWNLOADED_SKIN_LIST, ReflectUtils.loadMethod(cls, "loadDownloadedSkinList", new Class[0]));
        map.put(CommandID.LOAD_ALL_LOCAL_SKIN_LIST, ReflectUtils.loadMethod(cls, "loadAllLocalSkinList", new Class[0]));
        map.put(CommandID.PARSE_CATEGORY_LIST, ReflectUtils.loadMethod(cls, "parseCategoryList", Integer.class));
        map.put(CommandID.REQUEST_SKIN_CATEGORY_LIST, ReflectUtils.loadMethod(cls, "downloadSkinCategoryList", new Class[0]));
        map.put(CommandID.REQUEST_PAGED_SKIN_LIST, ReflectUtils.loadMethod(cls, "requestPagedSkinList", Integer.class, Integer.class, Integer.class));
        map.put(CommandID.REQUEST_BKG_CATEGORY_LIST, ReflectUtils.loadMethod(cls, "downloadBackgroundCategoryList", new Class[0]));
        map.put(CommandID.REQUEST_PAGED_BKG_LIST, ReflectUtils.loadMethod(cls, "requestPagedBackgroundList", Integer.class, Integer.class, Integer.class));
        map.put(CommandID.NOTIFY_PLAYING_PANEL_ON_SHOW, ReflectUtils.loadMethod(cls, "notifyPlayingPanelOnShow", new Class[0]));
    }

    public void setSkin(String str, Integer num) {
        setSkinProtocolPath(SkinUtils.buildSkinProtocolPath(str, num.intValue()));
        Cache.getInstance().removeSkinCache();
        ThemeManager.releaseThemeData();
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SKIN_CHANGED, new Object[0]), ModuleID.SKIN);
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.APP_THEME_CHANGED, new Object[0]), ModuleID.THEME);
    }

    public String getSkinProtocolPath() {
        return this.filePath3;
    }

    public void setSkinProtocolPath(String str) {
        DebugUtils.assertNotNull(str, "SKinProtocolPath");
        this.filePath3 = str;
        Preferences.setSkinPath(str);
    }

    public Boolean deleteSkin(String str, Integer num) {
        boolean z = false;
        switch (num.intValue()) {
            case 0:
                z = deleteSkinFile(str);
                String str2 = TTPodConfig.getCacheTmpPath() + File.separator + SecurityUtils.MD5Hex.stringToMD5Hex(SkinUtils.buildSkinProtocolPath(str, num.intValue()));
                if (FileUtils.exists(str2)) {
                    new File(str2).delete();
                    break;
                }
                break;
            case 2:
                z = uninstallSkinPackage(str);
                break;
            case 3:
                z = isSkinInstalled(str);
                break;
        }
        return Boolean.valueOf(z);
    }

    public void decodeThumbNail(SkinItem skinItem) {
        this.threadPool2.execute((Runnable) new SkinThumbnailCreator(skinItem));
    }

    public void loadSkin() {
        this.threadPool2.execute((Runnable) new SkinCacheCreator(this.filePath3, Preferences.getFirstSkinItemPath(), CommandID.LOAD_SKIN_FINISHED));
    }

    public void loadSkinWithPath(String str) {
        this.threadPool2.execute((Runnable) new SkinCacheCreator(str, null, CommandID.LOAD_SKIN_WITH_PATH_FINISHED));
    }

    public void loadRecommendSkinList() {
        this.threadPool2.execute((Runnable) new LocalSkinListLoader());
    }

    public void updateRecommendSkinList() {
        SkinAPI.checkRecommendSkinTimestamp().executeAsync(new RequestCallback<SkinListCheckResult>() { // from class: com.sds.android.ttpod.framework.modules.skin.o.1
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(SkinListCheckResult skinListCheckResult) {
                Long data = skinListCheckResult.getData();
                String findSkinFile = SkinUtils.findSkinFile(TTPodConfig.getSkinPath(), "list_");
                if (SkinModule.this.isSkinDownloaded(data, findSkinFile)) {
                    SkinModule.this.threadPool2.execute((Runnable) new OnlineListDownloader(data, "http://api.skin.ttpod.com/skin/recommend_skin/list_", findSkinFile, CommandID.FINISH_UPDATE_RECOMMEND_SKIN_LIST));
                } else {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.FINISH_UPDATE_RECOMMEND_SKIN_LIST, false), ModuleID.SKIN);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(SkinListCheckResult skinListCheckResult) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.FINISH_UPDATE_RECOMMEND_SKIN_LIST, false), ModuleID.SKIN);
            }
        });
    }

    public void updateSkinRankList() {
        SkinAPI.checkHotSkinTimestamp().executeAsync(new RequestCallback<SkinListCheckResult>() { // from class: com.sds.android.ttpod.framework.modules.skin.o.2
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(SkinListCheckResult skinListCheckResult) {
                Long data = skinListCheckResult.getData();
                String findSkinFile = SkinUtils.findSkinFile(TTPodConfig.getSkinPath(), "rank_");
                if (SkinModule.this.isSkinDownloaded(data, findSkinFile)) {
                    SkinModule.this.threadPool2.execute((Runnable) new OnlineSkinRankListDownloader(data, "http://api.skin.ttpod.com/skin/hot_skin/list_", findSkinFile, CommandID.FINISH_UPDATE_SKIN_RANK_LIST));
                } else {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.FINISH_UPDATE_SKIN_RANK_LIST, false), ModuleID.SKIN);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(SkinListCheckResult skinListCheckResult) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.FINISH_UPDATE_SKIN_RANK_LIST, false), ModuleID.SKIN);
            }
        });
    }

    public void loadSkinRankList(Integer num) {
        this.threadPool2.execute((Runnable) new LocalSkinRankListLoader());
    }

    public void loadSkinInfo(String str) {
        this.threadPool2.execute((Runnable) new SkinInfoLoader(str));
    }

    public void updateRecommendBackgroundList() {
        SkinAPI.checkRecommendBackgroundTimestamp().executeAsync(new RequestCallback<BackgroundCheckResult>() { // from class: com.sds.android.ttpod.framework.modules.skin.o.3
            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: a */
            public void onRequestSuccess(BackgroundCheckResult backgroundCheckResult) {
                Long data = backgroundCheckResult.getData();
                String findSkinFile = SkinUtils.findSkinFile(TTPodConfig.getBkgs(), "list_");
                if (SkinModule.this.isSkinDownloaded(data, findSkinFile)) {
                    SkinModule.this.threadPool2.execute((Runnable) new OnlineBackgroundListDownloader(data, "http://api.skin.ttpod.com/skin/recommend_background/list_", findSkinFile, CommandID.FINISH_UPDATE_RECOMMEND_BACKGROUND_LIST));
                } else {
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.FINISH_UPDATE_RECOMMEND_BACKGROUND_LIST, false), ModuleID.SKIN);
                }
            }

            @Override // com.sds.android.sdk.lib.request.RequestCallback
            /* renamed from: b */
            public void onRequestFailure(BackgroundCheckResult backgroundCheckResult) {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.FINISH_UPDATE_RECOMMEND_BACKGROUND_LIST, false), ModuleID.SKIN);
            }
        });
    }

    public static void logE(String str) {
        LogUtils.error(TAG, str);
    }

    public static void logD(String str) {
        LogUtils.debug(TAG, str);
    }

    /* renamed from: a */
    private boolean deleteSkinFile(String str) {
        return new File(str).delete();
    }

    /* renamed from: b */
    private boolean uninstallSkinPackage(String str) {
        Intent intent = new Intent("android.intent.action.DELETE", Uri.fromParts("package", str, null));
        intent.addFlags(268435456);
        sContext.startActivity(intent);
        return true;
    }

    /* renamed from: c */
    private boolean isSkinInstalled(String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean isSkinDownloaded(Long l, String str) {
        String m8401k = FileUtils.getFilenameWithoutExtension(str);
        if (TextUtils.isEmpty(m8401k)) {
            return true;
        }
        String substring = m8401k.substring(5);
        LogUtils.debug(TAG, getClass() + ".isNeedUpdateFile timeText: " + substring + " localFile: " + m8401k);
        return l.longValue() > Long.valueOf(Long.parseLong(substring)).longValue();
    }

    public void loadDownloadedSkinList() {
        this.threadPool2.execute((Runnable) new DownloadedSkinListCreator());
    }

    public void loadAllLocalSkinList() {
        this.threadPool2.execute((Runnable) new AllLocalSkinListLoader());
    }

    public void parseCategoryList(Integer num) {
        this.threadPool2.execute((Runnable) new CategoryListLoader(num.intValue()));
    }

    public void downloadSkinCategoryList() {
        this.threadPool2.execute((Runnable) new OnlineCategoryListDownloader("http://api.skin.ttpod.com/skin/apiSkinType/list", CategoryListLoader.categorySkinPath, CommandID.ON_SKIN_CATEGORY_LIST_DOWNLOADED));
    }

    public void requestPagedSkinList(final Integer num, final Integer num2, final Integer num3) {
        this.threadPool2.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.skin.o.4
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.REQUEST_PAGED_SKIN_LIST_FINISHED, SkinAPI.getSkinList(num.intValue(), num2.intValue(), num3.intValue()).execute()), ModuleID.SKIN);
            }
        });
    }

    public void downloadBackgroundCategoryList() {
        this.threadPool2.execute((Runnable) new OnlineCategoryListDownloader("http://log.topit.me/ttpod/apiSkinTypeList.php", CategoryListLoader.categoryBkgPath, CommandID.ON_BKG_CATEGORY_LIST_DOWNLOADED));
    }

    public void requestPagedBackgroundList(final Integer num, final Integer num2, final Integer num3) {
        this.threadPool2.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.skin.o.5
            @Override // java.lang.Runnable
            public void run() {
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.REQUEST_PAGED_BKG_LIST_FINISHED, SkinAPI.getTopitSkinList(num.intValue(), num2.intValue(), num3.intValue()).execute()), ModuleID.SKIN);
            }
        });
    }

    public void notifyPlayingPanelOnShow() {
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ON_PLAYING_PANEL_SHOW, new Object[0]), ModuleID.SKIN);
    }
}
