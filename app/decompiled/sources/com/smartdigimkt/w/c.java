package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c implements Runnable {
    final /* synthetic */ e this$1;

    public c(e eVar) {
        this.this$1 = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (SDMMyOfferBannerView.access$000(this.this$1.this$0) != null) {
            SDMMyOfferBannerView.access$000(this.this$1.this$0).onAdClose();
        }
    }
}
