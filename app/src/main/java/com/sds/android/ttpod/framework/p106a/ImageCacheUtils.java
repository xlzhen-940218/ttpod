package com.sds.android.ttpod.framework.p106a;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.sds.android.sdk.core.p057a.ImageCache;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.FileUtils;
import com.sds.android.sdk.lib.util.SecurityUtils;
import com.sds.android.sdk.lib.util.StringUtils;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.framework.TTPodConfig;
import com.sds.android.ttpod.framework.base.BaseApplication;
import java.io.File;
import java.lang.ref.WeakReference;

/* renamed from: com.sds.android.ttpod.framework.a.f */
/* loaded from: classes.dex */
public final class ImageCacheUtils {

    /* renamed from: a */
    private static ImageCache imageCache;

    /* renamed from: b */
    private static BitmapUtils bitmapUtils;

    /* compiled from: ImageCacheUtils.java */
    /* renamed from: com.sds.android.ttpod.framework.a.f$a */
    /* loaded from: classes.dex */
    public interface BitmapProcessor {
        /* renamed from: a */
        Bitmap process(Bitmap bitmap);
    }

    /* renamed from: a */
    public static void initUtil() {
        imageCache = ImageCache.getInstance(0.05f, TTPodConfig.getCacheImagePath());
        bitmapUtils = new BitmapUtils();
    }

    /* renamed from: b */
    public static ImageCache getImageCache() {
        return imageCache;
    }

    /* renamed from: a */
    public static final void displayImage(ImageView imageView, String str, int i, int i2, int i3) {
        displayImage(imageView, str, i, i2, i3, 0);
    }

    /* renamed from: a */
    public static final void displayImage(ImageView imageView, String str, int i, int i2, int i3, final int i4) {
        final WeakReference weakReference = new WeakReference(imageView);
        String m8811a = ImageCache.buildCropUrl(str, i, i2, imageView.getScaleType());
        if (!StringUtils.isEmpty(m8811a)) {
            Bitmap m4746a = getLruCacheBitmap(m8811a, i, i2, (String) null);
            ImageView imageView2 = (ImageView) weakReference.get();
            if (imageView2 != null) {
                imageView2.setTag(m8811a);
            }
            if (m4746a == null) {
                ImageView imageView3 = (ImageView) weakReference.get();
                if (imageView3 != null) {
                    setDefaultImage(imageView3, i3);
                }
                ImageView imageView4 = (ImageView) weakReference.get();
                if (imageView4 != null) {
                    imageCache.addThreadPool(m8811a, i, i2, imageView4.getScaleType(), new ImageCache.ImageLoadedCallback() { // from class: com.sds.android.ttpod.framework.a.f.1
                        @Override // com.sds.android.sdk.core.p057a.ImageCache.InterfaceC0565a
                        /* renamed from: a */
                        public void loaded(String url, int width, int height, Bitmap bitmap) {
                            ImageView imageView5 = (ImageView) weakReference.get();
                            if (imageView5 != null && imageView5.getTag().equals(url)) {
                                ImageCacheUtils.setImageBitmap(imageView5, bitmap, i4);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            ImageView imageView5 = (ImageView) weakReference.get();
            if (imageView5 != null) {
                setImageBitmap(imageView5, m4746a, i4);
                return;
            }
            return;
        }
        ImageView imageView6 = (ImageView) weakReference.get();
        if (imageView6 != null) {
            setDefaultImage(imageView6, i3);
        }
    }

    /* renamed from: a */
    public static void removeCache(String str, String str2, int i, int i2) {
        imageCache.removeLruCache(str, i, i2);
        FileUtils.copyFile(imageCache.getCacheImagePath() + File.separator + SecurityUtils.MD5Hex.stringToHex(str), str2);
    }

    /* renamed from: a */
    public static final Bitmap getCachedBitmap(String str, int i, int i2, boolean z) {
        Bitmap m4746a = getLruCacheBitmap(str, i, i2, (String) null);
        if (m4746a == null && !z && (m4746a = bitmapUtils.decodeBitmap(str, i, i2)) != null && imageCache != null) {
            imageCache.putImageToLrcCache(str, (String) null, i, i2, m4746a);
        }
        return m4746a;
    }

    /* renamed from: a */
    public static final void displayImage(ImageView imageView, String str, int i, int i2, String str2) {
        if (!StringUtils.isEmpty(str)) {
            final WeakReference weakReference = new WeakReference(imageView);
            Bitmap m4746a = getLruCacheBitmap(str, i, i2, str2);
            if (m4746a != null) {
                ImageView imageView2 = (ImageView) weakReference.get();
                if (imageView2 != null) {
                    imageView2.setImageBitmap(m4746a);
                    return;
                }
                return;
            }
            Bitmap decodeBitmap = bitmapUtils.decodeBitmap(str2, i, i2);
            if (decodeBitmap != null) {
                ImageView imageView3 = (ImageView) weakReference.get();
                if (imageView3 != null) {
                    imageView3.setImageBitmap(decodeBitmap);
                    return;
                }
                return;
            }
            ImageView imageView4 = (ImageView) weakReference.get();
            if (imageView4 != null) {
                imageView4.setTag(str);
            }
            imageCache.addThreadPool(str, i, i2, new ImageCache.ImageLoadedCallback() { // from class: com.sds.android.ttpod.framework.a.f.2
                @Override // com.sds.android.sdk.core.p057a.ImageCache.InterfaceC0565a
                /* renamed from: a */
                public void loaded(String url, int width, int height, Bitmap bitmap) {
                    ImageView imageView5 = (ImageView) weakReference.get();
                    if (imageView5 != null && imageView5.getTag() != null && imageView5.getTag().equals(url)) {
                        imageView5.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static final void putCachedBitmap(String str, int i, int i2, Bitmap bitmap) {
        imageCache.removeLruCache(str, i, i2);
        imageCache.putImageToLrcCache(str, (String) null, i, i2, bitmap);
        BitmapUtils c1780b = bitmapUtils;
        BitmapUtils.saveBitmap(imageCache.getCacheImagePath() + File.separator + SecurityUtils.MD5Hex.stringToHex(str), bitmap);
    }

    /* renamed from: a */
    public static final Bitmap getCachedBitmap(String str, int i, int i2) {
        Bitmap m4746a = getLruCacheBitmap(str, i, i2, (String) null);
        if (m4746a == null) {
            m4746a = bitmapUtils.decodeBitmap(imageCache.getCacheImagePath() + File.separator + SecurityUtils.MD5Hex.stringToHex(str), i, i2);
            if (m4746a != null && imageCache != null) {
                imageCache.putImageToLrcCache(str, (String) null, i, i2, m4746a);
            }
        }
        return m4746a;
    }

    /* renamed from: b */
    public static final void removeCache(String str, int i, int i2) {
        imageCache.removeLruCache(str, i, i2);
    }

    /* renamed from: a */
    private static void setDefaultImage(ImageView imageView, int i) {
        try {
            imageView.setImageResource(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void setImageBitmap(ImageView imageView, Bitmap bitmap, int i) {
        if (i != 0) {
            imageView.setAnimation(AnimationUtils.loadAnimation(imageView.getContext(), i));
        }
        imageView.setImageBitmap(bitmap);
    }

    /* renamed from: b */
    public static final void displayImageWithScale(ImageView imageView, String str, int i, int i2, int i3, final int i4) {
        if (!StringUtils.isEmpty(str)) {
            Bitmap m4746a = getLruCacheBitmap(str, i, i2, (String) null);
            final WeakReference weakReference = new WeakReference(imageView);
            ImageView imageView2 = (ImageView) weakReference.get();
            if (imageView2 != null) {
                imageView2.setTag(str);
            }
            if (m4746a == null) {
                imageCache.addThreadPool(str, i, i2, new ImageCache.ImageLoadedCallback() { // from class: com.sds.android.ttpod.framework.a.f.3
                    @Override // com.sds.android.sdk.core.p057a.ImageCache.InterfaceC0565a
                    /* renamed from: a */
                    public void loaded(String url, int width, int height, Bitmap bitmap) {
                        ImageView imageView3 = (ImageView) weakReference.get();
                        if (imageView3 != null && imageView3.getTag() != null && imageView3.getTag().equals(url)) {
                            ImageCacheUtils.setImageBitmapWithAnim(imageView3, bitmap, i4);
                            ImageCacheUtils.imageCache.putImageToLrcCache(url, (String) null, width, height, bitmap);
                        }
                    }
                });
                return;
            }
            ImageView imageView3 = (ImageView) weakReference.get();
            if (imageView3 != null) {
                setImageBitmapWithAnim(imageView3, m4746a, i4);
                return;
            }
            return;
        }
        ImageView imageView4 = (ImageView) new WeakReference(imageView).get();
        if (imageView4 != null) {
            setSampledDefaultImage(imageView4, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    private static void setSampledDefaultImage(ImageView imageView, int i, int i2, int i3, int i4) {
        try {
            setImageBitmapWithAnim(imageView, com.sds.android.sdk.lib.util.BitmapUtils.decodeSampledResource(BaseApplication.getApplication().getResources(), i3, i, i2), i4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void setImageBitmapWithAnim(final ImageView imageView, Bitmap bitmap, final int i) {
        if (imageView != null && bitmap != null) {
            TaskScheduler.execute(new TaskScheduler.SchedulerAsyncTask<Bitmap, Bitmap>(bitmap) { // from class: com.sds.android.ttpod.framework.a.f.4
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public Bitmap inBackground(Bitmap bitmap2) {
                    try {
                        return BitmapUtils.fastBlur(BaseApplication.getApplication(), bitmap2, i);
                    } catch (OutOfMemoryError e) {
                        e.printStackTrace();
                        return null;
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.sds.android.sdk.lib.p065e.TaskScheduler.AbstractAsyncTaskC0595a
                /* renamed from: b  reason: avoid collision after fix types in other method */
                public void postExecute(Bitmap bitmap2) {
                    imageView.setImageBitmap(bitmap2);
                }
            });
        }
    }

    /* renamed from: a */
    public static final void displayIconImage(IconTextView iconTextView, String str, int i, int i2, String str2, final BitmapProcessor interfaceC1786a) {
        if (!StringUtils.isEmpty(str)) {
            final WeakReference weakReference = new WeakReference(iconTextView);
            Bitmap m4746a = getLruCacheBitmap(str, i, i2, str2);
            if (m4746a != null) {
                IconTextView iconTextView2 = (IconTextView) weakReference.get();
                if (iconTextView2 != null) {
                    iconTextView2.setImageDrawable(createProcessedDrawable(m4746a, interfaceC1786a));
                    return;
                }
                return;
            }
            Bitmap decodeBitmap = bitmapUtils.decodeBitmap(str2, i, i2);
            if (decodeBitmap != null) {
                IconTextView iconTextView3 = (IconTextView) weakReference.get();
                if (iconTextView3 != null) {
                    iconTextView3.setImageDrawable(createProcessedDrawable(decodeBitmap, interfaceC1786a));
                    return;
                }
                return;
            }
            IconTextView iconTextView4 = (IconTextView) weakReference.get();
            if (iconTextView4 != null) {
                iconTextView4.setTag(str);
            }
            imageCache.addThreadPool(str, i, i2, new ImageCache.ImageLoadedCallback() { // from class: com.sds.android.ttpod.framework.a.f.5
                @Override // com.sds.android.sdk.core.p057a.ImageCache.InterfaceC0565a
                /* renamed from: a */
                public void loaded(String url, int width, int height, Bitmap bitmap) {
                    IconTextView iconTextView5 = (IconTextView) weakReference.get();
                    if (iconTextView5 != null && iconTextView5.getTag().equals(url)) {
                        iconTextView5.setImageDrawable(ImageCacheUtils.createProcessedDrawable(bitmap, interfaceC1786a));
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private static Bitmap getLruCacheBitmap(String url, int width, int height, String filename) {
        if (imageCache == null) {
            initUtil();
        }
        return imageCache.getLruCacheBitmap(url, filename, width, height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static BitmapDrawable createProcessedDrawable(Bitmap bitmap, BitmapProcessor interfaceC1786a) {
        if (interfaceC1786a != null) {
            bitmap = interfaceC1786a.process(bitmap);
        }
        return new BitmapDrawable(BaseApplication.getApplication().getResources(), bitmap);
    }
}
