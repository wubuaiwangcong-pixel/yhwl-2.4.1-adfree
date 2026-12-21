package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMInterstitialAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class s implements com.smartdigimkt.j1.a, com.smartdigimkt.j1.g {
    final /* synthetic */ SDMInterstitialAd this$0;

    public s(SDMInterstitialAd sDMInterstitialAd) {
        this.this$0 = sDMInterstitialAd;
    }

    public void onAdClick(com.smartdigimkt.j1.w wVar) {
        SDMInterstitialAd.access$1800(this.this$0, "click", "success", "");
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdClick();
        }
    }

    public void onAdClosed() {
        SDMInterstitialAd.access$2200(this.this$0, "close", "success", "");
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdClose();
        }
    }

    public void onAdShow(com.smartdigimkt.j1.w wVar) {
        SDMInterstitialAd.access$1700(this.this$0, "impression", "success", "");
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdShow();
        }
    }

    public void onDeeplinkCallback(boolean z) {
        SDMInterstitialAd.access$2300(this.this$0, "deeplink", z ? "success" : "fail", "");
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onDeeplinkCallback(z);
        }
    }

    public void onRewarded() {
        SDMInterstitialAd.access$2100(this.this$0, "rewarded", "success", "");
    }

    public void onShowFailed(com.smartdigimkt.h0.g gVar) {
        String str = gVar != null ? gVar.b : "";
        SDMInterstitialAd.access$2400(this.this$0, "show_failed", "fail", gVar != null ? gVar.a() : "", new com.smartdigimkt.z3.a(gVar != null ? gVar.a : "", str));
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdShowFail(com.smartdigimkt.z3.b.a("20002", str));
        }
    }

    public void onVideoAdPlayEnd() {
        SDMInterstitialAd.access$2000(this.this$0, "play_end", "success", "");
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdVideoEnd();
        }
    }

    public void onVideoAdPlayStart() {
        SDMInterstitialAd.access$1900(this.this$0, "play_start", "success", "");
        if (SDMInterstitialAd.access$900(this.this$0) != null) {
            SDMInterstitialAd.access$900(this.this$0).onAdVideoStart();
        }
    }
}
