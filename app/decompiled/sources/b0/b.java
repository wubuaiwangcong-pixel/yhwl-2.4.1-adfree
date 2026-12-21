package b0;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.yhwl.myapplication.zcom.App;
import java.util.ArrayList;
import q0.j;
import x0.ae;
import x0.am;
import x0.an;
import x0.ap;
import x0.aq;
import x0.ar;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends n0.g {
    public final MutableLiveData a;
    public final MutableLiveData b;
    public final MutableLiveData c;
    public final MutableLiveData d;
    public final MutableLiveData e;
    public final MutableLiveData f;
    public final MutableLiveData g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public final MutableLiveData k;
    public final MutableLiveData l;
    public final MutableLiveData m;
    public final MutableLiveData n;
    public Handler o;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            b.this.f.setValue(str2);
        }
    }

    /* JADX INFO: renamed from: b0.b$b, reason: collision with other inner class name */
    public class C0003b implements y0.b {
        public C0003b() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            b.this.e.setValue(str2);
        }
    }

    public class c implements y0.b {
        public c() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            b.this.e.setValue(str2);
        }
    }

    public class d implements y0.b {
        public d() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, aq aqVar) {
            b.this.g.setValue(aqVar);
        }
    }

    public class e implements y0.b {
        public e() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, x0.h hVar) {
            b.this.i.setValue(hVar);
        }
    }

    public class f implements y0.b {
        public f() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, am amVar) {
            b.this.j.setValue(amVar);
        }
    }

    public class g implements y0.b {
        public g() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            b.this.k.setValue(arrayList);
        }
    }

    public class h implements y0.b {
        public h() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            b.this.l.setValue(arrayList);
        }
    }

    public class i implements y0.b {
        public i() {
        }

        @Override // y0.b
        public void a(String str) {
            j.c().f("下发查询设备状态异常，请重试！");
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, x0.d dVar2) {
            b.this.n.setValue(dVar);
        }
    }

    public class k implements y0.b {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;

        public k(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // y0.b
        public void a(String str) {
            if (str.equals("设备与所属项目不一致")) {
                b.this.ah("0", this.a, this.b);
            } else {
                if (this.b) {
                    return;
                }
                j.c().f(str);
            }
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, an anVar) {
            b.this.b.setValue(anVar);
        }
    }

    public class l implements y0.b {
        public final /* synthetic */ String a;

        public l(String str) {
            this.a = str;
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ae aeVar) {
            App.get().setIspId(this.a);
            b.this.h.setValue(aeVar);
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public m(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.aj(this.b, this.c, true);
        }
    }

    public class n implements y0.b {
        public n() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ar arVar) {
            b.this.c.setValue(arVar);
        }
    }

    public class o implements y0.b {
        public o() {
        }

        @Override // y0.b
        public void a(String str) {
            q0.h.a().c(str);
            b.this.a().setValue(new n0.e(1, "操作失败"));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ap apVar) {
            q0.h.a().c("成功");
            b.this.d.setValue(apVar);
        }
    }

    public class p implements y0.b {
        public p() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, x0.g gVar) {
            b.this.m.setValue(gVar);
        }
    }

    public b(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.b = new MutableLiveData();
        this.c = new MutableLiveData();
        this.d = new MutableLiveData();
        this.e = new MutableLiveData();
        this.f = new MutableLiveData();
        this.g = new MutableLiveData();
        this.h = new MutableLiveData();
        this.i = new MutableLiveData();
        this.j = new MutableLiveData();
        this.k = new MutableLiveData();
        this.l = new MutableLiveData();
        this.m = new MutableLiveData();
        this.n = new MutableLiveData();
        this.o = new Handler(Looper.getMainLooper());
    }

    public MutableLiveData aa() {
        return this.e;
    }

    public MutableLiveData ab() {
        return this.m;
    }

    public MutableLiveData ac() {
        return this.d;
    }

    public void ad(String str, String str2) {
        z0.e.l(str, str2, new e());
    }

    public void ae(String str, String str2, String str3, String str4) {
        z0.e.m(str, str2, str3, str4, new d());
    }

    public MutableLiveData af() {
        return this.g;
    }

    public void ag(String str, String str2) {
        ah(str, str2, false);
    }

    public void ah(String str, String str2, boolean z) {
        z0.e.p(str, str2, new k(str2, z));
    }

    public void ai(String str, String str2) {
        new Handler(Looper.getMainLooper()).postDelayed(new m(str, str2), 3000L);
    }

    public void aj(String str, String str2, boolean z) {
        z0.e.q(str, str2, new n());
    }

    public MutableLiveData ak() {
        return this.n;
    }

    public MutableLiveData al() {
        return this.i;
    }

    public MutableLiveData am() {
        return this.b;
    }

    public MutableLiveData an() {
        return this.c;
    }

    public MutableLiveData aq() {
        return this.j;
    }

    public MutableLiveData ar() {
        return this.f;
    }

    public void as(String str, String str2, String str3, String str4, String str5) {
        z0.e.s(str, str2, str3, str4, str5, new f());
    }

    public void at(String str, String str2, String str3, String str4) {
        z0.e.u(str, str2, str3, str4, new a());
    }

    public void p(String str, String str2) {
        z0.e.a(str, str2, new l(str));
    }

    public void q(String str) {
        z0.e.b(str, new h());
    }

    public void r(String str, String str2, String str3, String str4) {
        z0.e.d(str, str2, str3, str4, new C0003b());
    }

    public void s(String str, String str2, String str3, String str4, String str5) {
        z0.e.c(str, str2, str3, str4, str5, new c());
    }

    public void t(Integer num, String str, Integer num2) {
        z0.e.e(num, str, num2, new p());
    }

    public void u(String str, String str2, String str3, String str4, String str5) {
        z0.e.h(str, str2, str3, str4, str5, new o());
    }

    public void v(String str, String str2, String str3) {
        z0.e.i(str, str2, str3, new i());
    }

    public MutableLiveData w() {
        return this.h;
    }

    public void x(String str, String str2) {
        z0.e.j(str, str2, new g());
    }

    public MutableLiveData y() {
        return this.k;
    }

    public MutableLiveData z() {
        return this.l;
    }
}
