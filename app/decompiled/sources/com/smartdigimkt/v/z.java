package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class z implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMRewardedVideoAd this$0;

    public z(SDMRewardedVideoAd sDMRewardedVideoAd) {
        this.this$0 = sDMRewardedVideoAd;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$1000 = SDMRewardedVideoAd.access$1000(this.this$0);
        SDMRewardedVideoAd.access$1100(this.this$0, bVarAccess$1000);
        SDMRewardedVideoAd.access$1200(this.this$0, "request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (SDMRewardedVideoAd.access$1300(this.this$0)) {
            SDMRewardedVideoAd.access$302(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new y(this, bVarAccess$1000, adError));
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.e1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$000 = SDMRewardedVideoAd.access$000(this.this$0);
        SDMRewardedVideoAd.access$100(this.this$0, bVarAccess$000);
        synchronized (SDMRewardedVideoAd.access$200(this.this$0)) {
            SDMRewardedVideoAd.access$302(this.this$0, false);
            SDMRewardedVideoAd.access$402(this.this$0, dVar);
        }
        SDMRewardedVideoAd.access$500(this.this$0, "request_result", "success", "");
        com.smartdigimkt.q3.f.a().a(new x(this, bVarAccess$000));
    }
}
