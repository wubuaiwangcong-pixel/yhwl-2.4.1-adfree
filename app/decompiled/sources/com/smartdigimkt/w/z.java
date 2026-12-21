package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class z implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMMyOfferRewardedVideoAd this$0;

    public z(SDMMyOfferRewardedVideoAd sDMMyOfferRewardedVideoAd) {
        this.this$0 = sDMMyOfferRewardedVideoAd;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$700 = SDMMyOfferRewardedVideoAd.access$700(this.this$0);
        SDMMyOfferRewardedVideoAd.access$800(this.this$0, bVarAccess$700);
        synchronized (SDMMyOfferRewardedVideoAd.access$900(this.this$0)) {
            SDMMyOfferRewardedVideoAd.access$302(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new y(this, bVarAccess$700, adError));
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.k1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$000 = SDMMyOfferRewardedVideoAd.access$000(this.this$0);
        SDMMyOfferRewardedVideoAd.access$100(this.this$0, bVarAccess$000);
        synchronized (SDMMyOfferRewardedVideoAd.access$200(this.this$0)) {
            SDMMyOfferRewardedVideoAd.access$302(this.this$0, false);
            SDMMyOfferRewardedVideoAd.access$402(this.this$0, dVar);
        }
        com.smartdigimkt.q3.f.a().a(new x(this, bVarAccess$000));
    }
}
