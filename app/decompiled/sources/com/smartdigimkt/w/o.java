package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class o implements Runnable {
    final /* synthetic */ q this$1;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public o(q qVar, com.smartdigimkt.h3.b bVar) {
        this.this$1 = qVar;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferInterstitialAd.access$500(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMMyOfferInterstitialAd.access$600(this.this$1.this$0) != null) {
            SDMMyOfferInterstitialAd.access$600(this.this$1.this$0).onAdLoaded();
        }
    }
}
