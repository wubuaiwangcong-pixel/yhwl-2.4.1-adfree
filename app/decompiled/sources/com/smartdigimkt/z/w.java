package com.smartdigimkt.z;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class w implements Runnable {
    public final /* synthetic */ x a;

    public w(x xVar) {
        this.a = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.a;
        xVar.b.a(xVar.a);
    }
}
