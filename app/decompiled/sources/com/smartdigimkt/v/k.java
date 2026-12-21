package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k implements Runnable {
    final /* synthetic */ SDMBannerView this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public k(SDMBannerView sDMBannerView, com.smartdigimkt.h3.b bVar) {
        this.this$0 = sDMBannerView;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMBannerView.access$1200(this.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMBannerView.access$100(this.this$0) != null) {
            SDMBannerView.access$100(this.this$0).onAdLoaded();
        }
    }
}
