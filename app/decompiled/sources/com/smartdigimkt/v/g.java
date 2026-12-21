package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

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
        SDMBannerView.access$1100(this.this$1.this$0, (com.smartdigimkt.e1.d) null, (String) null, this.val$latencyTrace);
        SDMBannerView.access$1200(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMBannerView.access$100(this.this$1.this$0) == null || !SDMBannerView.access$1400(this.this$1.this$0) || this.val$isRefreshLoad) {
            return;
        }
        SDMBannerView.access$100(this.this$1.this$0).onAdLoadFail(this.val$adError);
    }
}
