package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class y implements Runnable {
    final /* synthetic */ z this$1;
    final /* synthetic */ AdError val$adError;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public y(z zVar, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$1 = zVar;
        this.val$latencyTrace = bVar;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferRewardedVideoAd.access$1000(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$1.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$1.this$0).onAdLoadFail(this.val$adError);
        }
    }
}
