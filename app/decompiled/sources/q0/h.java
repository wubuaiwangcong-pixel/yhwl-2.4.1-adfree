package q0;

import android.util.Log;
import u0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class h {
    public static volatile h b = null;
    public static boolean c = true;
    public String a = "";

    public static h a() {
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        b = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public void b(String str) {
        this.a = str;
    }

    public void c(String str) {
        if (c) {
            if (t.a(str)) {
                Log.i(this.a, "empty");
            } else {
                Log.i(this.a, str);
            }
        }
    }
}
