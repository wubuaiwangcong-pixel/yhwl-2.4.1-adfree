package z0;

import com.yhwl.myapplication.zcom.App;
import u0.g;
import x0.d;
import x0.s;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class f {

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
            this.a.b(str, dVar, g.c(dVar.b(), x0.i.class));
        }
    }

    public class b implements y0.a {
        public final /* synthetic */ y0.b a;

        public b(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, d dVar) {
            this.a.b(str, dVar, g.c(dVar.b(), s.class));
        }
    }

    public class c implements y0.a {
        public final /* synthetic */ y0.b a;

        public c(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, d dVar) {
            this.a.b(str, dVar, (s) g.d(dVar.b(), s.class));
        }
    }

    public static void a(String str, y0.b bVar) {
        w0.a.q().ag("user/goods", "").h("goodsId", str).h("userMobile", App.get().getUserinfoBean().h()).ac(new c(bVar));
    }

    public static void b(int i, y0.b bVar) {
        w0.a.q().ag("goods", "").c("pageNumber", i + "").c("goodsShow", "0").c("pageSize", "10").r(new a(bVar));
    }

    public static void c(int i, y0.b bVar) {
        w0.a.q().ag("user/goods", "").c("pageNumber", i + "").c("pageSize", "6").r(new b(bVar));
    }
}
