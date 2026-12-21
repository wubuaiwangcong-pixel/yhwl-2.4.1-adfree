package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class x implements Runnable {
    final /* synthetic */ z this$1;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public x(z zVar, com.smartdigimkt.h3.b bVar) {
        this.this$1 = zVar;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferRewardedVideoAd.access$500(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$1.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$1.this$0).onAdLoaded();
        }
    }
}
