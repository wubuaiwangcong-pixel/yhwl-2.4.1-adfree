package b0;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import n0.g;
import q0.h;
import q0.i;
import x0.am;
import x0.w;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class e extends g {
    public final MutableLiveData a;
    public final MutableLiveData b;
    public final MutableLiveData c;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            e.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, w wVar) {
            e.this.a.setValue(wVar);
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            e.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, am amVar) {
            e.this.b.setValue(amVar);
        }
    }

    public class c implements y0.b {
        public c() {
        }

        @Override // y0.b
        public void a(String str) {
            e.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, am amVar) {
            e.this.c.setValue(amVar);
        }
    }

    public e(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.b = new MutableLiveData();
        this.c = new MutableLiveData();
    }

    public void e(String str) {
        z0.b.d(i.a().b("ispId"), i.a().b("accId"), str, new b());
    }

    public void f(int i, String str) {
        String strB = i.a().b("ispId");
        String strB2 = i.a().b("accId");
        String strU = w0.a.q().u();
        h.a().c("strIspId:" + strB + ";strAccId:" + strB2 + ";strAccTel:" + strU + ";sqMoney:" + i + ";sqContent:" + str);
        z0.b.f(strB, strB2, strU, i, str, new c());
    }

    public MutableLiveData g() {
        return this.b;
    }

    public void h() {
        z0.b.j(i.a().b("ispId"), i.a().b("accId"), new a());
    }

    public MutableLiveData i() {
        return this.c;
    }

    public MutableLiveData j() {
        return this.a;
    }
}
