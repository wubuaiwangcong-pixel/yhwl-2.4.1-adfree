package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e implements com.smartdigimkt.t4.i {
    final /* synthetic */ SDMBannerView this$0;

    public e(SDMBannerView sDMBannerView) {
        this.this$0 = sDMBannerView;
    }

    @Override // com.smartdigimkt.t4.i
    public void onBannerClicked() {
        SDMBannerView.access$000(this.this$0, "click", "success");
        com.smartdigimkt.q3.f.a().a(new a(this));
    }

    @Override // com.smartdigimkt.t4.i
    public void onBannerClose() {
        SDMBannerView.access$000(this.this$0, "close", "success");
        com.smartdigimkt.q3.f.a().a(new c(this));
    }

    @Override // com.smartdigimkt.t4.i
    public void onBannerShow(boolean z) {
        SDMBannerView.access$000(this.this$0, "impression", "success");
        com.smartdigimkt.q3.f.a().a(new b(this));
    }

    @Override // com.smartdigimkt.t4.i
    public void onDeeplinkCallback(boolean z) {
        SDMBannerView.access$000(this.this$0, "deeplink", z ? "success" : "fail");
        com.smartdigimkt.q3.f.a().a(new d(this, z));
    }
}
