package com.smartdigimkt.t4;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements com.smartdigimkt.m3.b {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    public final boolean a() {
        return false;
    }

    public final void run() {
        if (this.a.mHasReturn) {
            return;
        }
        this.a.isAdTimeout = true;
        c cVar = this.a;
        cVar.onTimeout(cVar.mRequestId);
    }
}
