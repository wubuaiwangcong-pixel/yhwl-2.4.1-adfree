package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class p implements Runnable {
    final /* synthetic */ q this$1;
    final /* synthetic */ AdError val$adError;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public p(q qVar, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$1 = qVar;
        this.val$latencyTrace = bVar;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMInterstitialAd.access$1400(this.this$1.this$0, (com.smartdigimkt.e1.d) null, (String) null, this.val$latencyTrace);
        SDMInterstitialAd.access$1500(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMInterstitialAd.access$900(this.this$1.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$1.this$0).onAdLoadFail(this.val$adError);
        }
    }
}
