package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements Runnable {
    final /* synthetic */ e this$1;

    public b(e eVar) {
        this.this$1 = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SDMBannerView.access$200(this.this$1.this$0);
        if (SDMBannerView.access$100(this.this$1.this$0) != null) {
            SDMBannerView.access$100(this.this$1.this$0).onAdShow();
        }
    }
}
