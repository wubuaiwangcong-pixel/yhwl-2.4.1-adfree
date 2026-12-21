package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class g0 implements Runnable {
    final /* synthetic */ h0 this$2;

    public g0(h0 h0Var) {
        this.this$2 = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i0 i0Var = this.this$2.this$1;
        SDMMyOfferSplashAd.access$1300(i0Var.this$0, i0Var.val$latencyTrace, "timeout", (AdError) null);
        if (SDMMyOfferSplashAd.access$100(this.this$2.this$1.this$0) != null) {
            SDMMyOfferSplashAd.access$100(this.this$2.this$1.this$0).onAdLoadTimeout();
        }
    }
}
