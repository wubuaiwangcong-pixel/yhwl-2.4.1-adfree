package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class n implements com.smartdigimkt.j1.a {
    final /* synthetic */ SDMBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public n(SDMBannerView sDMBannerView, boolean z) {
        this.this$0 = sDMBannerView;
        this.val$currentRefreshStatus = z;
    }

    public void onAdClick(com.smartdigimkt.j1.w wVar) {
        if (SDMBannerView.access$2500(this.this$0) != null) {
            SDMBannerView.access$2500(this.this$0).onBannerClicked();
        }
    }

    public void onAdClosed() {
        if (SDMBannerView.access$2500(this.this$0) != null) {
            SDMBannerView.access$2500(this.this$0).onBannerClose();
        }
    }

    public void onAdShow(com.smartdigimkt.j1.w wVar) {
        if (SDMBannerView.access$2500(this.this$0) != null) {
            SDMBannerView.access$2500(this.this$0).onBannerShow(this.val$currentRefreshStatus);
        }
    }

    public void onDeeplinkCallback(boolean z) {
        if (SDMBannerView.access$2500(this.this$0) != null) {
            SDMBannerView.access$2500(this.this$0).onDeeplinkCallback(z);
        }
    }

    public void onShowFailed(com.smartdigimkt.h0.g gVar) {
        SDMBannerView.access$1300(this.this$0, "show_failed", "fail", new com.smartdigimkt.z3.a(gVar != null ? gVar.a : "", gVar != null ? gVar.b : ""));
    }
}
