package com.smartdigimkt.w;

import android.content.Context;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class i0 implements Runnable {
    final /* synthetic */ SDMMyOfferSplashAd this$0;
    final /* synthetic */ SDMAdRequest val$adRequest;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public i0(SDMMyOfferSplashAd sDMMyOfferSplashAd, com.smartdigimkt.h3.b bVar, SDMAdRequest sDMAdRequest) {
        this.this$0 = sDMMyOfferSplashAd;
        this.val$latencyTrace = bVar;
        this.val$adRequest = sDMAdRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jAccess$300 = SDMMyOfferSplashAd.access$300(this.this$0);
        if (jAccess$300 <= 0) {
            jAccess$300 = 5000;
        }
        h0 h0Var = new h0(this);
        h0Var.startCountDown(jAccess$300);
        com.smartdigimkt.t4.r rVarAccess$1500 = SDMMyOfferSplashAd.access$1500(this.this$0);
        Context contextAccess$1400 = SDMMyOfferSplashAd.access$1400(this.this$0);
        SDMAdRequest sDMAdRequest = this.val$adRequest;
        com.smartdigimkt.h3.b bVar = this.val$latencyTrace;
        rVarAccess$1500.getClass();
        com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.t4.q(rVarAccess$1500, bVar, contextAccess$1400, 0, sDMAdRequest, h0Var));
    }
}
