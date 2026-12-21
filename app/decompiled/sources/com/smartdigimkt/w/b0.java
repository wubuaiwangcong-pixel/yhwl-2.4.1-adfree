package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b0 implements com.smartdigimkt.j1.a, com.smartdigimkt.j1.g {
    final /* synthetic */ SDMMyOfferRewardedVideoAd this$0;

    public b0(SDMMyOfferRewardedVideoAd sDMMyOfferRewardedVideoAd) {
        this.this$0 = sDMMyOfferRewardedVideoAd;
    }

    public void onAdClick(com.smartdigimkt.j1.w wVar) {
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdClick();
        }
    }

    public void onAdClosed() {
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdClose();
        }
    }

    public void onAdShow(com.smartdigimkt.j1.w wVar) {
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdPlayStart();
        }
    }

    public void onDeeplinkCallback(boolean z) {
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onDeeplinkCallback(z);
        }
    }

    public void onRewarded() {
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdReward();
        }
    }

    public void onShowFailed(com.smartdigimkt.h0.g gVar) {
        String str = gVar != null ? gVar.b : "";
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdPlayFailed(com.smartdigimkt.z3.b.a("20002", str));
        }
    }

    public void onVideoAdPlayEnd() {
        if (SDMMyOfferRewardedVideoAd.access$600(this.this$0) != null) {
            SDMMyOfferRewardedVideoAd.access$600(this.this$0).onAdPlayEnd();
        }
    }

    public void onVideoAdPlayStart() {
    }
}
