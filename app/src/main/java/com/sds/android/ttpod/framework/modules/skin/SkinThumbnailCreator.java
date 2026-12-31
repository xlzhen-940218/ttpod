package com.sds.android.ttpod.framework.modules.skin;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.sds.android.cloudapi.ttpod.data.OnlineSkinItem;
import com.sds.android.sdk.lib.p059a.HttpRequest;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SSkinInfo;
import com.sds.android.ttpod.framework.modules.skin.serialskin.SerializableSkin;
import com.sds.android.ttpod.framework.p106a.ImageCacheUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import org.apache.http.client.methods.HttpGet;

/* renamed from: com.sds.android.ttpod.framework.modules.skin.q */
/* loaded from: classes.dex */
public class SkinThumbnailCreator extends SkinReader implements Runnable {

    /* renamed from: a */
    public static final int CONST_VALUE = DisplayUtils.getWidth() >> 2;

    /* renamed from: c */
    public static final int CONST_VALUE2 = (int) ((CONST_VALUE * 1.5555556f) + 0.5f);

    /* renamed from: d */
    private static final String[] CONST_STRING_ARRAY = {"/Preview", "/Preview.jpg", "/Preview.png", "/Background", "/Background.jpg", "/Background.png"};

    /* renamed from: e */
    private SkinItem skinItem;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SkinThumbnailCreator(SkinItem skinItem) {
        this.skinItem = null;
        this.skinItem = skinItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0089 A[Catch: Exception -> 0x0097, TryCatch #7 {Exception -> 0x0097, blocks: (B:43:0x0080, B:45:0x0089, B:47:0x008e, B:49:0x0093), top: B:71:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e A[Catch: Exception -> 0x0097, TryCatch #7 {Exception -> 0x0097, blocks: (B:43:0x0080, B:45:0x0089, B:47:0x008e, B:49:0x0093), top: B:71:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0093 A[Catch: Exception -> 0x0097, TRY_LEAVE, TryCatch #7 {Exception -> 0x0097, blocks: (B:43:0x0080, B:45:0x0089, B:47:0x008e, B:49:0x0093), top: B:71:0x0080 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean saveThumbnailFile(String str, String str2) {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        boolean z = false;
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        HttpRequest.Response m8708a = HttpRequest.executeGetRequest(new HttpGet(str), (HashMap<String, Object>) null, (HashMap<String, Object>) null);
        if (m8708a != null && m8708a.getStatusCode() == 200) {
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(m8708a.getInputStream(), 8192);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
                        int i = 0;
                        while (true) {
                            try {
                                int read = bufferedInputStream2.read();
                                if (read < 0) {
                                    if (i >= 10) {
                                        break;
                                    }
                                    i++;
                                } else {
                                    bufferedOutputStream.write(read);
                                }
                            } catch (Exception e1) {
                                e = e1;
                                bufferedInputStream = bufferedInputStream2;
                                bufferedOutputStream2 = bufferedOutputStream;
                                try {
                                    e.printStackTrace();
                                    try {
                                        m8708a.getInputStream().close();
                                        if (bufferedInputStream != null) {
                                            bufferedInputStream.close();
                                        }
                                        if (bufferedOutputStream2 != null) {
                                            bufferedOutputStream2.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                    return z;
                                } catch (Throwable th1) {
                                    th = th1;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    try {
                                        m8708a.getInputStream().close();
                                        if (bufferedInputStream != null) {
                                            bufferedInputStream.close();
                                        }
                                        if (bufferedOutputStream != null) {
                                            bufferedOutputStream.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = bufferedInputStream2;
                                m8708a.getInputStream().close();
                                if (bufferedInputStream != null) {
                                }
                                if (bufferedOutputStream != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                throw th;
                            }
                        }
                        z = true;
                        try {
                            m8708a.getInputStream().close();
                            if (bufferedInputStream2 != null) {
                                bufferedInputStream2.close();
                            }
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    } catch (Exception e5) {
                        e = e5;
                        bufferedOutputStream2 = null;
                        bufferedInputStream = bufferedInputStream2;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                        bufferedInputStream = bufferedInputStream2;
                    }
                } catch (Exception e6) {
                    e = e6;
                    bufferedOutputStream2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } catch (Exception e7) {
                e = e7;
                fileOutputStream = null;
                bufferedOutputStream2 = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
                bufferedOutputStream = null;
            }
        }
        return z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean a;
        Bitmap getCachedBitmap = ImageCacheUtils.getCachedBitmap(this.skinItem.getPath(), CONST_VALUE, CONST_VALUE2);
        if ((getCachedBitmap == null && 4 == this.skinItem.getType()) || 3 == this.skinItem.getType()) {
            OnlineSkinItem m3566f = this.skinItem.getOnlineSkinItem();
            if (m3566f != null) {
                decodeOnlineThumbnail(m3566f);
                return;
            }
            return;
        }
        if (this.skinItem.type == 0) {
            a = openSkinFile(this.skinItem.path);
        } else {
            a = openStream(openResourceStream(this.skinItem.type, this.skinItem.path));
        }
        if (a && createFromSkinInfo()) {
            if (getCachedBitmap == null) {
                createFromOnlineItem();
            }
            notifySkinThumbnailCreated(this.skinItem);
        }
        handleClose();
    }

    /* renamed from: a */
    private boolean createFromSkinInfo() {
        SSkinInfo loadSkinInfo = loadSkinInfo();
        if (loadSkinInfo == null) {
            return false;
        }
        this.skinItem.title = loadSkinInfo.getName();
        return true;
    }

    /* renamed from: b */
    private boolean createFromOnlineItem() {
        Bitmap bitmap;
        byte[] bArr;
        String[] strArr = CONST_STRING_ARRAY;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                bitmap = null;
                break;
            }
            try {
                bArr = this.packHandle.loadTskResource(strArr[i]);
            } catch (IOException e) {
                e.printStackTrace();
                bArr = null;
            }
            if (bArr == null) {
                i++;
            } else {
                bitmap = decodeThumbnailBytes(bArr);
                break;
            }
        }
        if (bitmap != null) {
            ImageCacheUtils.putCachedBitmap(this.skinItem.getPath(), CONST_VALUE, CONST_VALUE2, bitmap);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private void decodeOnlineThumbnail(OnlineSkinItem onlineSkinItem) {
        Bitmap decodeFile;
        String str = TTPodConfig.getCacheTmpPath() + File.separator + FileUtils.getFilename(onlineSkinItem.getPictureUrl());
        if (saveThumbnailFile(onlineSkinItem.getPictureUrl(), str) && (decodeFile = BitmapFactory.decodeFile(str)) != null) {
            ImageCacheUtils.putCachedBitmap(this.skinItem.getPath(), CONST_VALUE, CONST_VALUE2, decodeFile);
        }
        notifySkinThumbnailCreated(this.skinItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private SSkinInfo loadSkinInfo() {
        SSkinInfo sSkinInfo = null;
        BufferedReader k = openXmlReader();
        try {
            if (k != null) {
                try {
                    sSkinInfo = SerializableSkin.getSSkinInfoByReader(k);
                } catch (Exception e) {
                    e.printStackTrace();
                    try {
                        k.close();

                    } catch (Exception e2) {
                        e2.printStackTrace();

                    }
                }
            }
            return sSkinInfo;
        } finally {
            try {
                k.close();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private Bitmap decodeThumbnailBytes(byte[] bArr) {
        int i = CONST_VALUE;
        int i2 = CONST_VALUE2;
        if (bArr == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPurgeable = true;
        options.inInputShareable = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (i <= 0 || i2 <= 0) {
            options.inSampleSize = 4;
        } else if (options.outWidth >= (i2 << 1) || options.outHeight >= (i << 1)) {
            options.inSampleSize = Math.max(options.outWidth / i2, options.outHeight / i);
        }
        SkinModule.logD("SkinDecoder.decodeByteArrayBitmap-----inSampleSize: " + options.inSampleSize + " options.outWidth: " + options.outWidth + " options.outHeight: " + options.outHeight);
        options.inJustDecodeBounds = false;
        try {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private void notifySkinThumbnailCreated(SkinItem skinItem) {
        SkinModule.logD("SkinThumbnailCreator.notifySkinThumbnailCreated--->");
        CommandCenter.getInstance().executeOnModule(new Command(CommandID.DECODE_SKIN_THUMBNAIL_FINISHED, skinItem), ModuleID.SKIN);
    }
}
