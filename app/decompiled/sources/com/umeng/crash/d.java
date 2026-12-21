package com.umeng.crash;

import android.util.Log;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d implements Runnable {
    public final /* synthetic */ boolean a;

    public d(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            UCrashJNI.registerAnr(this.a);
        } catch (Throwable th) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Native", "register anr on main thread failed", th);
            }
        }
    }
}
