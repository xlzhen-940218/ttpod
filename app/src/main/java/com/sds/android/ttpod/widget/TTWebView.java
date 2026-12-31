package com.sds.android.ttpod.widget;

import android.content.Context;

import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.File;

/* loaded from: classes.dex */
public class TTWebView extends WebView {

    /* renamed from: a */
    private StateType2 stateType2;

    /* renamed from: b */
    private boolean isEnabled;

    public TTWebView(Context context) {
        super(context);
        this.isEnabled = false;
        handleContext(context);
    }

    public TTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isEnabled = false;
        handleContext(context);
    }

    public TTWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isEnabled = false;
        handleContext(context);
    }

    public TTWebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i, z);
        this.isEnabled = false;
        handleContext(context);
    }

    /* renamed from: a */
    private void handleContext(Context context) {
        setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        setVisibility(View.VISIBLE);
        requestFocus(130);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setBuiltInZoomControls(false);
        settings.setDatabaseEnabled(true);
        settings.setDatabasePath(context.getApplicationInfo().dataDir + File.separatorChar + "databases");
        handleWebSettings(settings);
    }

    /* renamed from: a */
    private void handleWebSettings(WebSettings webSettings) {
        try {
            //webSettings.setAppCacheEnabled(true);
            //webSettings.setAppCacheMaxSize(1059576L);
            webSettings.setDomStorageEnabled(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        performAction();
        try {
            pauseTimers();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onPause();
    }

    @Override // android.webkit.WebView
    public void onResume() {
        try {
            resumeTimers();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onResume();
    }

    /* renamed from: a */
    public void performAction() {
        CookieSyncManager.getInstance().startSync();
        CookieSyncManager.getInstance().sync();
    }

    public void setState(StateType2 enumC2249a) {
        this.stateType2 = enumC2249a;
    }

    public StateType2 getState() {
        return this.stateType2;
    }

    /* renamed from: com.sds.android.ttpod.widget.TTWebView$a */
    /* loaded from: classes.dex */
    public enum StateType2 {
        WEBVIEW_INIT(0),
        WEBVIEW_PAGE_START(1),
        WEBVIEW_PAGE_FINISHED(2),
        WEBVIEW_PAGE_ERROR(3);
        
        private final int mValue;

        StateType2(int i) {
            this.mValue = i;
        }

        public int value() {
            return this.mValue;
        }

        public static StateType2 valueOf(int i) {
            return (i < WEBVIEW_INIT.value() || i > WEBVIEW_PAGE_ERROR.value()) ? WEBVIEW_INIT : values()[i];
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        if (this.isEnabled && ((action = motionEvent.getAction()) == 2 || action == 0)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDisallowInterceptTouchEvents(boolean z) {
        this.isEnabled = z;
    }
}
