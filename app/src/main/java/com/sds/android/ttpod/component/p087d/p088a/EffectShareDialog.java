package com.sds.android.ttpod.component.p087d.p088a;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.TextView;
import com.sds.android.cloudapi.ttpod.data.AudioEffectUser;
import com.sds.android.cloudapi.ttpod.data.TTPodUser;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.p082a.BaseDialog;
import com.sds.android.ttpod.component.p087d.PopupsUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectCache;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectID;
import com.sds.android.ttpod.framework.modules.core.audioeffect.AudioEffectParam;
import com.sds.android.ttpod.framework.modules.core.audioeffect.EqualizerPreset;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.audiofx.TTEqualizer;
import com.sds.android.ttpod.media.mediastore.MediaItem;

/* renamed from: com.sds.android.ttpod.component.d.a.c */
/* loaded from: classes.dex */
public class EffectShareDialog extends BaseDialog {

    /* renamed from: a */
    private View view;

    /* renamed from: b */
    private CheckedTextView checkedShare;

    /* renamed from: c */
    private TextView checkedShareNoajust;

    /* renamed from: d */
    private MediaItem mediaItem;

    /* renamed from: e */
    private int stateValue6;

    /* renamed from: f */
    private int stateValue7;

    /* renamed from: g */
    private String text4;

    /* renamed from: h */
    private short[] shortArray;

    /* renamed from: i */
    private int stateValue8;

    /* renamed from: j */
    private int stateValue9;

    /* renamed from: k */
    private float ratio;

    /* renamed from: l */
    private int stateValue10;

    /* renamed from: m */
    private boolean isEnabled2;

    /* renamed from: n */
    private int stateValue11;

    /* renamed from: o */
    private AudioEffectUser audioEffectUser;

    /* renamed from: p */
    private boolean isEnabled3;

    public EffectShareDialog(Context context, MediaItem mediaItem, AudioEffectUser audioEffectUser, boolean z) {
        super(context);
        this.stateValue6 = -1;
        this.stateValue7 = 0;
        this.text4 = "";
        this.shortArray = new short[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        this.stateValue8 = 0;
        this.stateValue9 = 0;
        this.ratio = 0.0f;
        this.stateValue10 = 0;
        this.isEnabled2 = false;
        this.stateValue11 = 0;
        this.mediaItem = mediaItem;
        this.audioEffectUser = audioEffectUser;
        this.isEnabled3 = z;
        performAction4();
        performAction3();
        bindViews4();
        setOKCancelButton(R.string.save, new OnClickListener<MediaInfoEditDialog>() { // from class: com.sds.android.ttpod.component.d.a.c.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MediaInfoEditDialog mediaInfoEditDialog) {
                EffectShareDialog.this.savePreferenceValue();
            }
        }, R.string.cancel, (OnClickListener) null);
        this.text4 = Build.MODEL;
    }

    /* renamed from: b */
    private void performAction4() {
        AudioEffectParam getAudioEffectParam = SupportFactory.getInstance(BaseApplication.getApplication()).getAudioEffectParam();
        if (getAudioEffectParam != null) {
            this.stateValue6 = EqualizerPreset.getPresetIndex(new TTEqualizer.Settings(getAudioEffectParam.getEqualizerText()).getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void savePreferenceValue() {
        Boolean bool;
        String title = this.mediaItem.getTitle();
        String artist = this.mediaItem.getArtist();
        if (this.mediaItem != null) {
            if (this.stateValue6 == -1) {
                setAutoDismiss(false);
                PopupsUtils.showPopup2("没有选择音乐类型!");
                return;
            }
            setAutoDismiss(true);
            TTPodUser getUserInfo = Preferences.getUserInfo();
            if (getUserInfo != null && this.audioEffectUser != null && this.audioEffectUser.getAllowAdd() && this.checkedShare.getVisibility() == View.VISIBLE && this.checkedShare.isChecked()) {
                bool = true;
            } else {
                bool = false;
            }
            String toEffectIdString = new AudioEffectID(getUserInfo == null ? 0L : getUserInfo.getUserId(), title, artist, this.shortArray, this.stateValue8, this.stateValue9, this.stateValue10, this.stateValue11, this.ratio, this.isEnabled2).toEffectIdString();
            AudioEffectCache audioEffectCache = new AudioEffectCache();
            audioEffectCache.setEffectId(toEffectIdString);
            audioEffectCache.setSongId(this.mediaItem.getSongID());
            audioEffectCache.setSongName(artist);
            audioEffectCache.setSingerName(title);
            audioEffectCache.setStyle(this.stateValue6);
            audioEffectCache.setOutput(this.stateValue7);
            audioEffectCache.setDevice(this.text4);
            audioEffectCache.setNickName(getContext().getString(R.string.me));
            audioEffectCache.setBass(this.stateValue8);
            audioEffectCache.setTreble(this.stateValue9);
            audioEffectCache.setVirtualizer(this.stateValue10);
            audioEffectCache.setReverb(this.stateValue11);
            audioEffectCache.setChannelBalance(this.ratio);
            audioEffectCache.setBoostLimit(this.isEnabled2);
            audioEffectCache.setEqualizerData(this.shortArray);
            audioEffectCache.setUpdateTime(System.currentTimeMillis());
            audioEffectCache.setFilePath(this.mediaItem.getLocalDataSource());
            LogUtils.debug("EffectShareDialog", "saveToLocal " + audioEffectCache);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SAVE_EFFECT, this.mediaItem, audioEffectCache, bool));
            //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_EFFECT_AJUST_SAVE_OK, SPage.PAGE_NONE, SPage.PAGE_NONE);
            //AudioEffectStatistic.m5250v();
        }
    }

    /* renamed from: e */
    private void performAction3() {
        AudioEffectParam getAudioEffectParam = SupportFactory.getInstance(BaseApplication.getApplication()).getAudioEffectParam();
        if (getAudioEffectParam != null) {
            this.shortArray = new TTEqualizer.Settings(getAudioEffectParam.getEqualizerText()).getBandLevels();
            this.ratio = getAudioEffectParam.getChannelBalance();
            this.stateValue8 = getAudioEffectParam.getBass();
            this.stateValue9 = getAudioEffectParam.getTreble();
            this.stateValue10 = getAudioEffectParam.getVirtualizer();
            this.stateValue11 = getAudioEffectParam.getReverb();
            this.isEnabled2 = getAudioEffectParam.isBoostLimit();
        }
    }

    /* renamed from: f */
    private boolean checkCondition6() {
        for (int length = this.shortArray.length - 1; length >= 0; length--) {
            if (this.shortArray[length] != 0) {
                return true;
            }
        }
        return (this.stateValue8 == 0 && this.stateValue9 == 0 && this.ratio == 0.0f && this.stateValue10 == 0 && this.stateValue11 == 0) ? false : true;
    }

    /* renamed from: g */
    private void bindViews4() {
        int i;
        int i2 = 8;
        this.checkedShare = (CheckedTextView) this.view.findViewById(R.id.checked_share);
        this.checkedShareNoajust = (TextView) this.view.findViewById(R.id.checked_share_noajust);
        if (this.audioEffectUser == null || !this.audioEffectUser.getAllowAdd()) {
            i = 8;
        } else if (checkCondition6()) {
            this.checkedShare.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.c.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EffectShareDialog.this.checkedShare.toggle();
                }
            });
            i = 8;
            i2 = 0;
        } else {
            i = 0;
        }
        this.checkedShare.setVisibility(i2);
        this.checkedShareNoajust.setVisibility(i);
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        this.view = View.inflate(context, R.layout.dialog_effect_share, null);
        setTitle(R.string.effect_share_dialog_title);
        return this.view;
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected <T> T getDialog() {
        return null;
    }
}
