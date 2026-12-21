package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMRewardedVideoAd;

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
        SDMRewardedVideoAd sDMRewardedVideoAd = this.this$1.this$0;
        SDMRewardedVideoAd.access$700(sDMRewardedVideoAd, SDMRewardedVideoAd.access$600(sDMRewardedVideoAd), (String) null, this.val$latencyTrace);
        SDMRewardedVideoAd.access$800(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMRewardedVideoAd.access$900(this.this$1.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$1.this$0).onAdLoaded();
        }
    }
}
