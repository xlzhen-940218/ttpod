package com.sds.android.ttpod.activities.setting;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p085b.Card;
import com.sds.android.ttpod.framework.p106a.p107a.SAction;
import com.sds.android.ttpod.framework.p106a.p107a.SPage;
import com.sds.android.ttpod.framework.storage.environment.Preferences;

/* loaded from: classes.dex */
public class HeadsetControlActivity extends SlidingClosableActivity {
    private static final int ID_EXCHANGE_DOUBLE_CLICK_LONG_CLICK = 4;
    private static final int ID_EXTRACT_TO_STOP = 1;
    private static final int ID_HEADSET_CONTROL_ENABLE = 3;
    private static final int ID_INSERT_TO_PLAY = 2;
    private ActionItem.ActionCallback mOnItemClickListener = new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.activities.setting.HeadsetControlActivity.1
        @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
        /* renamed from: a */
        public void savePreferenceValue5(ActionItem actionItem, int i) {
            boolean z = false;
            if (actionItem instanceof Checkable) {
                z = ((Checkable) actionItem).isChecked();
            }
            switch (actionItem.getStateValue()) {
                case 1:
                    Preferences.setHeadsetUnplugAutoStopEnabled(z);
                    //SUserUtils.m4955a(SAction.ACTION_SETTING_HEADSET_PAUSE, z);
                    return;
                case 2:
                    Preferences.setHeadsetPlugAutoPlayEnabled(z);
                    //SUserUtils.m4955a(SAction.ACTION_SETTING_HEADSET_PALY, z);
                    return;
                case 3:
                    Preferences.setHeadsetControlEnabled(z);
                    //SUserUtils.m4955a(SAction.ACTION_SETTING_ALLOW_LINE_CONTROL, z);
                    return;
                case 4:
                    Preferences.setHeadsetExchangeLongClickDoubleClickEnabled(z);
                    //SUserUtils.m4955a(SAction.ACTION_SETTING_ALLOW_UP_DOWN, z);
                    return;
                default:
                    return;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setPage(SPage.PAGE_HEADSET_CONTROL);
        setContentView(R.layout.activity_setting_main);
        SettingUtils.handleActionBarActivity(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.setting_card_container);
        linearLayout.addView(buildPlugHeadsetCard().getViewValue());
        linearLayout.addView(buildHeadSetControlCard().getViewValue());
        linearLayout.addView(buildHeadSetControlDescription());
    }

    private Card buildPlugHeadsetCard() {
        return new SettingCard(this, new SettingItem[]{new CheckableSettingItem(1, 0, R.string.headset_extract_to_stop, 0, 0, Preferences.isHeadsetUnplugAutoStopEnabled()), new CheckableSettingItem(2, 0, R.string.headset_insert_to_play, 0, 0, Preferences.isHeadsetPlugAutoPlayEnabled())}, R.string.headset_extract_insert, this.mOnItemClickListener);
    }

    private Card buildHeadSetControlCard() {
        return new SettingCard(this, new SettingItem[]{new CheckableSettingItem(3, 0, R.string.headset_control_enable, 0, 0, Preferences.isHeadsetControlEnabled()), new CheckableSettingItem(4, 0, R.string.headset_exchange_longclick_doubleclick, 0, 0, Preferences.isHeadsetExchangeLongClickDoubleClickEnabled())}, R.string.headset_control, this.mOnItemClickListener);
    }

    private View buildHeadSetControlDescription() {
        View inflate = getLayoutInflater().inflate(R.layout.setting_container_desc, (ViewGroup) null, false);
        TextView textView = (TextView) inflate.findViewById(R.id.id_desc_sub_title);
        textView.setText(R.string.headset_exchange_song_desc);
        textView.setVisibility(View.VISIBLE);
        return inflate;
    }
}
