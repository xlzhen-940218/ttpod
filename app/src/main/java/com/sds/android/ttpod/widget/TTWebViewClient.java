package com.sds.android.ttpod.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.ttpod.R;

/* renamed from: com.sds.android.ttpod.widget.h */
/* loaded from: classes.dex */
public class TTWebViewClient extends WebViewClient {

    /* renamed from: a */
    private String text4;

    /* renamed from: b */
    private Context context5;

    /* renamed from: c */
    private ActionCallback28 actionCallback28;

    /* renamed from: d */
    private View view9;

    /* renamed from: e */
    private Button reloadButton;

    /* renamed from: f */
    private long timeMs8;

    /* renamed from: g */
    private long timeMs9;

    /* renamed from: h */
    private boolean isEnabled38;

    /* renamed from: i */
    private Handler handler4;

    /* compiled from: TTWebViewClient.java */
    /* renamed from: com.sds.android.ttpod.widget.h$a */
    /* loaded from: classes.dex */
    public interface ActionCallback28 {
        void onLoadResource(WebView webView, String str);

        boolean onOverrideUrlLoadingEvent(WebView webView, String str);

        void onPageFinishedEvent(WebView webView, String str);

        void onPageStartedEvent(WebView webView, String str, Bitmap bitmap);

        boolean onReceivedErrorEvent(WebView webView, int i, String str, String str2);

        void onReloadEvent();
    }

    public TTWebViewClient(Context context) {
        this.timeMs8 = 0L;
        this.timeMs9 = 0L;
        this.isEnabled38 = true;
        this.handler4 = new Handler();
        this.context5 = context;
    }

    public TTWebViewClient(Context context, ActionCallback28 interfaceC2289a, View view) {
        this(context);
        this.actionCallback28 = interfaceC2289a;
        this.view9 = view;
        this.view9.setVisibility(View.INVISIBLE);
        this.reloadButton = (Button) this.view9.findViewById(R.id.reload_button);
        this.reloadButton.setOnClickListener(new View.OnClickListener() { // from class: com.sds.android.ttpod.widget.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (TTWebViewClient.this.actionCallback28 != null) {
                    TTWebViewClient.this.actionCallback28.onReloadEvent();
                }
            }
        });
    }

    /* renamed from: a */
    public void setupClickListeners() {
        if (this.reloadButton != null) {
            this.reloadButton.setOnClickListener(null);
        }
    }

    /* renamed from: a */
    public void setActionCallback28(ActionCallback28 interfaceC2289a) {
        this.actionCallback28 = interfaceC2289a;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (EnvironmentUtils.DeviceConfig.isConnected()) {
            if (this.text4 == null || !this.text4.equals(str)) {
                this.text4 = str;
                webView.getSettings().setBlockNetworkImage(true);
                if (this.actionCallback28 != null) {
                    return this.actionCallback28.onOverrideUrlLoadingEvent(webView, str);
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        if (this.actionCallback28 != null) {
            this.actionCallback28.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (this.actionCallback28 != null) {
            this.actionCallback28.onPageStartedEvent(webView, str, bitmap);
        }
        ((TTWebView) webView).setState(TTWebView.StateType2.WEBVIEW_PAGE_START);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        webView.getSettings().setBlockNetworkImage(false);
        this.text4 = "";
        ((TTWebView) webView).performAction();
        if (this.actionCallback28 != null) {
            this.actionCallback28.onPageFinishedEvent(webView, str);
        }
        ((TTWebView) webView).setState(TTWebView.StateType2.WEBVIEW_PAGE_FINISHED);
        this.timeMs9 = System.currentTimeMillis() - this.timeMs8;
        if (this.timeMs9 > 1000) {
            if (this.view9.getVisibility() == View.VISIBLE) {
                webView.goBack();
            }
            this.handler4.postDelayed(new Runnable() { // from class: com.sds.android.ttpod.widget.h.2
                @Override // java.lang.Runnable
                public void run() {
                    TTWebViewClient.this.view9.setVisibility(View.GONE);
                }
            }, 1000L);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (this.actionCallback28 != null) {
            this.isEnabled38 = this.actionCallback28.onReceivedErrorEvent(webView, i, str, str2);
        }
        if (this.isEnabled38) {
            this.view9.setVisibility(View.VISIBLE);
            ((TTWebView) webView).setState(TTWebView.StateType2.WEBVIEW_PAGE_ERROR);
            this.timeMs8 = System.currentTimeMillis();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        sslErrorHandler.proceed();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }
}
