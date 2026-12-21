package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d implements Runnable {
    final /* synthetic */ e this$1;
    final /* synthetic */ boolean val$isSuccess;

    public d(e eVar, boolean z) {
        this.this$1 = eVar;
        this.val$isSuccess = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (SDMBannerView.access$100(this.this$1.this$0) != null) {
            SDMBannerView.access$100(this.this$1.this$0).onDeeplinkCallback(this.val$isSuccess);
        }
    }
}
