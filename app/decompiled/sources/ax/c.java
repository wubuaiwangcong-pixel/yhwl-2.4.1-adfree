package ax;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import q0.i;
import x0.d;
import x0.q;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class c {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static boolean b = false;

    public class a implements y0.b {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // y0.b
        public void a(String str) {
            c.b = false;
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, ArrayList arrayList) {
            c.b = false;
            q qVarG = c.g(arrayList);
            if (qVarG == null) {
                return;
            }
            c.i(this.a, qVarG);
        }
    }

    public static /* synthetic */ void a(Activity activity, q qVar) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        String strB = qVar.b() == null ? "" : qVar.b();
        if (strB.equals(i.a().b("noticeTime"))) {
            return;
        }
        i.a().d("noticeTime", strB);
        new ay.c(activity, qVar).show();
    }

    public static void e(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        String strB = i.a().b("ispId");
        if (h(strB) && !b) {
            b = true;
            z0.b.k(strB, new a(activity));
        }
    }

    public static int f(q qVar, q qVar2) {
        String strB = "";
        String strB2 = (qVar == null || qVar.b() == null) ? "" : qVar.b();
        if (qVar2 != null && qVar2.b() != null) {
            strB = qVar2.b();
        }
        return strB2.compareTo(strB);
    }

    public static q g(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        q qVar = (q) arrayList.get(0);
        for (int i = 1; i < arrayList.size(); i++) {
            q qVar2 = (q) arrayList.get(i);
            if (qVar2 != null && f(qVar2, qVar) > 0) {
                qVar = qVar2;
            }
        }
        return qVar;
    }

    public static boolean h(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return false;
        }
        try {
            return Integer.parseInt(strTrim) > 0;
        } catch (NumberFormatException unused) {
        }
    }

    public static void i(final Activity activity, final q qVar) {
        a.post(new Runnable() { // from class: ax.b
            @Override // java.lang.Runnable
            public final void run() {
                c.a(activity, qVar);
            }
        });
    }
}
