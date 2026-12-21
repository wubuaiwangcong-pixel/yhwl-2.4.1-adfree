package com.smartdigimkt.v;

import android.content.Context;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMSplashAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j0 implements Runnable {
    final /* synthetic */ SDMSplashAd this$0;
    final /* synthetic */ SDMAdRequest val$adRequest;
    final /* synthetic */ com.smartdigimkt.h3.b val$latencyTrace;

    public j0(SDMSplashAd sDMSplashAd, com.smartdigimkt.h3.b bVar, SDMAdRequest sDMAdRequest) {
        this.this$0 = sDMSplashAd;
        this.val$latencyTrace = bVar;
        this.val$adRequest = sDMAdRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jAccess$300 = SDMSplashAd.access$300(this.this$0);
        if (jAccess$300 <= 0) {
            jAccess$300 = 5000;
        }
        i0 i0Var = new i0(this);
        i0Var.startCountDown(jAccess$300);
        com.smartdigimkt.t4.n nVarAccess$2200 = SDMSplashAd.access$2200(this.this$0);
        Context contextAccess$2100 = SDMSplashAd.access$2100(this.this$0);
        SDMAdRequest sDMAdRequest = this.val$adRequest;
        com.smartdigimkt.h3.b bVar = this.val$latencyTrace;
        nVarAccess$2200.getClass();
        com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.t4.m(nVarAccess$2200, bVar, contextAccess$2100, 0, sDMAdRequest, i0Var));
    }
}
