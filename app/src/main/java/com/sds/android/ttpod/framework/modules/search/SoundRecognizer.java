package com.sds.android.ttpod.framework.modules.search;

import android.content.Context;
import android.os.Handler;
import android.os.Message;

import com.mradar.sdk.record.DoresoManager;
import com.mradar.sdk.record.MRadarSdkListener;
import com.voicedragon.musicclient.record.DoresoMusicTrack;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;

import java.io.File;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.sds.android.ttpod.framework.modules.search.b */
/* loaded from: classes.dex */
public class SoundRecognizer implements MRadarSdkListener {

    /* renamed from: a */
    private static final String TAG = SoundRecognizer.class.getSimpleName();

    /* renamed from: h */
    private static SoundRecognizer soundRecognizer;

    /* renamed from: b */
    private double amount;

    /* renamed from: c */
    private DoresoManager doresoManager;

    /* renamed from: d */
    private boolean isEnabled;

    /* renamed from: f */
    private boolean isEnabled2;

    /* renamed from: g */
    private long timeMs;

    /* renamed from: e */
    private boolean isEnabled3 = true;

    /* renamed from: i */
    private Handler handler = new Handler() { // from class: com.sds.android.ttpod.framework.modules.search.b.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            List list;
            switch (message.what) {
                case 1:
                    LogUtils.debug(SoundRecognizer.TAG, "MSG_FAILED: " + message.obj);
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SEARCH_RECOGNIZE_ERROR, (RecognizerStatus) message.obj), ModuleID.SEARCH);
                    return;
                case 2:
                    DoresoMusicTrack[] doresoMusicTrackArr = (DoresoMusicTrack[]) message.obj;
                    LogUtils.debug(SoundRecognizer.TAG, "MSG_RESULT_OK: " + (doresoMusicTrackArr == null ? "null" : "length" + doresoMusicTrackArr.length));
                    if (doresoMusicTrackArr == null || doresoMusicTrackArr.length <= 0) {
                        list = null;
                    } else {
                        list = Arrays.asList(doresoMusicTrackArr);
                    }
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.SEARCH_RECOGNIZE_SUCCESS, list), ModuleID.SEARCH);
                    return;
                default:
                    return;
            }
        }
    };

    /* compiled from: SoundRecognizer.java */
    /* renamed from: com.sds.android.ttpod.framework.modules.search.b$a */
    /* loaded from: classes.dex */
    public enum RecognizerStatus {
        NOT_CONNECT,
        NO_RESULT,
        TIME_OUT
    }

    /* renamed from: b */
    public static SoundRecognizer getInstance() {
        synchronized (SoundRecognizer.class) {
            if (soundRecognizer == null) {
                soundRecognizer = new SoundRecognizer(BaseApplication.getApplication());
            }
        }
        return soundRecognizer;
    }

    public SoundRecognizer(Context context) {
        this.doresoManager = new DoresoManager(context, "0D5C1E6FF3701743C34A02BE7CF3A96E");
        this.doresoManager.setmRadarSdkListener(this);
    }

    /* renamed from: c */
    public synchronized void startRecognize() {
        if (!this.isEnabled) {
            LogUtils.debug(TAG, "recognize start");
            this.timeMs = System.currentTimeMillis();
            this.doresoManager.handleFile((File) null);
            this.isEnabled = true;
            this.isEnabled3 = true;
            this.isEnabled2 = false;
        }
    }

    /* renamed from: d */
    public synchronized void stopRecognize() {
        if (this.isEnabled) {
            LogUtils.debug(TAG, "stop()");
            this.doresoManager.onRecordEnd();
        }
    }

    /* renamed from: e */
    public synchronized void cancelRecognize() {
        if (!this.isEnabled2) {
            LogUtils.debug(TAG, "cancel()");
            this.doresoManager.performAction();
            this.isEnabled = false;
            this.isEnabled3 = false;
            this.isEnabled2 = true;
            soundRecognizer = null;
        }
    }

    /* renamed from: f */
    public double getCurrentVolume() {
        return this.amount;
    }

    @Override // com.mradar.sdk.record.DoresoListener
    /* renamed from: a */
    public void onVolumeChanged(double d) {
        this.amount = d;
    }

    @Override // com.mradar.sdk.record.DoresoListener
    /* renamed from: a */
    public void onError(int i, String str) {
        LogUtils.debug(TAG, "onError errorcode=" + i + ":" + str);
        LogUtils.debug(TAG, "recognize onError cost time: " + (System.currentTimeMillis() - this.timeMs) + "ms");
        if (!this.isEnabled2) {
            LogUtils.debug(TAG, "cancel");
            this.doresoManager.performAction();
            this.isEnabled2 = true;
            this.isEnabled = false;
        }
        if (this.isEnabled3) {
            RecognizerStatus enumC1975a = RecognizerStatus.NO_RESULT;
            if (i == 4001 || i == 4002) {
                enumC1975a = RecognizerStatus.NOT_CONNECT;
            }
            this.handler.sendMessage(this.handler.obtainMessage(1, enumC1975a));
        }
    }

    @Override // com.mradar.sdk.record.DoresoListener
    /* renamed from: a */
    public void onRecordEnd() {
        LogUtils.debug(TAG, "onRecordEnd");
        this.doresoManager.onRecordEnd();
        this.isEnabled = false;
    }

    @Override // com.mradar.sdk.record.DoresoListener
    /* renamed from: a */
    public void onFinish(DoresoMusicTrack[] doresoMusicTrackArr,String str) {
        LogUtils.debug(TAG, "onFinish");
        LogUtils.debug(TAG, "recognize onFinish cost time: " + (System.currentTimeMillis() - this.timeMs) + "ms");
        this.doresoManager.onRecordEnd();
        this.isEnabled = false;
        if (this.isEnabled3) {
            this.handler.sendMessage(this.handler.obtainMessage(2, doresoMusicTrackArr));
        }
    }
}
