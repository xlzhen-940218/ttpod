package com.sds.android.ttpod.framework.modules.theme;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.skin.SkinCache;
import com.sds.android.ttpod.framework.modules.skin.p130c.ClipBitmapDrawable;
import com.sds.android.ttpod.framework.p106a.WindowCompatUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import java.lang.reflect.Field;

/* renamed from: com.sds.android.ttpod.framework.modules.theme.c */
/* loaded from: classes.dex */
public class ThemeManager {

    /* renamed from: a */
    private static ThemeFramework.ThemeData themeData = null;

    /* compiled from: ThemeManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.c$b */
    /* loaded from: classes.dex */
    public interface OnThemeLoadedListener {
        void onThemeLoaded();
    }

    /* renamed from: a */
    public static ColorDrawable getBackgroundColorDrawable() {
        if (themeData == null) {
            loadCurrentTheme();
        }
        return themeData.getBackgroundColorDrawable();
    }

    /* renamed from: a */
    public static boolean applyTheme(View view, String str) {
        if (view == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the theme id can not be empty");
        }
        String parsePanelId = ThemeElement.parsePanelId(str);
        String parseElementId = ThemeElement.parseElementId(str);
        if (ThemeElement.isTextElementId(parseElementId)) {
            return setTextColor(view, parsePanelId, parseElementId);
        }
        if ((view instanceof ListView) && parseElementId.equals("Separator")) {
            return setDivider(view, parsePanelId, parseElementId);
        }
        if ((view instanceof ImageView) && ThemeElement.isImageElementId(parseElementId)) {
            return applyImageViewTheme((ImageView) view, parsePanelId, parseElementId);
        }
        if ((view instanceof ProgressBar) && parseElementId.equals("ProgressBar")) {
            return applyProgressBarTheme((ProgressBar) view);
        }
        return applyViewBackground(view, parsePanelId, parseElementId);
    }

    /* renamed from: a */
    public static Drawable getDrawable(String str) {
        Object getThemeObject = getThemeObject(str, true, true);
        if (getThemeObject instanceof Drawable) {
            return (Drawable) getThemeObject;
        }
        return null;
    }

    /* renamed from: b */
    public static ThemeFramework.AbstractTheme getAbstractTheme(String str) {
        return getAbstractTheme2(ThemeElement.parsePanelId(str), ThemeElement.parseElementId(str), false);
    }

    /* renamed from: a */
    public static boolean applySizedTheme(View view, int i, int i2, String str) {
        if (view == null) {
            return false;
        }
        String parsePanelId = ThemeElement.parsePanelId(str);
        String parseElementId = ThemeElement.parseElementId(str);
        ThemeFramework.AbstractTheme getAbstractTheme = getAbstractTheme(str);
        if (getAbstractTheme != null) {
            int m3287e = getAbstractTheme.getWidth();
            int m3286f = getAbstractTheme.getHeight();
            if (m3287e > 0) {
                i = m3287e;
            }
            if (m3286f > 0) {
                i2 = m3286f;
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
        }
        return applyViewBackground(view, parsePanelId, parseElementId);
    }

    /* renamed from: c */
    public static ColorStateList getColorStateList(String str) {
        Object getThemeObject = getThemeObject(str, false, true);
        if (getThemeObject instanceof ColorStateList) {
            return (ColorStateList) getThemeObject;
        }
        return null;
    }

    /* renamed from: d */
    public static int getColor(String str) {
        Object getThemeObject = getThemeObject(str, false, true);
        if (getThemeObject instanceof ColorStateList) {
            return ((ColorStateList) getThemeObject).getDefaultColor();
        }
        if (getThemeObject instanceof ColorDrawable) {
            return getColorFromDrawable((ColorDrawable) getThemeObject);
        }
        if (getThemeObject instanceof StateListDrawable) {
            Drawable current = ((StateListDrawable) getThemeObject).getCurrent();
            if (current instanceof ColorDrawable) {
                return getColorFromDrawable((ColorDrawable) current);
            }
        }
        return 0;
    }

    @TargetApi(11)
    /* renamed from: a */
    public static int getColorFromDrawable(ColorDrawable colorDrawable) {
        if (SDKVersionUtils.sdkThan11()) {
            return colorDrawable.getColor();
        }
        try {
            Field declaredField = ColorDrawable.class.getDeclaredField("mState");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(colorDrawable);
            Field declaredField2 = obj.getClass().getDeclaredField("mUseColor");
            declaredField2.setAccessible(true);
            return ((Number) declaredField2.get(obj)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static Object getThemeObject(String str, boolean z, boolean z2) {
        return getThemeObjectByPanel(ThemeElement.parsePanelId(str), ThemeElement.parseElementId(str), z, z2);
    }

    /* renamed from: a */
    private static Object getThemeObjectByPanel(String title, String description, boolean z, boolean z2) {
        if (themeData == null) {
            loadCurrentTheme();
        }
        Drawable drawable = null;
        if (themeData != null) {
            if (description.equals("BackgroundMaskColor")) {
                return themeData.getBackgroundColorDrawable();
            }
            if (z) {
                drawable = themeData.getImageDrawable(title, description);
            }
            if (drawable == null) {
                Object getPanelElementObject = themeData.getPanelElementObject(title, description);
                if (z2 && getPanelElementObject == null && !title.equals(ThemeElement.PANEL_COMMON)) {
                    return themeData.getCommonThemeObject(title, description);
                }
                return getPanelElementObject;
            }
            return drawable;
        }
        LogUtils.error("Theme", "no theme in the system");
        return null;
    }

    /* renamed from: a */
    private static ThemeFramework.AbstractTheme getAbstractTheme2(String str, String str2, boolean z) {
        if (themeData == null) {
            loadCurrentTheme();
        }
        if (themeData != null) {
            return themeData.getPanelElementTheme(str, str2);
        }
        LogUtils.error("Theme", "no theme in the system");
        return null;
    }

    /* renamed from: a */
    public static void setBackgroundDrawable(View view, Drawable drawable) {
        if (view == null || drawable == null) {
            LogUtils.error("ThemeManager", "ThemeManager.setViewBackground view or background drawable is null");
        } else {
            view.setBackground(drawable);
        }
    }

    /* renamed from: b */
    public static void setClippedBackground(View view, Drawable drawable) {
        if (view != null && drawable != null) {
            ClipBitmapDrawable createClipBitmapDrawable = createClipBitmapDrawable(view, drawable);
            if (createClipBitmapDrawable != null) {
                view.setBackground(createClipBitmapDrawable);
            } else {
                view.setBackground(drawable);
            }
        }
    }

    /* renamed from: c */
    public static ClipBitmapDrawable createClipBitmapDrawable(View view, Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            ClipBitmapDrawable clipBitmapDrawable = new ClipBitmapDrawable(BaseApplication.getApplication().getResources(), ((BitmapDrawable) drawable).getBitmap());
            clipBitmapDrawable.setClipScale(view.getWidth(), view.getHeight());
            return clipBitmapDrawable;
        }
        return null;
    }

    /* renamed from: b */
    public static void releaseThemeData() {
        if (themeData != null) {
            themeData.release();
        }
        themeData = null;
    }

    /* renamed from: c */
    private static void loadCurrentTheme() {
        String getSkinPath = Preferences.getSkinPath();
        if (TextUtils.isEmpty(getSkinPath)) {
            getSkinPath = Preferences.getFirstSkinItemPath();
        }
        themeData = ThemeFramework.ThemeData.loadThemeData(new SkinCache(getSkinPath));
    }

    private static boolean shouldAdaptSettingPanelToNightMode() {
        if (!WindowCompatUtils.isNightMode(BaseApplication.getApplication())) {
            return false;
        }
        Object hBg = getThemeObjectByPanel(ThemeElement.PANEL_SETTING, ThemeElement.SETTING_IMG_HORIZONTAL_BACKGROUND, true, false);
        if (hBg instanceof Drawable && !(hBg instanceof ColorDrawable)) {
            return false;
        }
        Object bg = getThemeObjectByPanel(ThemeElement.PANEL_SETTING, "Background", true, true);
        return (bg instanceof ColorDrawable) && isLightColor(getColorFromDrawable((ColorDrawable) bg));
    }

    /* renamed from: a */
    private static boolean setTextColor(View view, String str, String str2) {
        if (view instanceof TextView) {
            ColorStateList colorStateList = (ColorStateList) getThemeObjectByPanel(str, str2, false, true);
            if (colorStateList != null) {
                TextView textView = (TextView) view;
                if (ThemeElement.PANEL_SETTING.equals(str)
                        && shouldAdaptSettingPanelToNightMode()
                        && !isLightColor(colorStateList.getDefaultColor())) {
                    colorStateList = ColorStateList.valueOf(0xFFE6E6E6);
                }
                textView.setTextColor(colorStateList);
                if (isLightColor(colorStateList.getDefaultColor()) && !ThemeElement.PANEL_SETTING.equals(str)) {
                    textView.setShadowLayer(3.0f, 0.0f, 1.0f, 0x99000000);
                } else {
                    textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                }
                return true;
            }
            if (ThemeElement.PANEL_SETTING.equals(str)) {
                TextView textView = (TextView) view;
                textView.setTextColor(shouldAdaptSettingPanelToNightMode() ? 0xFFE6E6E6 : 0xFF333333);
                textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return true;
            }
            LogUtils.error("Theme", "colorStateList is null " + str + " " + str2);
            return false;
        }
        throw new IllegalArgumentException("the view is not TextView, it can't supported to set text color");
    }

    private static boolean isLightColor(int color) {
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;
        return (0.299 * r + 0.587 * g + 0.114 * b) >= 180.0;
    }

    private static boolean isLowContrastForLightText(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            int color = getColorFromDrawable((ColorDrawable) drawable);
            int alpha = (color >>> 24) & 0xFF;
            return alpha < 0x45 || (isLightColor(color) && alpha < 0xCC);
        }
        if (drawable instanceof StateListDrawable) {
            Drawable current = drawable.getCurrent();
            if (current instanceof ColorDrawable) {
                int color = getColorFromDrawable((ColorDrawable) current);
                int alpha = (color >>> 24) & 0xFF;
                return alpha < 0x45 || (isLightColor(color) && alpha < 0xCC);
            }
        }
        return false;
    }

    private static boolean isBarOrCardBackground(String panelId, String elementId) {
        if ("Background".equals(elementId)) {
            return "TopBar".equals(panelId) || "SubBar".equals(panelId) || "PlayBar".equals(panelId)
                    || "Home".equals(panelId) || "Card".equals(panelId);
        }
        return "TopBar".equals(elementId) || "SubBar".equals(elementId) || "BottomBar".equals(elementId);
    }

    /* renamed from: b */
    private static boolean setDivider(View view, String str, String str2) {
        Drawable drawable = (Drawable) getThemeObjectByPanel(str, str2, false, true);
        if (drawable != null) {
            ((ListView) view).setDivider(drawable);
            ((ListView) view).setDividerHeight(1);
            return true;
        }
        LogUtils.error("Theme", "divider is null " + str + " " + str2);
        return false;
    }

    /* renamed from: a */
    private static boolean applyImageViewTheme(ImageView imageView, String str, String str2) {
        Drawable drawable = (Drawable) getThemeObjectByPanel(str, str2, true, true);
        if (drawable == null) {
            return false;
        }
        imageView.setImageDrawable(drawable);
        return true;
    }

    /* renamed from: a */
    private static boolean applyProgressBarTheme(ProgressBar progressBar) {
        boolean z;
        boolean z2 = false;
        Drawable progressDrawable = progressBar.getProgressDrawable();
        if (progressDrawable == null || !(progressDrawable instanceof LayerDrawable)) {
            return false;
        }
        LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
        Drawable getDrawableSafe = getDrawableSafe("Progress");
        Drawable m3252e2 = getDrawableSafe("SecondProgress");
        Drawable getDrawable = getDrawable("ProgressBar");
        if (getDrawableSafe != null) {
            layerDrawable.setDrawableByLayerId(16908301, getDrawableSafe);
            z2 = true;
        }
        if (m3252e2 != null) {
            layerDrawable.setDrawableByLayerId(16908303, m3252e2);
            z = true;
        } else {
            z = z2;
        }
        if (getDrawable != null) {
            setBackgroundDrawable(progressBar, getDrawable);
            return true;
        }
        return z;
    }

    /* renamed from: e */
    private static Drawable getDrawableSafe(String str) {
        Drawable getDrawable = getDrawable(str);
        if (getDrawable != null) {
            return new ClipDrawable(getDrawable, 3, 1);
        }
        return null;
    }

    /* renamed from: c */
    private static boolean applyViewBackground(View view, String str, String str2) {
        Drawable drawable = (Drawable) getThemeObjectByPanel(str, str2, true, true);
        if (drawable != null) {
            if (ThemeElement.PANEL_SETTING.equals(str)
                    && "Background".equals(str2)
                    && WindowCompatUtils.isNightMode(BaseApplication.getApplication())
                    && drawable instanceof ColorDrawable
                    && isLightColor(getColorFromDrawable((ColorDrawable) drawable))) {
                drawable = new ColorDrawable(0xF21E1E1E);
            } else if (isBarOrCardBackground(str, str2) && isLowContrastForLightText(drawable)) {
                int textColor = getColor(ThemeElement.TOP_BAR_TEXT);
                if (textColor == 0 || isLightColor(textColor)) {
                    int scrimColor = ("Home".equals(str) || "Card".equals(str)) ? 0x3D000000 : 0x4D000000;
                    drawable = new ColorDrawable(scrimColor);
                }
            }
            setBackgroundDrawable(view, drawable);
            return true;
        }
        LogUtils.error("Theme", "background is null: " + str + " " + str2);
        return false;
    }

    /* compiled from: ThemeManager.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.theme.c$a */
    /* loaded from: classes.dex */
    public static abstract class ThemeObserver {

        /* renamed from: a */
        private String text18 = null;

        /* renamed from: a */
        protected abstract void onThemeLoaded();

        /* renamed from: b */
        private boolean isThemeChanged(String str) {
            return !StringUtils.equals(this.text18, str);
        }

        /* renamed from: a */
        public final void notifyThemeChanged(String str) {
            if (str == null) {
                throw new NullPointerException("Theme file path can't be null.");
            }
            if (isThemeChanged(str)) {
                this.text18 = str;
                onThemeLoaded();
            }
        }
    }
}
