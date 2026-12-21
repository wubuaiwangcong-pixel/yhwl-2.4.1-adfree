package z0;

import com.umeng.commonsdk.statistics.SdkVersion;
import u0.g;
import x0.d;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class a {

    /* JADX INFO: renamed from: z0.a$a, reason: collision with other inner class name */
    public class C0053a implements y0.a {
        public final /* synthetic */ y0.b a;

        public C0053a(y0.b bVar) {
            this.a = bVar;
        }

        @Override // y0.a
        public void a(String str) {
            this.a.a(str);
        }

        @Override // y0.a
        public void b(String str, d dVar) {
            this.a.b(str, dVar, g.c(dVar.b(), x0.a.class));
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
            this.a.b(str, dVar, "");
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
            this.a.b(str, dVar, dVar.b());
        }
    }

    public static void a(y0.b bVar) {
        w0.a.q().ai("/api/adv/common/adv", "").c("advStatus", "0").c("taskShow", SdkVersion.MINI_VERSION).r(new C0053a(bVar));
    }

    public static void b(String str, y0.b bVar) {
        w0.a.q().ai("/api/adv/common/adv/getCommonAdv", "").c("id", str).r(new b(bVar));
    }

    public static void b(y0.b bVar) {
        w0.a.q().ai("/api/adv/common/adv/app/getPassword", "").r(new c(bVar));
    }
}
