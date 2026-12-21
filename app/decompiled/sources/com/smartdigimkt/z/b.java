package com.smartdigimkt.z;

import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements Runnable {
    public final /* synthetic */ String a = SdkVersion.MINI_VERSION;
    public final /* synthetic */ com.smartdigimkt.n1.b0 b;
    public final /* synthetic */ d c;

    public b(d dVar, com.smartdigimkt.n1.b0 b0Var) {
        this.c = dVar;
        this.b = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.c) {
            try {
                List list = (List) this.c.a.get(this.a);
                if (list != null) {
                    list.remove(this.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
