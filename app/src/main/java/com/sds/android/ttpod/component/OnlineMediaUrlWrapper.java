package com.sds.android.ttpod.component;

import com.sds.android.cloudapi.ttpod.data.OnlineMediaItem;

/* renamed from: com.sds.android.ttpod.component.b */
/* loaded from: classes.dex */
public class OnlineMediaUrlWrapper {

    /* renamed from: a */
    private StateType stateType;

    /* renamed from: b */
    private OnlineMediaItem.Url url;

    /* compiled from: OnlineMediaUrlWrapper.java */
    /* renamed from: com.sds.android.ttpod.component.b$a */
    /* loaded from: classes.dex */
    public enum StateType {
        MEDIA,
        VIDEO
    }

    public OnlineMediaUrlWrapper(StateType enumC1133a, OnlineMediaItem.Url url) {
        if (enumC1133a == null || url == null) {
            throw new IllegalArgumentException("type and url should not be null");
        }
        this.stateType = enumC1133a;
        this.url = url;
    }

    /* renamed from: a */
    public StateType getStateType() {
        return this.stateType;
    }

    /* renamed from: b */
    public OnlineMediaItem.Url getUrl() {
        return this.url;
    }
}
