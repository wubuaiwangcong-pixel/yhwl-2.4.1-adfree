package com.umeng.crash;

import android.app.ActivityManager;
import android.util.Log;
import com.umeng.analytics.pro.r;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.crash.internal.h;
import com.umeng.crash.internal.j;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class f {
    public static final f e = new f();
    public c.b a;
    public boolean b;
    public String c;
    public long d;

    public static void a(String str) {
        BufferedOutputStream bufferedOutputStream;
        String strA;
        String str2;
        String str3 = "onAnr time: " + new Date() + " path:" + str;
        if (com.umeng.crash.internal.d.a) {
            Log.w("UCrash.Native", str3);
        }
        try {
            c.b bVar = e.a;
            if (bVar == null) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Native", "onAnr config null.");
                }
                byte[] bArr = h.a;
                return;
            }
            c.a aVar = bVar.a;
            if (aVar == null) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Native", "onAnr callback null.");
                }
                byte[] bArr2 = h.a;
                return;
            }
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str, true));
            try {
                byte[] bArr3 = h.a;
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.b(j.h()));
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.c());
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.i());
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.k());
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.f());
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.e());
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.b());
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.j());
                bufferedOutputStream.write(bArr3);
                try {
                    strA = j.a(UMGlobalContext.getAppContext().getFilesDir().getParent());
                } catch (Throwable th) {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Utils", "getDiskInfo", th);
                    }
                    strA = UMCustomLogInfoBuilder.LINE_SEP;
                }
                h.a(bufferedOutputStream, strA);
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, j.g());
                UCrash.a aVar2 = (UCrash.a) aVar;
                aVar2.a(bufferedOutputStream, UCrashCallback.TYPE_ANR);
                a(str, bufferedOutputStream, false);
                String str4 = String.format(Locale.US, "Process Name: '%s'\nThread Name: '%s'\nANR Time: %s\n\nANR Info:\n", com.umeng.crash.internal.b.n.e, j.h(), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date()));
                bufferedOutputStream.write(bArr3);
                h.a(bufferedOutputStream, str4);
                bufferedOutputStream.flush();
                ActivityManager.ProcessErrorStateInfo processErrorStateInfoA = j.a();
                if (processErrorStateInfoA != null) {
                    str2 = processErrorStateInfoA.longMsg;
                } else {
                    str2 = "(get failed)";
                    try {
                        if (com.umeng.crash.internal.d.a) {
                            Log.e("UCrash.Native", "checkProcessAnrState false, not ANR.");
                        }
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e2) {
                            if (com.umeng.crash.internal.d.a) {
                                Log.e("UCrash.Native", "close outputStream failed", e2);
                            }
                        }
                        File file = new File(str);
                        if (file.exists()) {
                            file.delete();
                        }
                        File file2 = new File(str + ".traces.dp");
                        if (file2.exists()) {
                            file2.delete();
                        }
                        File file3 = new File(str + ".traces.hk");
                        if (file3.exists()) {
                            file3.delete();
                        }
                        h.a(bufferedOutputStream);
                        return;
                    } catch (Exception unused) {
                    }
                }
                h.a(bufferedOutputStream, str2);
                bufferedOutputStream.flush();
                a(str, bufferedOutputStream, true);
                aVar2.a(UCrashCallback.TYPE_ANR, str);
                h.a(bufferedOutputStream);
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Native", "onLogGenerated(TYPE_NATIVE) failed", th);
                    }
                } finally {
                    h.a(bufferedOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
    }

    public static void a(String str, BufferedOutputStream bufferedOutputStream, boolean z) throws Throwable {
        boolean z2;
        Throwable th;
        FileInputStream fileInputStream;
        File file = new File(str + ".traces.hk");
        if (!file.exists() || file.length() <= 0) {
            z2 = false;
        } else {
            if (com.umeng.crash.internal.d.a) {
                Log.i("UCrash.Native", "anr traces hk exists");
            }
            z2 = true;
        }
        File file2 = new File(str + ".traces.dp");
        if (file2.exists() && file2.length() > 0) {
            if (com.umeng.crash.internal.d.a) {
                Log.i("UCrash.Native", "anr traces dp exists");
            }
            if (z2) {
                file2.delete();
            } else {
                file = file2;
            }
        }
        if (file.exists()) {
            bufferedOutputStream.write(h.a);
            bufferedOutputStream.write("anr traces:\n".getBytes("UTF-8"));
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[r.a.u];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i != -1) {
                            bufferedOutputStream.write(bArr, 0, i);
                        } else {
                            bufferedOutputStream.flush();
                            h.a(fileInputStream);
                            file.delete();
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    h.a(fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } else if (z && com.umeng.crash.internal.d.a) {
            Log.i("UCrash.Native", "anr traces not exists");
        }
    }
}
