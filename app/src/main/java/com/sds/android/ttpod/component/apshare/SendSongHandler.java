package com.sds.android.ttpod.component.apshare;

import android.os.Handler;
import android.os.Looper;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import java.io.FileInputStream;
import java.io.OutputStream;

/* renamed from: com.sds.android.ttpod.component.apshare.f */
/* loaded from: classes.dex */
public class SendSongHandler implements Runnable {

    /* renamed from: a */
    private TransmittableMediaItem transmittableMediaItem;

    /* renamed from: b */
    private OutputStream outputStream;

    /* renamed from: c */
    private DataTransferListener dataTransferListener;

    /* renamed from: d */
    private Handler handler = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private boolean isEnabled = false;

    public SendSongHandler(OutputStream outputStream, DataTransferListener dataTransferListener, TransmittableMediaItem transmittableMediaItem) {
        this.transmittableMediaItem = transmittableMediaItem;
        this.outputStream = outputStream;
        this.dataTransferListener = dataTransferListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        MediaItem getMediaItem = null;
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        int i = 0;
        byte[] bArr = new byte[32768];
        try {
            fileInputStream = new FileInputStream(this.transmittableMediaItem.getMediaItem().getLocalDataSource());
        } catch (Exception e1) {
            e = e1;
            fileInputStream = null;
        } catch (Throwable th1) {
            th = th1;
            fileInputStream = null;
            if (this.dataTransferListener == null) {
            }
            if (this.dataTransferListener != null) {
            }
            try {
                fileInputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            //throw th;
        }
        try {
            try {
                if (this.dataTransferListener != null) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.1
                        @Override // java.lang.Runnable
                        public void run() {
                            SendSongHandler.this.dataTransferListener.handleTransmittableMediaItem(SendSongHandler.this.transmittableMediaItem);
                        }
                    });
                }
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0 || this.isEnabled) {
                        break;
                    }
                    this.outputStream.write(bArr, 0, read);
                    i += read;
                    if (this.dataTransferListener != null) {
                        final long j = i;
                        this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.2
                            @Override // java.lang.Runnable
                            public void run() {
                                SendSongHandler.this.dataTransferListener.refreshListData6(SendSongHandler.this.transmittableMediaItem, j);
                            }
                        });
                    }
                }
                this.outputStream.flush();
                LogUtils.info("SendSongHandler", "结束传送歌曲: " + getMediaItem.getTitle() + ", transfer ratio = " + (i / getMediaItem.getSize()));
                if (this.dataTransferListener != null && i == this.transmittableMediaItem.getMediaItem().getSize()) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.3
                        @Override // java.lang.Runnable
                        public void run() {
                            SendSongHandler.this.dataTransferListener.refreshListData5(SendSongHandler.this.transmittableMediaItem);
                        }
                    });
                } else if (this.dataTransferListener != null) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.4
                        @Override // java.lang.Runnable
                        public void run() {
                            SendSongHandler.this.dataTransferListener.refreshListData4(SendSongHandler.this.transmittableMediaItem);
                        }
                    });
                }
                try {
                    fileInputStream.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                if (this.dataTransferListener == null && i == this.transmittableMediaItem.getMediaItem().getSize()) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.3
                        @Override // java.lang.Runnable
                        public void run() {
                            SendSongHandler.this.dataTransferListener.refreshListData5(SendSongHandler.this.transmittableMediaItem);
                        }
                    });
                } else if (this.dataTransferListener != null) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.4
                        @Override // java.lang.Runnable
                        public void run() {
                            SendSongHandler.this.dataTransferListener.refreshListData4(SendSongHandler.this.transmittableMediaItem);
                        }
                    });
                }
                fileInputStream.close();
                //throw th;
            }
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            if (this.dataTransferListener != null && i == this.transmittableMediaItem.getMediaItem().getSize()) {
                this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.3
                    @Override // java.lang.Runnable
                    public void run() {
                        SendSongHandler.this.dataTransferListener.refreshListData5(SendSongHandler.this.transmittableMediaItem);
                    }
                });
            } else if (this.dataTransferListener != null) {
                this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.f.4
                    @Override // java.lang.Runnable
                    public void run() {
                        SendSongHandler.this.dataTransferListener.refreshListData4(SendSongHandler.this.transmittableMediaItem);
                    }
                });
            }
            try {
                fileInputStream.close();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public synchronized void performAction() {
        this.isEnabled = true;
    }
}
