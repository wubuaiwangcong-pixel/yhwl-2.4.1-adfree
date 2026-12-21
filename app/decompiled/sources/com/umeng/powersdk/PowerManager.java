package com.umeng.powersdk;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.umeng.powersdk.internal.d;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class PowerManager {
    public static final String TAG = "PowerManager";
    public static Context a = null;
    public static boolean b = false;
    public static EfsReporter c = null;
    public static PowerConfigManager d = null;
    public static boolean isDebug = true;

    public static Context getApplicationContext() {
        return a;
    }

    public static PowerConfigManager getPowerConfigManager() {
        return d;
    }

    public static EfsReporter getReporter() {
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x001d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init power manager error! parameter is null!";
                } else {
                    if (isInit()) {
                        a = context.getApplicationContext();
                        c = efsReporter;
                        d = new PowerConfigManager(context, efsReporter);
                        b = true;
                        d.c.a.a();
                        return;
                    }
                    if (isDebug) {
                        return;
                    } else {
                        str = "invalid init ！";
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            if (isInit()) {
                a = context.getApplicationContext();
                c = efsReporter;
                d = new PowerConfigManager(context, efsReporter);
                b = true;
                d.c.a.a();
                return;
            }
            if (isDebug) {
                return;
            } else {
                str = "invalid init ！";
            }
        }
        Log.e(TAG, str);
    }

    public static boolean isInit() {
        return b;
    }

    public static void onActivityResumed(Activity activity) {
        d dVar = d.c.a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer()) {
                dVar.c = new WeakReference<>(activity);
            }
        } catch (Throwable unused) {
        }
    }

    public static void onActivityStarted(Activity activity) {
        d dVar = d.c.a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer() && activity != null) {
                if (dVar.f) {
                    dVar.f = false;
                    return;
                }
                int i = dVar.e + 1;
                dVar.e = i;
                if (i == 1) {
                    dVar.d = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void onActivityStopped(Activity activity) {
        d.c.a.a(activity);
    }
}
