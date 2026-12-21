package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e0 implements Runnable {
    final /* synthetic */ SDMSplashAd this$0;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public e0(SDMSplashAd sDMSplashAd, com.smartdigimkt.h3.b bVar) {
        this.this$0 = sDMSplashAd;
        this.val$latencyTrace = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMSplashAd.access$200(this.this$0, this.val$latencyTrace, "success", (AdError) null);
        if (SDMSplashAd.access$100(this.this$0) != null) {
            SDMSplashAd.access$100(this.this$0).onAdLoaded(false);
        }
    }
}
