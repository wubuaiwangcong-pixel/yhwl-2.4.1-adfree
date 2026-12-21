package ms.bz.bd.c.Pgl;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j1 {
    private static volatile j1 n;
    private Throwable qg = null;

    private j1() {
    }

    public static j1 n() {
        if (n == null) {
            synchronized (j1.class) {
                try {
                    if (n == null) {
                        n = new j1();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final synchronized Throwable qg() {
        return this.qg;
    }
}
