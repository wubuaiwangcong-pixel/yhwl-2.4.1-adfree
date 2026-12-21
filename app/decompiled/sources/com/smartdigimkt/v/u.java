package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMNative;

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
        SDMNative.access$1600(this.this$1.this$0, (com.smartdigimkt.e1.d) null, (String) null, this.val$latencyTrace);
        SDMNative.access$1700(this.this$1.this$0, this.val$latencyTrace, "failure", this.val$adError);
        if (SDMNative.access$500(this.this$1.this$0) != null) {
            SDMNative.access$500(this.this$1.this$0).onAdLoadFail(this.val$adError);
        }
    }
}
