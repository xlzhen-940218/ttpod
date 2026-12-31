package com.sds.android.ttpod.framework.support;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

import com.sds.android.ttpod.framework.support.download.DownloadTaskInfo;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.util.List;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.support.b */
/* loaded from: classes.dex */
public interface ISupportService extends IInterface {
    /* renamed from: a */
    List<DownloadTaskInfo> getDownloadTaskListByTypes(int[] iArr) throws RemoteException;

    /* renamed from: a */
    void stopPlay() throws RemoteException;

    /* renamed from: a */
    void seekTo(int i) throws RemoteException;

    /* renamed from: a */
    void setNetworkTraffic(long j) throws RemoteException;

    /* renamed from: a */

    /* renamed from: a */
    void addDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException;

    /* renamed from: a */
    void pauseDownloadGroup(String str) throws RemoteException;

    /* renamed from: a */
    void bindProxyServer(String str, int i, int i2, String str2, String str3, boolean z) throws RemoteException;

    /* renamed from: a */
    void applyAudioEffectItem(String str, boolean z) throws RemoteException;

    /* renamed from: a */
    void setOnlineMediaOrigin(Map map) throws RemoteException;

    /* renamed from: a */
    void setAudioEffectEnabled(boolean z) throws RemoteException;

    /* renamed from: a */
    boolean getCurrentFreq(int[] iArr, int i) throws RemoteException;

    /* renamed from: b */
    int getPlayStatusOrdinal() throws RemoteException;

    /* renamed from: b */
    DownloadTaskInfo cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException;

    /* renamed from: b */
    void startSleepMode(long j) throws RemoteException;

    /* renamed from: b */
    void resumeDownloadGroup(String str) throws RemoteException;

    /* renamed from: b */
    boolean getCurrentWave(int[] iArr, int i) throws RemoteException;

    /* renamed from: c */
    int getPlayPosition() throws RemoteException;

    /* renamed from: c */
    DownloadTaskInfo removeDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException;

    /* renamed from: d */
    float getBufferPercent() throws RemoteException;

    /* renamed from: d */
    int getDownloadTaskProgress(DownloadTaskInfo downloadTaskInfo) throws RemoteException;

    /* renamed from: e */
    int getCurrentIndex() throws RemoteException;

    /* renamed from: f */
    MediaItem getCurrentMediaItem() throws RemoteException;

    /* renamed from: g */
    void loadAudioEffect() throws RemoteException;

    /* renamed from: h */
    void reloadAudioEffect() throws RemoteException;

    /* renamed from: i */
    String getEqualizerName() throws RemoteException;

    /* renamed from: j */
    String getAudioEffectParamJson() throws RemoteException;

    /* renamed from: k */
    long getNetworkTraffic() throws RemoteException;

    /* renamed from: l */
    void stopSleepMode() throws RemoteException;

    /* compiled from: ISupportService.java */
    /* renamed from: com.sds.android.ttpod.framework.support.b$a */
    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements ISupportService {
        public Stub() {
            attachInterface(this, "com.sds.android.ttpod.framework.support.ISupportService");
        }

        /* renamed from: a */
        public static ISupportService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.sds.android.ttpod.framework.support.ISupportService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ISupportService)) {
                return (ISupportService) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    stopPlay();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    int b = getPlayStatusOrdinal();
                    parcel2.writeNoException();
                    parcel2.writeInt(b);
                    return true;
                case 3:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    int c = getPlayPosition();
                    parcel2.writeNoException();
                    parcel2.writeInt(c);
                    return true;
                case 4:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    seekTo(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    float d = getBufferPercent();
                    parcel2.writeNoException();
                    parcel2.writeFloat(d);
                    return true;
                case 6:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    int e = getCurrentIndex();
                    parcel2.writeNoException();
                    parcel2.writeInt(e);
                    return true;
                case 7:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    int readInt = parcel.readInt();
                    int[] iArr = readInt >= 0 ? new int[readInt] : null;
                    boolean a = getCurrentFreq(iArr, parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(a ? 1 : 0);
                    parcel2.writeIntArray(iArr);
                    return true;
                case 8:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    int readInt2 = parcel.readInt();
                    int[] iArr2 = readInt2 >= 0 ? new int[readInt2] : null;
                    boolean b2 = getCurrentWave(iArr2, parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(b2 ? 1 : 0);
                    parcel2.writeIntArray(iArr2);
                    return true;
                case 9:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    MediaItem f = getCurrentMediaItem();
                    parcel2.writeNoException();
                    if (f != null) {
                        parcel2.writeInt(1);
                        f.writeToParcel(parcel2, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 10:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    loadAudioEffect();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    reloadAudioEffect();
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    applyAudioEffectItem(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    String i3 = getEqualizerName();
                    parcel2.writeNoException();
                    parcel2.writeString(i3);
                    return true;
                case 14:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    String j = getAudioEffectParamJson();
                    parcel2.writeNoException();
                    parcel2.writeString(j);
                    return true;
                case 15:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    //mo2392a(parcel.readInt() != 0 ? StatisticEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    setOnlineMediaOrigin(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    setAudioEffectEnabled(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    addDownloadTask(parcel.readInt() != 0 ? DownloadTaskInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    DownloadTaskInfo b3 = cancelDownloadTask(parcel.readInt() != 0 ? DownloadTaskInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (b3 != null) {
                        parcel2.writeInt(1);
                        b3.writeToParcel(parcel2, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 20:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    DownloadTaskInfo c2 = removeDownloadTask(parcel.readInt() != 0 ? DownloadTaskInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    if (c2 != null) {
                        parcel2.writeInt(1);
                        c2.writeToParcel(parcel2, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 21:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    pauseDownloadGroup(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    resumeDownloadGroup(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    int d2 = getDownloadTaskProgress(parcel.readInt() != 0 ? DownloadTaskInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(d2);
                    return true;
                case 24:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    bindProxyServer(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    long k = getNetworkTraffic();
                    parcel2.writeNoException();
                    parcel2.writeLong(k);
                    return true;
                case 26:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    setNetworkTraffic(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    List<DownloadTaskInfo> a2 = getDownloadTaskListByTypes(parcel.createIntArray());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(a2);
                    return true;
                case 28:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    startSleepMode(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 29:
                    parcel.enforceInterface("com.sds.android.ttpod.framework.support.ISupportService");
                    stopSleepMode();
                    parcel2.writeNoException();
                    return true;
                case 1598968902:
                    parcel2.writeString("com.sds.android.ttpod.framework.support.ISupportService");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ISupportService.java */
        /* renamed from: com.sds.android.ttpod.framework.support.b$a$a */
        /* loaded from: classes.dex */
        public static class Proxy implements ISupportService {

            /* renamed from: a */
            private IBinder remoteBinder;

            Proxy(IBinder iBinder) {
                this.remoteBinder = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.remoteBinder;
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void stopPlay() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: b */
            public int getPlayStatusOrdinal() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: c */
            public int getPlayPosition() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void seekTo(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeInt(i);
                    this.remoteBinder.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: d */
            public float getBufferPercent() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readFloat();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: e */
            public int getCurrentIndex() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public boolean getCurrentFreq(int[] iArr, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    if (iArr == null) {
                        obtain.writeInt(-1);
                    } else {
                        obtain.writeInt(iArr.length);
                    }
                    obtain.writeInt(i);
                    this.remoteBinder.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    boolean z = obtain2.readInt() != 0;
                    obtain2.readIntArray(iArr);
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: b */
            public boolean getCurrentWave(int[] iArr, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    if (iArr == null) {
                        obtain.writeInt(-1);
                    } else {
                        obtain.writeInt(iArr.length);
                    }
                    obtain.writeInt(i);
                    this.remoteBinder.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    boolean z = obtain2.readInt() != 0;
                    obtain2.readIntArray(iArr);
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: f */
            public MediaItem getCurrentMediaItem() throws RemoteException {
                MediaItem mediaItem;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        mediaItem = MediaItem.CREATOR.createFromParcel(obtain2);
                    } else {
                        mediaItem = null;
                    }
                    return mediaItem;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: g */
            public void loadAudioEffect() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: h */
            public void reloadAudioEffect() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void applyAudioEffectItem(String str, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeString(str);
                    obtain.writeInt(z ? 1 : 0);
                    this.remoteBinder.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: i */
            public String getEqualizerName() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: j */
            public String getAudioEffectParamJson() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void setOnlineMediaOrigin(Map map) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeMap(map);
                    this.remoteBinder.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void setAudioEffectEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeInt(z ? 1 : 0);
                    this.remoteBinder.transact(17, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void addDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    if (downloadTaskInfo != null) {
                        obtain.writeInt(1);
                        downloadTaskInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.remoteBinder.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: b */
            public DownloadTaskInfo cancelDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
                DownloadTaskInfo downloadTaskInfo2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    if (downloadTaskInfo != null) {
                        obtain.writeInt(1);
                        downloadTaskInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.remoteBinder.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        downloadTaskInfo2 = DownloadTaskInfo.CREATOR.createFromParcel(obtain2);
                    } else {
                        downloadTaskInfo2 = null;
                    }
                    return downloadTaskInfo2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: c */
            public DownloadTaskInfo removeDownloadTask(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
                DownloadTaskInfo downloadTaskInfo2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    if (downloadTaskInfo != null) {
                        obtain.writeInt(1);
                        downloadTaskInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.remoteBinder.transact(20, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        downloadTaskInfo2 = DownloadTaskInfo.CREATOR.createFromParcel(obtain2);
                    } else {
                        downloadTaskInfo2 = null;
                    }
                    return downloadTaskInfo2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void pauseDownloadGroup(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeString(str);
                    this.remoteBinder.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: b */
            public void resumeDownloadGroup(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeString(str);
                    this.remoteBinder.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: d */
            public int getDownloadTaskProgress(DownloadTaskInfo downloadTaskInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    if (downloadTaskInfo != null) {
                        obtain.writeInt(1);
                        downloadTaskInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.remoteBinder.transact(23, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void bindProxyServer(String str, int i, int i2, String str2, String str3, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(z ? 1 : 0);
                    this.remoteBinder.transact(24, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: k */
            public long getNetworkTraffic() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(25, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public void setNetworkTraffic(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeLong(j);
                    this.remoteBinder.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: a */
            public List<DownloadTaskInfo> getDownloadTaskListByTypes(int[] iArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeIntArray(iArr);
                    this.remoteBinder.transact(27, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(DownloadTaskInfo.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: b */
            public void startSleepMode(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    obtain.writeLong(j);
                    this.remoteBinder.transact(28, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.sds.android.ttpod.framework.support.ISupportService
            /* renamed from: l */
            public void stopSleepMode() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sds.android.ttpod.framework.support.ISupportService");
                    this.remoteBinder.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
