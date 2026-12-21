package com.smartdigimkt.t4;

import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class t implements com.smartdigimkt.j1.a {
    public final /* synthetic */ SDMNativeAdListener a;

    public t(SDMNativeAdListener sDMNativeAdListener) {
        this.a = sDMNativeAdListener;
    }

    public final void onAdClick(com.smartdigimkt.j1.w wVar) {
        SDMNativeAdListener sDMNativeAdListener = this.a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdClick();
        }
    }

    public final void onAdClosed() {
    }

    public final void onAdShow(com.smartdigimkt.j1.w wVar) {
        SDMNativeAdListener sDMNativeAdListener = this.a;
        if (sDMNativeAdListener != null) {
            sDMNativeAdListener.onAdShow();
        }
    }

    public final void onDeeplinkCallback(boolean z) {
    }

    public final void onShowFailed(com.smartdigimkt.h0.g gVar) {
    }
}
