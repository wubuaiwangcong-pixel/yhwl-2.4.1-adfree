package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class r implements Runnable {
    final /* synthetic */ SDMInterstitialAd this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;
    final /* synthetic */ AdError val$loadingError;

    public r(SDMInterstitialAd sDMInterstitialAd, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$0 = sDMInterstitialAd;
        this.val$latencyTrace = bVar;
        this.val$loadingError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMInterstitialAd.access$1600(this.this$0, this.val$latencyTrace, "failure", this.val$loadingError);
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdLoadFail(this.val$loadingError);
        }
    }
}
