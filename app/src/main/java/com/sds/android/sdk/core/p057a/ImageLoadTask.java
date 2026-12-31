package com.sds.android.sdk.core.p057a;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.ImageView;

import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.FileUtils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.util.HashMap;

import org.apache.http.client.methods.HttpGet;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.sds.android.sdk.core.a.c */
/* loaded from: classes.dex */
public final class ImageLoadTask {

    /* renamed from: b */
    private static final byte[] TEMP_DATA = new byte[8192];

    /* renamed from: a */
    private Handler handler = new Handler(Looper.myLooper()) { // from class: com.sds.android.sdk.core.a.c.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 2) {
                ImageLoadTask.this.imageRequestInfo.setImageBitmap((Bitmap) message.obj);
                ImageLoadTask.this.loadImageCallback.loadBitmapFromNetwork(ImageLoadTask.this.imageRequestInfo);
            }
        }
    };

    /* renamed from: c */
    private LoadImageCallback loadImageCallback;

    /* renamed from: d */
    private ImageRequestInfo imageRequestInfo;

    /* compiled from: ImageLoadTask.java */
    /* renamed from: com.sds.android.sdk.core.a.c$a */
    /* loaded from: classes.dex */
    public interface LoadImageCallback {
        /* renamed from: a */
        Bitmap loadBitmapFromCache(String filename, String localPath, int width, int height, ImageView.ScaleType scaleType);

        /* renamed from: a */
        void loadBitmapFromNetwork(ImageRequestInfo imageRequestInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageLoadTask(ImageRequestInfo imageRequestInfo, LoadImageCallback loadImageCallback) {
        if (imageRequestInfo == null || loadImageCallback == null) {
            throw new IllegalArgumentException("imageRequestInfo and listener must be not null!");
        }
        this.imageRequestInfo = imageRequestInfo;
        this.loadImageCallback = loadImageCallback;
    }

    /* renamed from: a */
    public boolean loadImageFormCache() {
        Bitmap bitmap = this.loadImageCallback.loadBitmapFromCache(ImageCache.getFileNameSpliceWidthHeight(this.imageRequestInfo.getImageUrl()
                        , this.imageRequestInfo.getFilename()
                        , this.imageRequestInfo.getWidth()
                        , this.imageRequestInfo.getHeight()
                )
                , this.imageRequestInfo.getLocalPath()
                , this.imageRequestInfo.getWidth()
                , this.imageRequestInfo.getHeight()
                , this.imageRequestInfo.getScaleType());
        if (bitmap != null) {
            Message.obtain(this.handler, 2, bitmap).sendToTarget();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void downloadAndLoad() {
        String path = this.imageRequestInfo.getLocalPath() + ".tmp";
        try {
            if (download(this.imageRequestInfo.getImageUrl(), path) && FileUtils.renameFile(path, this.imageRequestInfo.getLocalPath())) {
                loadImageFormCache();
            } else {
                FileUtils.exists(path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean download(String url, String savePath) {
        FileOutputStream fileOutputStream = null;
        BufferedInputStream bufferedInputStream = null;
        BufferedOutputStream bufferedOutputStream = null;
        boolean success = false;
        HttpRequest.Response response = HttpRequest.executeGetRequest(new HttpGet(url), (HashMap<String, Object>) null, (HashMap<String, Object>) null);
        if (response != null && response.getStatusCode() == 200) {
            try {
                fileOutputStream = new FileOutputStream(savePath);
                bufferedInputStream = new BufferedInputStream(response.getInputStream(), 8192);
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                int emptyReadCount = 0;
                while (true) {
                    int read = bufferedInputStream.read(TEMP_DATA);
                    if (read < 0) {
                        if (emptyReadCount >= 10) {
                            break;
                        }
                        emptyReadCount++;
                    } else {
                        bufferedOutputStream.write(TEMP_DATA, 0, read);
                    }
                }
                success = true;
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    response.getInputStream().close();
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return success;
    }
}
