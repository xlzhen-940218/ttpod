package com.sds.android.ttpod.component.apshare;

import com.sds.android.sdk.lib.util.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* renamed from: com.sds.android.ttpod.component.apshare.h */
/* loaded from: classes.dex */
public class SocketClient {

    /* renamed from: a */
    private Socket socket;

    /* compiled from: SocketClient.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.h$a */
    /* loaded from: classes.dex */
    public interface ActionCallback2 {
        /* renamed from: a */
        void handleInputStream3(InputStream inputStream);
    }

    /* compiled from: SocketClient.java */
    /* renamed from: com.sds.android.ttpod.component.apshare.h$b */
    /* loaded from: classes.dex */
    public interface ActionCallback3 {
        /* renamed from: a */
        void handleOutputStream2(OutputStream outputStream);
    }

    public SocketClient(String str, int i) {
        try {
            this.socket = new Socket(str, i);
            this.socket.setSoTimeout(360000);
            this.socket.setSendBufferSize(32768);
            this.socket.setReceiveBufferSize(32768);
            LogUtils.debug("SocketClient", "connected to server: " + str);
        } catch (IOException e) {
            LogUtils.error("SocketClient", e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public boolean checkCondition() {
        if (this.socket != null) {
            return this.socket.isClosed();
        }
        return true;
    }

    /* renamed from: b */
    public void performAction() {
        try {
            if (this.socket != null && !this.socket.isClosed()) {
                this.socket.close();
                LogUtils.debug("SocketClient", "client socket is closed");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void handleInterfaceC1127b(ActionCallback3 interfaceC1127b) {
        if (this.socket != null && this.socket.isConnected() && interfaceC1127b != null) {
            try {
                interfaceC1127b.handleOutputStream2(this.socket.getOutputStream());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void handleInterfaceC1126a(ActionCallback2 interfaceC1126a) {
        if (this.socket != null && this.socket.isConnected() && interfaceC1126a != null) {
            try {
                interfaceC1126a.handleInputStream3(this.socket.getInputStream());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
