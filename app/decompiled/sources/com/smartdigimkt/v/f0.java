package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class f0 implements Runnable {
    final /* synthetic */ i0 this$2;
    final /* synthetic */ com.smartdigimkt.h3.b val$callbackTrace;
    final /* synthetic */ boolean val$isTimeout;
    final /* synthetic */ String val$requestId;

    public f0(i0 i0Var, String str, com.smartdigimkt.h3.b bVar, boolean z) {
        this.this$2 = i0Var;
        this.val$requestId = str;
        this.val$callbackTrace = bVar;
        this.val$isTimeout = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMSplashAd sDMSplashAd = this.this$2.this$1.this$0;
        SDMSplashAd.access$1000(sDMSplashAd, SDMSplashAd.access$900(sDMSplashAd), this.val$requestId, this.val$callbackTrace);
        SDMSplashAd.access$1100(this.this$2.this$1.this$0, this.val$callbackTrace, this.val$isTimeout ? "timeout" : "success", (AdError) null);
        if (SDMSplashAd.access$100(this.this$2.this$1.this$0) != null) {
            SDMSplashAd.access$100(this.this$2.this$1.this$0).onAdLoaded(this.val$isTimeout);
        }
    }
}
