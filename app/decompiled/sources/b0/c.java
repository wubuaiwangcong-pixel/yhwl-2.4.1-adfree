package b0;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import n0.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class c extends g {
    public final MutableLiveData a;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            c.this.a().setValue(new n0.e(1, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ArrayList arrayList) {
            c.this.a.setValue(arrayList);
        }
    }

    public c(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
    }

    public void c() {
        z0.c.a(new a());
    }

    public MutableLiveData d() {
        return this.a;
    }
}
