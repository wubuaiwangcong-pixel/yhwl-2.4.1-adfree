package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class m implements Runnable {
    final /* synthetic */ SDMBannerView this$0;
    final /* synthetic */ boolean val$currentRefreshStatus;

    public m(SDMBannerView sDMBannerView, boolean z) {
        this.this$0 = sDMBannerView;
        this.val$currentRefreshStatus = z;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:4:0x0007, B:6:0x000f, B:8:0x0018, B:10:0x0021, B:13:0x002a, B:15:0x0032, B:21:0x003e, B:33:0x0081, B:35:0x0089, B:36:0x0092, B:24:0x0046, B:25:0x0058, B:27:0x0060, B:29:0x0068, B:31:0x0079, B:38:0x0094, B:39:0x0099), top: B:43:0x0007 }] */
    @Override // java.lang.Runnable
    public void run() {
        synchronized (SDMBannerView.access$1500(this.this$0)) {
            try {
                if (!SDMBannerView.access$1400(this.this$0)) {
                    SDMBannerView.access$2100(this.this$0);
                    return;
                }
                com.smartdigimkt.e1.a aVarAccess$1800 = SDMBannerView.access$1800(this.this$0);
                boolean z = true;
                if (aVarAccess$1800 != null) {
                    if (aVarAccess$1800 != SDMBannerView.access$800(this.this$0) || SDMBannerView.access$1600(this.this$0)) {
                        SDMBannerView.access$1402(this.this$0, false);
                        com.smartdigimkt.q3.f.a().a(new l(this, aVarAccess$1800));
                    } else {
                        if (!SDMBannerView.access$2000(this.this$0) || !this.this$0.isShown()) {
                            z = false;
                        }
                        SDMBannerView.access$2100(this.this$0);
                        if (z) {
                            if (SDMBannerView.access$1700(this.this$0) != null) {
                                SDMBannerView.access$1700(this.this$0).b();
                            }
                        }
                    }
                } else if (SDMBannerView.access$2200(this.this$0) && SDMBannerView.access$1500(this.this$0) != null) {
                    SDMBannerView sDMBannerView = this.this$0;
                    SDMBannerView.access$2400(sDMBannerView, 1, SDMBannerView.access$2300(sDMBannerView));
                    if (SDMBannerView.access$2000(this.this$0) && this.this$0.isShown()) {
                        if (SDMBannerView.access$1700(this.this$0) != null) {
                            SDMBannerView.access$1700(this.this$0).b();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
