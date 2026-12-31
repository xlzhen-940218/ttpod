package com.sds.android.ttpod.framework.modules.skin.serialskin;

import com.sds.android.ttpod.framework.modules.search.p127a.KXmlParser;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.b.m */
/* loaded from: classes.dex */
public final class SEvent extends SBase implements Container<SMotion> {

    /* renamed from: c */
    String[] stringArray;

    /* renamed from: d */
    SMotion[] sMotionArray;

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.SBase
    /* renamed from: a */
    public /* bridge */ /* synthetic */ String getId() {
        return super.getId();
    }

    public SEvent(KXmlParser kXmlParser) throws Exception {
        super(kXmlParser);
        if (this.id != null) {
            this.stringArray = this.id.split("\\|");
        }
    }

    /* renamed from: b */
    public String[] getTriggers() {
        return this.stringArray;
    }

    /* renamed from: c */
    public SMotion[] getMotions() {
        return this.sMotionArray;
    }

    @Override // com.sds.android.ttpod.framework.modules.skin.p129b.Container
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void setSkinViews(SMotion[] sMotionArr) {
        this.sMotionArray = sMotionArr;
    }
}
