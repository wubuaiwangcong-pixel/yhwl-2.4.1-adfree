package com.yhwl.myapplication.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import u0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/web/show")
public class WebViewActivity extends BaseActivity {
    public WebView ac;
    public String ab = "";
    public String ae = "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/appcztk.html";

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            WebViewActivity.this.y(webView);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String string = webResourceRequest.getUrl().toString();
            System.currentTimeMillis();
            if (string.startsWith("http://") || string.startsWith("https://") || string.startsWith("javascript:")) {
                webView.loadUrl(string);
                return true;
            }
            try {
                webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        String str = t.a(this.ab) ? this.ae : this.ab;
        this.ab = str;
        this.ac.loadUrl(str);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.aj);
        WebView webView = (WebView) findViewById(e.x3);
        this.ac = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        WebSettings settings = this.ac.getSettings();
        this.ac.getSettings();
        settings.setCacheMode(-1);
        this.ac.getSettings().setDomStorageEnabled(true);
        this.ac.getSettings().setDatabaseEnabled(true);
        this.ac.getSettings().setUseWideViewPort(true);
        this.ac.getSettings().setLoadWithOverviewMode(true);
        this.ac.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        this.ac.getSettings().setMixedContentMode(0);
        this.ac.setWebViewClient(new a());
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }

    public final void y(WebView webView) {
        webView.evaluateJavascript("javascript:(function() {   // 触发可能的JS跳转   var metaRefresh = document.querySelector('meta[http-equiv=\"refresh\"]');   if (metaRefresh) {       var content = metaRefresh.getAttribute('content');       if (content) {           var match = content.match(/url=(.+)/i);           if (match && match[1]) {               window.location.href = match[1];           }       }   }})()", null);
    }
}
