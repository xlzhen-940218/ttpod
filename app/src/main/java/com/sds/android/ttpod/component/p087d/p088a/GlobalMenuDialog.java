package com.sds.android.ttpod.component.p087d.p088a;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p085b.GlobalMenuItem;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.theme.ThemeElement;
import com.sds.android.ttpod.framework.modules.theme.ThemeFramework;
import com.sds.android.ttpod.framework.modules.theme.ThemeManager;
import com.sds.android.ttpod.framework.modules.version.VersionUpdateModule;
import com.sds.android.ttpod.framework.p106a.ViewUtils;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import com.sds.android.ttpod.utils.EntryUtils;
import com.sds.android.ttpod.utils.MenuUtils;
import com.sds.android.ttpod.utils.ThemeUtils;
import com.sds.android.ttpod.widget.GlobalMenuThumbImageView;
import com.sds.android.ttpod.widget.SimpleGridView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.a.d */
/* loaded from: classes.dex */
public class GlobalMenuDialog extends Dialog {

    /* renamed from: l */
    private static boolean isEnabled8 = false;

    /* renamed from: m */
    private static boolean isEnabled9 = false;

    /* renamed from: a */
    private ViewPager vpMenu;

    /* renamed from: b */
    private ListItemAdapter listItemAdapter;

    /* renamed from: c */
    private ActionCallback actionCallback3;

    /* renamed from: d */
    private View contentView;

    /* renamed from: e */
    private View layoutRootView;

    /* renamed from: f */
    private Context context2;

    /* renamed from: g */
    private GlobalMenuThumbImageView ivIndicator;

    /* renamed from: h */
    private boolean isEnabled10;

    /* renamed from: i */
    private ViewHolder viewHolder;

    /* renamed from: j */
    private ViewHolder viewHolder2;

    /* renamed from: k */
    private ViewHolder viewHolder3;

    /* renamed from: n */
    private List<GlobalMenuItem> globalMenuItemList;

    /* renamed from: o */
    private boolean isEnabled11;

    /* renamed from: p */
    private GlobalMenuItem globalMenuItem;

    /* renamed from: q */
    private Handler handler2;

    /* renamed from: r */
    private View.OnClickListener onClickListener2;

    /* renamed from: s */
    private final ViewPager.OnPageChangeListener onPageChangeListener;

    /* compiled from: GlobalMenuDialog.java */
    /* renamed from: com.sds.android.ttpod.component.d.a.d$b */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        void onMenuItemClicked(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void executeSleepModeRemainTime() {
        if (this.viewHolder != null) {
            long longValue = ((Long) CommandCenter.getInstance().syncExecute(new Command(CommandID.SLEEP_MODE_REMAIN_TIME, new Object[0]), Long.class)).longValue();
            long j = longValue / 60;
            this.viewHolder.updateContent9(getContext().getString(R.string.menu_remain_time, Integer.valueOf((int) j), Integer.valueOf((int) (longValue - (j * 60)))));
        }
    }

    /* renamed from: a */
    public void savePreferenceValue4() {
        if (this.viewHolder2 == null) {
            return;
        }
        this.viewHolder2.updateContent10(Preferences.getPlayMode().ordinal());
    }

    /* renamed from: a */
    public void refreshListData2(Boolean bool) {
        if (!this.globalMenuItemList.contains(this.globalMenuItem) && bool.booleanValue()) {
            this.globalMenuItemList.add(8, this.globalMenuItem);
        } else if (!bool.booleanValue()) {
            this.globalMenuItemList.remove(this.globalMenuItem);
        }
        this.listItemAdapter.handleGlobalMenuItemList(this.globalMenuItemList.subList(0, 8), this.globalMenuItemList.subList(8, this.globalMenuItemList.size()));
        this.listItemAdapter.notifyDataSetChanged();
    }

    /* renamed from: b */
    public void executeIsSleepModeEnabled() {
        if (this.viewHolder != null) {
            if (((Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_SLEEP_MODE_ENABLED, new Object[0]), Boolean.class)).booleanValue()) {
                if (!this.handler2.hasMessages(1)) {
                    this.handler2.sendEmptyMessageDelayed(1, 1000L);
                }
                executeSleepModeRemainTime();
                return;
            }
            this.handler2.removeCallbacksAndMessages(null);
            this.viewHolder.updateContent9(getContext().getString(R.string.menu_sleep));
        }
    }

    /* renamed from: a */
    public void setIsEnabled10(boolean z) {
        this.isEnabled10 = z;
    }

    public GlobalMenuDialog(Context context, ActionCallback interfaceC1152b) {
        super(context, R.style.Dialog_Transparent);
        this.isEnabled11 = true;
        this.handler2 = new Handler() { // from class: com.sds.android.ttpod.component.d.a.d.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        GlobalMenuDialog.this.executeSleepModeRemainTime();
                        GlobalMenuDialog.this.handler2.sendEmptyMessageDelayed(1, 1000L);
                        return;
                    default:
                        return;
                }
            }
        };
        this.onClickListener2 = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        };
        this.onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: com.sds.android.ttpod.component.d.a.d.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                if (i2 > 0) {
                    GlobalMenuDialog.this.ivIndicator.setThumbOffset(f);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                if (i == 0) {
                    return;
                }
                GlobalMenuDialog.this.listItemAdapter.savePreferenceValue2();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }
        };
        setCanceledOnTouchOutside(true);
        this.context2 = context;
        this.actionCallback3 = interfaceC1152b;
        bindViews2(context);
    }

    /* renamed from: a */
    private void bindViews2(Context context) {
        setContentView(R.layout.popups_global_menu_panel);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = Gravity.BOTTOM;
        attributes.width = DisplayUtils.getWidth();
        window.setWindowAnimations(R.style.Dialog_Window_Anim);
        window.setAttributes(attributes);
        this.layoutRootView = findViewById(R.id.layout_root_view);
        this.contentView = findViewById(R.id.content_view);
        this.ivIndicator = (GlobalMenuThumbImageView) findViewById(R.id.iv_indicator);
        this.vpMenu = (ViewPager) findViewById(R.id.vp_menu);
        this.listItemAdapter = new ListItemAdapter(context);
        this.globalMenuItemList = MenuUtils.getGlobalMenuItems();
        handleGlobalMenuItemList2(this.globalMenuItemList);
        savePreferenceValue3();
        this.listItemAdapter.handleGlobalMenuItemList(this.globalMenuItemList.subList(0, 8), this.globalMenuItemList.subList(8, this.globalMenuItemList.size()));
        this.vpMenu.setAdapter(this.listItemAdapter);
        this.vpMenu.setOnPageChangeListener(this.onPageChangeListener);
        this.layoutRootView.setOnClickListener(this.onClickListener2);
    }

    /* renamed from: a */
    private void handleGlobalMenuItemList2(List<GlobalMenuItem> list) {
        this.globalMenuItem = new GlobalMenuItem(12, 0, R.string.unicom_flow_menu_name, ThemeElement.SETTING_TRAFFIC_IMAGE, R.string.icon_unicom_flow);
        if (EnvironmentUtils.DeviceConfig.getSubscriberId().startsWith("46001") && Cache.getInstance().isUnicomFlowEnable() && Cache.getInstance().isUnicomFlowUsable()) {
            list.add(8, this.globalMenuItem);
        }
    }

    /* renamed from: g */
    private void savePreferenceValue3() {
        if ((Preferences.isAppRecommendMenuVisible() && Preferences.isRecommendEnable()) && this.isEnabled11) {
            int size = this.globalMenuItemList.size() - 2;
            this.globalMenuItemList.remove(0);
            this.globalMenuItemList.add(3, this.globalMenuItemList.get(size));
            this.globalMenuItemList.remove(size);
            this.globalMenuItemList.add(8, this.globalMenuItemList.get(0));
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (((Boolean) CommandCenter.getInstance().syncExecute(new Command(CommandID.IS_SLEEP_MODE_ENABLED, new Object[0]), Boolean.class)).booleanValue()) {
            this.handler2.sendEmptyMessage(1);
        }
        this.vpMenu.setCurrentItem(0, false);
        this.ivIndicator.setThumbOffset(0.0f);
        //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_GLOBAL_MENU, SPage.PAGE_NONE, SPage.PAGE_GLOBAL_MENU);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        switch (i) {
            case 4:
            case 82:
                dismiss();
                break;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.handler2.removeCallbacksAndMessages(null);
        super.dismiss();
    }

    /* renamed from: h */
    private void applyThemeStyle4() {
        int i;
        int dimensionPixelSize = this.context2.getResources().getDimensionPixelSize(R.dimen.global_menu_dialog_height);
        ThemeFramework.AbstractTheme getAbstractTheme = ThemeManager.getAbstractTheme(ThemeElement.SETTING_BACKGROUND);
        if (getAbstractTheme != null) {
            i = getAbstractTheme.getHeight();
            if (i <= dimensionPixelSize) {
                i = dimensionPixelSize;
            }
        } else {
            i = dimensionPixelSize;
        }
        this.contentView.getLayoutParams().height = i;
        if (isShowing()) {
            hide();
            show();
        }
    }

    /* renamed from: i */
    private void applyThemeStyle3() {
        Drawable getDrawable = ThemeManager.getDrawable(ThemeElement.SETTING_HORIZONTAL_BACKGROUND_IMAGE);
        if (getDrawable == null) {
            ThemeFramework.AbstractTheme getAbstractTheme = ThemeManager.getAbstractTheme(ThemeElement.SETTING_BACKGROUND);
            getDrawable = getAbstractTheme != null ? getAbstractTheme.getWildCardDrawable() : null;
            if (getDrawable == null) {
                getDrawable = new ColorDrawable(this.context2.getResources().getColor(R.color.slide_menu_background));
            }
        }
        this.contentView.setBackground(getDrawable);
    }

    /* renamed from: c */
    public void refreshListData() {
        applyThemeStyle4();
        applyThemeStyle3();
        this.ivIndicator.performAction2();
        this.listItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlobalMenuDialog.java */
    /* renamed from: com.sds.android.ttpod.component.d.a.d$a */
    /* loaded from: classes.dex */
    public final class ListItemAdapter extends PagerAdapter {

        /* renamed from: b */
        private Context context3;

        /* renamed from: c */
        private ArrayList<List<GlobalMenuItem>> listGlobalMenuItemList;

        /* renamed from: d */
        private View.OnClickListener onClickListener3;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleGlobalMenuItemList(List<GlobalMenuItem> list, List<GlobalMenuItem> list2) {
            this.listGlobalMenuItemList = new ArrayList<>(2);
            this.listGlobalMenuItemList.add(new ArrayList(list));
            this.listGlobalMenuItemList.add(new ArrayList(list2));
        }

        private ListItemAdapter(Context context) {
            this.onClickListener3 = new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.d.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!ViewUtils.isFastDoubleClick()) {
                        ViewHolder c1153c = (ViewHolder) view.getTag();
                        int getStateValue = c1153c.globalMenuItem2.getStateValue();
                        if (getStateValue == 3) {
                            //new SUserEvent("PAGE_CLICK", SAction.ACTION_GLOBAL_MENU_PLAY_MODE.getValue(), SPage.PAGE_GLOBAL_MENU.getValue(), SPage.PAGE_NONE.getValue()).append("play_mode", Integer.valueOf(Preferences.getPlayMode().ordinal())).post();
                            EntryUtils.switchPlayMode();
                            return;
                        }
                        switch (getStateValue) {
                            case 0:
                            case 6:
                                c1153c.updateContent8(false);
                                break;
                            case 4:
                                c1153c.updateContent8(false);
                                GlobalMenuDialog.setIsEnabled8(false);
                                break;
                            case 5:
                                c1153c.updateContent8(false);
                                GlobalMenuDialog.setIsEnabled9(false);
                                break;
                            case 12:
                                c1153c.updateContent8(false);
                                break;
                        }
                        if (GlobalMenuDialog.this.actionCallback3 != null) {
                            GlobalMenuDialog.this.actionCallback3.onMenuItemClicked(getStateValue);
                        }
                    }
                }
            };
            this.context3 = context;
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            return this.listGlobalMenuItemList.size();
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            SimpleGridView simpleGridView = new SimpleGridView(viewGroup.getContext());
            viewGroup.addView(simpleGridView);
            simpleGridView.setNumColumns(4);
            List<GlobalMenuItem> list = this.listGlobalMenuItemList.get(i);
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                GlobalMenuItem globalMenuItem = list.get(i2);
                View inflate = View.inflate(this.context3, R.layout.menu_global_item, null);
                ViewHolder c1153c = new ViewHolder(inflate);
                inflate.setTag(c1153c);
                inflate.setOnClickListener(this.onClickListener3);
                savePreferenceValue(c1153c, globalMenuItem);
                c1153c.applyThemeStyle2(globalMenuItem);
                simpleGridView.addView(inflate);
            }
            GlobalMenuDialog.this.executeIsSleepModeEnabled();
            GlobalMenuDialog.this.savePreferenceValue4();
            return simpleGridView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void savePreferenceValue2() {
            if (GlobalMenuDialog.this.viewHolder3 != null) {
                GlobalMenuDialog.this.viewHolder3.view2.setVisibility(Preferences.isAppRecommendMenuVisible() && Preferences.isRecommendEnable() ? View.VISIBLE : View.GONE);
            }
        }

        /* renamed from: a */
        private void savePreferenceValue(ViewHolder c1153c, GlobalMenuItem globalMenuItem) {
            switch (globalMenuItem.getStateValue()) {
                case 0:
                    globalMenuItem.setIsEnabled(VersionUpdateModule.hasNewVersion() || Preferences.isFeedbackHasUpdate());
                    return;
                case 1:
                    GlobalMenuDialog.this.viewHolder = c1153c;
                    return;
                case 2:
                case 7:
                case 8:
                case 10:
                case 11:
                default:
                    return;
                case 3:
                    GlobalMenuDialog.this.viewHolder2 = c1153c;
                    return;
                case 4:
                    globalMenuItem.setIsEnabled(GlobalMenuDialog.isEnabled8);
                    return;
                case 5:
                    globalMenuItem.setIsEnabled(GlobalMenuDialog.isEnabled9);
                    return;
                case 6:
                    globalMenuItem.setIsEnabled(Preferences.isShowEffectHighlight());
                    return;
                case 9:
                    GlobalMenuDialog.this.viewHolder3 = c1153c;
                    savePreferenceValue2();
                    return;
                case 12:
                    globalMenuItem.setIsEnabled(Preferences.isShowUnicomFlowHighlight());
                    return;
            }
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlobalMenuDialog.java */
    /* renamed from: com.sds.android.ttpod.component.d.a.d$c */
    /* loaded from: classes.dex */
    public final class ViewHolder {

        /* renamed from: b */
        private final IconTextView itvIcon;

        /* renamed from: c */
        private final TextView tvTitle;

        /* renamed from: d */
        private final IconTextView itvIndicator;

        /* renamed from: e */
        private final View view2;

        /* renamed from: f */
        private GlobalMenuItem globalMenuItem2;

        private ViewHolder(View view) {
            this.itvIcon = (IconTextView) view.findViewById(R.id.itv_icon);
            this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
            this.itvIndicator = (IconTextView) view.findViewById(R.id.itv_indicator);
            this.view2 = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void applyThemeStyle2(GlobalMenuItem globalMenuItem) {
            this.globalMenuItem2 = globalMenuItem;
            this.tvTitle.setText(globalMenuItem.getStateValue3());
            this.itvIndicator.setVisibility(globalMenuItem.isEnabledState() ? View.VISIBLE : View.GONE);
            ThemeUtils.applyIconDrawableOrText(this.itvIcon, globalMenuItem.getTextValue(), globalMenuItem.getStateValue4(), ThemeElement.SETTING_TEXT);
            ThemeManager.applyTheme(this.tvTitle, ThemeElement.SETTING_TEXT);
            ThemeManager.applyTheme(this.view2, ThemeElement.SETTING_ITEM_BACKGROUND);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void updateContent8(boolean z) {
            this.globalMenuItem2.setIsEnabled(z);
            this.itvIndicator.setVisibility(z ? View.VISIBLE : View.GONE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void updateContent9(CharSequence charSequence) {
            this.tvTitle.setText(charSequence);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void updateContent10(int i) {
            int[] iArr = {R.string.repeat_play, R.string.repeat_one_play, R.string.sequence_play, R.string.shuffle_play};
            String[] strArr = {ThemeElement.SETTING_PLAY_LOOP_IMAGE, ThemeElement.SETTING_PLAY_SINGLE_IMAGE, ThemeElement.SETTING_PLAY_SEQUENCE_IMAGE, ThemeElement.SETTING_PLAY_SHUFFLE_IMAGE};
            int[] iArr2 = {R.string.icon_repeat_play, R.string.icon_repeat_one_play, R.string.icon_sequence_play, R.string.icon_shuffle_play};
            this.globalMenuItem2.setStateValue3(iArr[i]);
            this.globalMenuItem2.setTextValue(strArr[i]);
            this.globalMenuItem2.setStateValue4(iArr2[i]);
            applyThemeStyle2(this.globalMenuItem2);
        }
    }

    /* renamed from: b */
    public static void setIsEnabled8(boolean z) {
        isEnabled8 = z;
    }

    /* renamed from: c */
    public static void setIsEnabled9(boolean z) {
        isEnabled9 = z;
    }
}
