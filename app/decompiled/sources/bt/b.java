package bt;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.jeremyliao.liveeventbus.LiveEventBus;
import java.util.ArrayList;
import n0.e;
import n0.g;
import x0.d;
import x0.u;
import z0.h;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b extends g {
    public final MutableLiveData a;
    public final MutableLiveData b;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new e(500, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, u uVar) {
            b.this.b.setValue(uVar);
            LiveEventBus.get("update_userinfo").post(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: bt.b$b, reason: collision with other inner class name */
    public class C0007b implements y0.b {
        public C0007b() {
        }

        @Override // y0.b
        public void a(String str) {
            b.this.a().setValue(new e(400, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, ArrayList arrayList) {
            b.this.a.setValue(arrayList);
        }
    }

    public b(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.b = new MutableLiveData();
    }

    public MutableLiveData d() {
        return this.a;
    }

    public void e() {
        h.a(new C0007b());
    }

    public void f(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        h.b(new a(), num, num2, num3, num4, num5);
    }
}
