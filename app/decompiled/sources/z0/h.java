package z0;

import com.yhwl.myapplication.zcom.App;
import okhttp3.HttpUrl;
import u0.g;
import x0.d;
import x0.t;
import x0.u;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class h {
    public static final String a = App.get().getBASE_URL_APP();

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
            q0.h.a().c(str);
            this.a.b(str, dVar, g.c(dVar.b(), t.class));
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
            this.a.b(str, dVar, (u) g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), u.class));
        }
    }

    public static void a(y0.b bVar) {
        w0.a.q().ag("pointset", "").b("pageSize", 30).r(new a(bVar));
    }

    public static void b(y0.b bVar, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        String strU = w0.a.q().u();
        w0.a.q().ah(a + "/appAddPoints", "").g("accTel", Long.parseLong(strU)).f("ispId", num.intValue()).f("accId", num2.intValue()).f("isAdd", num3.intValue()).f("typeId", num4.intValue()).f("userPoints", num5.intValue()).ad(new b(bVar));
    }
}
