package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class g0 implements Runnable {
    final /* synthetic */ i0 this$2;
    final /* synthetic */ AdError val$adError;
    final /* synthetic */ com.smartdigimkt.h3.b val$callbackTrace;
    final /* synthetic */ String val$requestId;

    public g0(i0 i0Var, String str, com.smartdigimkt.h3.b bVar, AdError adError) {
        this.this$2 = i0Var;
        this.val$requestId = str;
        this.val$callbackTrace = bVar;
        this.val$adError = adError;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMSplashAd.access$1500(this.this$2.this$1.this$0, (com.smartdigimkt.e1.d) null, this.val$requestId, this.val$callbackTrace);
        SDMSplashAd.access$1600(this.this$2.this$1.this$0, this.val$callbackTrace, "failure", this.val$adError);
        if (SDMSplashAd.access$100(this.this$2.this$1.this$0) != null) {
            SDMSplashAd.access$100(this.this$2.this$1.this$0).onAdLoadFail(this.val$adError);
        }
    }
}
