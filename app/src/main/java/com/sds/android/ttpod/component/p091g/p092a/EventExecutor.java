package com.sds.android.ttpod.component.p091g.p092a;

import com.sds.android.ttpod.framework.modules.skin.serialskin.SEvent;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SMotion;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.sds.android.ttpod.component.g.a.e */
/* loaded from: classes.dex */
public class EventExecutor {

    /* renamed from: a */
    private ArrayList<Event> eventList = new ArrayList<>();

    /* renamed from: b */
    private EventCallback eventCallback;

    /* renamed from: c */
    private int stateValue;

    /* renamed from: d */
    private int stateValue2;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EventExecutor(SEvent sEvent, EventHandler eventHandler, int i, int i2) {
        SMotion[] getMotions = sEvent.getMotions();
        this.stateValue = i;
        this.stateValue2 = i2;
        if (getMotions != null) {
            for (SMotion sMotion : getMotions) {
                this.eventList.add(new Event(sMotion, eventHandler));
            }
        }
    }

    /* renamed from: a */
    public void updateContent(int i, int i2) {
        Iterator<Event> it = this.eventList.iterator();
        while (it.hasNext()) {
            it.next().updateContent(i, i2);
        }
    }

    /* renamed from: a */
    public void handleEventCallback(EventCallback eventCallback) {
        this.eventCallback = eventCallback;
        Iterator<Event> it = this.eventList.iterator();
        while (it.hasNext()) {
            it.next().setEventCallback(eventCallback);
        }
    }
}
