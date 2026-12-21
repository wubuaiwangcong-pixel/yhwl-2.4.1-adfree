package com.smartdigimkt.v;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMNative;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class v implements com.smartdigimkt.t4.p {
    final /* synthetic */ SDMNative this$0;

    public v(SDMNative sDMNative) {
        this.this$0 = sDMNative;
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoadFail(AdError adError) {
        com.smartdigimkt.h3.b bVarAccess$1200 = SDMNative.access$1200(this.this$0);
        SDMNative.access$1300(this.this$0, bVarAccess$1200);
        SDMNative.access$1400(this.this$0, "request_result", "fail", adError != null ? adError.getErrorInfo() : "", adError);
        synchronized (SDMNative.access$1500(this.this$0)) {
            SDMNative.access$402(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new u(this, bVarAccess$1200, adError));
    }

    @Override // com.smartdigimkt.t4.p
    public void onAdLoaded(com.smartdigimkt.e1.d dVar) {
        com.smartdigimkt.h3.b bVarAccess$000 = SDMNative.access$000(this.this$0);
        SDMNative.access$100(this.this$0, bVarAccess$000);
        SDMNative.access$200(this.this$0, "request_result", "success", "");
        synchronized (SDMNative.access$300(this.this$0)) {
            SDMNative.access$402(this.this$0, false);
        }
        com.smartdigimkt.q3.f.a().a(new t(this, dVar, bVarAccess$000));
    }
}
