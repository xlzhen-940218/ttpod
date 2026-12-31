package com.sds.android.ttpod.activities.setting;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.ThirdParty.ThirdPartyManager;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.version.VersionUpdateModule;
import com.sds.android.ttpod.framework.p106a.p107a.SPage;

/* loaded from: classes.dex */
public class AboutActivity extends SlidingClosableActivity {
    private static final int ID_CONTACT_US = 4;
    private static final int ID_FEEDBACK = 2;
    private static final int ID_RATE = 3;
    private static final int ID_UPGRADE = 1;
    private ActionItem.ActionCallback mOnItemClickListener = new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.activities.setting.AboutActivity.1
        @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
        /* renamed from: a */
        public void savePreferenceValue5(ActionItem actionItem, int i) {
            CharSequence getNameValue = actionItem.getNameValue();
            switch (actionItem.getStateValue()) {
                case 1:
                    if (EnvironmentUtils.AppConfig.getAppCheckUpdateEnable()) {
                        if (EnvironmentUtils.DeviceConfig.isConnected()) {
                            PopupsUtils.updateContent((int) R.string.version_upgrade_check_toast);
                            CommandCenter.getInstance().execute(new Command(CommandID.CHECK_UPGRADE, false));
                        } else {
                            PopupsUtils.updateContent((int) R.string.version_update_network_bad);
                        }
                    }
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_CHECK_UPDATE, SPage.PAGE_NONE);
                    return;
                case 2:
                    SettingUtils.openTargetActivity(AboutActivity.this, HelpFeedbackActivity.class, getNameValue);
                    //LocalStatistic.m5087s();
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_HELP_REPLAY, SPage.PAGE_SETTING_QUESTION);
                    return;
                case 3:
                    AboutActivity.this.ratingTTPod();
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_SCORE, SPage.PAGE_NONE);
                    return;
                case 4:
                    SettingUtils.openTargetActivity(AboutActivity.this, ContactUsActivity.class, actionItem.getNameValue());
                    //SUserUtils.m4956a(SAction.ACTION_SETTING_CONTACT, SPage.PAGE_CONTACT_US);
                    return;
                default:
                    return;
            }
        }
    };
    private SettingCard mVersionCard;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setPage(SPage.PAGE_ABOUT_TTPOD);
        setContentView(R.layout.activity_setting_about);
        SettingUtils.handleActionBarActivity(this);
        ((TextView) findViewById(R.id.id_about_version)).setText(EnvironmentUtils.AppConfig.getVersionName());
        this.mVersionCard = buildAboutCard();
        ((LinearLayout) findViewById(R.id.setting_card_container_about)).addView(this.mVersionCard.getViewValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ThirdPartyManager.performAction();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ThirdPartyManager.performAction2();
    }

    private SettingCard buildAboutCard() {
        SettingCard settingCard = new SettingCard(this, new SettingItem[]{(SettingItem) new SettingItem(1, 0, (int) R.string.version_update_about_check, 0, 0, true).getT2(VersionUpdateModule.hasNewVersion() ? R.string.version_update_about_upgrade_enable : R.string.version_update_about_already_latest), new SettingItem(2, 0, (int) R.string.setting_help_feedback, 0, (int) R.string.icon_arrow_right, true), new SettingItem(3, 0, (int) R.string.app_rate, 0, (int) R.string.icon_arrow_right, true), new SettingItem(4, 0, (int) R.string.contact_us, 0, (int) R.string.icon_arrow_right, true)}, R.string.setting_about, this.mOnItemClickListener);
        settingCard.updateContent(false);
        return settingCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ratingTTPod() {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=" + getPackageName()));
        try {
            startActivity(Intent.createChooser(intent, getString(R.string.market)));
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
    }
}
