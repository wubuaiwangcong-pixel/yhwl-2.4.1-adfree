package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class a0 implements Runnable {
    final /* synthetic */ SDMMyOfferRewardedVideoAd this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;
    final /* synthetic */ AdError val$loadingError;

    public a0(SDMMyOfferRewardedVideoAd sDMMyOfferRewardedVideoAd, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$0 = sDMMyOfferRewardedVideoAd;
        this.val$latencyTrace = bVar;
        this.val$loadingError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferRewardedVideoAd.access$1100(this.this$0, this.val$latencyTrace, "failure", this.val$loadingError);
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdLoadFail(this.val$loadingError);
        }
    }
}
