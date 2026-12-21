package z0;

import com.yhwl.myapplication.zcom.App;
import java.io.File;
import u0.g;
import x0.o;
import x0.p;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class j {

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
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, g.c(dVar.b(), p.class));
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
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (o) g.d(dVar.b(), o.class));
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
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, "");
        }
    }

    public class d implements y0.a {
        public final /* synthetic */ y0.b a;

        public d(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, (x0.j) g.d(dVar.b(), x0.j.class));
        }
    }

    public class e implements y0.a {
        public final /* synthetic */ y0.b a;

        public e(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, x0.d dVar) {
            this.a.b(str, dVar, "");
        }
    }

    public static void a(String str, y0.b bVar) {
        w0.a.q().ah("/api/adv/user/task", "").h("advTaskId", str).f("accId", Integer.parseInt(App.get().getAccId())).f("ispId", Integer.parseInt(App.get().getIspId())).ac(new c(bVar));
    }

    public static void b(String str, y0.b bVar) {
        w0.a.q().ag("user/task", "getAdvTaskInfo").c("id", str).r(new b(bVar));
    }

    public static void c(int i, y0.b bVar) {
        w0.a.q().ag("user/task", "").c("pageNumber", i + "").r(new a(bVar));
    }

    public static void d(String str, y0.b bVar) {
        w0.a.q().ag("localStorage/pictures", "").ab(new File(str), new d(bVar));
    }

    public static void e(String str, String str2, y0.b bVar) {
        w0.a.q().aj("/api/adv/user/task/uploadAdvImg", "").h("advImg", str).h("id", str2).af(new e(bVar));
    }
}
