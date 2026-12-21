package av;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import n0.e;
import n0.g;
import x0.ae;
import x0.d;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends g {
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, String str2) {
            b.this.r.setValue(str2);
        }
    }

    /* JADX INFO: renamed from: av.b$b, reason: collision with other inner class name */
    public class C0001b implements y0.b {
        public C0001b() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new e(1, str));
        }

        @Override // y0.b
        public void b(String str, d dVar, ae aeVar) {
            b.this.s.setValue(aeVar);
        }
    }

    public class c implements y0.b {
        public c() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new e(1, str));
        }

        @Override // y0.b
        public void b(String str, d dVar, ae aeVar) {
            b.this.p.setValue(aeVar);
        }
    }

    public b(@NonNull Application application) {
        super(application);
        this.p = new MutableLiveData();
        this.q = new MutableLiveData();
        this.r = new MutableLiveData();
        this.s = new MutableLiveData();
    }

    public MutableLiveData m() {
        return this.p;
    }

    public MutableLiveData n() {
        return this.s;
    }

    public MutableLiveData o() {
        return this.r;
    }

    public void r(String str, String str2) {
        z0.b.o(str, str2, new c());
    }

    public void s(String str, String str2) {
        z0.b.p(str, str2, new C0001b());
    }

    public void t(String str) {
        z0.b.q(str, new a());
    }
}
