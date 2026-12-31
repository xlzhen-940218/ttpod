package com.sds.android.ttpod.component.apshare;

import com.sds.android.sdk.lib.util.LogUtils;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/* renamed from: com.sds.android.ttpod.component.apshare.i */
/* loaded from: classes.dex */
public class SocketServer {

    /* renamed from: a */
    private ServerSocket serverSocket;

    /* renamed from: b */
    private ActionCallback2 actionCallback2;

    /* renamed from: c */
    private CustomThread customThread;

    /* compiled from: SocketServer.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.i$b */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleSocket2(Socket socket);
    }

    public SocketServer(ActionCallback2 interfaceC1130b, int i) {
        this.actionCallback2 = interfaceC1130b;
        try {
            this.serverSocket = new ServerSocket(i, 100);
            this.serverSocket.setSoTimeout(360000);
            LogUtils.debug("SocketServer", "start server at port: " + i);
        } catch (IOException e) {
            LogUtils.error("SocketServer", e.getMessage(), e);
            if (this.serverSocket != null && !this.serverSocket.isClosed()) {
                try {
                    this.serverSocket.close();
                } catch (Exception e2) {
                    LogUtils.error("SocketServer", e2.getMessage(), e);
                }
            }
        }
        this.customThread = new CustomThread();
        this.customThread.setDaemon(true);
        this.customThread.setPriority(10);
        this.customThread.start();
    }

    /* renamed from: a */
    public void performAction2() {
        try {
            this.customThread.performAction();
            if (this.serverSocket != null) {
                this.serverSocket.close();
                LogUtils.debug("SocketServer", "server socket is closed");
            }
        } catch (IOException e) {
            LogUtils.error("SocketServer", e.getMessage(), e);
        }
    }

    /* compiled from: SocketServer.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.i$a */
    /* loaded from: classes.dex */
    private class CustomThread extends Thread {

        /* renamed from: b */
        private boolean isEnabled;

        private CustomThread() {
            this.isEnabled = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName(getClass().getSimpleName());
            while (!this.isEnabled) {
                Socket socket = null;
                try {
                    if (SocketServer.this.serverSocket != null && !SocketServer.this.serverSocket.isClosed()) {
                        LogUtils.info("SocketServer", "wait another client to connect...");
                        socket = SocketServer.this.serverSocket.accept();
                        LogUtils.info("SocketServer", "accept a new connection, addr:" + socket.getInetAddress());
                    }
                    if (socket != null && SocketServer.this.actionCallback2 != null) {
                        socket.setKeepAlive(true);
                        SocketServer.this.actionCallback2.handleSocket2(socket);
                    }
                } catch (IOException e) {
                    LogUtils.error("SocketServer", e.getMessage(), e);
                }
            }
            LogUtils.debug("SocketServer", getClass().getSimpleName() + " is shutdown");
        }

        /* renamed from: a */
        public void performAction() {
            this.isEnabled = true;
            super.interrupt();
        }
    }
}
