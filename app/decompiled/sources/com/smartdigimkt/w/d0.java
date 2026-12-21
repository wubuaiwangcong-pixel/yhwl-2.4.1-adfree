package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d0 implements Runnable {
    final /* synthetic */ SDMMyOfferSplashAd this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public d0(SDMMyOfferSplashAd sDMMyOfferSplashAd, com.smartdigimkt.h3.b bVar) {
        this.this$0 = sDMMyOfferSplashAd;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferSplashAd.access$200(this.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMMyOfferSplashAd.access$100(this.this$0) != null) {
            SDMMyOfferSplashAd.access$100(this.this$0).onAdLoaded(false);
        }
    }
}
