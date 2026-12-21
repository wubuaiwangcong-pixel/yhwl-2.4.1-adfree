package com.umeng.crash;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.crash.internal.h;
import com.umeng.crash.internal.j;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
class UCrashJNI {
    private static String getValue(int i) {
        f fVar = f.e;
        if (i == 1) {
            return j.d();
        }
        if (i == 100) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            fVar.d = jCurrentTimeMillis;
            fVar.c = h.a(jCurrentTimeMillis, "_jni.log");
            return com.umeng.crash.internal.b.n.c + File.separator + fVar.c;
        }
        if (i == 101) {
            return j.a(UCrashCallback.TYPE_NATIVE, fVar.d, fVar.c);
        }
        if (i != 200) {
            return i == 201 ? j.a(UCrashCallback.TYPE_ANR, fVar.d, fVar.c) : "";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        fVar.d = jCurrentTimeMillis2;
        fVar.c = h.a(jCurrentTimeMillis2, "_anr.log");
        return com.umeng.crash.internal.b.n.c + File.separator + fVar.c;
    }

    public static native int init(String str, boolean z);

    private static void onAnr(String str) {
        f.a(str);
    }

    private static void onAnrSignal() {
        String str = "onAnrSignal time: " + new Date();
        if (com.umeng.crash.internal.d.a) {
            Log.w("UCrash.Native", str);
        }
        new Handler(Looper.getMainLooper()).sendEmptyMessage(0);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0126 A[Catch: all -> 0x012a, TRY_LEAVE, TryCatch #2 {all -> 0x012a, blocks: (B:44:0x0120, B:46:0x0126), top: B:58:0x0120 }] */
    private static void onCrash(String str, boolean z, String str2) {
        BufferedOutputStream bufferedOutputStream;
        String strA;
        f fVar = f.e;
        String str3 = "onCrash time: " + new Date();
        if (com.umeng.crash.internal.d.a) {
            Log.w("UCrash.Native", str3);
        }
        c.b bVar = fVar.a;
        if (bVar == null) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Native", "onCrash config null.");
                return;
            }
            return;
        }
        c.a aVar = bVar.a;
        if (aVar == null) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Native", "onCrash callback null.");
                return;
            }
            return;
        }
        if (z) {
            try {
                str2 = j.h();
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = null;
                try {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
                    }
                } finally {
                    h.a(bufferedOutputStream);
                }
            }
        }
        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str, true));
        try {
            byte[] bArr = h.a;
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.b(str2));
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.c());
            if (bVar.h) {
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.write("dumping all threads:\n".getBytes("UTF-8"));
                h.a(bufferedOutputStream, j.c(str2));
            }
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.i());
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.k());
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.f());
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.e());
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.g());
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.b());
            bufferedOutputStream.write(bArr);
            h.a(bufferedOutputStream, j.j());
            bufferedOutputStream.write(bArr);
            try {
                strA = j.a(UMGlobalContext.getAppContext().getFilesDir().getParent());
            } catch (Throwable th2) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Utils", "getDiskInfo", th2);
                }
                strA = UMCustomLogInfoBuilder.LINE_SEP;
            }
            h.a(bufferedOutputStream, strA);
            UCrash.a aVar2 = (UCrash.a) aVar;
            aVar2.a(bufferedOutputStream, UCrashCallback.TYPE_NATIVE);
            bufferedOutputStream.flush();
            aVar2.a(UCrashCallback.TYPE_NATIVE, str);
            if (!bVar.g) {
                com.umeng.crash.internal.c cVar = com.umeng.crash.internal.c.f;
                Iterator<Activity> it = cVar.a.iterator();
                while (it.hasNext()) {
                    it.next().finish();
                }
                cVar.a.clear();
            }
            h.a(bufferedOutputStream);
        } catch (Throwable th3) {
            th = th3;
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
            }
        }
    }

    public static native void onJavaCrashed();

    public static native int registerAnr(boolean z);

    public static native int registerNative(boolean z);
}
