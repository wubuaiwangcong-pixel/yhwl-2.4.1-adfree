package com.umeng.crash;

import android.util.Log;
import com.umeng.crash.internal.h;
import com.umeng.crash.internal.j;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class a {
    public static final a b = new a();
    public c.b a;

    public final void a(String str, boolean z) {
        BufferedOutputStream bufferedOutputStream;
        try {
            c.b bVar = this.a;
            if (bVar == null) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Custom", "config null.");
                }
                byte[] bArr = h.a;
                return;
            }
            c.a aVar = bVar.a;
            if (aVar == null) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Custom", "callback null.");
                }
                byte[] bArr2 = h.a;
                return;
            }
            if (!bVar.k) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Custom", "custom disabled");
                }
                byte[] bArr3 = h.a;
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.umeng.crash.internal.b bVar2 = com.umeng.crash.internal.b.n;
            String strA = h.a(jCurrentTimeMillis, "_exception.log");
            File file = new File(bVar2.c, strA);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (parentFile != null && !parentFile.canWrite()) {
                String str2 = "Log directory is not writable: " + parentFile.getAbsolutePath();
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Custom", str2);
                    return;
                }
                return;
            }
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false));
            try {
                h.a(bufferedOutputStream, j.a("exception", jCurrentTimeMillis, strA));
                byte[] bArr4 = h.a;
                bufferedOutputStream.write(bArr4);
                h.a(bufferedOutputStream, j.d());
                bufferedOutputStream.write(bArr4);
                h.a(bufferedOutputStream, str + UMCustomLogInfoBuilder.LINE_SEP);
                if (z) {
                    bufferedOutputStream.write(bArr4);
                    h.a(bufferedOutputStream, j.g());
                }
                UCrash.a aVar2 = (UCrash.a) aVar;
                aVar2.a(bufferedOutputStream, "exception");
                bufferedOutputStream.flush();
                aVar2.a("exception", file.getPath());
                h.a(bufferedOutputStream);
            } catch (Throwable th) {
                th = th;
                try {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Custom", "custom log failed", th);
                    }
                } finally {
                    h.a(bufferedOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
    }
}
