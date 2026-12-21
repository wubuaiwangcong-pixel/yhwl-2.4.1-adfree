package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e0 implements Runnable {
    final /* synthetic */ h0 this$2;
    final /* synthetic */ com.smartdigimkt.h3.b val$callbackTrace;
    final /* synthetic */ boolean val$isTimeout;

    public e0(h0 h0Var, boolean z, com.smartdigimkt.h3.b bVar) {
        this.this$2 = h0Var;
        this.val$isTimeout = z;
        this.val$callbackTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMMyOfferSplashAd.access$800(this.this$2.this$1.this$0, this.val$callbackTrace, this.val$isTimeout ? "timeout" : "success", (AdError) null);
        if (SDMMyOfferSplashAd.access$100(this.this$2.this$1.this$0) != null) {
            SDMMyOfferSplashAd.access$100(this.this$2.this$1.this$0).onAdLoaded(this.val$isTimeout);
        }
    }
}
