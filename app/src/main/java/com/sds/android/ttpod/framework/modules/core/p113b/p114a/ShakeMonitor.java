package com.sds.android.ttpod.framework.modules.core.p113b.p114a;

import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.support.SupportFactory;
import com.sds.android.ttpod.media.player.PlayStatus;

/* renamed from: com.sds.android.ttpod.framework.modules.core.b.a.b */
/* loaded from: classes.dex */
public class ShakeMonitor implements ShakeManager.OnShakeListener {

    /* renamed from: a */
    private ShakeManager f5924a;

    /* renamed from: a */
    public void start() {
        this.f5924a = new ShakeManager(BaseApplication.getApplication(), false, -2);
        this.f5924a.setOnShakeListener(this);
        int value = 600 - Preferences.getShakePlaySensitivity().value();
        this.f5924a.setSensitivityRange(-value, value);
    }

    /* renamed from: b */
    public void stop() {
        this.f5924a.unregister();
    }

    /* renamed from: a */
    public void setSensitivity(ShakeSensitivityType shakeSensitivityType) {
        int value = 600 - shakeSensitivityType.value();
        this.f5924a.setSensitivityRange(-value, value);
    }

    @Override // com.sds.android.ttpod.framework.modules.core.p113b.p114a.ShakeManager.OnShakeListener
    /* renamed from: a */
    public void onShakeX(int i) {
        if (SupportFactory.getInstance(BaseApplication.getApplication()).getPlayStatus() == PlayStatus.STATUS_PLAYING) {
            CommandCenter.getInstance().execute(new Command(CommandID.NEXT, new Object[0]));
        }
    }

    @Override // com.sds.android.ttpod.framework.modules.core.p113b.p114a.ShakeManager.OnShakeListener
    /* renamed from: b */
    public void onShakeY(int i) {
    }

    @Override // com.sds.android.ttpod.framework.modules.core.p113b.p114a.ShakeManager.OnShakeListener
    /* renamed from: c */
    public void onShakeZ(int i) {
    }
}
