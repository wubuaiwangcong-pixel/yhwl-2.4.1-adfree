package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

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
        SDMInterstitialAd sDMInterstitialAd = this.this$1.this$0;
        SDMInterstitialAd.access$700(sDMInterstitialAd, SDMInterstitialAd.access$600(sDMInterstitialAd), (String) null, this.val$latencyTrace);
        SDMInterstitialAd.access$800(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMInterstitialAd.access$900(this.this$1.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$1.this$0).onAdLoaded();
        }
    }
}
