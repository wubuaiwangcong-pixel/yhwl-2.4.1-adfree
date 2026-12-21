package h0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import java.io.File;
import x0.ab;
import x0.j;
import x0.o;
import z0.i;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a extends n0.g {
    public final MutableLiveData a;
    public final MutableLiveData b;
    public final MutableLiveData c;
    public final MutableLiveData d;
    public final MutableLiveData e;
    public final MutableLiveData f;
    public final Handler p;
    public volatile boolean q;

    /* JADX INFO: renamed from: h0.a$a, reason: collision with other inner class name */
    public class C0036a implements y0.b {
        public C0036a() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(2, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ab abVar) {
            a.this.b.setValue(abVar);
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(2, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, o oVar) {
            a.this.f.setValue(oVar);
        }
    }

    public class c implements y0.b {
        public c() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(2, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, o oVar) {
            a.this.f.setValue(oVar);
        }
    }

    public class d implements y0.b {
        public d() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(2, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            a.this.c.setValue(str2);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ Context b;
        public final /* synthetic */ Uri c;
        public final /* synthetic */ Activity d;

        /* JADX INFO: renamed from: h0.a$e$a, reason: collision with other inner class name */
        public class RunnableC0037a implements Runnable {
            public final /* synthetic */ File b;

            public RunnableC0037a(File file) {
                this.b = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                a.this.r(this.b, eVar.d);
            }
        }

        public e(Context context, Uri uri, Activity activity) {
            this.b = context;
            this.c = uri;
            this.d = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            File fileB;
            try {
                fileB = az.e.e().b(this.b, this.c);
            } catch (Throwable unused) {
                fileB = null;
            }
            a.this.p.post(new RunnableC0037a(fileB));
        }
    }

    public class f implements y0.b {
        public final /* synthetic */ File b;
        public final /* synthetic */ Activity c;

        public f(File file, Activity activity) {
            this.b = file;
            this.c = activity;
        }

        @Override // y0.b
        public void a(String str) {
            az.e.e().c(this.b);
            a.this.j(this.c);
            a.this.a().setValue(new n0.e(2, str));
        }

        @Override // y0.b
        public void b(String str, x0.d dVar, j jVar) {
            az.e.e().c(this.b);
            a.this.j(this.c);
            a.this.d.setValue(jVar);
        }
    }

    public class g implements y0.b {
        public g() {
        }

        @Override // y0.b
        public void a(String str) {
            a.this.a().setValue(new n0.e(2, str));
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            a.this.e.setValue(str2);
        }
    }

    public a(@NonNull Application application) {
        super(application);
        this.a = new MutableLiveData();
        this.b = new MutableLiveData();
        this.c = new MutableLiveData();
        this.d = new MutableLiveData();
        this.e = new MutableLiveData();
        this.f = new MutableLiveData();
        this.p = new Handler(Looper.getMainLooper());
        this.q = false;
    }

    public MutableLiveData j() {
        return this.f;
    }

    public MutableLiveData k() {
        return this.d;
    }

    public MutableLiveData l() {
        return this.e;
    }

    public void m(String str) {
        i.c(str, new C0036a());
    }

    public void n(String str) {
        i.d(str, new c());
    }

    public void o(String str) {
        z0.j.b(str, new b());
    }

    public void p(Context context, Uri uri) {
        if (this.q) {
            return;
        }
        if (context == null || uri == null) {
            a().setValue(new n0.e(2, "图片读取失败，请重新选择图片"));
            return;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        this.q = true;
        az.e.e().g(activity, "正在上传图片...");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        new Thread(new e(context, uri, activity)).start();
    }

    public void q(String str, String str2) {
        z0.j.e(str, str2, new g());
    }

    public final void r(File file, Activity activity) {
        if (file == null) {
            j(activity);
            a().setValue(new n0.e(2, "图片读取失败，请重新选择图片"));
            return;
        }
        try {
            z0.j.d(file.getAbsolutePath(), new f(file, activity));
        } catch (Exception unused) {
            az.e.e().c(file);
            j(activity);
            a().setValue(new n0.e(2, "图片上传失败，请重试"));
        }
    }

    public void g(String str) {
        z0.j.a(str, new d());
    }

    public MutableLiveData h() {
        return this.c;
    }

    public MutableLiveData i() {
        return this.b;
    }

    public final void j(Activity activity) {
        this.q = false;
        az.e.e().d(activity);
    }
}
