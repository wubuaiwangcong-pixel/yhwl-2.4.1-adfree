package r0;

import android.app.Activity;
import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class e {
    public static v0.b a;
    public static WeakReference b;
    public static Runnable c;

    public static /* synthetic */ void b(DialogInterface dialogInterface) {
        Runnable runnable = c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void c() {
        try {
            v0.b bVar = a;
            if (bVar == null || bVar.isShowing()) {
                return;
            }
            a.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void d() {
        try {
            v0.b bVar = a;
            if (bVar == null || !bVar.isShowing()) {
                return;
            }
            a.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized void e() {
        f(null);
    }

    public static synchronized void f(Activity activity) {
        WeakReference weakReference;
        Activity activity2;
        v0.b bVar = a;
        if (bVar != null && bVar.isShowing()) {
            if (activity == null || (weakReference = b) == null || (activity2 = (Activity) weakReference.get()) == null || activity2 == activity) {
                WeakReference weakReference2 = b;
                Activity activity3 = weakReference2 != null ? (Activity) weakReference2.get() : null;
                try {
                    v0.b bVar2 = a;
                    if (bVar2 != null && bVar2.isShowing()) {
                        if (activity3 == null || activity3.isFinishing()) {
                            a.dismiss();
                        } else {
                            activity3.runOnUiThread(new Runnable() { // from class: r0.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    e.d();
                                }
                            });
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                a = null;
                b = null;
                c = null;
                return;
            }
            return;
        }
        a = null;
        b = null;
        c = null;
    }

    public static boolean g() {
        v0.b bVar = a;
        return bVar != null && bVar.isShowing();
    }

    public static void l(Activity activity) {
        o(activity, "加载中...", false, null);
    }

    public static void m(Activity activity, String str) {
        o(activity, str, false, null);
    }

    public static void n(Activity activity, String str, boolean z) {
        o(activity, str, z, null);
    }

    public static synchronized void o(Activity activity, String str, boolean z, Runnable runnable) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    e();
                    b = new WeakReference(activity);
                    c = runnable;
                    v0.b bVar = new v0.b(activity, str, z);
                    a = bVar;
                    if (z && runnable != null) {
                        bVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: r0.a
                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                                e.b(dialogInterface);
                            }
                        });
                    }
                    activity.runOnUiThread(new Runnable() { // from class: r0.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            e.c();
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void p(final String str) {
        v0.b bVar = a;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        WeakReference weakReference = b;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: r0.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a.c(str);
            }
        });
    }
}
