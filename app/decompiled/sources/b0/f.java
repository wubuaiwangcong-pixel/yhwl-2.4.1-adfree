package b0;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import x0.aa;
import x0.ae;
import x0.al;
import x0.am;
import x0.as;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class f extends n0.g {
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

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, as asVar) {
            f.this.k.setValue(asVar);
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, am amVar) {
            f.this.i.setValue(amVar);
        }
    }

    public class c implements y0.b {
        public final /* synthetic */ y0.b b;

        public c(y0.b bVar) {
            this.b = bVar;
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
            y0.b bVar = this.b;
            if (bVar != null) {
                bVar.a(str);
            }
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ae aeVar) {
            f.this.a.setValue(aeVar);
            y0.b bVar = this.b;
            if (bVar != null) {
                bVar.b(str, dVar, aeVar);
            }
        }
    }

    public class d implements y0.b {
        public d() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(-1, "密码修改失败"));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, am amVar) {
            f.this.l.setValue(amVar);
        }
    }

    public class e implements y0.b {
        public e() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ae aeVar) {
            f.this.j.setValue(aeVar);
        }
    }

    /* JADX INFO: renamed from: b0.f$f, reason: collision with other inner class name */
    public class C0005f implements y0.b {
        public C0005f() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            f.this.d.setValue(str2);
        }
    }

    public class g implements y0.b {
        public g() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, aa aaVar) {
            f.this.c.setValue(aaVar);
        }
    }

    public class h implements y0.b {
        public h() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            f.this.f.setValue(arrayList);
        }
    }

    public class i implements y0.b {
        public i() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, am amVar) {
            f.this.e.setValue(amVar);
        }
    }

    public class j implements y0.b {
        public j() {
        }

        @Override // y0.b
        public void a(String str) {
            f.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, al alVar) {
            f.this.g.setValue(alVar);
        }
    }

    public class k implements y0.b {
        public k() {
        }

        @Override // y0.b
        public void a(String str) {
            if (str.equals("获取记录为空")) {
                f.this.h.setValue(new ArrayList());
            } else {
                f.this.a().setValue(new n0.e(1, str));
            }
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            f.this.h.setValue(arrayList);
        }
    }

    public f(@NonNull Application application) {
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
    }

    @Override // n0.g
    public MutableLiveData a() {
        return super.a();
    }

    public MutableLiveData aa() {
        return this.f;
    }

    public void ab() {
        z0.b.l(q0.i.a().b("ispId"), q0.i.a().b("accId"), new e());
    }

    public MutableLiveData ac() {
        return this.j;
    }

    public void ad() {
        z0.b.m(q0.i.a().b("ispId"), new g());
    }

    public MutableLiveData ae() {
        return this.c;
    }

    public void af() {
        z0.b.n(w0.a.q().u(), new C0005f());
    }

    public MutableLiveData ag() {
        return this.d;
    }

    public void ah() {
        ai(null);
    }

    public MutableLiveData ai() {
        return this.a;
    }

    public MutableLiveData aj() {
        return this.k;
    }

    public void m(String str) {
        z0.b.a(q0.i.a().b("ispId"), q0.i.a().b("accId"), w0.a.q().u(), str, new j());
    }

    public void n(String str, String str2) {
        z0.b.b(str, str2, new b());
    }

    public void o(String str) {
        z0.b.c(str, new a());
    }

    public void p(int i2, int i3) {
        z0.b.e(q0.i.a().b("ispId"), q0.i.a().b("accId"), i2, r(), s(), i3, new k());
    }

    public void q(int i2, String str) {
        z0.b.g(q0.i.a().b("ispId"), q0.i.a().b("accId"), i2, str, new i());
    }

    public final String r() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(calendar.getTime());
    }

    public final String s() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd 23:59:59", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(new Date());
    }

    public void t(String str, String str2) {
        z0.b.h(str, str2, new d());
    }

    public MutableLiveData u() {
        return this.i;
    }

    public MutableLiveData v() {
        return this.g;
    }

    public MutableLiveData w() {
        return this.h;
    }

    public MutableLiveData x() {
        return this.e;
    }

    public MutableLiveData y() {
        return this.l;
    }

    public void z() {
        z0.b.k(q0.i.a().b("ispId"), new h());
    }

    public void ai(y0.b bVar) {
        String strB = q0.i.a().b("ispId");
        String strB2 = q0.i.a().b("accId");
        if (strB.isEmpty() || strB2.isEmpty()) {
            return;
        }
        z0.b.i(strB, strB2, new c(bVar));
    }
}
