package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c0 implements Runnable {
    final /* synthetic */ SDMMyOfferSplashAd this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;
    final /* synthetic */ AdError val$loadingError;

    public c0(SDMMyOfferSplashAd sDMMyOfferSplashAd, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$0 = sDMMyOfferSplashAd;
        this.val$latencyTrace = bVar;
        this.val$loadingError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferSplashAd.access$000(this.this$0, this.val$latencyTrace, "failure", this.val$loadingError);
        if (SDMMyOfferSplashAd.access$100(this.this$0) != null) {
            SDMMyOfferSplashAd.access$100(this.this$0).onAdLoadFail(this.val$loadingError);
        }
    }
}
