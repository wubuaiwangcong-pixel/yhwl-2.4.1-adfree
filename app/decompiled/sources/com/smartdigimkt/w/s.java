package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class s implements com.smartdigimkt.j1.a, com.smartdigimkt.j1.g {
    final /* synthetic */ SDMMyOfferInterstitialAd this$0;

    public s(SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd) {
        this.this$0 = sDMMyOfferInterstitialAd;
    }

    public void onAdClick(com.smartdigimkt.j1.w wVar) {
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onAdClick();
        }
    }

    public void onAdClosed() {
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onAdClose();
        }
    }

    public void onAdShow(com.smartdigimkt.j1.w wVar) {
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onAdShow();
        }
    }

    public void onDeeplinkCallback(boolean z) {
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onDeeplinkCallback(z);
        }
    }

    public void onRewarded() {
    }

    public void onShowFailed(com.smartdigimkt.h0.g gVar) {
        String str = gVar != null ? gVar.b : "";
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onAdShowFail(com.smartdigimkt.z3.b.a("20002", str));
        }
    }

    public void onVideoAdPlayEnd() {
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onAdVideoEnd();
        }
    }

    public void onVideoAdPlayStart() {
        if (SDMMyOfferInterstitialAd.access$600(this.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$0).onAdVideoStart();
        }
    }
}
