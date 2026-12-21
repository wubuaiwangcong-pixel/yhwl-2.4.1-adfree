package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMNative;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class t implements Runnable {
    final /* synthetic */ v this$1;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;
    final /* synthetic */ com.smartdigimkt.e1.d val$ownBaseAd;

    public t(v vVar, com.smartdigimkt.e1.d dVar, com.smartdigimkt.h3.b bVar) {
        this.this$1 = vVar;
        this.val$ownBaseAd = dVar;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!(this.val$ownBaseAd instanceof com.smartdigimkt.e1.g)) {
            com.smartdigimkt.z3.a aVarA = com.smartdigimkt.z3.b.a("20001", "Ad is loaded but not match type.");
            SDMNative.access$1000(this.this$1.this$0, this.val$ownBaseAd, (String) null, this.val$latencyTrace);
            SDMNative.access$1100(this.this$1.this$0, this.val$latencyTrace, "failure", aVarA);
            if (SDMNative.access$500(this.this$1.this$0) != null) {
                SDMNative.access$500(this.this$1.this$0).onAdLoadFail(aVarA);
                return;
            }
            return;
        }
        if (SDMNative.access$500(this.this$1.this$0) != null) {
            try {
                SDMNative.access$602(this.this$1.this$0, new com.smartdigimkt.t4.x(this.val$ownBaseAd));
            } catch (Error e) {
                SDMNative.access$700(this.this$1.this$0, this.val$latencyTrace);
                throw e;
            } catch (RuntimeException e2) {
                SDMNative.access$700(this.this$1.this$0, this.val$latencyTrace);
                throw e2;
            }
        }
        SDMNative.access$800(this.this$1.this$0, this.val$ownBaseAd, (String) null, this.val$latencyTrace);
        SDMNative.access$900(this.this$1.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMNative.access$500(this.this$1.this$0) != null) {
            SDMNative.access$500(this.this$1.this$0).onAdLoaded(SDMNative.access$600(this.this$1.this$0));
        }
    }
}
