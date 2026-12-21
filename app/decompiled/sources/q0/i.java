package q0;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class i {
    public static volatile i c;
    public SharedPreferences a = null;
    public SharedPreferences.Editor b = null;

    public static i a() {
        if (c == null) {
            synchronized (i.class) {
                try {
                    if (c == null) {
                        c = new i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public String b(String str) {
        return a.c().a(this.a.getString(str, ""));
    }

    public void c(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public void d(String str, String str2) {
        this.b.putString(str, a.c().b(str2)).apply();
    }
}
