package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class l implements Runnable {
    final /* synthetic */ m this$1;
    final /* synthetic */ com.smartdigimkt.k1.a val$adCacheInfo;

    public l(m mVar, com.smartdigimkt.k1.a aVar) {
        this.this$1 = mVar;
        this.val$adCacheInfo = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.this$1;
        SDMMyOfferBannerView.access$1500(mVar.this$0, this.val$adCacheInfo, mVar.val$currentRefreshStatus);
    }
}
