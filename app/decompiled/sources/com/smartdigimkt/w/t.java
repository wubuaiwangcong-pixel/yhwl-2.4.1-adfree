package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class t implements Runnable {
    final /* synthetic */ v this$1;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;
    final /* synthetic */ com.smartdigimkt.k1.d val$ownBaseAd;

    public t(v vVar, com.smartdigimkt.k1.d dVar, com.smartdigimkt.h3.b bVar) {
        this.this$1 = vVar;
        this.val$ownBaseAd = dVar;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!(this.val$ownBaseAd instanceof com.smartdigimkt.k1.l)) {
            com.smartdigimkt.z3.a aVarA = com.smartdigimkt.z3.b.a("20001", "Ad is loaded but not match type.");
            SDMMyOfferNative.access$800(this.this$1.this$0, this.val$latencyTrace, "failure", aVarA);
            if (SDMMyOfferNative.access$400(this.this$1.this$0) != null) {
                SDMMyOfferNative.access$400(this.this$1.this$0).onAdLoadFail(aVarA);
                return;
            }
            return;
        }
        if (SDMMyOfferNative.access$400(this.this$1.this$0) != null) {
            try {
                SDMMyOfferNative.access$502(this.this$1.this$0, new com.smartdigimkt.t4.u(this.val$ownBaseAd));
            } catch (Error e) {
                SDMMyOfferNative.access$600(this.this$1.this$0, this.val$latencyTrace);
                throw e;
            } catch (RuntimeException e2) {
                SDMMyOfferNative.access$600(this.this$1.this$0, this.val$latencyTrace);
                throw e2;
            }
        }
        SDMMyOfferNative.access$700(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMMyOfferNative.access$400(this.this$1.this$0) != null) {
            SDMMyOfferNative.access$400(this.this$1.this$0).onAdLoaded(SDMMyOfferNative.access$500(this.this$1.this$0));
        }
    }
}
