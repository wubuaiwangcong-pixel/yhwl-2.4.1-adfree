package com.smartdigimkt.x;

import com.smartdigimkt.sdk.api.IExHandlerBaseAd;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class b implements IExHandlerBaseAd.DataFetchListener {
    public final com.smartdigimkt.b3.c a;

    public b(com.smartdigimkt.b3.c cVar) {
        this.a = cVar;
    }

    public final com.smartdigimkt.b3.c getBaseAdContent() {
        return this.a;
    }
}
