package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h0 implements Runnable {
    final /* synthetic */ i0 this$2;
    final /* synthetic */ String val$requestId;

    public h0(i0 i0Var, String str) {
        this.this$2 = i0Var;
        this.val$requestId = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        j0 j0Var = this.this$2.this$1;
        SDMSplashAd.access$1900(j0Var.this$0, (com.smartdigimkt.e1.d) null, this.val$requestId, j0Var.val$latencyTrace);
        j0 j0Var2 = this.this$2.this$1;
        SDMSplashAd.access$2000(j0Var2.this$0, j0Var2.val$latencyTrace, "timeout", (AdError) null);
        if (SDMSplashAd.access$100(this.this$2.this$1.this$0) != null) {
            SDMSplashAd.access$100(this.this$2.this$1.this$0).onAdLoadTimeout();
        }
    }
}
