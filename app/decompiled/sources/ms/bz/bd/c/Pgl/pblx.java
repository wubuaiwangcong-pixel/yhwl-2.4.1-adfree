package ms.bz.bd.c.Pgl;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class pblx extends pbls.pgla {
    @Override // ms.bz.bd.c.Pgl.pbls.pgla
    public final Object n(long j, String str, Object obj) throws Throwable {
        Context contextQg = pblp.n().qg();
        return contextQg != null ? contextQg.getPackageName() : "";
    }
}
