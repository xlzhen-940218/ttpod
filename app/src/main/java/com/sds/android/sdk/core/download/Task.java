package com.sds.android.sdk.core.download;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.LogUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;

import org.apache.http.client.methods.HttpGet;

public final class Task implements Runnable {

    private int threadCount;

    private Handler handler;

    private TaskInfo taskInfo;

    private TaskCallback taskCallback;

    private byte[] tmpData;

    private HttpGet httpGet;

    private InputStream inputStream;

    private FileOutputStream fileOutputStream;

    public static abstract class TaskCallback {
        public void connecting(TaskInfo taskInfo) {
        }

        public void start(TaskInfo taskInfo) {
        }

        public void downloaded(TaskInfo taskInfo) {
        }

        public void error(TaskInfo taskInfo, ErrorCodeType errorCodeType) {
        }

        public void retryError(TaskInfo taskInfo, ErrorCodeType errorCodeType) {
        }
    }

    public Task(TaskInfo taskInfo) {
        this.threadCount = 5;
        this.handler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message message) {
                synchronized (this) {
                    if (Task.this.taskInfo != null) {
                        switch (message.what) {
                            case 0:
                                Task.this.taskInfo.setState(1);
                                Task.this.taskCallback.connecting(Task.this.taskInfo);
                                break;
                            case 1:
                                Task.this.taskInfo.setFileLength(Integer.valueOf(message.arg1));
                                Task.this.taskInfo.setState(2);
                                Task.this.taskCallback.start(Task.this.taskInfo);
                                break;
                            case 2:
                                FileUtils.renameFile(Task.this.taskInfo.buildTmpPath(), Task.this.taskInfo.getSavePath());
                                Task.this.taskInfo.setDownloadSpend(0);
                                Task.this.taskInfo.setState(4);
                                Task.this.taskCallback.downloaded(Task.this.taskInfo);
                                break;
                            case 3:
                                Task.this.taskInfo.setDownloadSpend(0);
                                Task.this.taskInfo.setState(5);
                                Task.this.taskCallback.error(Task.this.taskInfo, (ErrorCodeType) message.obj);
                                break;
                            case 4:
                                Task.this.taskCallback.retryError(Task.this.taskInfo, (ErrorCodeType) message.obj);
                                break;
                            default:
                                throw new IllegalArgumentException("Invalid Message Id !!");
                        }
                    }
                }
            }
        };
        this.taskCallback = null;
        this.tmpData = new byte[8192];
        if (taskInfo == null) {
            throw new IllegalArgumentException("TaskInfo must not be null !!");
        }
        if (!taskInfo.resumeBrokenTransferSupported() && taskInfo.getDownloadLength() != 0) {
            throw new IllegalArgumentException("if resume broken transfer is not supported, downloadLength must be zero !!");
        }
        this.taskInfo = taskInfo;
        synchronized (this) {
            this.taskInfo.setState(0);
        }
    }

    public Task(TaskInfo taskInfo, TaskCallback taskCallback) {
        this(taskInfo);
        this.taskCallback = taskCallback;
    }

    public TaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public void close() {
        synchronized (this) {
            this.taskInfo.setState(3);
            this.taskInfo.setAttachTask(null);
            this.threadCount = 0;
            try {
                if (this.httpGet != null && !this.httpGet.isAborted()) {
                    this.httpGet.abort();
                }
                if (this.inputStream != null) {
                    this.inputStream.close();
                }
                if (this.fileOutputStream != null) {
                    this.fileOutputStream.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void run() {
        while (this.threadCount > 0 && !isRunning()) {
            execute();
        }
    }

    private void execute() {
        try {
            if (!EnvironmentUtils.DeviceConfig.isConnected()) {
                notifyError(ErrorCodeType.NETWORK_UNAVAILABLE);
            }
            if (!this.taskInfo.resumeBrokenTransferSupported()) {
                FileUtils.exists(this.taskInfo.buildTmpPath());
            }
            File file = FileUtils.createFile(this.taskInfo.buildTmpPath());
            if (file == null) {
                notifyError(ErrorCodeType.FILE_CREATION);
                return;
            }
            HashMap<String, Object> headers = new HashMap<>();
            int length = (int) file.length();
            if (this.taskInfo.resumeBrokenTransferSupported()) {
                if (this.taskInfo.getFileLength() != null && this.taskInfo.getFileLength().intValue() != 0) {
                    this.taskInfo.setDownloadLength(length);
                    if (length == this.taskInfo.getFileLength().intValue()) {
                        notifyDownloaded();
                        return;
                    }
                    addRangeHeader(file.length(), headers);
                } else if (length != 0) {
                    FileUtils.exists(this.taskInfo.buildTmpPath());
                    file = FileUtils.createFile(this.taskInfo.buildTmpPath());
                    LogUtils.warning("com.sds.android.sdk.core.download.Task", "ResumeBrokenTransfer supported and TotalFileLen unknown, recreate File");
                }
            } else if (length != 0) {
                this.threadCount = 0;
                throw new IllegalStateException("not ResumeBrokenTransfer Supported, cached file len must be 0");
            }
            notifyConnecting();
            if (requestAndDownload(this.taskInfo.getSourceUrl(), file, headers)) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            notifyError(ErrorCodeType.UNKNOWN);
        }
    }

    private boolean requestAndDownload(String url, File file, HashMap<String, Object> headers) throws InterruptedException {
        HttpRequest.Response response = executeRequest(url, headers);
        if (response == null) {
            notifyError(EnvironmentUtils.DeviceConfig.isConnected() ? ErrorCodeType.URL_REQUEST_FAILED : ErrorCodeType.NETWORK_UNAVAILABLE);
            Thread.sleep(1000L);
            return false;
        }
        this.taskInfo.setResponseCode(response.getStatusCode());
        if (isSuccessResponse(response)) {
            if (isStorageInsufficient(file, response)) {
                return true;
            }
            notifyStart((this.taskInfo.getFileLength() == null || this.taskInfo.getFileLength().intValue() == 0) ? response.getContentLength() : this.taskInfo.getFileLength().intValue());
            download(file, response);
        } else {
            notifyError(ErrorCodeType.URL_RESPONED_FAILED);
        }
        return false;
    }

    private void download(File file, HttpRequest.Response response) {
        int bytesSinceLastSpeedUpdate = 0;
        long nextTimestamp = 0;
        synchronized (this) {
            this.inputStream = response.getInputStream();
            try {
                this.fileOutputStream = new FileOutputStream(file, this.taskInfo.resumeBrokenTransferSupported());
                long lastSpeedUpdateTime = System.currentTimeMillis();
                int accumulatedBytes = 0;
                int emptyReadCount = 0;
                while (!isRunning()) {
                    int read = this.inputStream.read(this.tmpData, 0, 8192);
                    if (read > 0) {
                        bytesSinceLastSpeedUpdate = accumulatedBytes + read;
                        this.fileOutputStream.write(this.tmpData, 0, read);
                        long now = System.currentTimeMillis();
                        if (now - lastSpeedUpdateTime >= 100) {
                            this.taskInfo.setDownloadSpend((int) ((bytesSinceLastSpeedUpdate * 1000) / (now - lastSpeedUpdateTime)));
                            bytesSinceLastSpeedUpdate = 0;
                            nextTimestamp = now;
                        } else {
                            nextTimestamp = lastSpeedUpdateTime;
                        }
                        this.taskInfo.setDownloadLength(this.taskInfo.getDownloadLength() + read);
                    } else if (read >= 0) {
                        bytesSinceLastSpeedUpdate = accumulatedBytes;
                        nextTimestamp = lastSpeedUpdateTime;
                    } else if (this.taskInfo.getFileLength() != null && this.taskInfo.getDownloadLength() >= this.taskInfo.getFileLength().intValue()) {
                        notifyDownloaded();
                        break;
                    } else {
                        int nextEmptyCount = emptyReadCount + 1;
                        if (emptyReadCount <= 10) {
                            emptyReadCount = nextEmptyCount;
                            bytesSinceLastSpeedUpdate = accumulatedBytes;
                            nextTimestamp = lastSpeedUpdateTime;
                        } else if (this.taskInfo.getFileLength() == null || this.taskInfo.getFileLength().intValue() <= 0) {
                            notifyDownloaded();
                        } else {
                            notifyError(ErrorCodeType.UNKNOWN);
                        }
                    }
                    lastSpeedUpdateTime = nextTimestamp;
                    accumulatedBytes = bytesSinceLastSpeedUpdate;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                notifyError(ErrorCodeType.UNKNOWN);
                try {
                    if (!this.httpGet.isAborted()) {
                        this.httpGet.abort();
                    }
                    this.fileOutputStream.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    private boolean isStorageInsufficient(File file, HttpRequest.Response response) {
        if (EnvironmentUtils.StorageConfig.getUsableSpace(file.getParentFile()) < response.getContentLength()) {
            this.threadCount = 1;
            notifyError(ErrorCodeType.STORAGE);
            response.close();
            return true;
        }
        return false;
    }

    private boolean isSuccessResponse(HttpRequest.Response response) {
        int statusCode = response.getStatusCode();
        return statusCode == 200 || statusCode == 206;
    }

    private HttpRequest.Response executeRequest(String url, HashMap<String, Object> headers) {
        if (this.taskInfo.getStatisticRequest()) {
            return executeRequestWithHostIp(url, headers);
        }
        return sendGetRequest(url, headers);
    }

    private HttpRequest.Response executeRequestWithHostIp(String url, HashMap<String, Object> headers) {
        HttpRequest.Response response = null;
        URI uri = null;
        String basePrefix = null;
        try {
            InetAddress[] allByName = InetAddress.getAllByName(new URI(url).getHost());
            int length = allByName.length;
            response = null;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String hostAddress = allByName[i].getHostAddress();
                response = sendGetRequest((uri.getScheme() + "://") + hostAddress + "/" + url.substring(basePrefix.length()), headers);
                if (response != null && isSuccessResponse(response)) {
                    break;
                }
                this.taskInfo.statisticConnectFailedIPs(hostAddress);
                this.threadCount++;
                notifyError(EnvironmentUtils.DeviceConfig.isConnected() ? ErrorCodeType.URL_REQUEST_FAILED : ErrorCodeType.NETWORK_UNAVAILABLE);
                i++;
            }
        } catch (URISyntaxException | UnknownHostException e) {
            e.printStackTrace();
        }
        if (response != null || !isSuccessResponse(response)) {
            return sendGetRequest(url, headers);
        }
        return response;
    }

    private HttpRequest.Response sendGetRequest(String url, HashMap<String, Object> headers) {
        synchronized (this) {
            this.httpGet = new HttpGet(url);
        }
        return HttpRequest.executeGetRequest(this.httpGet, headers, (HashMap<String, Object>) null);
    }

    private void addRangeHeader(long offset, HashMap<String, Object> headers) {
        headers.put("Range", "bytes=" + offset + "-");
    }

    private void notifyError(ErrorCodeType errorCodeType) {
        this.threadCount--;
        if (this.taskCallback != null && !isRunning() && this.threadCount == 0) {
            this.handler.sendMessage(Message.obtain(this.handler, 3, errorCodeType));
        }
        notifyRetryError(errorCodeType);
    }

    private void notifyDownloaded() {
        this.threadCount = 0;
        if (this.taskCallback != null && !isRunning()) {
            this.handler.sendMessage(Message.obtain(this.handler, 2));
        }
    }

    private void notifyRetryError(ErrorCodeType errorCodeType) {
        if (this.taskCallback != null && !isRunning()) {
            this.handler.sendMessage(Message.obtain(this.handler, 4, errorCodeType));
        }
    }

    private void notifyConnecting() {
        if (this.taskCallback != null && !isRunning() && this.taskInfo.getState().intValue() != 1 && this.taskInfo.getState().intValue() != 2) {
            this.handler.sendMessage(Message.obtain(this.handler, 0));
        }
    }

    private void notifyStart(int contentLength) {
        if (this.taskCallback != null && !isRunning() && this.taskInfo.getState().intValue() != 2) {
            this.handler.sendMessage(Message.obtain(this.handler, 1, contentLength, 0));
        }
    }

    private boolean isRunning() {
        boolean stopped;
        synchronized (this) {
            stopped = this.taskInfo == null || this.taskInfo.getState().intValue() == 3;
        }
        return stopped;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            if (this.taskInfo == ((Task) obj).getTaskInfo()) {
                return true;
            }
            if (this.taskInfo != null) {
                return this.taskInfo.equals(((Task) obj).getTaskInfo());
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.taskCallback != null ? this.taskCallback.hashCode() : 0) + (((this.taskInfo != null ? this.taskInfo.hashCode() : 0) + ((this.handler != null ? this.handler.hashCode() : 0) * 31)) * 31)) * 31) + (this.tmpData != null ? Arrays.hashCode(this.tmpData) : 0);
    }

    /* compiled from: Task.java */
    /* renamed from: com.sds.android.sdk.core.download.b$b */
    /* loaded from: classes.dex */
    public enum ErrorCodeType {
        FILE_CREATION(0),
        NETWORK_UNAVAILABLE(1),
        STORAGE(2),
        UNKNOWN(3),
        URL_REQUEST_FAILED(4),
        URL_RESPONED_FAILED(5),
        URL_DOMAIN_PARSE_FAILED(6);

        private int mErrorCode;

        ErrorCodeType(int i) {
            this.mErrorCode = i;
        }

        public int getErrorCode() {
            return this.mErrorCode;
        }
    }
}
