package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class q implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMInterstitialAd this$0;

    public q(SDMInterstitialAd sDMInterstitialAd) {
        this.this$0 = sDMInterstitialAd;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$1000 = SDMInterstitialAd.access$1000(this.this$0);
        SDMInterstitialAd.access$1100(this.this$0, bVarAccess$1000);
        SDMInterstitialAd.access$1200(this.this$0, "request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (SDMInterstitialAd.access$1300(this.this$0)) {
            SDMInterstitialAd.access$302(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new p(this, bVarAccess$1000, adError));
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.e1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$000 = SDMInterstitialAd.access$000(this.this$0);
        SDMInterstitialAd.access$100(this.this$0, bVarAccess$000);
        synchronized (SDMInterstitialAd.access$200(this.this$0)) {
            SDMInterstitialAd.access$302(this.this$0, false);
            SDMInterstitialAd.access$402(this.this$0, dVar);
        }
        SDMInterstitialAd.access$500(this.this$0, "request_result", "success", "");
        com.smartdigimkt.q3.f.a().a(new o(this, bVarAccess$000));
    }
}
