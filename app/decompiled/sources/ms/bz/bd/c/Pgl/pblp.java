package ms.bz.bd.c.Pgl;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class pblp {
    private static final pblp n = new pblp();
    private Context qg;

    public static pblp n() {
        return n;
    }

    public final Context qg() {
        return this.qg;
    }

    public final void n(Context context) {
        this.qg = context != null ? context.getApplicationContext() : null;
    }
}
