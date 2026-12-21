package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class q implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMMyOfferInterstitialAd this$0;

    public q(SDMMyOfferInterstitialAd sDMMyOfferInterstitialAd) {
        this.this$0 = sDMMyOfferInterstitialAd;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$700 = SDMMyOfferInterstitialAd.access$700(this.this$0);
        SDMMyOfferInterstitialAd.access$800(this.this$0, bVarAccess$700);
        if (adError != null) {
            adError.getErrorInfo();
        }
        synchronized (SDMMyOfferInterstitialAd.access$900(this.this$0)) {
            SDMMyOfferInterstitialAd.access$302(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new p(this, bVarAccess$700, adError));
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.k1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$000 = SDMMyOfferInterstitialAd.access$000(this.this$0);
        SDMMyOfferInterstitialAd.access$100(this.this$0, bVarAccess$000);
        synchronized (SDMMyOfferInterstitialAd.access$200(this.this$0)) {
            SDMMyOfferInterstitialAd.access$302(this.this$0, false);
            SDMMyOfferInterstitialAd.access$402(this.this$0, dVar);
        }
        com.smartdigimkt.q3.f.a().a(new o(this, bVarAccess$000));
    }
}
