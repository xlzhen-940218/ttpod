package com.sds.android.ttpod.component.apshare;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.sds.android.sdk.lib.util.JSONUtils;
import com.sds.android.sdk.lib.util.LogUtils;
import com.sds.android.ttpod.fragment.apshare.TransmittableMediaItem;
import com.sds.android.ttpod.media.mediastore.MediaItem;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.sds.android.ttpod.component.apshare.g */
/* loaded from: classes.dex */
public class ShareSongServer implements SocketServer.ActionCallback2 {

    /* renamed from: c */
    private DataTransferListener dataTransferListener;

    /* renamed from: d */
    private ClientConnectListener clientConnectListener;

    /* renamed from: e */
    private List<MediaItem> mediaItemList;

    /* renamed from: f */
    private SocketServer socketServer;

    /* renamed from: h */
    private List<String> stringList;

    /* renamed from: a */
    private ExecutorService executorService = Executors.newFixedThreadPool(3);

    /* renamed from: b */
    private ExecutorService executorService2 = Executors.newFixedThreadPool(3);

    /* renamed from: g */
    private Handler handler = new Handler(Looper.getMainLooper());

    public ShareSongServer(List<MediaItem> list, DataTransferListener dataTransferListener, ClientConnectListener clientConnectListener, int i) {
        this.mediaItemList = list;
        this.dataTransferListener = dataTransferListener;
        this.clientConnectListener = clientConnectListener;
        this.socketServer = new SocketServer(this, i);
    }

    @Override // com.sds.android.ttpod.component.apshare.SocketServer.InterfaceC1130b
    /* renamed from: a */
    public void handleSocket2(final Socket socket) {
        this.executorService.execute(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.g.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        ShareSongServer.this.handleSocket(socket);
                        try {
                            if (socket != null && socket.isClosed()) {
                                socket.close();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (Throwable th) {
                        try {
                            if (socket != null && socket.isClosed()) {
                                socket.close();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    LogUtils.error("ShareSongServer", e3.getMessage(), e3);
                    try {
                        if (socket != null && socket.isClosed()) {
                            socket.close();
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleSocket(Socket socket) throws Exception {
         SendSongHandler sendSongHandler;
        Exception e;
        String readLine;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String readLine2 = bufferedReader.readLine();
        LogUtils.info("ShareSongServer", "server receive message: " + readLine2 + ", tid = " + Process.myTid());
        if (readLine2.equals("get_share_song_list")) {
            handleOutputStream2(socket.getOutputStream());
        } else if (readLine2.equals("download_song")) {
            try {
                sendSongHandler = new SendSongHandler(socket.getOutputStream(), this.dataTransferListener, ApShareUtils.getTransmittableMediaItem2(bufferedReader));
            } catch (Exception e2) {
                sendSongHandler = null;
                e = e2;
            }
            try {
                SendSongHandler finalSendSongHandler = sendSongHandler;
                this.executorService2.submit(new Callable<Boolean>() { // from class: com.sds.android.ttpod.component.apshare.g.2
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a */
                    public Boolean call() throws Exception {
                        finalSendSongHandler.run();
                        return true;
                    }
                });
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                readLine = bufferedReader.readLine();
                LogUtils.info("ShareSongServer", "msg: " + readLine);
                if (!readLine.equals("download_cancel")) {
                }
            }
            readLine = bufferedReader.readLine();
            LogUtils.info("ShareSongServer", "msg: " + readLine);
            if (!readLine.equals("download_cancel")) {
                sendSongHandler.performAction();
            }
        } else if (readLine2.equals("who_am_i") || readLine2.equals("disconnect")) {
            if (this.stringList != null && this.stringList.contains(socket.getInetAddress().toString().replace("/", ""))) {
                handleOutputStream(socket.getOutputStream(), "black_list");
                return;
            }
            handleBufferedReader(bufferedReader, readLine2);
            handleOutputStream(socket.getOutputStream(), "end");
        }
    }

    /* renamed from: a */
    private void handleOutputStream2(OutputStream outputStream) {
        try {
            if (this.mediaItemList != null) {
                PrintWriter printWriter = new PrintWriter(outputStream);
                printWriter.print(this.mediaItemList.size() + "\r\n");
                printWriter.flush();
                for (MediaItem mediaItem : this.mediaItemList) {
                    ApShareUtils.handleOutputStream(outputStream, new TransmittableMediaItem(mediaItem));
                }
            }
        } catch (Exception e) {
            LogUtils.error("ShareSongServer", e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private void handleBufferedReader(BufferedReader bufferedReader, final String str) {
        try {
            final ClientModel clientModel = (ClientModel) JSONUtils.fromJson(bufferedReader.readLine(), ClientModel.class);
            if (clientModel != null && this.clientConnectListener != null && this.handler != null) {
                this.handler.post(new Runnable() { // from class: com.sds.android.ttpod.component.apshare.g.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (str.equals("who_am_i")) {
                            ShareSongServer.this.clientConnectListener.onConnected(clientModel);
                        } else if (str.equals("disconnect")) {
                            ShareSongServer.this.clientConnectListener.onDisconnected(clientModel);
                        }
                    }
                });
            }
        } catch (Exception e) {
            LogUtils.error("ShareSongServer", e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private void handleOutputStream(OutputStream outputStream, String str) {
        PrintWriter printWriter = new PrintWriter(outputStream);
        printWriter.print(str + "\r\n");
        printWriter.flush();
    }

    /* renamed from: a */
    public void performAction3() {
        this.socketServer.performAction2();
    }

    /* renamed from: a */
    public void setStringList(List<String> list) {
        this.stringList = list;
    }
}
