package com.sds.android.ttpod.fragment.apshare;

import androidx.core.os.EnvironmentCompat;
import com.sds.android.ttpod.adapter.p069a.Velocity;
import com.sds.android.ttpod.media.mediastore.MediaItem;

/* renamed from: com.sds.android.ttpod.fragment.apshare.a */
/* loaded from: classes.dex */
public class TransmittableMediaItem {

    /* renamed from: a */
    private MediaItem mediaItem;

    /* renamed from: b */
    private int stateValue;

    /* renamed from: c */
    private StateType stateType;

    /* renamed from: d */
    private Velocity velocity;

    /* renamed from: e */
    private String text;

    /* renamed from: f */
    private String text2;

    /* renamed from: g */
    private String text3;

    /* renamed from: h */
    private long timeMs;

    /* renamed from: i */
    private String text4;

    /* renamed from: a */
    public MediaItem getMediaItem() {
        return this.mediaItem;
    }

    public TransmittableMediaItem(MediaItem mediaItem, int i, StateType enumC1381a) {
        this.stateType = StateType.TRANSMIT_IDLE;
        this.mediaItem = mediaItem;
        this.stateValue = i;
        this.stateType = enumC1381a;
        this.velocity = null;
        this.text = "";
        this.text2 = "";
    }

    public TransmittableMediaItem(MediaItem mediaItem) {
        this(mediaItem, 0, StateType.TRANSMIT_IDLE);
    }

    /* renamed from: b */
    public String getText4() {
        return this.text4;
    }

    /* renamed from: a */
    public void setText4(String str) {
        this.text4 = str;
    }

    /* renamed from: c */
    public String getTextValue() {
        return this.text;
    }

    /* renamed from: b */
    public void updateContent3(String str) {
        if (str == null && str.equals("")) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        this.text = str;
    }

    /* renamed from: d */
    public String getText2() {
        return this.text2;
    }

    /* renamed from: c */
    public void updateContent2(String str) {
        if (str == null && str.equals("")) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        this.text2 = str;
    }

    /* renamed from: e */
    public String getText3() {
        return this.text3;
    }

    /* renamed from: d */
    public void updateContent(String str) {
        if (str == null && str.equals("")) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        this.text3 = str;
    }

    /* renamed from: f */
    public Velocity getVelocity() {
        return this.velocity;
    }

    /* renamed from: a */
    public void setVelocity(Velocity velocity) {
        this.velocity = velocity;
    }

    /* renamed from: a */
    public void setTimeMs(long j) {
        this.timeMs = j;
    }

    /* renamed from: g */
    public int getStateValue() {
        return this.stateValue;
    }

    /* renamed from: a */
    public void setStateValue(int i) {
        this.stateValue = i;
    }

    /* renamed from: h */
    public StateType getStateType() {
        return this.stateType;
    }

    /* renamed from: a */
    public void setStateType(StateType enumC1381a) {
        this.stateType = enumC1381a;
    }

    public String toString() {
        return "title: " + this.mediaItem.getTitle() + ", sender: " + this.text + ", receiver: " + this.text2;
    }

    /* compiled from: TransmittableMediaItem.java */
    /* renamed from: com.sds.android.ttpod.fragment.apshare.a$a */
    /* loaded from: classes.dex */
    public enum StateType {
        TRANSMIT_IDLE(0),
        WAITING(1),
        TRANSMITTING(2),
        TRANSMIT_FINISHED(3),
        TRANSMIT_FAILED(4),
        TRANSMIT_CANCELLED(5);
        
        private int mValue;

        StateType(int i) {
            this.mValue = i;
        }

        public int value() {
            return this.mValue;
        }

        public StateType valueOf(int i) {
            return (i < 0 || i > 3) ? TRANSMIT_IDLE : values()[i];
        }
    }
}
