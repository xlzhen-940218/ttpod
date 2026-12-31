package com.sds.android.sdk.lib.util;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import java.io.FileOutputStream;
import java.util.Locale;

public class BitmapUtils {

    private BitmapFactory.Options decodeOptions;

    private boolean enableDither = SDKVersionUtils.sdkThan13();

    private boolean isCancelled = false;

    private BitmapFactory.Options defaultOptions = createDefaultOptions();

    private BitmapFactory.Options createDefaultOptions() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inDither = this.enableDither;
        return options;
    }

    private void resetDecodeOptions(boolean cancelPrevious) {
        if (cancelPrevious && this.decodeOptions != null) {
            this.decodeOptions.requestCancelDecode();
        }
        this.decodeOptions = cloneDefaultOptions();
        this.isCancelled = false;
    }

    private BitmapFactory.Options cloneDefaultOptions() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = this.defaultOptions.inDither;
        options.inJustDecodeBounds = this.defaultOptions.inJustDecodeBounds;
        options.inPreferredConfig = this.defaultOptions.inPreferredConfig;
        options.inDensity = this.defaultOptions.inDensity;
        options.inInputShareable = this.defaultOptions.inInputShareable;
        options.inTempStorage = this.defaultOptions.inTempStorage;
        options.inTargetDensity = this.defaultOptions.inTargetDensity;
        options.inScreenDensity = this.defaultOptions.inScreenDensity;
        options.inSampleSize = this.defaultOptions.inSampleSize;
        options.inPurgeable = this.defaultOptions.inPurgeable;
        return options;
    }

    public Bitmap decodeBitmap(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        resetDecodeOptions(false);
        if (shouldOptimizeConfig()) {
            this.decodeOptions.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(filePath, this.decodeOptions);
            configurePreferredConfig(this.decodeOptions);
            this.decodeOptions.inJustDecodeBounds = false;
        }
        try {
            return applyAlphaConfig(BitmapFactory.decodeFile(filePath, this.decodeOptions));
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            return null;
        }
    }

    public Bitmap decodeBitmap(String filePath, int reqWidth, int reqHeight) {
        return decodeBitmap(filePath, reqWidth, reqHeight, false);
    }

    public Bitmap decodeBitmap(String filePath, int reqWidth, int reqHeight, boolean cancelPrevious) {
        try {
            if (!TextUtils.isEmpty(filePath) && reqWidth > 0 && reqHeight > 0) {
                resetDecodeOptions(cancelPrevious);
                this.decodeOptions.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(filePath, this.decodeOptions);
                if (calculateInSampleSize(this.decodeOptions, reqWidth, reqHeight)) {
                    if (shouldOptimizeConfig()) {
                        configurePreferredConfig(this.decodeOptions);
                    }
                    LogUtils.debug("BitmapUtils", "decodeBitmap, filePath: " + filePath);
                    return applyAlphaConfig(BitmapFactory.decodeFile(filePath, this.decodeOptions));
                }
            }
        } catch (OutOfMemoryError e) {
            LogUtils.debug("BitmapUtils", "decodeBitmap OutOfMemoryError filePath=" + filePath);
        }
        return null;
    }

    private Bitmap applyAlphaConfig(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT > 11) {
            bitmap.setHasAlpha(!isOpaqueImage(this.decodeOptions));
            return bitmap;
        }
        return bitmap;
    }

    private boolean shouldOptimizeConfig() {
        return this.decodeOptions.inPreferredConfig == Bitmap.Config.ARGB_8888 && !this.enableDither;
    }

    public static boolean calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        if (!options.inJustDecodeBounds || options.outHeight <= 0 || options.outWidth <= 0) {
            return false;
        }
        if (options.outWidth > (reqWidth << 1) || options.outHeight > (reqHeight << 1)) {
            options.inSampleSize = Math.max(options.outWidth / reqWidth, options.outHeight / reqHeight);
        }
        options.inJustDecodeBounds = false;
        return true;
    }

    public static boolean configurePreferredConfig(BitmapFactory.Options options) {
        if (TextUtils.isEmpty(options.outMimeType)) {
            return false;
        }
        if (isOpaqueImage(options)) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inDither = false;
        } else {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
        return true;
    }

    public static boolean isOpaqueImage(BitmapFactory.Options options) {
        String mimeType = options.outMimeType;
        return (TextUtils.isEmpty(mimeType) || mimeType.toLowerCase(Locale.US).endsWith("png")) ? false : true;
    }

    public Bitmap decodeResource(Resources resources, int resId) {
        if (resId != 0) {
            resetDecodeOptions(false);
            if (shouldOptimizeConfig()) {
                this.decodeOptions.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(resources, resId, this.decodeOptions);
                configurePreferredConfig(this.decodeOptions);
                this.decodeOptions.inJustDecodeBounds = false;
            }
            try {
                return applyAlphaConfig(BitmapFactory.decodeResource(resources, resId, this.decodeOptions));
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public Bitmap decodeResource(Resources resources, int resId, int reqWidth, int reqHeight) {
        if (resId != 0 && reqHeight > 0 && reqWidth > 0) {
            resetDecodeOptions(false);
            this.decodeOptions.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(resources, resId, this.decodeOptions);
            if (calculateInSampleSize(this.decodeOptions, reqWidth, reqHeight)) {
                if (shouldOptimizeConfig()) {
                    configurePreferredConfig(this.decodeOptions);
                }
                try {
                    return applyAlphaConfig(BitmapFactory.decodeResource(resources, resId, this.decodeOptions));
                } catch (OutOfMemoryError e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    public static Bitmap cropBitmapToSquare(Bitmap bitmap, int squareLen) {
        if (bitmap != null) {
            int minSide = Math.min(bitmap.getWidth(), bitmap.getHeight());
            float scale = Math.min(minSide, squareLen) / (float) minSide;
            Matrix matrix = new Matrix();
            matrix.setScale(scale, scale);
            LogUtils.debug("BitmapUtils", String.format("cropBitmapToSquare bitmapW=%d H=%d squareLen=%d scale=%f", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), Integer.valueOf(squareLen), Float.valueOf(scale)));
            try {
                Bitmap cropped = Bitmap.createBitmap(bitmap, 0, 0, minSide, minSide, matrix, true);
                if (SDKVersionUtils.sdkThan12()) {
                    cropped.setHasAlpha(bitmap.hasAlpha());
                    return cropped;
                }
                return cropped;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static Bitmap decodeSquareBitmap(String filePath, int squareLen) {
        Bitmap sampled = decodeSampledBitmap(filePath, squareLen, squareLen);
        if (sampled != null) {
            Bitmap cropped = cropBitmapToSquare(sampled, squareLen);
            if (cropped != sampled) {
                sampled.recycle();
                return cropped;
            }
            return cropped;
        }
        return null;
    }

    public static Bitmap decodeSampledResource(Resources resources, int resId, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, resId, options);
        options.inSampleSize = getAspectRatio(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(resources, resId, options);
    }

    public static Bitmap decodeSampledBitmap(String filePath, int reqWidth, int reqHeight) {
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPurgeable = true;
        options.inInputShareable = true;
        BitmapFactory.decodeFile(filePath, options);
        options.inSampleSize = getAspectRatio(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        if (isOpaqueImage(options)) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        try {
            return BitmapFactory.decodeFile(filePath, options);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /**
     * 获取宽高比
     * @param options 图片参数
     * @param width 宽
     * @param height 高
     * @return 返回宽高比
     */
    public static int getAspectRatio(BitmapFactory.Options options, int width, int height) {
        int sampleSize;
        int outHeight = options.outHeight;
        int outWidth = options.outWidth;
        if (width <= 0 || height <= 0 || (outHeight <= height && outWidth <= width)) {
            sampleSize = 1;
        } else if (outWidth > outHeight) {
            sampleSize = Math.round(outHeight / height);
        } else {
            sampleSize = Math.round(outWidth / width);
        }
        if (sampleSize == 0) {
            return 1;
        }
        return sampleSize;
    }

    public static int getBitmapSize(Bitmap bitmap) {
        if (bitmap == null) {
            throw new IllegalArgumentException("bitmap must be not null!");
        }
        return SDKVersionUtils.sdkThan12() ? bitmap.getByteCount() : bitmap.getRowBytes() * bitmap.getHeight();
    }

    public static void saveBitmapToFile(Bitmap bitmap, String savePath) {
        FileOutputStream fileOutputStream = null;
        DebugUtils.assertNotNull(bitmap, "bitmap");
        DebugUtils.assertNotNull(savePath, "savePath");
        FileUtils.exists(savePath);
        try {
            fileOutputStream = new FileOutputStream(savePath);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void amendMatrixForCenterCrop(ImageView imageView) {
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
            int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (intrinsicHeight > 0 && intrinsicWidth > 0 && width > 0 && height > 0) {
                LogUtils.debug("BitmapUtils", String.format("amendMatrixForCenterCrop tag=%s view=%d,%d drawable=%d,%d", imageView.getTag(), Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(intrinsicWidth), Integer.valueOf(intrinsicHeight)));
                float scaleX = (width * 1.0f) / intrinsicWidth;
                float scaleY = (height * 1.0f) / intrinsicHeight;
                if (scaleY >= scaleX) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    LogUtils.debug("BitmapUtils", String.format("use system center_crop %f %f", Float.valueOf(scaleX), Float.valueOf(scaleY)));
                    return;
                }
                imageView.setScaleType(ImageView.ScaleType.MATRIX);
                float maxScale = Math.max(scaleX, scaleY);
                Matrix matrix = new Matrix();
                matrix.postScale(maxScale, maxScale);
                imageView.setImageMatrix(matrix);
                LogUtils.debug("BitmapUtils", String.format("use my matrix %f %f scale=%f", Float.valueOf(scaleX), Float.valueOf(scaleY), Float.valueOf(maxScale)));
            }
        }
    }

    public static Bitmap scaleBitmapFitXY(Bitmap bitmap, int dstWidth, int dstHeight, boolean recycleSource) {
        Bitmap scaled;
        if (bitmap == null || dstWidth <= 0 || dstHeight <= 0) {
            return bitmap;
        }
        try {
            scaled = Bitmap.createScaledBitmap(bitmap, dstWidth, dstHeight, true);
            if (scaled != bitmap && recycleSource) {
                try {
                    bitmap.recycle();
                    return scaled;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return scaled;
                }
            }
            return scaled;
        } catch (Throwable th) {
            scaled = bitmap;
        }
        return scaled;
    }

    public static Bitmap scaleBitmapFitCenter(Bitmap bitmap, int maxWidth, int maxHeight, boolean recycleSource) {
        int targetWidth;
        if (bitmap != null && maxWidth > 0 && maxHeight > 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > maxWidth) {
                height = (height * maxWidth) / width;
                width = maxWidth;
            }
            if (height > maxHeight) {
                targetWidth = (width * maxHeight) / height;
            } else {
                maxHeight = height;
                targetWidth = width;
            }
            return scaleBitmapFitXY(bitmap, targetWidth, maxHeight, recycleSource);
        }
        return bitmap;
    }

    public static Bitmap scaleBitmapCenterCrop(Bitmap bitmap, int dstWidth, int dstHeight, boolean recycleSource) {
        Bitmap result;
        int cropHeight = 0;
        int cropY;
        int cropX;
        int cropWidth = 0;
        boolean filter = false;
        if (bitmap == null || dstWidth == 0 || dstHeight == 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = null;
        try {
            if (dstHeight * width > height * dstWidth) {
                cropWidth = (height * dstWidth) / dstHeight;
                cropX = (width - cropWidth) / 2;
                cropY = 0;
                cropHeight = height;
            } else {
                cropHeight = (dstHeight * width) / dstWidth;
                cropY = (height - cropHeight) / 2;
                cropX = 0;
                cropWidth = width;
            }
            if (cropWidth > dstWidth) {
                matrix = new Matrix();
                float scale = dstWidth / (float) cropWidth;
                matrix.postScale(scale, scale);
                filter = true;
            }
            result = Bitmap.createBitmap(bitmap, cropX, cropY, cropWidth, cropHeight, matrix, filter);
        } catch (Throwable th) {
            result = bitmap;
        }
        try {
            LogUtils.debug("BitmapUtils", "BitmapUtils src=" + width + "," + height + " new=" + cropWidth + "," + cropHeight + " dst=" + dstWidth + "," + dstHeight + " dstBitmap=" + result.getWidth() + "," + result.getHeight() + " tryRecycleSource=" + recycleSource);
            if (result != bitmap && recycleSource) {
                bitmap.recycle();
                return result;
            }
            return result;
        } catch (Throwable th) {
            th.printStackTrace();
            return result;
        }
    }
}
