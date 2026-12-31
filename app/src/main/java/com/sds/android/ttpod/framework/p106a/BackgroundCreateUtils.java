package com.sds.android.ttpod.framework.p106a;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.ttpod.common.p083b.DisplayUtils;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseApplication;
import com.sds.android.ttpod.framework.modules.theme.BackgroundItem;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.sds.android.ttpod.framework.a.a */
/* loaded from: classes.dex */
public class BackgroundCreateUtils {
    /* renamed from: a */
    public static Bitmap createBackgroundBitmap(BackgroundItem backgroundItem) {
        return createBackgroundBitmap(backgroundItem, 3);
    }

    /* renamed from: a */
    public static Bitmap createBackgroundBitmap(BackgroundItem backgroundItem, int i) {
        Bitmap bitmap = null;
        float m7225c = DisplayUtils.getWidth() / i;
        float m7224d = DisplayUtils.getHeight() / i;
        InputStream openBackgroundStream = openBackgroundStream(backgroundItem);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPurgeable = true;
        options.inInputShareable = true;
        BitmapFactory.decodeStream(openBackgroundStream, null, options);
        if (options.outWidth >= m7225c || options.outHeight >= m7224d) {
            options.inSampleSize = (int) Math.max(options.outWidth / m7225c, options.outHeight / m7224d);
            options.outWidth = (int) m7225c;
            options.outHeight = (int) m7224d;
        }
        options.inJustDecodeBounds = false;
        try {
            if (backgroundItem.getResourceTypeEnum() == BackgroundItem.ResourceTypeEnum.ADD_BY_USER) {
                bitmap = BitmapFactory.decodeFile(TTPodConfig.getBkgsPath() + File.separator + backgroundItem.getImageName(), options);
            } else {
                bitmap = BitmapFactory.decodeStream(openBackgroundStream, null, options);
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (openBackgroundStream != null) {
                    try {
                        openBackgroundStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } finally {
                if (openBackgroundStream != null) {
                    try {
                        openBackgroundStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return bitmap;
    }

    /* renamed from: c */
    private static InputStream openBackgroundStream(BackgroundItem backgroundItem) {
        BaseApplication m4635c = BaseApplication.getApplication();
        if (BackgroundItem.ResourceTypeEnum.ORIGINAL == backgroundItem.getResourceTypeEnum()) {
            return openAssetStream(m4635c.getAssets(), backgroundItem.getImageName());
        }
        if (BackgroundItem.ResourceTypeEnum.ADD_BY_USER != backgroundItem.getResourceTypeEnum()) {
            return null;
        }
        return openFileStream(backgroundItem.getImageName());
    }

    /* renamed from: a */
    private static InputStream openAssetStream(AssetManager assetManager, String str) {
        try {
            return assetManager.open(TTPodConfig.getBkgsFolderName() + File.separator + str, 1);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static InputStream openFileStream(String str) {
        try {
            return new FileInputStream(TTPodConfig.getBkgsPath() + File.separator + str);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void createBlurBackground(BackgroundItem backgroundItem) {
        Bitmap bitmap;
        File file = new File(TTPodConfig.getBkgsPath() + File.separator + backgroundItem.getImageName());
        if (file.exists()) {
            String str = TTPodConfig.getCacheTmpPath() + File.separator + SecurityUtils.MD5Hex.stringToMD5Hex(String.valueOf(file.lastModified()));
            if (FileUtils.exists(str)) {
                new File(str).delete();
            }
            file.delete();
        }
        Bitmap getThumbnailBitmap = backgroundItem.getThumbnailBitmap();
        if (getThumbnailBitmap != null && !getThumbnailBitmap.isRecycled()) {
            getThumbnailBitmap.recycle();
        }
        Drawable getDrawable = backgroundItem.getDrawable();
        if (getDrawable != null && (getDrawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) getDrawable).getBitmap()) != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }
}
