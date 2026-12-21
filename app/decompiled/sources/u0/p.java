package u0;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class p {
    public static volatile p e;
    public final boolean a = true;
    public final boolean b = false;
    public final boolean c = true;
    public boolean d = false;

    public static p b() {
        if (e == null) {
            synchronized (p.class) {
                try {
                    if (e == null) {
                        e = new p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public boolean a() {
        return this.d;
    }
}
