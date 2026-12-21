package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class n implements com.smartdigimkt.j1.a {
    final /* synthetic */ SDMMyOfferBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public n(SDMMyOfferBannerView sDMMyOfferBannerView, boolean z) {
        this.this$0 = sDMMyOfferBannerView;
        this.val$currentRefreshStatus = z;
    }

    public void onAdClick(com.smartdigimkt.j1.w wVar) {
        if (SDMMyOfferBannerView.access$2100(this.this$0) != null) {
            SDMMyOfferBannerView.access$2100(this.this$0).onBannerClicked();
        }
    }

    public void onAdClosed() {
        if (SDMMyOfferBannerView.access$2100(this.this$0) != null) {
            SDMMyOfferBannerView.access$2100(this.this$0).onBannerClose();
        }
    }

    public void onAdShow(com.smartdigimkt.j1.w wVar) {
        if (SDMMyOfferBannerView.access$2100(this.this$0) != null) {
            SDMMyOfferBannerView.access$2100(this.this$0).onBannerShow(this.val$currentRefreshStatus);
        }
    }

    public void onDeeplinkCallback(boolean z) {
        if (SDMMyOfferBannerView.access$2100(this.this$0) != null) {
            SDMMyOfferBannerView.access$2100(this.this$0).onDeeplinkCallback(z);
        }
    }

    public void onShowFailed(com.smartdigimkt.h0.g gVar) {
    }
}
