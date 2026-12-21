package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMMyOfferBannerView this$0;

    public h(SDMMyOfferBannerView sDMMyOfferBannerView) {
        this.this$0 = sDMMyOfferBannerView;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$300;
        boolean zAccess$400;
        synchronized (SDMMyOfferBannerView.access$200(this.this$0)) {
            bVarAccess$300 = SDMMyOfferBannerView.access$300(this.this$0);
            zAccess$400 = SDMMyOfferBannerView.access$400(this.this$0);
            SDMMyOfferBannerView.access$502(this.this$0, false);
        }
        SDMMyOfferBannerView.access$700(this.this$0, bVarAccess$300);
        if (zAccess$400) {
            SDMMyOfferBannerView.access$900(this.this$0, bVarAccess$300, "failure", adError);
            return;
        }
        com.smartdigimkt.q3.f.a().a(new g(this, bVarAccess$300, adError, zAccess$400));
        if (SDMMyOfferBannerView.access$1100(this.this$0) == null || !SDMMyOfferBannerView.access$1200(this.this$0) || SDMMyOfferBannerView.access$1300(this.this$0).e) {
            return;
        }
        SDMMyOfferBannerView.access$1300(this.this$0).b();
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.k1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$300;
        boolean zAccess$400;
        synchronized (SDMMyOfferBannerView.access$200(this.this$0)) {
            try {
                bVarAccess$300 = SDMMyOfferBannerView.access$300(this.this$0);
                zAccess$400 = SDMMyOfferBannerView.access$400(this.this$0);
                SDMMyOfferBannerView.access$502(this.this$0, false);
                if (dVar instanceof com.smartdigimkt.k1.a) {
                    SDMMyOfferBannerView.access$602(this.this$0, (com.smartdigimkt.k1.a) dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        SDMMyOfferBannerView.access$700(this.this$0, bVarAccess$300);
        SDMMyOfferBannerView.access$802(this.this$0, true);
        if (zAccess$400) {
            SDMMyOfferBannerView.access$900(this.this$0, bVarAccess$300, "success", (AdError) null);
        } else {
            com.smartdigimkt.q3.f.a().a(new f(this, bVarAccess$300));
        }
    }
}
