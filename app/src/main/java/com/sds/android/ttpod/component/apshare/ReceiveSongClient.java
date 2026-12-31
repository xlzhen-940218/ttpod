package com.sds.android.ttpod.component.apshare;

import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.fragment.apshare.ApShareReceiveFragment;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.p106a.MediaItemUtils;
import com.sds.android.ttpod.media.mediastore.MediaItem;
import com.sds.android.ttpod.media.mediastore.MediaStorage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* renamed from: com.sds.android.ttpod.component.apshare.e */
/* loaded from: classes.dex */
public class ReceiveSongClient {

    /* renamed from: b */
    private DataTransferListener dataTransferListener;

    /* renamed from: c */
    private Handler handler;

    /* renamed from: d */
    private String text;

    /* renamed from: f */
    private SocketClient socketClient;

    /* renamed from: a */
    private String filePath = TTPodConfig.getSongPath();

    /* renamed from: e */
    private ExecutorService executorService = Executors.newFixedThreadPool(1);

    /* renamed from: g */
    private boolean isEnabled = false;

    /* compiled from: ReceiveSongClient.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.e$a */
    /* loaded from: classes.dex */
    public interface ActionCallback {
        /* renamed from: a */
        void performAction14();
    }

    public ReceiveSongClient(String str, Handler handler, DataTransferListener dataTransferListener) {
        this.text = str;
        this.dataTransferListener = dataTransferListener;
        this.handler = handler;
        if (TextUtils.isEmpty(this.filePath)) {
            throw new IllegalArgumentException("storeDir must be valid");
        }
        File file = new File(this.filePath);
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new IllegalArgumentException("storeDir must be valid");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleInputStream2(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            int parseInt = Integer.parseInt(bufferedReader.readLine());
            LogUtils.info("ReceiveSongClient", "count = " + parseInt);
            Message obtainMessage = this.handler.obtainMessage();
            obtainMessage.what = ApShareReceiveFragment.WHAT_GET_SHARED_LIST_COMPLETE;
            obtainMessage.obj = Integer.valueOf(parseInt);
            this.handler.sendMessage(obtainMessage);
            for (int i = 0; i < parseInt; i++) {
                final TransmittableMediaItem getTransmittableMediaItem2 = ApShareUtils.getTransmittableMediaItem2(bufferedReader);
                if (getTransmittableMediaItem2 != null) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ReceiveSongClient.this.dataTransferListener != null) {
                                ReceiveSongClient.this.dataTransferListener.handleTransmittableMediaItem(getTransmittableMediaItem2);
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            LogUtils.error("ReceiveSongClient", e.getMessage(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleInputStream(InputStream inputStream, TransmittableMediaItem transmittableMediaItem) {
        long j;
        FileOutputStream fileOutputStream;
        int read;
        byte[] bArr = new byte[32768];
        FileOutputStream fileOutputStream2 = null;
         long j2 = 0;
        Throwable th;
        Exception e;
        File file = null;
        MediaItem getMediaItem = ApShareUtils.getMediaItem(transmittableMediaItem.getMediaItem());
        final TransmittableMediaItem transmittableMediaItem2 = new TransmittableMediaItem(getMediaItem);
        try {
            String str = ApShareUtils.buildText2(getMediaItem.getTitle().trim(), "") + "." + ApShareUtils.buildText(getMediaItem.getLocalDataSource());
            String str2 = this.filePath.endsWith(File.separator) ? this.filePath + str : this.filePath + File.separatorChar + str;
            getMediaItem.setLocalDataSource(str2);
            File file2 = new File(str2);
            try {
                handleFile(file2);
                FileOutputStream fileOutputStream3 = new FileOutputStream(str2);
                do {
                    try {
                        read = inputStream.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        fileOutputStream3.write(bArr, 0, read);
                        j2 += read;
                        if (this.dataTransferListener != null) {
                            long finalJ = j2;
                            this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ReceiveSongClient.this.dataTransferListener.refreshListData6(transmittableMediaItem2, finalJ);
                                }
                            });
                        }
                        if (j2 >= getMediaItem.getSize()) {
                            break;
                        }
                    } catch (Exception e1) {
                        e = e1;
                        j = j2;
                        fileOutputStream = fileOutputStream3;
                        file = file2;
                        try {
                            LogUtils.error("ReceiveSongClient", e.getMessage(), e);
                            if (this.dataTransferListener != null && j == getMediaItem.getSize()) {
                                this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ReceiveSongClient.this.dataTransferListener.refreshListData5(transmittableMediaItem2);
                                    }
                                });
                                MediaItem fromLocalFile = MediaItemUtils.fromLocalFile(getMediaItem.getLocalDataSource());
                                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_RECENTLY_ADD, fromLocalFile));
                                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_ALL_LOCAL, fromLocalFile));
                            } else if (this.dataTransferListener != null) {
                                LogUtils.info("ReceiveSongClient", "[apshare]-transfer canceled");
                                if (this.dataTransferListener != null) {
                                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ReceiveSongClient.this.dataTransferListener.refreshListData3(transmittableMediaItem2);
                                        }
                                    });
                                }
                                handleFile(file);
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                    return;
                                } catch (Exception e2) {
                                    LogUtils.error("ReceiveSongClient", e2.getMessage(), e2);
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th1) {
                            th = th1;
                            fileOutputStream2 = fileOutputStream;
                            j2 = j;
                            if (this.dataTransferListener == null && j2 == getMediaItem.getSize()) {
                                this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ReceiveSongClient.this.dataTransferListener.refreshListData5(transmittableMediaItem2);
                                    }
                                });
                                MediaItem m4712a2 = MediaItemUtils.fromLocalFile(getMediaItem.getLocalDataSource());
                                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_RECENTLY_ADD, m4712a2));
                                CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_ALL_LOCAL, m4712a2));
                            } else if (this.dataTransferListener != null) {
                                LogUtils.info("ReceiveSongClient", "[apshare]-transfer canceled");
                                if (this.dataTransferListener != null) {
                                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ReceiveSongClient.this.dataTransferListener.refreshListData3(transmittableMediaItem2);
                                        }
                                    });
                                }
                                handleFile(file);
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (Exception e3) {
                                    LogUtils.error("ReceiveSongClient", e3.getMessage(), e3);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream2 = fileOutputStream3;
                        file = file2;
                        if (this.dataTransferListener == null) {
                        }
                        if (this.dataTransferListener != null) {
                        }
                        if (fileOutputStream2 != null) {
                        }
                        throw th;
                    }
                } while (read > 0);
                fileOutputStream3.flush();
                LogUtils.info("ReceiveSongClient", "=== 下载完成..." + getMediaItem.getTitle() + ", transfer size = " + j2 + " === ");
                if (this.dataTransferListener != null && j2 == getMediaItem.getSize()) {
                    this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ReceiveSongClient.this.dataTransferListener.refreshListData5(transmittableMediaItem2);
                        }
                    });
                    MediaItem m4712a3 = MediaItemUtils.fromLocalFile(getMediaItem.getLocalDataSource());
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_RECENTLY_ADD, m4712a3));
                    CommandCenter.getInstance().postInvokeResult(new Command(CommandID.ADD_MEDIA_ITEM, MediaStorage.GROUP_ID_ALL_LOCAL, m4712a3));
                } else if (this.dataTransferListener != null) {
                    LogUtils.info("ReceiveSongClient", "[apshare]-transfer canceled");
                    if (this.dataTransferListener != null) {
                        this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.4
                            @Override // java.lang.Runnable
                            public void run() {
                                ReceiveSongClient.this.dataTransferListener.refreshListData3(transmittableMediaItem2);
                            }
                        });
                    }
                    handleFile(file2);
                }
                if (fileOutputStream3 != null) {
                    try {
                        fileOutputStream3.close();
                    } catch (Exception e4) {
                        LogUtils.error("ReceiveSongClient", e4.getMessage(), e4);
                    }
                }
            } catch (Exception e5) {
                e = e5;
                file = file2;
                j = 0;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                file = file2;
            }
        } catch (Exception e6) {
            e = e6;
            j = 0;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    private void handleFile(File file) {
        if (file != null && file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReceiveSongClient.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.e$5 */
    /* loaded from: classes.dex */
    public class ItemHolder implements Callable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ String text2;

        /* renamed from: b */
        final /* synthetic */ ClientModel clientModel;

        /* renamed from: c */
        final /* synthetic */ ActionCallback actionCallback;

        ItemHolder(String str, ClientModel clientModel, ActionCallback interfaceC1118a) {
            this.text2 = str;
            this.clientModel = clientModel;
            this.actionCallback = interfaceC1118a;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() throws Exception {
            ReceiveSongClient.this.performAction2();
            ReceiveSongClient.this.socketClient.handleInterfaceC1127b(new SocketClient.ActionCallback3() { // from class: com.sds.android.ttpod.component.apshare.e.5.1
                @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1127b
                /* renamed from: a */
                public void handleOutputStream2(OutputStream outputStream) {
                    PrintWriter printWriter = new PrintWriter(outputStream);
                    printWriter.print(ItemHolder.this.text2 + "\r\n");
                    printWriter.print(JSONUtils.toJson(ItemHolder.this.clientModel) + "\r\n");
                    printWriter.flush();
                    if (ItemHolder.this.actionCallback != null) {
                        ReceiveSongClient.this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.5.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ItemHolder.this.actionCallback.performAction14();
                            }
                        });
                    }
                }
            });
            ReceiveSongClient.this.socketClient.handleInterfaceC1126a(new SocketClient.ActionCallback2() { // from class: com.sds.android.ttpod.component.apshare.e.5.2
                @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1126a
                /* renamed from: a */
                public void handleInputStream3(InputStream inputStream) {
                    try {
                        String readLine = new BufferedReader(new InputStreamReader(inputStream)).readLine();
                        LogUtils.info("ReceiveSongClient", "msg: " + readLine);
                        if (readLine.equals("black_list")) {
                            ReceiveSongClient.this.performAction();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            ReceiveSongClient.this.socketClient.performAction();
            return Boolean.valueOf(ReceiveSongClient.this.isEnabled);
        }
    }

    /* renamed from: a */
    public Future<Boolean> getFuture(String str, ClientModel clientModel, ActionCallback interfaceC1118a) {
        return this.executorService.submit(new ItemHolder(str, clientModel, interfaceC1118a));
    }

    /* renamed from: a */
    public void performAction4() {
        LogUtils.info("ReceiveSongClient", "is in black list " + this.isEnabled);
        if (!this.isEnabled) {
            this.executorService.execute(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.6
                @Override // java.lang.Runnable
                public void run() {
                    ReceiveSongClient.this.performAction2();
                    ReceiveSongClient.this.socketClient.handleInterfaceC1127b(new SocketClient.ActionCallback3() { // from class: com.sds.android.ttpod.component.apshare.e.6.1
                        @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1127b
                        /* renamed from: a */
                        public void handleOutputStream2(OutputStream outputStream) {
                            ReceiveSongClient.this.handleOutputStream(outputStream, "get_share_song_list");
                        }
                    });
                    ReceiveSongClient.this.socketClient.handleInterfaceC1126a(new SocketClient.ActionCallback2() { // from class: com.sds.android.ttpod.component.apshare.e.6.2
                        @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1126a
                        /* renamed from: a */
                        public void handleInputStream3(InputStream inputStream) {
                            ReceiveSongClient.this.handleInputStream2(inputStream);
                        }
                    });
                    ReceiveSongClient.this.socketClient.performAction();
                }
            });
        }
    }

    /* renamed from: a */
    public void handleTransmittableMediaItem(final TransmittableMediaItem transmittableMediaItem) {
        if (!this.isEnabled) {
            this.executorService.execute(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.7
                @Override // java.lang.Runnable
                public void run() {
                    ReceiveSongClient.this.performAction2();
                    ReceiveSongClient.this.socketClient.handleInterfaceC1127b(new SocketClient.ActionCallback3() { // from class: com.sds.android.ttpod.component.apshare.e.7.1
                        @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1127b
                        /* renamed from: a */
                        public void handleOutputStream2(OutputStream outputStream) {
                            ReceiveSongClient.this.handleOutputStream(outputStream, "download_song");
                            ApShareUtils.handleOutputStream(outputStream, transmittableMediaItem);
                        }
                    });
                    ReceiveSongClient.this.socketClient.handleInterfaceC1126a(new SocketClient.ActionCallback2() { // from class: com.sds.android.ttpod.component.apshare.e.7.2
                        @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1126a
                        /* renamed from: a */
                        public void handleInputStream3(InputStream inputStream) {
                            ReceiveSongClient.this.handleInputStream(inputStream, transmittableMediaItem);
                        }
                    });
                    if (ReceiveSongClient.this.socketClient != null && !ReceiveSongClient.this.socketClient.checkCondition()) {
                        ReceiveSongClient.this.socketClient.handleInterfaceC1127b(new SocketClient.ActionCallback3() { // from class: com.sds.android.ttpod.component.apshare.e.7.3
                            @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1127b
                            /* renamed from: a */
                            public void handleOutputStream2(OutputStream outputStream) {
                                ReceiveSongClient.this.handleOutputStream(outputStream, "over");
                            }
                        });
                        ReceiveSongClient.this.socketClient.performAction();
                    }
                }
            });
        }
    }

    /* renamed from: b */
    public void performAction3() {
        if (!this.isEnabled) {
            new Thread(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.e.8
                @Override // java.lang.Runnable
                public void run() {
                    if (ReceiveSongClient.this.socketClient != null && !ReceiveSongClient.this.socketClient.checkCondition()) {
                        ReceiveSongClient.this.socketClient.handleInterfaceC1127b(new SocketClient.ActionCallback3() { // from class: com.sds.android.ttpod.component.apshare.e.8.1
                            @Override // com.sds.android.ttpod.component.apshare.SocketClient.InterfaceC1127b
                            /* renamed from: a */
                            public void handleOutputStream2(OutputStream outputStream) {
                                ReceiveSongClient.this.handleOutputStream(outputStream, "download_cancel");
                            }
                        });
                        ReceiveSongClient.this.socketClient.performAction();
                        ReceiveSongClient.this.socketClient = null;
                        LogUtils.info("ReceiveSongClient", "client socket closed");
                    }
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void handleOutputStream(OutputStream outputStream, String str) {
        PrintWriter printWriter = new PrintWriter(outputStream);
        printWriter.print(str + "\r\n");
        printWriter.flush();
        LogUtils.info("ReceiveSongClient", "client send message: " + str + ", tid = " + Process.myTid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void performAction2() {
        if (this.socketClient == null || this.socketClient.checkCondition()) {
            this.socketClient = new SocketClient(this.text, 5001);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void performAction() {
        this.isEnabled = true;
    }
}
