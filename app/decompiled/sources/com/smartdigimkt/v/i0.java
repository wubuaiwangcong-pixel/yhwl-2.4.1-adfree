package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class i0 extends com.smartdigimkt.t4.c {
    final /* synthetic */ j0 this$1;

    public i0(j0 j0Var) {
        this.this$1 = j0Var;
    }

    @Override // com.smartdigimkt.t4.c
    public void onAdLoadFail(String str, AdError adError) {
        j0 j0Var = this.this$1;
        com.smartdigimkt.h3.b bVar = j0Var.val$latencyTrace;
        SDMSplashAd.access$1200(j0Var.this$0, bVar);
        SDMSplashAd.access$1300(this.this$1.this$0, "request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (SDMSplashAd.access$1400(this.this$1.this$0)) {
            SDMSplashAd.access$602(this.this$1.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new g0(this, str, bVar, adError));
    }

    @Override // com.smartdigimkt.t4.c
    public void onTimeout(String str) {
        SDMSplashAd.access$1700(this.this$1.this$0, "request_result", "timeout", "");
        j0 j0Var = this.this$1;
        SDMSplashAd.access$1800(j0Var.this$0, j0Var.val$latencyTrace);
        com.smartdigimkt.q3.f.a().a(new h0(this, str));
    }

    @Override // com.smartdigimkt.t4.c
    public void onAdLoaded(String str, boolean z, com.smartdigimkt.e1.d dVar) {
        j0 j0Var = this.this$1;
        com.smartdigimkt.h3.b bVar = j0Var.val$latencyTrace;
        SDMSplashAd.access$400(j0Var.this$0, bVar);
        synchronized (SDMSplashAd.access$500(this.this$1.this$0)) {
            SDMSplashAd.access$602(this.this$1.this$0, false);
            SDMSplashAd.access$702(this.this$1.this$0, dVar);
        }
        SDMSplashAd.access$800(this.this$1.this$0, "request_result", "success", "");
        com.smartdigimkt.q3.f.a().a(new f0(this, str, bVar, z));
    }
}
