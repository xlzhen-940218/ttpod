package com.sds.android.ttpod.framework.support;

import android.os.RemoteException;

import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.support.f */
/* loaded from: classes.dex */
public class SupportServiceStub extends ISupportService.Stub {

    /* renamed from: b */
    private static final short[] waveBuffer = new short[2048];

    /* renamed from: a */
    protected SoftReference<SupportService> softReference;

    public SupportServiceStub(SupportService supportService) {
        this.softReference = new SoftReference<>(supportService);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void stopPlay() throws RemoteException {
        this.softReference.get().stopPlay();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: b */
    public int getPlayStatusOrdinal() throws RemoteException {
        return this.softReference.get().getPlayStatusOrdinal();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: c */
    public int getPlayPosition() throws RemoteException {
        return this.softReference.get().getPlayPosition();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: d */
    public float getBufferPercent() throws RemoteException {
        return this.softReference.get().getBufferPercent();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void seekTo(int i) throws RemoteException {
        this.softReference.get().seekTo(i);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: e */
    public int getCurrentIndex() throws RemoteException {
        return this.softReference.get().getCurrentIndex();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public boolean getCurrentFreq(int[] iArr, int i) throws RemoteException {
        return this.softReference.get().getCurrentFreq(iArr, i);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: b */
    public boolean getCurrentWave(int[] iArr, int i) throws RemoteException {
        if (this.softReference.get().getCurrentWave(waveBuffer, i)) {
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = waveBuffer[i2];
            }
            return true;
        }
        return false;
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: g */
    public void loadAudioEffect() throws RemoteException {
        this.softReference.get().loadAudioEffect();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: h */
    public void reloadAudioEffect() throws RemoteException {
        this.softReference.get().reloadAudioEffect();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void setAudioEffectEnabled(boolean z) throws RemoteException {
        this.softReference.get().setAudioEffectEnabled(z);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: b */
    public void startSleepMode(long j) throws RemoteException {
        this.softReference.get().startSleepMode(j);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: l */
    public void stopSleepMode() throws RemoteException {
        this.softReference.get().stopSleepMode();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void applyAudioEffectItem(String str, boolean z) {
        this.softReference.get().applyAudioEffectItem(str, z);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: i */
    public String getEqualizerName() throws RemoteException {
        return this.softReference.get().getEqualizerName();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: j */
    public String getAudioEffectParamJson() throws RemoteException {
        return this.softReference.get().getAudioEffectParamJson();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: f */
    public MediaItem getCurrentMediaItem() {
        return this.softReference.get().getCurrentMediaItem();
    }



    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void bindProxyServer(String str, int i, int i2, String str2, String str3, boolean z) throws RemoteException {
        this.softReference.get().bindProxyServer(str, i, i2, str2, str3, z);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: k */
    public long getNetworkTraffic() throws RemoteException {
        return this.softReference.get().getNetworkTraffic();
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void setNetworkTraffic(long j) throws RemoteException {
        this.softReference.get().setNetworkTraffic(j);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void setOnlineMediaOrigin(Map map) {
        LogUtils.debug("SupportServiceStub", "setOnlineMediaOrigin origin = " + map.get("origin"));
        //OnlineMediaStatistic.m5044a(map);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void pauseDownloadGroup(String str) throws RemoteException {
        this.softReference.get().pauseDownloadGroup(str);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: b */
    public void resumeDownloadGroup(String str) throws RemoteException {
        this.softReference.get().resumeDownloadGroup(str);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public void addDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
        this.softReference.get().addDownloadTask(downloadTaskInfo);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: b */
    public DownloadTaskInfo cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
        return this.softReference.get().cancelDownloadTask(downloadTaskInfo);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: c */
    public DownloadTaskInfo removeDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
        return this.softReference.get().removeDownloadTask(downloadTaskInfo);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: d */
    public int getDownloadTaskProgress(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
        return this.softReference.get().getDownloadTaskProgress(downloadTaskInfo);
    }

    @Override // com.sds.android.ttpod.framework.support.ISupportService
    /* renamed from: a */
    public List<DownloadTaskInfo> getDownloadTaskListByTypes(int[] iArr) {
        return this.softReference.get().getDownloadTaskListByTypes(iArr);
    }
}
