package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class u implements Runnable {
    final /* synthetic */ v this$1;
    final /* synthetic */ AdError val$adError;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public u(v vVar, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$1 = vVar;
        this.val$latencyTrace = bVar;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferNative.access$1200(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMMyOfferNative.access$400(this.this$1.this$0) != null) {
            SDMMyOfferNative.access$400(this.this$1.this$0).onAdLoadFail(this.val$adError);
        }
    }
}
