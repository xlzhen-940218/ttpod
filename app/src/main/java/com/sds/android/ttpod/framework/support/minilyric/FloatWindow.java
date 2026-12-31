package com.sds.android.ttpod.framework.support.minilyric;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class FloatWindow {

    /* renamed from: a */
    private final Context context;

    /* renamed from: b */
    private final WindowManager windowManager;

    /* renamed from: c */
    private boolean isShowing;

    /* renamed from: d */
    private View floatWindow;

    /* renamed from: e */
    private View popupView;

    /* renamed from: f */
    private boolean focusable;

    /* renamed from: g */
    private int inputMethodMode;

    /* renamed from: h */
    private boolean touchable;

    /* renamed from: i */
    private boolean outsideTouchable;

    /* renamed from: j */
    private boolean clippingEnabled;

    /* renamed from: k */
    private int widthMode;

    /* renamed from: l */
    private int width;

    /* renamed from: m */
    private int lastWidth;

    /* renamed from: n */
    private int heightMode;

    /* renamed from: o */
    private int height;

    /* renamed from: p */
    private int lastHeight;

    /* renamed from: q */
    private final Handler handler;

    /* renamed from: r */
    private OnWindowStateChangeListener windowStateChangeListener;

    /* renamed from: s */
    private boolean isAboveAnchor;

    /* renamed from: t */
    private int showGravity;

    /* renamed from: u */
    private int showX;

    /* renamed from: v */
    private int showY;

    /* renamed from: w */
    private WeakReference<View> anchorViewRef;

    /* renamed from: x */
    private ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;

    /* renamed from: y */
    private Runnable showRunnable;

    /* renamed from: z */
    private Runnable dismissRunnable;

    /* renamed from: com.sds.android.ttpod.framework.support.minilyric.FloatWindow$a */
    /* loaded from: classes.dex */
    public interface OnWindowStateChangeListener {
        /* renamed from: a */
        void performAction();
    }

    public FloatWindow(Context context, AttributeSet attributeSet) {
        this.inputMethodMode = 0;
        this.touchable = true;
        this.outsideTouchable = false;
        this.clippingEnabled = true;
        this.handler = new Handler(Looper.getMainLooper());
        this.isAboveAnchor = false;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.sds.android.ttpod.framework.support.minilyric.FloatWindow.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                if (((View) FloatWindow.this.anchorViewRef.get()) != null && FloatWindow.this.popupView != null) {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) FloatWindow.this.popupView.getLayoutParams();
                    FloatWindow.this.updateLayout(layoutParams.x, layoutParams.y, -1, -1, true);
                }
            }
        };
        this.showRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.FloatWindow.2
            @Override // java.lang.Runnable
            public void run() {
                FloatWindow.this.doShow();
            }
        };
        this.dismissRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.FloatWindow.3
            @Override // java.lang.Runnable
            public void run() {
                FloatWindow.this.doDismiss();
            }
        };
        this.context = context;
        this.windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
    }

    public FloatWindow() {
        this(null, 0, 0);
    }

    public FloatWindow(View view, int i, int i2) {
        this(view, i, i2, false);
    }

    public FloatWindow(View view, int i, int i2, boolean z) {
        this.inputMethodMode = 0;
        this.touchable = true;
        this.outsideTouchable = false;
        this.clippingEnabled = true;
        this.handler = new Handler(Looper.getMainLooper());
        this.isAboveAnchor = false;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.sds.android.ttpod.framework.support.minilyric.FloatWindow.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                if (((View) FloatWindow.this.anchorViewRef.get()) != null && FloatWindow.this.popupView != null) {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) FloatWindow.this.popupView.getLayoutParams();
                    FloatWindow.this.updateLayout(layoutParams.x, layoutParams.y, -1, -1, true);
                }
            }
        };
        this.showRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.FloatWindow.2
            @Override // java.lang.Runnable
            public void run() {
                FloatWindow.this.doShow();
            }
        };
        this.dismissRunnable = new Runnable() { // from class: com.sds.android.ttpod.framework.support.minilyric.FloatWindow.3
            @Override // java.lang.Runnable
            public void run() {
                FloatWindow.this.doDismiss();
            }
        };
        this.context = view.getContext();
        this.windowManager = (WindowManager) this.context.getSystemService(Context.WINDOW_SERVICE);
        setContentView(view);
        setWidth(i);
        setHeight(i2);
        setFocusable(z);
    }

    /* renamed from: a */
    public void setContentView(View view) {
        if (!isShowing()) {
            this.floatWindow = view;
        }
    }

    /* renamed from: a */
    public void setFocusable(boolean z) {
        this.focusable = z;
    }

    /* renamed from: b */
    public void setTouchable(boolean z) {
        this.touchable = z;
    }

    /* renamed from: a */
    public void setHeight(int i) {
        this.height = i;
    }

    /* renamed from: b */
    public void setWidth(int i) {
        this.width = i;
    }

    /* renamed from: a */
    public boolean isShowing() {
        return this.isShowing;
    }

    /* renamed from: a */
    public void setShowLocation(int i, int i2, int i3) {
        this.showGravity = i;
        this.showX = i2;
        this.showY = i3;
    }

    /* renamed from: b */
    public void show() {
        this.handler.post(this.showRunnable);
    }

    /* renamed from: d */
    @SuppressLint("WrongConstant")
    private WindowManager.LayoutParams getLayoutParamsValue() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 83;
        this.lastWidth = this.width;
        layoutParams.width = this.width;
        this.lastHeight = this.height;
        layoutParams.height = this.height;
        layoutParams.format = -3;
        layoutParams.flags = computeLayoutFlags(layoutParams.flags);
        layoutParams.type = 2003;
        layoutParams.token = null;
        layoutParams.setTitle("FloatWindow:" + Integer.toHexString(hashCode()));
        return layoutParams;
    }

    /* renamed from: c */
    private int computeLayoutFlags(int i) {
        int i2 = (-426521) & i;
        if (this.isAboveAnchor) {
            i2 |= 32768;
        }
        if (!this.focusable) {
            i2 |= 8;
            if (this.inputMethodMode == 1) {
                i2 |= 131072;
            }
        } else if (this.inputMethodMode == 2) {
            i2 |= 131072;
        }
        if (!this.touchable) {
            i2 |= 16;
        }
        if (this.outsideTouchable) {
            i2 |= AccessibilityEventCompat.TYPE_GESTURE_DETECTION_START;
        }
        if (!this.clippingEnabled) {
            return i2 | 512;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void doShow() {
        if (!isShowing() && this.floatWindow != null) {
            this.isShowing = true;
            WindowManager.LayoutParams getLayoutParamsValue = getLayoutParamsValue();
            this.popupView = this.floatWindow;
            if (this.showGravity == 0) {
                this.showGravity = 83;
            }
            getLayoutParamsValue.gravity = this.showGravity;
            getLayoutParamsValue.x = this.showX;
            getLayoutParamsValue.y = this.showY;
            if (this.popupView.getParent() != null) {
                this.windowManager.removeView(this.popupView);
            }
            try {
                this.windowManager.addView(this.popupView, getLayoutParamsValue);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void doDismiss() {
        if (isShowing() && this.popupView != null) {
            updateAnchorView();
            if (this.popupView.getParent() != null) {
                this.windowManager.removeView(this.popupView);
                if (this.popupView != this.floatWindow && (this.popupView instanceof ViewGroup)) {
                    ((ViewGroup) this.popupView).removeView(this.floatWindow);
                }
            }
            this.popupView = null;
            this.isShowing = false;
            if (this.windowStateChangeListener != null) {
                this.windowStateChangeListener.performAction();
            }
        }
    }

    /* renamed from: c */
    public void dismiss() {
        this.handler.post(this.dismissRunnable);
    }

    /* renamed from: a */
    private boolean updateTouchableFlags(boolean z, WindowManager.LayoutParams layoutParams) {
        int computeLayoutFlags = computeLayoutFlags(layoutParams.flags);
        if (computeLayoutFlags != layoutParams.flags) {
            layoutParams.flags = computeLayoutFlags;
            return true;
        }
        return z;
    }

    /* renamed from: a */
    public void updateLayout(int i, int i2, int i3, int i4) {
        updateLayout(i, i2, i3, i4, false);
    }

    /* renamed from: a */
    public void updateLayout(int i, int i2, int i3, int i4, boolean z) {
        WindowManager.LayoutParams layoutParams;
        boolean z2 = true;
        if (i3 != -1) {
            this.lastWidth = i3;
            setWidth(i3);
        }
        if (i4 != -1) {
            this.lastHeight = i4;
            setHeight(i4);
        }
        if (isShowing() && this.floatWindow != null && (layoutParams = (WindowManager.LayoutParams) this.popupView.getLayoutParams()) != null) {
            int i5 = this.widthMode < 0 ? this.widthMode : this.lastWidth;
            if (i3 != -1 && layoutParams.width != i5) {
                this.lastWidth = i5;
                layoutParams.width = i5;
                z = true;
            }
            int i6 = this.heightMode < 0 ? this.heightMode : this.lastHeight;
            if (i4 != -1 && layoutParams.height != i6) {
                this.lastHeight = i6;
                layoutParams.height = i6;
                z = true;
            }
            if (layoutParams.x != i) {
                layoutParams.x = i;
                z = true;
            }
            if (layoutParams.y != i2) {
                layoutParams.y = i2;
                z = true;
            }
            int computeLayoutFlags = computeLayoutFlags(layoutParams.flags);
            if (computeLayoutFlags != layoutParams.flags) {
                layoutParams.flags = computeLayoutFlags;
            } else {
                z2 = z;
            }
            if (updateTouchableFlags(z2, layoutParams)) {
                this.windowManager.updateViewLayout(this.popupView, layoutParams);
            }
        }
    }

    /* renamed from: g */
    private void updateAnchorView() {
        WeakReference<View> weakReference = this.anchorViewRef;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            view.getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
        }
        this.anchorViewRef = null;
    }
}
