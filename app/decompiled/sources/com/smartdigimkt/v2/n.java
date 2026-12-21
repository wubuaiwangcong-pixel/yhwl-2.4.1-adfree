package com.smartdigimkt.v2;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class n implements Runnable {
    public final /* synthetic */ p a;

    public n(p pVar) {
        this.a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.f) {
            try {
                p pVar = this.a;
                if (pVar.o) {
                    pVar.o = false;
                    pVar.p = null;
                    pVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
