package com.sds.android.ttpod.framework.modules.theme;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

import com.sds.android.cloudapi.ttpod.api.SkinAPI;
import com.sds.android.cloudapi.ttpod.result.BackgroundMoreCheckResult;
import com.sds.android.sdk.lib.p065e.ThreadPool;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.ObserverCommandID;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.skin.BackgroundListLoader;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.SkinThumbnailCreator;
import com.sds.android.ttpod.framework.p106a.BackgroundCreateUtils;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

@ObserverCommandID(getCommandIDArray = {CommandID.LOAD_SKIN_FINISHED})
/* renamed from: com.sds.android.ttpod.framework.modules.theme.d */
/* loaded from: classes.dex */
public final class ThemeModule extends BaseModule {

    /* renamed from: b */
    private int stateValue4;

    /* renamed from: c */
    private int stateValue5;

    /* renamed from: a */
    private boolean loadedTheme = false;

    /* renamed from: d */
    private ThreadPool threadPool3 = new ThreadPool("themeWorkThreadPool", 1, 0);

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.THEME;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    public void onCreate() {
        super.onCreate();
        this.stateValue4 = SkinThumbnailCreator.CONST_VALUE;
        this.stateValue5 = SkinThumbnailCreator.CONST_VALUE2;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.LOAD_BACKGROUND_LIST, ReflectUtils.loadMethod(cls, "loadBackgroundList", Boolean.class));
        map.put(CommandID.SET_BACKGROUND, ReflectUtils.loadMethod(cls, "setBackground", String.class));
        map.put(CommandID.DELETE_BACKGROUND, ReflectUtils.loadMethod(cls, "deleteBackground", String.class));
        map.put(CommandID.LOAD_BACKGROUND, ReflectUtils.loadMethod(cls, "loadBackground", new Class[0]));
        map.put(CommandID.GET_BACKGROUND, ReflectUtils.loadMethod(cls, "getBackground", new Class[0]));
        map.put(CommandID.LOAD_THEME_LIST, ReflectUtils.loadMethod(cls, "loadThemeList", new Class[0]));
        map.put(CommandID.LOAD_SKIN_FINISHED, ReflectUtils.loadMethod(cls, "loadSkinFinished", SkinCache.class));
        map.put(CommandID.DECODE_BACKGROUND_THUMBNAIL, ReflectUtils.loadMethod(cls, "decodeBackgroundThumbnail", BackgroundItem.class));
        map.put(CommandID.REQUEST_BACKGROUND_MORE, ReflectUtils.loadMethod(cls, "requestBackgroundMore", new Class[0]));
    }

    public void loadThemeList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("cool_white");
        arrayList.add("transparent_glass");
        CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_THEME_LIST, arrayList), ModuleID.THEME);
    }

    public void loadSkinFinished(SkinCache skinCache) {
        if (Preferences.isFollowSkinBackground()) {
            BackgroundItem backgroundItem = new BackgroundItem(Preferences.getBackgroundPath());
            backgroundItem.setDrawable(skinCache.getBackground(sContext));
            Cache.getInstance().setBackground(backgroundItem);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.UPDATE_BACKGROUND, backgroundItem.getDrawable()), ModuleID.THEME);
        }
    }

    public Drawable getBackground() {
        Drawable getCurrentBackgroundDrawable = getCurrentBackgroundDrawable();
        if (getCurrentBackgroundDrawable == null) {
            loadBackground();
            return null;
        }
        return getCurrentBackgroundDrawable;
    }

    public void setBackground(String str) {
        Preferences.setBackgroundPath(str);
        loadBackground();
    }

    public void loadBackground() {
        if (!this.loadedTheme) {
            this.threadPool3.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.theme.d.1
                /* JADX WARN: Removed duplicated region for block: B:21:0x0066 A[Catch: Throwable -> 0x0028, TRY_LEAVE, TryCatch #2 {Throwable -> 0x0028, blocks: (B:3:0x0011, B:4:0x001d, B:5:0x0020, B:6:0x0027, B:12:0x004d, B:19:0x0060, B:21:0x0066, B:25:0x007b), top: B:33:0x0011 }] */
                /* JADX WARN: Removed duplicated region for block: B:25:0x007b A[Catch: Throwable -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Throwable -> 0x0028, blocks: (B:3:0x0011, B:4:0x001d, B:5:0x0020, B:6:0x0027, B:12:0x004d, B:19:0x0060, B:21:0x0066, B:25:0x007b), top: B:33:0x0011 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    BackgroundItem backgroundItem = null;
                    Throwable th;
                    ThemeModule.this.loadedTheme = true;
                    BackgroundItem backgroundItem2 = new BackgroundItem(Preferences.getBackgroundPath());
                    Bitmap bitmap = null;
                    try {
                    } catch (Throwable th2) {
                        backgroundItem = backgroundItem2;
                        th = th2;
                    }
                    switch (ItemHolder.CONST_INT_ARRAY[backgroundItem2.getResourceTypeEnum().ordinal()]) {
                        case 1:
                            backgroundItem = ThemeModule.this.createCurrentBackgroundItem(backgroundItem2);
                            if (backgroundItem == null) {
                                return;
                            }
                            try {
                                Cache.getInstance().setBackground(backgroundItem);
                            } catch (Throwable th3) {
                                th = th3;
                                th.printStackTrace();
                                CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_BACKGROUND, backgroundItem.getDrawable()), ModuleID.THEME);
                                ThemeModule.this.loadedTheme = false;
                                return;
                            }
                            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_BACKGROUND, backgroundItem.getDrawable()), ModuleID.THEME);
                            ThemeModule.this.loadedTheme = false;
                            return;
                        case 2:
                            bitmap = BackgroundCreateUtils.createBackgroundBitmap(backgroundItem2, 1);
                            if (bitmap != null) {
                                Preferences.setBackgroundPath("follow_skin");
                                BackgroundItem backgroundItem3 = new BackgroundItem("follow_skin");
                                try {
                                    backgroundItem = ThemeModule.this.createCurrentBackgroundItem(backgroundItem3);
                                    if (backgroundItem == null) {
                                        return;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    backgroundItem = backgroundItem3;
                                    th.printStackTrace();
                                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_BACKGROUND, backgroundItem.getDrawable()), ModuleID.THEME);
                                    ThemeModule.this.loadedTheme = false;
                                    return;
                                }
                            } else {
                                backgroundItem2.setDrawable(new BitmapDrawable(bitmap));
                                backgroundItem = backgroundItem2;
                            }
                            Cache.getInstance().setBackground(backgroundItem);
                            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_BACKGROUND, backgroundItem.getDrawable()), ModuleID.THEME);
                            ThemeModule.this.loadedTheme = false;
                            return;
                        case 3:
                            if (bitmap != null) {
                            }
                            Cache.getInstance().setBackground(backgroundItem);
                            CommandCenter.getInstance().executeOnModule(new Command(CommandID.UPDATE_BACKGROUND, backgroundItem.getDrawable()), ModuleID.THEME);
                            ThemeModule.this.loadedTheme = false;
                            return;
                        default:
                            throw new IllegalArgumentException("the background type not supported!");
                    }
                }
            });
        }
    }

    /* compiled from: ThemeModule.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.d$4 */
    /* loaded from: classes.dex */
    static /* synthetic */ class ItemHolder {

        /* renamed from: a */
        static final /* synthetic */ int[] CONST_INT_ARRAY = new int[BackgroundItem.ResourceTypeEnum.values().length];

        static {
            try {
                CONST_INT_ARRAY[BackgroundItem.ResourceTypeEnum.FOLLOW_SKIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                CONST_INT_ARRAY[BackgroundItem.ResourceTypeEnum.ADD_BY_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                CONST_INT_ARRAY[BackgroundItem.ResourceTypeEnum.ORIGINAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public BackgroundItem createCurrentBackgroundItem(BackgroundItem backgroundItem) {
        SkinCache skinCache = Cache.getInstance().getSkinCache();
        if (skinCache == null || skinCache.getBackground(sContext) == null) {
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.LOAD_SKIN, new Object[0]));
            this.loadedTheme = false;
            return null;
        }
        backgroundItem.setDrawable(skinCache.getBackground(sContext));
        return backgroundItem;
    }

    public void loadBackgroundList(Boolean bool) {
        this.threadPool3.execute((Runnable) new BackgroundListLoader(bool));
    }

    public void deleteBackground(String str) {
        BackgroundItem backgroundItem = new BackgroundItem(str);
        BackgroundCreateUtils.createBlurBackground(backgroundItem);
        ImageCacheUtils.removeCache(backgroundItem.toString(), this.stateValue4, this.stateValue5);
    }

    public void decodeBackgroundThumbnail(final BackgroundItem backgroundItem) {
        this.threadPool3.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.theme.d.2
            @Override // java.lang.Runnable
            public void run() {
                Bitmap getCachedBitmap;
                if (BackgroundItem.ResourceTypeEnum.FOLLOW_SKIN == backgroundItem.getResourceTypeEnum() && Cache.getInstance().getSkinCache() != null) {
                    getCachedBitmap = ThemeModule.this.drawableToBitmap(Cache.getInstance().getSkinCache().getBackground(ThemeModule.sContext));
                } else {
                    String backgroundItem2 = backgroundItem.toString();
                    getCachedBitmap = ImageCacheUtils.getCachedBitmap(backgroundItem2, ThemeModule.this.stateValue4, ThemeModule.this.stateValue5);
                    if (getCachedBitmap == null) {
                        getCachedBitmap = BackgroundCreateUtils.createBackgroundBitmap(backgroundItem);
                        ImageCacheUtils.putCachedBitmap(backgroundItem2, ThemeModule.this.stateValue4, ThemeModule.this.stateValue5, getCachedBitmap);
                    }
                }
                backgroundItem.setBlurBitmap(getCachedBitmap);
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.BACKGROUND_THUMBNAIL_CREATED, backgroundItem), ModuleID.THEME);
            }
        });
    }

    /* renamed from: b */
    private Drawable getCurrentBackgroundDrawable() {
        Bitmap bitmap;
        BackgroundItem getBackground = Cache.getInstance().getBackground();
        if (getBackground == null || !Preferences.getBackgroundPath().equals(getBackground.toString())) {
            return null;
        }
        Drawable getDrawable = getBackground.getDrawable();
        Drawable drawable = (getDrawable != null && (getDrawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) getDrawable).getBitmap()) == null || bitmap.isRecycled())) ? null : getDrawable;
        if (drawable == null) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int m7225c = DisplayUtils.getWidth() / 3;
        ColorDrawable colorDrawable = (ColorDrawable) drawable;
        if (drawable == null) {
            ColorDrawable colorDrawable2 = new ColorDrawable(0xff000000);
            colorDrawable2.setBounds(0, 0, m7225c, m7225c);
            colorDrawable = colorDrawable2;
        }
        int intrinsicWidth = colorDrawable.getIntrinsicWidth();
        int intrinsicHeight = colorDrawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = m7225c;
        }
        if (intrinsicHeight <= 0) {
            intrinsicHeight = m7225c;
        }
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        colorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        colorDrawable.draw(canvas);
        return createBitmap;
    }

    public void requestBackgroundMore() {
        this.threadPool3.execute(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.theme.d.3
            @Override // java.lang.Runnable
            public void run() {
                BackgroundMoreCheckResult m8531f = SkinAPI.checkBackgroundMore().execute();
                if (m8531f.getCode() == 1) {
                    Preferences.setShowBackgroundMore(1 == m8531f.getData().getStatus());
                    Preferences.setBackgroundMoreCreateTime(m8531f.getCreateTime());
                }
            }
        });
    }
}
