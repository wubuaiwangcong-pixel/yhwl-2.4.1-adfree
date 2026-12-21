package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c implements Runnable {
    final /* synthetic */ e this$1;

    public c(e eVar) {
        this.this$1 = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (SDMBannerView.access$100(this.this$1.this$0) != null) {
            SDMBannerView.access$100(this.this$1.this$0).onAdClose();
        }
    }
}
