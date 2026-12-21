package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h0 extends com.smartdigimkt.t4.c {
    final /* synthetic */ i0 this$1;

    public h0(i0 i0Var) {
        this.this$1 = i0Var;
    }

    @Override // com.smartdigimkt.t4.c
    public void onAdLoadFail(String str, AdError adError) {
        i0 i0Var = this.this$1;
        com.smartdigimkt.h3.b bVar = i0Var.val$latencyTrace;
        SDMMyOfferSplashAd.access$900(i0Var.this$0, bVar);
        if (adError != null) {
            adError.getErrorInfo();
        }
        synchronized (SDMMyOfferSplashAd.access$1000(this.this$1.this$0)) {
            SDMMyOfferSplashAd.access$602(this.this$1.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new f0(this, bVar, adError));
    }

    @Override // com.smartdigimkt.t4.c
    public void onTimeout(String str) {
        i0 i0Var = this.this$1;
        SDMMyOfferSplashAd.access$1200(i0Var.this$0, i0Var.val$latencyTrace);
        com.smartdigimkt.q3.f.a().a(new g0(this));
    }

    @Override // com.smartdigimkt.t4.c
    public void onAdLoaded(String str, boolean z, com.smartdigimkt.k1.d dVar) {
        i0 i0Var = this.this$1;
        com.smartdigimkt.h3.b bVar = i0Var.val$latencyTrace;
        SDMMyOfferSplashAd.access$400(i0Var.this$0, bVar);
        synchronized (SDMMyOfferSplashAd.access$500(this.this$1.this$0)) {
            SDMMyOfferSplashAd.access$602(this.this$1.this$0, false);
            SDMMyOfferSplashAd.access$702(this.this$1.this$0, dVar);
        }
        com.smartdigimkt.q3.f.a().a(new e0(this, z, bVar));
    }
}
