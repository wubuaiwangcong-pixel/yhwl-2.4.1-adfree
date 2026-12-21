package bt;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import n0.e;
import n0.g;
import x0.d;
import x0.s;
import z0.f;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a extends g {
    public final MutableLiveData a;
    public final MutableLiveData b;
    public final MutableLiveData c;
    public final MutableLiveData d;
    public final MutableLiveData e;

    /* JADX INFO: renamed from: bt.a$a, reason: collision with other inner class name */
    public class C0006a implements y0.b {
        public C0006a() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, ArrayList arrayList) {
            a.this.a.setValue(arrayList);
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, ArrayList arrayList) {
            a.this.c.setValue(arrayList);
        }
    }

    public class c implements y0.b {
        public c() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new e(2, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, s sVar) {
            a.this.e.setValue(sVar);
        }
    }

    public a(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.b = new MutableLiveData();
        this.c = new MutableLiveData();
        this.d = new MutableLiveData();
        this.e = new MutableLiveData();
    }

    public MutableLiveData e() {
        return this.a;
    }

    public MutableLiveData f() {
        return this.c;
    }

    public MutableLiveData g() {
        return this.e;
    }

    public void h(int i) {
        f.b(i, new C0006a());
    }

    public void i(int i) {
        f.c(i, new b());
    }

    public void j(String str) {
        f.a(str, new c());
    }
}
