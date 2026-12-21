package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMBannerView this$0;

    public h(SDMBannerView sDMBannerView) {
        this.this$0 = sDMBannerView;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$400;
        boolean zAccess$500;
        synchronized (SDMBannerView.access$300(this.this$0)) {
            bVarAccess$400 = SDMBannerView.access$400(this.this$0);
            zAccess$500 = SDMBannerView.access$500(this.this$0);
            SDMBannerView.access$602(this.this$0, false);
        }
        SDMBannerView.access$900(this.this$0, bVarAccess$400);
        SDMBannerView.access$1300(this.this$0, "request_result", "fail", adError);
        if (zAccess$500) {
            SDMBannerView.access$1100(this.this$0, (com.smartdigimkt.e1.d) null, (String) null, bVarAccess$400);
            SDMBannerView.access$1200(this.this$0, bVarAccess$400, "failure", adError);
            return;
        }
        com.smartdigimkt.q3.f.a().a(new g(this, bVarAccess$400, adError, zAccess$500));
        if (SDMBannerView.access$1500(this.this$0) == null || !SDMBannerView.access$1600(this.this$0) || SDMBannerView.access$1700(this.this$0).e) {
            return;
        }
        SDMBannerView.access$1700(this.this$0).b();
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.e1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$400;
        boolean zAccess$500;
        synchronized (SDMBannerView.access$300(this.this$0)) {
            try {
                bVarAccess$400 = SDMBannerView.access$400(this.this$0);
                zAccess$500 = SDMBannerView.access$500(this.this$0);
                SDMBannerView.access$602(this.this$0, false);
                if (dVar instanceof com.smartdigimkt.e1.a) {
                    if (zAccess$500) {
                        SDMBannerView.access$802(this.this$0, (com.smartdigimkt.e1.a) dVar);
                    } else {
                        SDMBannerView.access$702(this.this$0, (com.smartdigimkt.e1.a) dVar);
                    }
                }
                SDMBannerView.access$000(this.this$0, "request_result", "success");
            } catch (Throwable th) {
                throw th;
            }
        }
        SDMBannerView.access$900(this.this$0, bVarAccess$400);
        SDMBannerView.access$1002(this.this$0, true);
        if (!zAccess$500) {
            com.smartdigimkt.q3.f.a().a(new f(this, dVar, bVarAccess$400));
        } else {
            SDMBannerView.access$1100(this.this$0, dVar, (String) null, bVarAccess$400);
            SDMBannerView.access$1200(this.this$0, bVarAccess$400, "success", (AdError) null);
        }
    }
}
