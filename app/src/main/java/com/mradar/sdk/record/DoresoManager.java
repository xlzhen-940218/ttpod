package com.mradar.sdk.record;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Future;

/* renamed from: com.mradar.sdk.record.b */
/* loaded from: classes.dex */
public class DoresoManager {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private String text;

    /* renamed from: c */
    private MRadarSdkListener mRadarSdkListener;

    /* renamed from: d */
    private Future<?> future;

    /* renamed from: e */
    private Record record;

    /* renamed from: f */
    private OfflineRecognizer offlineRecognizer;

    /* renamed from: g */
    private OnlineRecognizer onlineRecognizer;

    /* renamed from: h */
    private long timeMs;

    /* renamed from: i */
    private int stateValue;

    public DoresoManager(Context context, String str) {
        this.context = context;
        this.text = str;
        if (!MRadarSdk.IsAdvance) {
            new GetIpAddress(this.context).execute(new Void[0]);
        }
    }

    /* renamed from: a */
    public void setmRadarSdkListener(MRadarSdkListener doresoListener) {
        this.mRadarSdkListener = doresoListener;
    }

    /* renamed from: a */
    public void handleFile(File file) {
        if (this.stateValue == 0) {
            this.stateValue = 1;
            if (this.onlineRecognizer != null) {
                this.onlineRecognizer.reqCancel();
                this.onlineRecognizer = null;
                this.future.cancel(false);
            }
            this.onlineRecognizer = new OnlineRecognizer(this.context, this.text, this.timeMs, file, this.mRadarSdkListener);
            this.future = MRadarSdkThreadPoll.getInstance().getThreadPool().submit(this.onlineRecognizer);
            if (!MRadarSdk.IsLocation) {
                new GetIpAddress(this.context).execute(new Void[0]);
            }
        }
    }

    /* renamed from: a */
    public void onRecordEnd() {
        if (this.stateValue == 1) {
            if (this.onlineRecognizer != null) {
                this.onlineRecognizer.reqStop();
            }
        } else if (this.stateValue == 2) {
            if (this.record != null) {
                this.record.reqStop();
            }
        } else if (this.stateValue == 3 && this.offlineRecognizer != null) {
            this.offlineRecognizer.reqStop();
        }
        this.stateValue = 0;
    }

    /* renamed from: b */
    public void performAction() {
        if (this.stateValue == 1) {
            if (this.onlineRecognizer != null) {
                this.onlineRecognizer.reqCancel();
            }
        } else if (this.stateValue == 2) {
            if (this.record != null) {
                this.record.reqCancel();
            }
        } else if (this.stateValue == 3 && this.offlineRecognizer != null) {
            this.offlineRecognizer.reqCancel();
        }
        this.stateValue = 0;
    }
}