package com.yhwl.myapplication.zcom.base;

import ao.e;
import com.anythink.nativead.api.ATNativeAdView;
import r0.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class BaseDeviceActivity extends BaseActivity {
    public final g ab = new g();
    public ATNativeAdView ag;

    /* JADX WARN: Multi-variable type inference failed */
    public final void ac(ATNativeAdView aTNativeAdView) {
        this.ab.at(this, aTNativeAdView, aTNativeAdView.getWidth(), aTNativeAdView.getHeight(), null);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        ATNativeAdView aTNativeAdView = (ATNativeAdView) findViewById(e.b);
        this.ag = aTNativeAdView;
        if (aTNativeAdView != null) {
            ac(aTNativeAdView);
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.ab.ad();
        this.ab.ae();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p() {
        this.ab.ar(this, "b6ab9c3e510cc5", null);
    }
}
