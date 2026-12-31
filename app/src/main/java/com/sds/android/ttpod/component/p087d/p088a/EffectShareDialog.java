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
    private View f3890a;

    /* renamed from: b */
    private CheckedTextView f3891b;

    /* renamed from: c */
    private TextView f3892c;

    /* renamed from: d */
    private MediaItem f3893d;

    /* renamed from: e */
    private int f3894e;

    /* renamed from: f */
    private int f3895f;

    /* renamed from: g */
    private String f3896g;

    /* renamed from: h */
    private short[] f3897h;

    /* renamed from: i */
    private int f3898i;

    /* renamed from: j */
    private int f3899j;

    /* renamed from: k */
    private float f3900k;

    /* renamed from: l */
    private int f3901l;

    /* renamed from: m */
    private boolean f3902m;

    /* renamed from: n */
    private int f3903n;

    /* renamed from: o */
    private AudioEffectUser f3904o;

    /* renamed from: p */
    private boolean f3905p;

    public EffectShareDialog(Context context, MediaItem mediaItem, AudioEffectUser audioEffectUser, boolean z) {
        super(context);
        this.f3894e = -1;
        this.f3895f = 0;
        this.f3896g = "";
        this.f3897h = new short[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        this.f3898i = 0;
        this.f3899j = 0;
        this.f3900k = 0.0f;
        this.f3901l = 0;
        this.f3902m = false;
        this.f3903n = 0;
        this.f3893d = mediaItem;
        this.f3904o = audioEffectUser;
        this.f3905p = z;
        m6890b();
        m6887e();
        m6885g();
        setOKCancelButton(R.string.save, new OnClickListener<MediaInfoEditDialog>() { // from class: com.sds.android.ttpod.component.d.a.c.1
            @Override // com.sds.android.ttpod.common.p082a.BaseDialog.InterfaceC1064a
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void onClick(MediaInfoEditDialog mediaInfoEditDialog) {
                EffectShareDialog.this.m6888c();
            }
        }, R.string.cancel, (OnClickListener) null);
        this.f3896g = Build.MODEL;
    }

    /* renamed from: b */
    private void m6890b() {
        AudioEffectParam getAudioEffectParam = SupportFactory.getInstance(BaseApplication.getApplication()).getAudioEffectParam();
        if (getAudioEffectParam != null) {
            this.f3894e = EqualizerPreset.getPresetIndex(new TTEqualizer.Settings(getAudioEffectParam.getEqualizerText()).getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m6888c() {
        Boolean bool;
        String title = this.f3893d.getTitle();
        String artist = this.f3893d.getArtist();
        if (this.f3893d != null) {
            if (this.f3894e == -1) {
                setAutoDismiss(false);
                PopupsUtils.m6721a("没有选择音乐类型!");
                return;
            }
            setAutoDismiss(true);
            TTPodUser getUserInfo = Preferences.getUserInfo();
            if (getUserInfo != null && this.f3904o != null && this.f3904o.getAllowAdd() && this.f3891b.getVisibility() == View.VISIBLE && this.f3891b.isChecked()) {
                bool = true;
            } else {
                bool = false;
            }
            String toEffectIdString = new AudioEffectID(getUserInfo == null ? 0L : getUserInfo.getUserId(), title, artist, this.f3897h, this.f3898i, this.f3899j, this.f3901l, this.f3903n, this.f3900k, this.f3902m).toEffectIdString();
            AudioEffectCache audioEffectCache = new AudioEffectCache();
            audioEffectCache.setEffectId(toEffectIdString);
            audioEffectCache.setSongId(this.f3893d.getSongID());
            audioEffectCache.setSongName(artist);
            audioEffectCache.setSingerName(title);
            audioEffectCache.setStyle(this.f3894e);
            audioEffectCache.setOutput(this.f3895f);
            audioEffectCache.setDevice(this.f3896g);
            audioEffectCache.setNickName(getContext().getString(R.string.me));
            audioEffectCache.setBass(this.f3898i);
            audioEffectCache.setTreble(this.f3899j);
            audioEffectCache.setVirtualizer(this.f3901l);
            audioEffectCache.setReverb(this.f3903n);
            audioEffectCache.setChannelBalance(this.f3900k);
            audioEffectCache.setBoostLimit(this.f3902m);
            audioEffectCache.setEqualizerData(this.f3897h);
            audioEffectCache.setUpdateTime(System.currentTimeMillis());
            audioEffectCache.setFilePath(this.f3893d.getLocalDataSource());
            LogUtils.debug("EffectShareDialog", "saveToLocal " + audioEffectCache);
            CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SAVE_EFFECT, this.f3893d, audioEffectCache, bool));
            //SUserUtils.m4953a("PAGE_CLICK", SAction.ACTION_EFFECT_AJUST_SAVE_OK, SPage.PAGE_NONE, SPage.PAGE_NONE);
            //AudioEffectStatistic.m5250v();
        }
    }

    /* renamed from: e */
    private void m6887e() {
        AudioEffectParam getAudioEffectParam = SupportFactory.getInstance(BaseApplication.getApplication()).getAudioEffectParam();
        if (getAudioEffectParam != null) {
            this.f3897h = new TTEqualizer.Settings(getAudioEffectParam.getEqualizerText()).getBandLevels();
            this.f3900k = getAudioEffectParam.getChannelBalance();
            this.f3898i = getAudioEffectParam.getBass();
            this.f3899j = getAudioEffectParam.getTreble();
            this.f3901l = getAudioEffectParam.getVirtualizer();
            this.f3903n = getAudioEffectParam.getReverb();
            this.f3902m = getAudioEffectParam.isBoostLimit();
        }
    }

    /* renamed from: f */
    private boolean m6886f() {
        for (int length = this.f3897h.length - 1; length >= 0; length--) {
            if (this.f3897h[length] != 0) {
                return true;
            }
        }
        return (this.f3898i == 0 && this.f3899j == 0 && this.f3900k == 0.0f && this.f3901l == 0 && this.f3903n == 0) ? false : true;
    }

    /* renamed from: g */
    private void m6885g() {
        int i;
        int i2 = 8;
        this.f3891b = (CheckedTextView) this.f3890a.findViewById(R.id.checked_share);
        this.f3892c = (TextView) this.f3890a.findViewById(R.id.checked_share_noajust);
        if (this.f3904o == null || !this.f3904o.getAllowAdd()) {
            i = 8;
        } else if (m6886f()) {
            this.f3891b.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.component.d.a.c.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EffectShareDialog.this.f3891b.toggle();
                }
            });
            i = 8;
            i2 = 0;
        } else {
            i = 0;
        }
        this.f3891b.setVisibility(i2);
        this.f3892c.setVisibility(i);
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected View inflate(Context context) {
        this.f3890a = View.inflate(context, R.layout.dialog_effect_share, null);
        setTitle(R.string.effect_share_dialog_title);
        return this.f3890a;
    }

    @Override // com.sds.android.ttpod.common.p082a.BaseDialog
    /* renamed from: a */
    protected <T> T getDialog() {
        return null;
    }
}
