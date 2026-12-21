package b0;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import n0.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a extends g {
    public final MutableLiveData a;
    public final MutableLiveData p;
    public final MutableLiveData q;

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    public class C0002a implements y0.b {
        public C0002a() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            a.this.a.setValue(arrayList);
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            a.this.p.setValue(str2);
        }
    }

    public a(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.p = new MutableLiveData();
        this.q = new MutableLiveData();
    }

    public MutableLiveData d() {
        return this.a;
    }

    public void m() {
        z0.a.b(new b());
    }

    public MutableLiveData n() {
        return this.p;
    }

    public void c() {
        z0.a.a(new C0002a());
    }
}
