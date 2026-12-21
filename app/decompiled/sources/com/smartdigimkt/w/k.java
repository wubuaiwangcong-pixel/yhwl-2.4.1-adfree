package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k implements Runnable {
    final /* synthetic */ SDMMyOfferBannerView this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public k(SDMMyOfferBannerView sDMMyOfferBannerView, com.smartdigimkt.h3.b bVar) {
        this.this$0 = sDMMyOfferBannerView;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferBannerView.access$900(this.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMMyOfferBannerView.access$000(this.this$0) != null) {
            SDMMyOfferBannerView.access$000(this.this$0).onAdLoaded();
        }
    }
}
