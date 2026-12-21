package u0;

import android.content.Context;
import android.content.DialogInterface;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.function.Consumer;
import x0.ae;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class a {

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    public class C0048a implements Consumer {
        public final /* synthetic */ Runnable a;

        public C0048a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            this.a.run();
        }
    }

    public class b implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class c implements Consumer {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            App.get().start(this.a);
        }
    }

    public class d implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class e implements Consumer {
        public final /* synthetic */ BaseActivity a;

        public e(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            App.get().setLogin(false);
            App.get().setUserinfoBean(new ae());
            q0.i.a().d("isLogin", "0");
            q0.i.a().d("usertoken", "");
            w0.a.q().am("");
            LiveEventBus.get("login_wx").post(Boolean.FALSE);
            dialogInterface.dismiss();
            this.a.finish();
        }
    }

    public class f implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class g implements Consumer {
        public final /* synthetic */ Runnable a;

        public g(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            this.a.run();
        }
    }

    public class h implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class i implements Consumer {
        public final /* synthetic */ Runnable a;

        public i(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            this.a.run();
            dialogInterface.dismiss();
        }
    }

    public class j implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class k implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class n implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class o implements Consumer {
        public final /* synthetic */ Runnable a;

        public o(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            this.a.run();
        }
    }

    public class p implements Consumer {
        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
        }
    }

    public class q implements Consumer {
        public final /* synthetic */ Runnable a;

        public q(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            this.a.run();
        }
    }

    public class r implements Consumer {
        public final /* synthetic */ Runnable a;

        public r(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            this.a.run();
            dialogInterface.dismiss();
        }
    }

    public class s implements Consumer {
        public final /* synthetic */ BaseActivity a;

        public s(BaseActivity baseActivity) {
            this.a = baseActivity;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            this.a.finish();
        }
    }

    public class t implements Consumer {
        public final /* synthetic */ Runnable a;

        public t(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DialogInterface dialogInterface) {
            dialogInterface.dismiss();
            this.a.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(BaseActivity baseActivity, String str, String str2) {
        c cVar = new c(str2);
        d dVar = new d();
        Boolean bool = Boolean.TRUE;
        c(baseActivity, "温馨提示", str, "确认", cVar, "取消", dVar, bool, bool);
    }

    public static void b(Context context, String str, String str2, String str3, Consumer consumer, Boolean bool, Boolean bool2) {
        u0.f.e(context, str, str2, str3, consumer, null, null, bool.booleanValue(), bool2.booleanValue());
    }

    public static void c(Context context, String str, String str2, String str3, Consumer consumer, String str4, Consumer consumer2, Boolean bool, Boolean bool2) {
        u0.f.e(context, str, str2, str3, consumer, str4, consumer2, bool.booleanValue(), bool2.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(BaseActivity baseActivity, String str) {
        e(baseActivity, str);
    }

    public static void e(Context context, String str) {
        k kVar = new k();
        n nVar = new n();
        Boolean bool = Boolean.TRUE;
        c(context, "温馨提示", str, "确认", kVar, "取消", nVar, bool, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(BaseActivity baseActivity, String str, Runnable runnable) {
        g(baseActivity, str, runnable);
    }

    public static void g(Context context, String str, Runnable runnable) {
        o oVar = new o(runnable);
        p pVar = new p();
        Boolean bool = Boolean.TRUE;
        c(context, "温馨提示", str, "确认", oVar, "取消", pVar, bool, bool);
    }

    public static void h(Context context, String str, Runnable runnable, Runnable runnable2) {
        q qVar = new q(runnable);
        r rVar = new r(runnable2);
        Boolean bool = Boolean.TRUE;
        c(context, "温馨提示", str, "确认", qVar, "取消", rVar, bool, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(BaseActivity baseActivity, String str) {
        s sVar = new s(baseActivity);
        Boolean bool = Boolean.FALSE;
        b(baseActivity, "温馨提示", str, "确认", sVar, bool, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(BaseActivity baseActivity, String str, String str2, Runnable runnable) {
        t tVar = new t(runnable);
        Boolean bool = Boolean.FALSE;
        b(baseActivity, str, str2, "确认", tVar, bool, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(BaseActivity baseActivity, Runnable runnable) {
        i iVar = new i(runnable);
        j jVar = new j();
        Boolean bool = Boolean.TRUE;
        c(baseActivity, "温馨提示", "您确定要注销用户吗？所有用户数据将被清空，无法还原！", "确定", iVar, "取消", jVar, bool, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l(BaseActivity baseActivity, String str, String str2, Runnable runnable) {
        m(baseActivity, str, str2, runnable);
    }

    public static void m(Context context, String str, String str2, Runnable runnable) {
        C0048a c0048a = new C0048a(runnable);
        b bVar = new b();
        Boolean bool = Boolean.FALSE;
        c(context, str, str2, "确定", c0048a, "取消", bVar, bool, bool);
    }

    public static void n(Context context, String str, String str2, Runnable runnable) {
        g gVar = new g(runnable);
        h hVar = new h();
        Boolean bool = Boolean.TRUE;
        c(context, str, str2, "确定", gVar, "取消", hVar, bool, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(BaseActivity baseActivity) {
        e eVar = new e(baseActivity);
        f fVar = new f();
        Boolean bool = Boolean.TRUE;
        c(baseActivity, "温馨提示", "您确定要退出登录吗？", "确定", eVar, "取消", fVar, bool, bool);
    }
}
