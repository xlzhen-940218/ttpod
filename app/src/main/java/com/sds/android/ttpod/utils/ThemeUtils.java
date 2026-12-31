package com.sds.android.ttpod.utils;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.ActionBarController;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.skin.SkinItem;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeFramework;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.widget.SlidingTabHost;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.sds.android.ttpod.a.w */
/* loaded from: classes.dex */
public class ThemeUtils {

    /* renamed from: a */
    public static final ColorStateList DEFAULT_COLOR_STATE_LIST = ColorStateList.valueOf(-1888741);

    /* renamed from: a */
    public static void bindActionBarItem(ActionBarController.ViewHolder c1070a, String str, int i, String str2) {
        if (c1070a != null) {
            Drawable getDrawable = ThemeManager.getDrawable(str);
            if (getDrawable != null) {
                c1070a.setDrawable(getDrawable);
            } else {
                bindActionBarItemText(c1070a, i, str2);
            }
        }
    }

    /* renamed from: a */
    public static void bindActionBarItemText(ActionBarController.ViewHolder c1070a, int i, String str) {
        if (i != 0) {
            c1070a.setImageText(i);
            ColorStateList colorStateList = (ColorStateList) ThemeManager.getThemeObject(str, false, true);
            if (colorStateList != null) {
                c1070a.setTextColor(colorStateList);
            }
        }
    }

    /* renamed from: b */
    public static void bindActionBarIcon(ActionBarController.ViewHolder c1070a, String str, int i, String str2) {
        bindActionBarIcon(c1070a, ThemeManager.getDrawable(str), i, str2);
    }

    /* renamed from: a */
    public static void bindActionBarIcon(ActionBarController.ViewHolder c1070a, Drawable drawable, int i, String str) {
        if (c1070a != null) {
            if (drawable != null) {
                c1070a.handleDrawable(drawable);
            } else if (i != 0) {
                c1070a.updateContent14(i);
                ColorStateList colorStateList = (ColorStateList) ThemeManager.getThemeObject(str, false, true);
                if (colorStateList != null) {
                    c1070a.handleColorStateList(colorStateList);
                }
            }
        }
    }

    /* renamed from: a */
    public static Drawable getBackgroundDrawable() {
        Drawable drawable = (Drawable) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_BACKGROUND, new Object[0]), Drawable.class);
        if (drawable == null) {
            return null;
        }
        return drawable;
    }

    /* renamed from: b */
    public static String getSkinProtocolPath() {
        return (String) CommandCenter.getInstance().syncExecute(new Command(CommandID.GET_SKIN_PROTOCOL_PATH, new Object[0]), String.class);
    }

    /* renamed from: a */
    public static void bindViewWithFallback(View view, String str, String str2) {
        if (!ThemeManager.applyTheme(view, str)) {
            ThemeManager.applyTheme(view, str2);
        }
    }

    /* renamed from: a */
    public static Drawable getThemeDrawableOrDefault(String str, int i) {
        Drawable getDrawable = ThemeManager.getDrawable(str);
        if (getDrawable == null) {
            return BaseApplication.getApplication().getResources().getDrawable(i);
        }
        return getDrawable;
    }

    /* renamed from: a */
    public static void bindCheckableIconTextView(IconTextView iconTextView, int i, int i2, String str, String str2, String str3, String str4) {
        iconTextView.setText(i, i2);
        ColorStateList colorStateList = (ColorStateList) ThemeManager.getThemeObject(str, false, true);
        ColorStateList colorStateList2 = (ColorStateList) ThemeManager.getThemeObject(str2, false, true);
        if (colorStateList == null || colorStateList2 == null) {
            colorStateList = (ColorStateList) ThemeManager.getThemeObject(str3, false, true);
            colorStateList2 = (ColorStateList) ThemeManager.getThemeObject(str4, false, true);
        }
        iconTextView.setTextColor(colorStateList, colorStateList2);
    }

    /* renamed from: a */
    public static boolean applySlidingTabHostTheme(SlidingTabHost slidingTabHost) {
        if (slidingTabHost == null) {
            return false;
        }
        slidingTabHost.setTextColor(ThemeManager.getColorStateList(ThemeElement.SUB_BAR_TEXT));
        int indicatorColor = ThemeManager.getColor(ThemeElement.SUB_BAR_INDICATOR);
        if (((indicatorColor >>> 24) & 0xFF) < 0x33) {
            indicatorColor = 0xFFFFFFFF;
        }
        slidingTabHost.setIndicatorColor(indicatorColor);
        return ThemeManager.applySizedTheme(slidingTabHost, -1, BaseApplication.getApplication().getResources().getDimensionPixelSize(R.dimen.tab_label_height), ThemeElement.SUB_BAR_BACKGROUND);
    }

    /* renamed from: a */
    public static boolean isSkinListEqual(ArrayList<SkinItem> arrayList, ArrayList<SkinItem> arrayList2) {
        if (arrayList == null || arrayList2 == null || arrayList.size() != arrayList2.size()) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (!arrayList.get(i).equal(arrayList2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static int getBuiltInSkinCount() {
        try {
            return BaseApplication.getApplication().getAssets().list("skin").length;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: d */
    public static int getCachedBuiltInSkinCount() {
        int intValue = Cache.getInstance().getInternalSkinCount().intValue();
        if (intValue == 0) {
            int getBuiltInSkinCount = getBuiltInSkinCount();
            Cache.getInstance().setInternalSkinCount(Integer.valueOf(getBuiltInSkinCount));
            return getBuiltInSkinCount;
        }
        return intValue;
    }

    /* renamed from: a */
    public static void applyThemePadding(View view, ThemeFramework.AbstractTheme abstractC2016e) {
        if (abstractC2016e != null) {
            int m3284h = abstractC2016e.getPadding();
            view.setPadding(m3284h, m3284h, m3284h, m3284h);
            return;
        }
        view.setPadding(0, 0, 0, 0);
    }

    /* renamed from: a */
    public static int getThemeHeight(ThemeFramework.AbstractTheme abstractC2016e, int i) {
        int i2 = 0;
        if (abstractC2016e != null) {
            i2 = abstractC2016e.getHeight();
        }
        return i2 > 0 ? i2 : i;
    }

    /* renamed from: a */
    public static void setBackground(View view, Drawable drawable) {
        if (view != null) {
            view.setBackground(drawable);
        }
    }

    /* renamed from: a */
    public static void applySeekBarTheme(SeekBar seekBar) {
        Rect bounds = seekBar.getProgressDrawable().getBounds();
        Drawable getDrawable = ThemeManager.getDrawable(ThemeElement.COMMON_PROGRESS_BAR);
        if (getDrawable == null) {
            getDrawable = new ColorDrawable(ThemeFramework.ColorTheme.parseColor("#000000 0"));
        }
        seekBar.setBackground(getDrawable);
        Drawable m3265a2 = ThemeManager.getDrawable(ThemeElement.COMMON_PROGRESS_DRAWABLE);
        if (m3265a2 == null) {
            m3265a2 = new ColorDrawable(ThemeFramework.ColorTheme.parseColor("#4eccf6 80"));
        }
        ClipDrawable clipDrawable = new ClipDrawable(m3265a2, 19, 1);
        Drawable m3265a3 = ThemeManager.getDrawable(ThemeElement.COMMON_SECOND_PROGRESS_DRAWABLE);
        if (m3265a3 == null) {
            m3265a3 = new ColorDrawable(ThemeFramework.ColorTheme.parseColor("#4eccf6 20"));
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{clipDrawable, new ClipDrawable(m3265a3, 19, 1)});
        layerDrawable.setId(0, 16908301);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setBounds(bounds);
        seekBar.setProgressDrawable(layerDrawable);
        seekBar.setProgress(0);
        seekBar.setSecondaryProgress(0);
    }

    /* renamed from: a */
    public static void applyIconTextColor(IconTextView iconTextView, String str) {
        ColorStateList colorStateList = (ColorStateList) ThemeManager.getThemeObject(str, false, true);
        if (colorStateList != null) {
            iconTextView.setTextColor(colorStateList);
        }
    }

    /* renamed from: a */
    public static void applyIconTextColorWithFallback(IconTextView iconTextView, String str, String str2) {
        ColorStateList colorStateList = (ColorStateList) ThemeManager.getThemeObject(str, false, true);
        if (colorStateList == null) {
            applyIconTextColor(iconTextView, str2);
        } else {
            iconTextView.setTextColor(colorStateList);
        }
    }

    /* renamed from: a */
    public static void applyIconDrawableOrText(IconTextView iconTextView, String str, int i, String str2) {
        Drawable getDrawable = ThemeManager.getDrawable(str);
        if (getDrawable == null) {
            iconTextView.setText(i);
            applyIconTextColor(iconTextView, str2);
            return;
        }
        iconTextView.setImageDrawable(getDrawable);
    }

    /* renamed from: a */
    public static void applyIconTextWithFallback(IconTextView iconTextView, int i, String str, String str2) {
        iconTextView.setText(i);
        applyIconTextColorWithFallback(iconTextView, str, str2);
    }

    /* renamed from: a */
    public static void applyIconText(IconTextView iconTextView, int i, String str) {
        iconTextView.setText(i);
        applyIconTextColor(iconTextView, str);
    }

    /* renamed from: a */
    public static void hideActionBar(View view) {
        view.findViewById(R.id.actionbar_shadow).setVisibility(View.GONE);
        view.findViewById(R.id.action_bar_controller).setVisibility(View.GONE);
        ((ViewGroup.MarginLayoutParams) view.findViewById(R.id.activity_body).getLayoutParams()).topMargin = 0;
    }

    /* renamed from: b */
    public static void applyPlayerMusicListTheme(View view) {
        ThemeManager.applyTheme(view, ThemeElement.PLAYER_MUSIC_LIST_BACKGROUND);
        applyIconTextColorWithFallback((IconTextView) view.findViewById(R.id.no_media_icon), ThemeElement.PLAYER_MUSIC_LIST_TEXT, ThemeElement.SONG_LIST_ITEM_TEXT);
        bindViewWithFallback(view.findViewById(R.id.textview_load_failed), ThemeElement.PLAYER_MUSIC_LIST_TEXT, ThemeElement.SONG_LIST_ITEM_TEXT);
    }

    /* renamed from: e */
    public static AnimationDrawable createSpectrumAnimationDrawable() {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        int i = 0;
        while (true) {
            int i2 = i + 1;
            Drawable drawable = (Drawable) ThemeManager.getThemeObject("spectrum" + File.separator + i2, true, false);
            if (drawable != null) {
                animationDrawable.addFrame(drawable, 100);
                i = i2;
            } else {
                animationDrawable.setOneShot(false);
                return animationDrawable;
            }
        }
    }
}
