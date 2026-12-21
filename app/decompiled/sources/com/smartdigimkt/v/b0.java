package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMRewardedVideoAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b0 implements com.smartdigimkt.j1.a, com.smartdigimkt.j1.g {
    final /* synthetic */ SDMRewardedVideoAd this$0;

    public b0(SDMRewardedVideoAd sDMRewardedVideoAd) {
        this.this$0 = sDMRewardedVideoAd;
    }

    public void onAdClick(com.smartdigimkt.j1.w wVar) {
        SDMRewardedVideoAd.access$1900(this.this$0, "click", "success", "");
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onAdClick();
        }
    }

    public void onAdClosed() {
        SDMRewardedVideoAd.access$2400(this.this$0, "close", "success", "");
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onAdClose();
        }
    }

    public void onAdShow(com.smartdigimkt.j1.w wVar) {
        SDMRewardedVideoAd.access$1700(this.this$0, "impression", "success", "");
        SDMRewardedVideoAd.access$1800(this.this$0, "play_start", "success", "");
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onAdPlayStart();
        }
    }

    public void onDeeplinkCallback(boolean z) {
        SDMRewardedVideoAd.access$2500(this.this$0, "deeplink", z ? "success" : "fail", "");
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onDeeplinkCallback(z);
        }
    }

    public void onRewardTaskFirst() {
        SDMRewardedVideoAd.access$2200(this.this$0, "rewarded", "success", "taskType=1");
        SDMRewardedVideoAd.access$2300(this.this$0, 1);
    }

    public void onRewarded() {
        SDMRewardedVideoAd.access$2100(this.this$0, "rewarded", "success", "");
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onAdReward();
        }
    }

    public void onShowFailed(com.smartdigimkt.h0.g gVar) {
        String str = gVar != null ? gVar.b : "";
        SDMRewardedVideoAd.access$2600(this.this$0, "show_failed", "fail", gVar != null ? gVar.a() : "", new com.smartdigimkt.z3.a(gVar != null ? gVar.a : "", str));
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onAdPlayFailed(com.smartdigimkt.z3.b.a("20002", str));
        }
    }

    public void onVideoAdPlayEnd() {
        SDMRewardedVideoAd.access$2000(this.this$0, "play_end", "success", "");
        if (SDMRewardedVideoAd.access$900(this.this$0) != null) {
            SDMRewardedVideoAd.access$900(this.this$0).onAdPlayEnd();
        }
    }

    public void onVideoAdPlayStart() {
    }
}
