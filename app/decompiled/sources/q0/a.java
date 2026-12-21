package q0;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import u0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a {
    public static volatile a b;
    public String a = "";

    public static a c() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public String a(String str) {
        try {
            if (t.a(str)) {
                return "";
            }
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, d());
            return new String(cipher.doFinal(Base64.decode(str.getBytes("UTF-8"), 2)));
        } catch (Exception unused) {
            return "";
        }
    }

    public String b(String str) {
        try {
            if (t.a(str)) {
                return "";
            }
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, d());
            return Base64.encodeToString(cipher.doFinal(str.getBytes("UTF-8")), 2);
        } catch (Exception unused) {
            return "";
        }
    }

    public SecretKeySpec d() {
        try {
            return new SecretKeySpec(this.a.getBytes("UTF-8"), "AES");
        } catch (Exception unused) {
            return new SecretKeySpec("".getBytes(), "AES");
        }
    }

    public void e(String str) {
        this.a = str;
    }
}
