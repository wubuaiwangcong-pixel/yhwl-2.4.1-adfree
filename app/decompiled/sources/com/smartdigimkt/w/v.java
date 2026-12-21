package com.smartdigimkt.w;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class v implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMMyOfferNative this$0;

    public v(SDMMyOfferNative sDMMyOfferNative) {
        this.this$0 = sDMMyOfferNative;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$900 = SDMMyOfferNative.access$900(this.this$0);
        SDMMyOfferNative.access$1000(this.this$0, bVarAccess$900);
        synchronized (SDMMyOfferNative.access$1100(this.this$0)) {
            SDMMyOfferNative.access$302(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new u(this, bVarAccess$900, adError));
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.k1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$000 = SDMMyOfferNative.access$000(this.this$0);
        SDMMyOfferNative.access$100(this.this$0, bVarAccess$000);
        synchronized (SDMMyOfferNative.access$200(this.this$0)) {
            SDMMyOfferNative.access$302(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new t(this, dVar, bVarAccess$000));
    }
}
