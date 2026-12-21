package com.umeng.crash;

import android.util.Log;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e implements Runnable {
    public final /* synthetic */ f a = f.e;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            c.b bVar = this.a.a;
            if (bVar == null || !bVar.i) {
                return;
            }
            UCrashJNI.registerAnr(bVar.j);
        } catch (Throwable th) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Native", "re-register anr on main thread failed", th);
            }
        }
    }
}
