package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class f implements Runnable {
    final /* synthetic */ h this$1;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;
    final /* synthetic */ com.smartdigimkt.e1.d val$loadedAd;

    public f(h hVar, com.smartdigimkt.e1.d dVar, com.smartdigimkt.h3.b bVar) {
        this.this$1 = hVar;
        this.val$loadedAd = dVar;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMBannerView.access$1100(this.this$1.this$0, this.val$loadedAd, (String) null, this.val$latencyTrace);
        SDMBannerView.access$1200(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMBannerView.access$100(this.this$1.this$0) != null) {
            SDMBannerView.access$100(this.this$1.this$0).onAdLoaded();
        }
        this.this$1.this$0.controlShow();
    }
}
