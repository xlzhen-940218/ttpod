package com.sds.android.ttpod.framework.modules.skin.serialskin;

import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.b.s */
/* loaded from: classes.dex */
public class SPanel extends SBase implements Container<SComponent>, HasEvent {

    /* renamed from: c */
    private SComponent[] sComponentArray2;

    /* renamed from: d */
    private SEvent[] sEventArray;

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SBase
    /* renamed from: a */
    public /* bridge */ /* synthetic */ String getId() {
        return super.getId();
    }

    public SPanel(KXmlParser kXmlParser) {
        super(kXmlParser);
    }

    /* renamed from: b */
    public SComponent[] getComponents() {
        return this.sComponentArray2;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.Container
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void setSkinViews(SComponent[] sComponentArr) {
        this.sComponentArray2 = sComponentArr;
    }

    /* renamed from: c */
    public SEvent[] getEvents() {
        return this.sEventArray;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.HasEvent
    /* renamed from: a */
    public void setSEvents(SEvent[] sEventArr) {
        this.sEventArray = sEventArr;
    }
}
