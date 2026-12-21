package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class g implements Runnable {
    final /* synthetic */ h this$1;
    final /* synthetic */ AdError val$adError;
    final /* synthetic */ boolean val$isRefreshLoad;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public g(h hVar, com.smartdigimkt.h3.b bVar, AdError adError, boolean z) {
        this.this$1 = hVar;
        this.val$latencyTrace = bVar;
        this.val$adError = adError;
        this.val$isRefreshLoad = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferBannerView.access$900(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMMyOfferBannerView.access$000(this.this$1.this$0) == null || !SDMMyOfferBannerView.access$1000(this.this$1.this$0) || this.val$isRefreshLoad) {
            return;
        }
        SDMMyOfferBannerView.access$000(this.this$1.this$0).onAdLoadFail(this.val$adError);
    }
}
