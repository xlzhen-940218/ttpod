package com.sds.android.ttpod.widget.p140a;

import android.graphics.Bitmap;
import android.graphics.Point;
import androidx.core.view.ViewCompat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;

/* renamed from: com.sds.android.ttpod.widget.a.d */
/* loaded from: classes.dex */
public class SimpleFloatViewController implements FloatViewController {

    /* renamed from: a */
    private Bitmap bitmap;

    /* renamed from: b */
    private ImageView imageView;

    /* renamed from: c */
    private int stateValue7 = 0xff000000;

    /* renamed from: d */
    private ListView listView;

    public SimpleFloatViewController(ListView listView) {
        this.listView = listView;
    }

    /* renamed from: d */
    public void setStateValue7(int i) {
        this.stateValue7 = i;
    }

    @Override // com.sds.android.ttpod.widget.p140a.FloatViewController
    /* renamed from: c */
    public View getViewValue(int i) {
        View childAt = this.listView.getChildAt((this.listView.getHeaderViewsCount() + i) - this.listView.getFirstVisiblePosition());
        if (childAt == null) {
            return null;
        }
        childAt.setPressed(false);
        childAt.setDrawingCacheEnabled(true);
        Bitmap drawingCache = childAt.getDrawingCache();
        if (drawingCache != null) {
            this.bitmap = Bitmap.createBitmap(drawingCache);
        }
        childAt.setDrawingCacheEnabled(false);
        if (this.imageView == null) {
            this.imageView = new ImageView(this.listView.getContext());
        }
        this.imageView.setBackgroundColor(this.stateValue7);
        this.imageView.setPadding(0, 0, 0, 0);
        if (this.bitmap != null) {
            this.imageView.setImageBitmap(this.bitmap);
        }
        this.imageView.setLayoutParams(new ViewGroup.LayoutParams(childAt.getWidth(), childAt.getHeight()));
        return this.imageView;
    }

    @Override // com.sds.android.ttpod.widget.p140a.FloatViewController
    /* renamed from: a */
    public void handleView(View view, Point point, Point point2) {
    }

    @Override // com.sds.android.ttpod.widget.p140a.FloatViewController
    /* renamed from: a */
    public void handleView2(View view) {
        ((ImageView) view).setImageDrawable(null);
        if (this.bitmap != null) {
            this.bitmap.recycle();
            this.bitmap = null;
        }
    }
}
