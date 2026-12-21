package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c {

    public interface a {
    }

    public static class b {
        public a a;
        public boolean b;
        public boolean c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
    }

    public static synchronized int a(Context context, b bVar) {
        int i;
        try {
            com.umeng.crash.a.b.a = bVar;
            if (bVar.b || bVar.f || bVar.i) {
                if (context instanceof Application) {
                    com.umeng.crash.internal.c.f.a((Application) context);
                }
            }
            if (bVar.b) {
                com.umeng.crash.b bVar2 = com.umeng.crash.b.c;
                bVar2.a = bVar;
                bVar2.b = Thread.getDefaultUncaughtExceptionHandler();
                try {
                    Thread.setDefaultUncaughtExceptionHandler(bVar2);
                } catch (Throwable th) {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Java", "setDefaultUncaughtExceptionHandler failed", th);
                    }
                }
            }
            i = 0;
            if (bVar.f || bVar.i) {
                f fVar = f.e;
                try {
                    System.loadLibrary("ucrash");
                    fVar.a = bVar;
                    try {
                        int iInit = UCrashJNI.init(com.umeng.crash.internal.b.n.i, com.umeng.crash.internal.d.a);
                        if (iInit != 0) {
                            String str = "init failed code: " + iInit;
                            if (com.umeng.crash.internal.d.a) {
                                Log.e("UCrash.Native", str);
                            }
                            i = -4;
                        } else if (!bVar.f || UCrashJNI.registerNative(bVar.g) == 0) {
                            if (bVar.i) {
                                try {
                                    if (Looper.myLooper() == Looper.getMainLooper()) {
                                        int iRegisterAnr = UCrashJNI.registerAnr(bVar.j);
                                        if (iRegisterAnr != 0) {
                                            String str2 = "register anr failed, code: " + iRegisterAnr;
                                            if (com.umeng.crash.internal.d.a) {
                                                Log.e("UCrash.Native", str2);
                                            }
                                        }
                                    } else {
                                        if (com.umeng.crash.internal.d.a) {
                                            Log.w("UCrash.Native", "ANR register: not on main thread, posting to main thread");
                                        }
                                        new Handler(Looper.getMainLooper()).post(new d(bVar.j));
                                    }
                                } catch (Throwable th2) {
                                    if (com.umeng.crash.internal.d.a) {
                                        Log.e("UCrash.Native", "register anr exception", th2);
                                    }
                                }
                            }
                            fVar.b = true;
                        } else {
                            i = -5;
                        }
                    } catch (Throwable unused) {
                        i = -100;
                    }
                } catch (Throwable unused2) {
                    i = -3;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return i;
    }
}
