package ms.bz.bd.c.Pgl;

import java.util.Arrays;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class p extends pbls.pgla {
    @Override // ms.bz.bd.c.Pgl.pbls.pgla
    public final Object n(long j, String str, Object obj) throws Throwable {
        Throwable thQg = j1.n().qg();
        return thQg != null ? Arrays.toString(thQg.getStackTrace()) : "";
    }
}
