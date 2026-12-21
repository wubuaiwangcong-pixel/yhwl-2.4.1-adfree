package ms.bz.bd.c.Pgl;

import java.util.Locale;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class h0 extends pbls.pgla {
    @Override // ms.bz.bd.c.Pgl.pbls.pgla
    public final Object n(long j, String str, Object obj) throws Throwable {
        String str2;
        try {
            Locale locale = pblp.n().qg().getResources().getConfiguration().locale;
            str2 = locale.getLanguage() + ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b8b1f2", new byte[]{76})) + locale.getCountry();
        } catch (Throwable unused) {
            str2 = null;
        }
        return k1.n(str2);
    }
}
