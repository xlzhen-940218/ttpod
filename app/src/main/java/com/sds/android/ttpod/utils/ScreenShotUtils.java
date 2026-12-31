package com.sds.android.ttpod.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.sds.android.sdk.lib.util.BitmapUtils;

/* renamed from: com.sds.android.ttpod.a.r */
/* loaded from: classes.dex */
public class ScreenShotUtils {
    /* renamed from: a */
    public static void captureActivity(Activity activity, String str) {
        Activity getRootActivity = getRootActivity(activity);
        Rect rect = new Rect();
        getRootActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i = rect.top;
        int i2 = i >= 0 ? i : 0;
        View decorView = getRootActivity.getWindow().getDecorView();
        try {
            decorView.setDrawingCacheEnabled(true);
            decorView.buildDrawingCache();
            Bitmap drawingCache = decorView.getDrawingCache();
            Bitmap createBitmap = Bitmap.createBitmap(drawingCache, 0, i2, drawingCache.getWidth(), drawingCache.getHeight() - i2);
            BitmapUtils.saveBitmapToFile(createBitmap, str);
            createBitmap.recycle();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (decorView != null) {
                    decorView.destroyDrawingCache();
                }
            } finally {
                if (decorView != null) {
                    decorView.destroyDrawingCache();
                }
            }
        }
    }

    /* renamed from: a */
    private static Activity getRootActivity(Activity activity) {
        while (activity.getParent() != null) {
            activity = activity.getParent();
        }
        return activity;
    }
}
