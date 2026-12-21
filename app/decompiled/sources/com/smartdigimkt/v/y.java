package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMRewardedVideoAd;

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
        SDMRewardedVideoAd.access$1400(this.this$1.this$0, (com.smartdigimkt.e1.d) null, (String) null, this.val$latencyTrace);
        SDMRewardedVideoAd.access$1500(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMRewardedVideoAd.access$900(this.this$1.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$1.this$0).onAdLoadFail(this.val$adError);
        }
    }
}
