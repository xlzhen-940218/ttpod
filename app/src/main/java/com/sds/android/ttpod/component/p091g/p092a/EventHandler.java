package com.sds.android.ttpod.component.p091g.p092a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SEvent;

/* renamed from: com.sds.android.ttpod.component.g.a.f */
/* loaded from: classes.dex */
public final class EventHandler extends Handler {
    public EventHandler(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Event c1218c = (Event) message.obj;
        if (c1218c != null) {
            c1218c.setStateValue(3);
            c1218c.updateContent(c1218c.getStateValue7(), c1218c.getStateValue8());
        }
    }

    /* renamed from: a */
    public EventExecutor getEventExecutor(SEvent sEvent) {
        return new EventExecutor(sEvent, this, 0, 0);
    }
}
