package v0;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class g {
    public static volatile g l;
    public int[] a = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public String i = "";
    public String j = "";
    public String k = "";

    public static g a() {
        if (l == null) {
            synchronized (g.class) {
                try {
                    if (l == null) {
                        l = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return l;
    }

    public int[] b() {
        return this.a;
    }

    public int c() {
        return this.g;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.j;
    }

    public int f() {
        return this.h;
    }

    public int g() {
        return this.e;
    }

    public String h() {
        return this.k;
    }

    public int i() {
        return this.f;
    }

    public int j() {
        return this.c;
    }

    public String k() {
        return this.i;
    }

    public int l() {
        return this.b;
    }

    public void m(int i) {
        this.b = i;
    }

    public void n(int... iArr) {
        this.a = iArr;
    }

    public void o(int i) {
        this.g = i;
    }

    public void p(int i) {
        this.d = i;
    }

    public void q(String str) {
        this.j = str;
    }

    public void r(int i) {
        this.h = i;
    }

    public void s(int i) {
        this.e = i;
    }

    public void t(String str) {
        this.k = str;
    }

    public void u(int i) {
        this.f = i;
    }

    public void v(int i) {
        this.c = i;
    }

    public void w(String str) {
        this.i = str;
    }
}
