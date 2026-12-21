package com.varbto.internal;

import android.util.Log;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class u implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ w b;

    public u(w wVar, r rVar) {
        this.b = wVar;
        this.a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            synchronized (w.d) {
                try {
                    w wVar = this.b;
                    if (!wVar.c) {
                        System.loadLibrary("verbanr");
                        wVar.c = true;
                    }
                    w.a(this.b, this.a);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            m.a("w", "startVerb() >>> init verb anr failed. ", th2, new Object[0]);
            this.b.b = false;
            String str = th2 + ":" + th2.getMessage();
            if (f.a) {
                Log.e("AnrHandler", "VerbAnr failed: code=0, msg=" + str);
            }
        }
    }
}
