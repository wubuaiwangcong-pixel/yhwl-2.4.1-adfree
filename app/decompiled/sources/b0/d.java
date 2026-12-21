package b0;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import n0.g;
import z0.i;
import z0.j;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class d extends g {
    public final MutableLiveData a;
    public final MutableLiveData b;
    public final MutableLiveData c;
    public final MutableLiveData d;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            if (str.equals(Integer.valueOf(com.umeng.ccg.c.B))) {
                d.this.a().setValue(new n0.e(com.umeng.ccg.c.B, str));
            } else {
                d.this.a().setValue(new n0.e(1, str));
            }
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            d.this.a.setValue(arrayList);
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            d.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            d.this.b.setValue(arrayList);
        }
    }

    public class c implements y0.b {
        public c() {
        }

        @Override // y0.b
        public void a(String str) {
            d.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            d.this.d.setValue(arrayList);
        }
    }

    /* JADX INFO: renamed from: b0.d$d, reason: collision with other inner class name */
    public class C0004d implements y0.b {
        public C0004d() {
        }

        @Override // y0.b
        public void a(String str) {
            d.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            d.this.c.setValue(arrayList);
        }
    }

    public d(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.b = new MutableLiveData();
        this.c = new MutableLiveData();
        this.d = new MutableLiveData();
    }

    public MutableLiveData f() {
        return this.a;
    }

    public MutableLiveData g() {
        return this.c;
    }

    public MutableLiveData h() {
        return this.b;
    }

    public MutableLiveData i() {
        return this.d;
    }

    public void j(int i) {
        i.a(i, new c());
    }

    public void k(int i) {
        i.b(i, new b());
    }

    public void l(int i) {
        i.e(i, new a());
    }

    public void m(int i) {
        j.c(i, new C0004d());
    }
}
