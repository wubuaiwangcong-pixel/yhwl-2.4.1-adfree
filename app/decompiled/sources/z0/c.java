package z0;

import u0.g;
import x0.d;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class c {

    public class a implements y0.a {
        public final /* synthetic */ y0.b a;

        public a(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, d dVar) {
            this.a.b(str, dVar, g.c(dVar.b(), x0.e.class));
        }
    }

    public static void a(y0.b bVar) {
        w0.a.q().ag("bennefit", "").b("bennefitStatus", 1).r(new a(bVar));
    }
}
