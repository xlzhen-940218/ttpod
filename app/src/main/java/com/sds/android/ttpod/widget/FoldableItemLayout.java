package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.sds.android.sdk.lib.util.SDKVersionUtils;
import com.sds.android.ttpod.widget.p141b.FoldShading;

/* renamed from: com.sds.android.ttpod.widget.c */
/* loaded from: classes.dex */
public class FoldableItemLayout extends FrameLayout {

    /* renamed from: a */
    private boolean isEnabled;

    /* renamed from: b */
    private final CustomFrameLayout customFrameLayout;

    /* renamed from: c */
    private final CustomView customView;

    /* renamed from: d */
    private final CustomView customView2;

    /* renamed from: e */
    private int width;

    /* renamed from: f */
    private int height;

    /* renamed from: g */
    private Bitmap bitmap;

    /* renamed from: h */
    private boolean isEnabled2;

    /* renamed from: i */
    private float ratio;

    /* renamed from: j */
    private float ratio2;

    /* renamed from: k */
    private float ratio3;

    public FoldableItemLayout(Context context) {
        super(context);
        this.customFrameLayout = new CustomFrameLayout(this);
        this.customView = new CustomView(this, 48);
        this.customView2 = new CustomView(this, 80);
        setInTransformation(false);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.customFrameLayout.handleFoldableItemLayout(this, 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.ratio != 0.0f) {
            performAction3();
        }
        super.dispatchDraw(canvas);
    }

    /* renamed from: a */
    private void performAction3() {
        this.width = getWidth();
        this.height = getHeight();
        if (this.bitmap == null || this.bitmap.getWidth() != this.width || this.bitmap.getHeight() != this.height) {
            if (this.bitmap != null) {
                this.bitmap.recycle();
                this.bitmap = null;
            }
            if (this.width != 0 && this.height != 0) {
                try {
                    this.bitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
                } catch (OutOfMemoryError e) {
                    this.bitmap = null;
                }
            }
            handleBitmap2(this.bitmap);
        }
    }

    /* renamed from: a */
    private void handleBitmap2(Bitmap bitmap) {
        this.customFrameLayout.setCanvas(bitmap == null ? null : new Canvas(bitmap));
        this.customView.handleBitmap(bitmap);
        this.customView2.handleBitmap(bitmap);
    }

    public void setFoldRotation(float f) {
        this.ratio = f;
        this.customView.handleRatio3(f);
        this.customView2.handleRatio3(f);
        setInTransformation(f != 0.0f);
        if (this.isEnabled) {
            float f2 = 1.0f;
            if (this.width > 0) {
                f2 = this.width / ((((float) (this.height * Math.abs(Math.sin(Math.toRadians(f))))) * 0.16666667f) + this.width);
            }
            setScale(f2);
        }
    }

    public float getFoldRotation() {
        return this.ratio;
    }

    public void setScale(float f) {
        this.ratio2 = f;
        this.customView.handleRatio(f);
        this.customView2.handleRatio(f);
    }

    public float getScale() {
        return this.ratio2;
    }

    public void setRollingDistance(float f) {
        this.ratio3 = f;
        this.customView.handleRatio2(f, this.ratio2);
        this.customView2.handleRatio2(f, this.ratio2);
    }

    public float getRollingDistance() {
        return this.ratio3;
    }

    private void setInTransformation(boolean z) {
        if (this.isEnabled2 != z) {
            this.isEnabled2 = z;
            this.customFrameLayout.updateContent(z);
            this.customView.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
            this.customView2.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        }
    }

    public void setAutoScaleEnabled(boolean z) {
        this.isEnabled = z;
    }

    public FrameLayout getBaseLayout() {
        return this.customFrameLayout;
    }

    public void setLayoutVisibleBounds(Rect rect) {
        this.customView.handleRect(rect);
        this.customView2.handleRect(rect);
    }

    public void setFoldShading(FoldShading foldShading) {
        this.customView.setFoldShading2(foldShading);
        this.customView2.setFoldShading2(foldShading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FoldableItemLayout.java */
    /* renamed from: com.sds.android.ttpod.widget.c$a */
    /* loaded from: classes.dex */
    public static final class CustomFrameLayout extends FrameLayout {

        /* renamed from: a */
        private Canvas canvas;

        /* renamed from: b */
        private boolean isEnabled3;

        private CustomFrameLayout(FoldableItemLayout foldableItemLayout) {
            super(foldableItemLayout.getContext());
            foldableItemLayout.addView(this, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            setBackground(foldableItemLayout.getBackground());
            foldableItemLayout.setBackground(null);
            setWillNotDraw(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleFoldableItemLayout(FoldableItemLayout foldableItemLayout, int i) {
            while (foldableItemLayout.getChildCount() > i) {
                View childAt = foldableItemLayout.getChildAt(i);
                foldableItemLayout.removeViewAt(i);
                addView(childAt, (FrameLayout.LayoutParams) childAt.getLayoutParams());
            }
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            if (this.isEnabled3) {
                if (this.canvas != null) {
                    this.canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    super.draw(this.canvas);
                    return;
                }
                return;
            }
            super.draw(canvas);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setCanvas(Canvas canvas) {
            this.canvas = canvas;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void updateContent(boolean z) {
            if (this.isEnabled3 != z) {
                this.isEnabled3 = z;
                invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FoldableItemLayout.java */
    /* renamed from: com.sds.android.ttpod.widget.c$b */
    /* loaded from: classes.dex */
    public static class CustomView extends View {

        /* renamed from: a */
        private final int stateValue;

        /* renamed from: b */
        private Bitmap bitmap2;

        /* renamed from: c */
        private final Rect rect;

        /* renamed from: d */
        private final float ratio4;

        /* renamed from: e */
        private float ratio5;

        /* renamed from: f */
        private final int stateValue2;

        /* renamed from: g */
        private final int stateValue3;

        /* renamed from: h */
        private final int stateValue4;

        /* renamed from: i */
        private final Paint paint;

        /* renamed from: j */
        private Rect rect2;

        /* renamed from: k */
        private int stateValue5;

        /* renamed from: l */
        private int stateValue6;

        /* renamed from: m */
        private float ratio6;

        /* renamed from: n */
        private FoldShading foldShading;

        public CustomView(FoldableItemLayout foldableItemLayout, int i) {
            super(foldableItemLayout.getContext());
            this.rect = new Rect();
            this.ratio4 = 0.5f;
            this.ratio5 = 0.5f;
            this.stateValue2 = 360;
            this.stateValue3 = 180;
            this.stateValue4 = 90;
            this.stateValue = i;
            foldableItemLayout.addView(this, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            this.paint = new Paint();
            this.paint.setDither(true);
            this.paint.setFilterBitmap(true);
            setWillNotDraw(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleBitmap(Bitmap bitmap) {
            this.bitmap2 = bitmap;
            performAction2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleRect(Rect rect) {
            this.rect2 = rect;
            performAction2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void setFoldShading2(FoldShading foldShading) {
            this.foldShading = foldShading;
        }

        /* renamed from: a */
        private void performAction2() {
            if (this.bitmap2 == null) {
                this.rect.set(0, 0, 0, 0);
            } else {
                int height = this.bitmap2.getHeight();
                int width = this.bitmap2.getWidth();
                int i = this.stateValue == 48 ? 0 : (int) ((height * (1.0f - this.ratio5)) - 0.5f);
                if (this.stateValue == 48) {
                    height = (int) ((height * this.ratio5) + 0.5f);
                }
                this.rect.set(0, i, width, height);
                if (this.rect2 != null && !this.rect.intersect(this.rect2)) {
                    this.rect.set(0, 0, 0, 0);
                }
            }
            invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleRatio3(float f) {
            float f2 = 0.0f;
            while (f < 0.0f) {
                f += 360.0f;
            }
            float f3 = f % 360.0f;
            if (f3 > 180.0f) {
                f3 -= 360.0f;
            }
            boolean z = true;
            if (this.stateValue == 48) {
                if (f3 <= -90.0f || f3 == 180.0f) {
                    z = false;
                } else if (f3 < 0.0f) {
                    f2 = f3;
                }
            } else if (f3 >= 90.0f) {
                z = false;
            } else if (f3 > 0.0f) {
                f2 = f3;
            }
            if (SDKVersionUtils.sdkThan11()) {
                setRotationX(f2);
            }
            this.stateValue5 = z ? 0 : 4;
            performAction();
            this.ratio6 = f3;
            invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void handleRatio(float f) {
            if (SDKVersionUtils.sdkThan11()) {
                setScaleX(f);
                setScaleY(f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void handleRatio2(float f, float f2) {
            if (SDKVersionUtils.sdkThan11()) {
                setTranslationY((int) ((f * f2) + 0.5f));
            }
            int height = getHeight() / 2;
            float f3 = height != 0 ? ((height - f) / height) / 2.0f : 0.5f;
            if (this.stateValue != 48) {
                f3 = 1.0f - f3;
            }
            this.ratio5 = f3;
            performAction2();
        }

        @Override // android.view.View
        public void setVisibility(int i) {
            this.stateValue6 = i;
            performAction();
        }

        /* renamed from: b */
        private void performAction() {
            super.setVisibility(this.stateValue6 == 0 ? this.stateValue5 : this.stateValue6);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            if (this.foldShading != null) {
                this.foldShading.handleCanvas2(canvas, this.rect, this.ratio6, this.stateValue);
            }
            if (this.bitmap2 != null) {
                canvas.drawBitmap(this.bitmap2, this.rect, this.rect, this.paint);
            }
            if (this.foldShading != null) {
                this.foldShading.handleCanvas(canvas, this.rect, this.ratio6, this.stateValue);
            }
        }
    }
}
