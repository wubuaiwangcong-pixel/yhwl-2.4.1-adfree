package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class m implements Runnable {
    final /* synthetic */ SDMMyOfferBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public m(SDMMyOfferBannerView sDMMyOfferBannerView, boolean z) {
        this.this$0 = sDMMyOfferBannerView;
        this.val$currentRefreshStatus = z;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0018, B:10:0x0021, B:33:0x0089, B:13:0x0035, B:15:0x003d, B:19:0x0047, B:30:0x0078, B:32:0x0080, B:22:0x004f, B:24:0x0057, B:26:0x005f, B:28:0x0070, B:35:0x008b, B:36:0x0090), top: B:40:0x0007 }] */
    @Override // java.lang.Runnable
    public void run() {
        synchronized (SDMMyOfferBannerView.access$1100(this.this$0)) {
            try {
                if (!SDMMyOfferBannerView.access$1000(this.this$0)) {
                    SDMMyOfferBannerView.access$1700(this.this$0);
                    return;
                }
                com.smartdigimkt.k1.a aVarAccess$1400 = SDMMyOfferBannerView.access$1400(this.this$0);
                boolean z = true;
                if (aVarAccess$1400 != null) {
                    if (SDMMyOfferBannerView.access$1200(this.this$0)) {
                        SDMMyOfferBannerView.access$1002(this.this$0, false);
                        com.smartdigimkt.q3.f.a().a(new l(this, aVarAccess$1400));
                    } else {
                        if (!SDMMyOfferBannerView.access$1600(this.this$0) || !this.this$0.isShown()) {
                            z = false;
                        }
                        SDMMyOfferBannerView.access$1700(this.this$0);
                        if (z) {
                            if (SDMMyOfferBannerView.access$1300(this.this$0) != null) {
                                SDMMyOfferBannerView.access$1300(this.this$0).b();
                            }
                        }
                    }
                } else if (SDMMyOfferBannerView.access$1800(this.this$0) && SDMMyOfferBannerView.access$1100(this.this$0) != null) {
                    SDMMyOfferBannerView sDMMyOfferBannerView = this.this$0;
                    SDMMyOfferBannerView.access$2000(sDMMyOfferBannerView, 1, SDMMyOfferBannerView.access$1900(sDMMyOfferBannerView));
                    if (SDMMyOfferBannerView.access$1600(this.this$0) && this.this$0.isShown()) {
                        if (SDMMyOfferBannerView.access$1300(this.this$0) != null) {
                            SDMMyOfferBannerView.access$1300(this.this$0).b();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
