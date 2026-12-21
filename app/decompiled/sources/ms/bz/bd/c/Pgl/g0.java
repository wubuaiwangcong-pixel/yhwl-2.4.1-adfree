package ms.bz.bd.c.Pgl;

import java.util.TimeZone;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class g0 extends pbls.pgla {
    @Override // ms.bz.bd.c.Pgl.pbls.pgla
    public final Object n(long j, String str, Object obj) throws Throwable {
        String id;
        int rawOffset;
        try {
            TimeZone timeZone = TimeZone.getDefault();
            id = timeZone.getID();
            try {
                rawOffset = ((timeZone.getRawOffset() / 60) / 60) / 1000;
            } catch (Throwable unused) {
                rawOffset = 0;
            }
        } catch (Throwable unused2) {
            id = null;
        }
        return id + ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "844e3f", new byte[]{101})) + rawOffset;
    }
}
