package com.umeng.crash;

import android.app.Activity;
import android.os.Process;
import android.util.Log;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.crash.internal.h;
import com.umeng.crash.internal.j;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements Thread.UncaughtExceptionHandler {
    public static final b c = new b();
    public c.b a;
    public Thread.UncaughtExceptionHandler b;

    public final void a(Thread thread, Throwable th) {
        BufferedOutputStream bufferedOutputStream;
        String strA;
        c.b bVar = this.a;
        if (bVar == null) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Java", "config null.");
                return;
            }
            return;
        }
        c.a aVar = bVar.a;
        if (aVar == null) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Java", "callback null.");
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f fVar = f.e;
            if (fVar.b && fVar.a.i) {
                try {
                    UCrashJNI.onJavaCrashed();
                } catch (Throwable th2) {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Native", "notifyJavaCrashed failed", th2);
                    }
                }
            }
            com.umeng.crash.internal.b bVar2 = com.umeng.crash.internal.b.n;
            String strA2 = h.a(jCurrentTimeMillis, "_java.log");
            File file = new File(bVar2.c, strA2);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (parentFile != null && !parentFile.canWrite()) {
                String str = "Log directory is not writable: " + parentFile.getAbsolutePath();
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Java", str);
                    return;
                }
                return;
            }
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false));
            try {
                h.a(bufferedOutputStream, j.a(UCrashCallback.TYPE_JAVA, jCurrentTimeMillis, strA2));
                byte[] bArr = h.a;
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.d());
                String str2 = bVar2.e;
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                Locale locale = Locale.US;
                String str3 = String.format(locale, "Process Name: '%s'\nThread Name: '%s'\nBack traces starts.\n%sBack traces ends.\n", str2, thread.getName(), stringWriter);
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, str3);
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.i());
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.k());
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.j());
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.f());
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, String.format(locale, "recent status:\nlast version: '%s'\ndumping all threads: %s\n", bVar2.d, Boolean.valueOf(this.a.e)));
                if (this.a.e) {
                    h.a(bufferedOutputStream, j.c(thread.getName()));
                }
                this.a.getClass();
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.g());
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.b());
                bufferedOutputStream.write(bArr);
                try {
                    strA = j.a(UMGlobalContext.getAppContext().getFilesDir().getParent());
                } catch (Throwable th3) {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Utils", "getDiskInfo", th3);
                    }
                    strA = UMCustomLogInfoBuilder.LINE_SEP;
                }
                h.a(bufferedOutputStream, strA);
                bufferedOutputStream.write(bArr);
                h.a(bufferedOutputStream, j.c());
                if (this.a.d) {
                    bufferedOutputStream.write(bArr);
                    h.a(bufferedOutputStream, j.e());
                }
                UCrash.a aVar2 = (UCrash.a) aVar;
                aVar2.a(bufferedOutputStream, UCrashCallback.TYPE_JAVA);
                bufferedOutputStream.flush();
                aVar2.a(UCrashCallback.TYPE_JAVA, file.getPath());
                h.a(bufferedOutputStream);
            } catch (Throwable th4) {
                th = th4;
                try {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Java", "java crash failed", th);
                    }
                } finally {
                    h.a(bufferedOutputStream);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String str = "uncaughtException time: " + new Date();
        if (com.umeng.crash.internal.d.a) {
            Log.w("UCrash.Java", str);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        try {
            a(thread, th);
        } catch (Throwable th2) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Java", "handleException failed", th2);
            }
        }
        c.b bVar = this.a;
        if (bVar != null && bVar.c) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
                return;
            }
            return;
        }
        com.umeng.crash.internal.c cVar = com.umeng.crash.internal.c.f;
        Iterator<Activity> it = cVar.a.iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
        cVar.a.clear();
        try {
            Thread.sleep(500L);
        } catch (InterruptedException unused) {
        }
        Process.killProcess(Process.myPid());
        System.exit(10);
    }
}
