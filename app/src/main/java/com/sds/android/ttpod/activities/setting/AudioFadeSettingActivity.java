package com.sds.android.ttpod.activities.setting;

import android.os.Bundle;
import android.view.ViewGroup;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.activities.base.SlidingClosableActivity;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p085b.ActionItem;
import com.sds.android.ttpod.component.p087d.p088a.SeekBarDialog;
import com.sds.android.ttpod.framework.storage.environment.Preferences;

/* loaded from: classes.dex */
public class AudioFadeSettingActivity extends SlidingClosableActivity {
    private static final int ID_FADE_PLAY_PAUSE = 2;
    private static final int ID_FADE_SEEK = 3;
    private static final int ID_FADE_WHILE_CHANGING_MEDIA = 0;
    private static final int MAXPROGRESS = 5000;
    private static final int MINPROGRESS = 0;
    private static final float ONE_MILLIONSECOND = 1000.0f;
    private static final int STEP = 100;
    private SettingCard mFadeSettingCard;
    private ActionItem.ActionCallback mOnItemClickListener = new ActionItem.ActionCallback() { // from class: com.sds.android.ttpod.activities.setting.AudioFadeSettingActivity.1
        @Override // com.sds.android.ttpod.component.p085b.ActionItem.InterfaceC1135b
        /* renamed from: a */
        public void savePreferenceValue5(ActionItem actionItem, int i) {
            switch (actionItem.getStateValue()) {
                case 0:
                    AudioFadeSettingActivity.this.setFadeLength(actionItem, i, 0);
                    return;
                case 1:
                default:
                    return;
                case 2:
                    AudioFadeSettingActivity.this.setFadeLength(actionItem, i, 2);
                    return;
                case 3:
                    AudioFadeSettingActivity.this.setFadeLength(actionItem, i, 3);
                    return;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sds.android.ttpod.activities.base.SlidingClosableActivity, com.sds.android.ttpod.activities.base.ActionBarActivity, com.sds.android.ttpod.framework.base.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_setting_audio_fade);
        SettingUtils.handleActionBarActivity(this);
        this.mFadeSettingCard = new SettingCard(this, new SettingItem[]{new SettingItem(0, 0, (int) R.string.setting_audio_fade_while_changing_media, (Preferences.getAudioFadeLength() / ONE_MILLIONSECOND) + getString(R.string.setting_audio_fade_length_unit_second), (int) R.drawable.img_setting_right_arrow), new SettingItem(2, 0, (int) R.string.setting_audio_fade_play_pause, (Preferences.getAudioFadePalyPauseLength() / ONE_MILLIONSECOND) + getString(R.string.setting_audio_fade_length_unit_second), (int) R.drawable.img_setting_right_arrow), new SettingItem(3, 0, (int) R.string.setting_audio_fade_seek, (Preferences.getAudioFadeSeekLength() / ONE_MILLIONSECOND) + getString(R.string.setting_audio_fade_length_unit_second), (int) R.drawable.img_setting_right_arrow)}, R.string.setting_audio_fade_in_out_time, this.mOnItemClickListener);
        ((ViewGroup) findViewById(R.id.setting_card_container_audio_fade)).addView(this.mFadeSettingCard.getViewValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFadeLength(final ActionItem actionItem, final int i, final int i2) {
        int m2982aY;
        switch (i2) {
            case 0:
                m2982aY = Preferences.getAudioFadeLength();
                break;
            case 1:
            default:
                m2982aY = 0;
                break;
            case 2:
                m2982aY = Preferences.getAudioFadePalyPauseLength();
                break;
            case 3:
                m2982aY = Preferences.getAudioFadeSeekLength();
                break;
        }
        SeekBarDialog seekBarDialog = new SeekBarDialog(this, 0, m2982aY, MAXPROGRESS, 100, getString(R.string.setting_audio_fade_length_unit_second), new BaseDialog.OnClickListener<SeekBarDialog>() { // from class: com.sds.android.ttpod.activities.setting.AudioFadeSettingActivity.2
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(SeekBarDialog seekBarDialog2) {
                int getStateValue12 = seekBarDialog2.getStateValue12();
                actionItem.getT4((CharSequence) ((getStateValue12 / AudioFadeSettingActivity.ONE_MILLIONSECOND) + AudioFadeSettingActivity.this.getString(R.string.setting_audio_fade_length_unit_second)));
                AudioFadeSettingActivity.this.mFadeSettingCard.handleSettingItem6((SettingItem) actionItem, i);
                switch (i2) {
                    case 0:
                        Preferences.setAudioFadeLength(getStateValue12);
                        //StatisticUtils.m4909a("local", "click", "fade-over-cut", m6789b);
                        return;
                    case 1:
                    default:
                        return;
                    case 2:
                        Preferences.setAudioFadePalyPauseLength(getStateValue12);
                        //StatisticUtils.m4909a("local", "click", "fade-over-play", m6789b);
                        return;
                    case 3:
                        Preferences.setAudioFadeSeekLength(getStateValue12);
                        //StatisticUtils.m4909a("local", "click", "fade-over-adjust", m6789b);
                        return;
                }
            }
        });
        seekBarDialog.setTitle(actionItem.getNameValue());
        seekBarDialog.updateContent2(1000, 1);
        seekBarDialog.show();
    }
}
