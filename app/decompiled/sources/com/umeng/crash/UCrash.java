package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.crash.internal.g;
import com.umeng.crash.internal.h;
import com.umeng.crash.internal.i;
import com.umeng.crash.internal.j;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class UCrash {
    public static boolean a;

    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ UCrashConfig b;

        public b(Context context, UCrashConfig uCrashConfig) {
            this.a = context;
            this.b = uCrashConfig;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File[] fileArrListFiles;
            try {
                i.a(this.a, this.b.url);
                Context context = this.a;
                String str = this.b.url;
                byte[] bArr = h.a;
                ArrayList arrayList = new ArrayList(1);
                arrayList.add("_exception.log.gz");
                String str2 = com.umeng.crash.internal.b.n.c;
                if (str2 == null) {
                    fileArrListFiles = new File[0];
                } else {
                    File file = new File(str2);
                    if (file.exists() && file.isDirectory()) {
                        fileArrListFiles = file.listFiles(new com.umeng.crash.internal.f(arrayList));
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        } else {
                            Arrays.sort(fileArrListFiles, new g());
                        }
                    } else {
                        fileArrListFiles = new File[0];
                    }
                }
                for (File file2 : fileArrListFiles) {
                    i.a(context, str, file2, false);
                }
                h.a();
            } catch (Throwable th) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash", "upload cache failed", th);
                }
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;

        public c(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                com.umeng.crash.internal.b bVar = com.umeng.crash.internal.b.n;
                Application application = bVar.a;
                if (com.umeng.crash.internal.e.a(application)) {
                    com.umeng.crash.a.b.a(this.a, this.b);
                    com.umeng.crash.internal.e.b(application);
                } else {
                    Log.e("UCrash", "generate custom log over limit. config:" + bVar.k);
                }
            } catch (Throwable th) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash", "generate custom log failed", th);
                }
            }
        }
    }

    public static void addHeader(String str, String str2) {
        com.umeng.crash.internal.b bVar = com.umeng.crash.internal.b.n;
        synchronized (bVar.m) {
            bVar.m.put(str, str2);
        }
    }

    public static void generateCustomLog(String str, boolean z) {
        if (!a) {
            Log.e("UCrash", "please call init first.");
            return;
        }
        try {
            com.umeng.crash.internal.a.a().execute(new c(str, z));
        } catch (Throwable th) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Executor", "execute", th);
            }
        }
    }

    public static synchronized void init(Context context, UCrashConfig uCrashConfig) {
        if (a) {
            if (com.umeng.crash.internal.d.a) {
                Log.w("UCrash", "init: skipped. already initialized.");
            }
            return;
        }
        if (context == null || uCrashConfig == null) {
            return;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        a aVar = new a(context, uCrashConfig);
        boolean z = false;
        com.umeng.crash.internal.d.a = uCrashConfig.logEnable || SdkVersion.MINI_VERSION.equals(j.a("debug.umeng.apm", "0"));
        com.umeng.crash.c.b bVar = new com.umeng.crash.c.b();
        bVar.a = aVar;
        if (uCrashConfig.anrEnable && UMUtils.isMainProgress(context)) {
            z = true;
        }
        bVar.i = z;
        bVar.j = uCrashConfig.anrTraceHkEnable;
        bVar.f = uCrashConfig.nativeCrashEnable;
        bVar.h = uCrashConfig.nativeDumpAllThreads;
        bVar.g = uCrashConfig.nativeCrashRethrow;
        bVar.b = uCrashConfig.javaCrashEnable;
        bVar.c = uCrashConfig.javaCrashRethrow;
        bVar.d = true;
        bVar.e = uCrashConfig.javaDumpAllThreads;
        bVar.k = uCrashConfig.customEnable;
        com.umeng.crash.internal.b.a(context);
        com.umeng.crash.internal.b bVar2 = com.umeng.crash.internal.b.n;
        bVar2.k = uCrashConfig.customFileSaveLimit;
        bVar2.l = uCrashConfig.customFileUploadLimit;
        int iA = com.umeng.crash.c.a(context, bVar);
        try {
            com.umeng.crash.internal.a.a().schedule(new b(context, uCrashConfig), 3L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            if (com.umeng.crash.internal.d.a) {
                Log.e("UCrash.Executor", "schedule", th);
            }
        }
        String str = "init version: 1.1.1, code: " + iA;
        if (com.umeng.crash.internal.d.a) {
            Log.i("UCrash", str);
        }
        a = true;
    }

    public static void reRegisterAnrHandler() {
        if (a) {
            f fVar = f.e;
            try {
                com.umeng.crash.c.b bVar = fVar.a;
                if (bVar != null && bVar.i) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        UCrashJNI.registerAnr(fVar.a.j);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new e());
                    }
                }
            } catch (Throwable th) {
                if (com.umeng.crash.internal.d.a) {
                    Log.e("UCrash.Native", "re-register anr exception", th);
                }
            }
        }
    }

    public static void updateCustomLogLimit(int i, int i2) {
        com.umeng.crash.internal.b bVar = com.umeng.crash.internal.b.n;
        bVar.k = i;
        bVar.l = i2;
    }

    public class a implements com.umeng.crash.c.a {
        public final /* synthetic */ UCrashConfig a;
        public final /* synthetic */ Context b;

        /* JADX INFO: renamed from: com.umeng.crash.UCrash$a$a, reason: collision with other inner class name */
        public class RunnableC0029a implements Runnable {
            public final /* synthetic */ File a;

            public RunnableC0029a(File file) {
                this.a = file;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                i.a(aVar.b, aVar.a.url, this.a, true);
            }
        }

        public a(Context context, UCrashConfig uCrashConfig) {
            this.a = uCrashConfig;
            this.b = context;
        }

        public final void a(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
            Map<String, String> extras;
            UCrashCallback uCrashCallback = this.a.callback;
            if (uCrashCallback == null || (extras = uCrashCallback.getExtras(str)) == null || extras.isEmpty()) {
                return;
            }
            for (String str2 : extras.keySet()) {
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = extras.get(str2);
                    if (!TextUtils.isEmpty(str3)) {
                        bufferedOutputStream.write(h.a);
                        h.a(bufferedOutputStream, str2 + UMCustomLogInfoBuilder.LINE_SEP + str3 + UMCustomLogInfoBuilder.LINE_SEP);
                    }
                }
            }
        }

        public final void a(String str, String str2) {
            String str3 = "type: " + str + ", path: " + str2;
            if (com.umeng.crash.internal.d.a) {
                Log.i("UCrash", str3);
            }
            File file = new File(str2);
            File fileA = i.a(file);
            UCrashConfig uCrashConfig = this.a;
            if (uCrashConfig.backupEnable && !TextUtils.isEmpty(uCrashConfig.backupDir)) {
                File file2 = new File(this.a.backupDir);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.renameTo(new File(file2, file.getName()));
            } else {
                file.delete();
            }
            if ("exception".equals(str) && !this.a.customUploadImmediately) {
                if (com.umeng.crash.internal.d.a) {
                    Log.i("UCrash", "custom log upload now: false");
                    return;
                }
                return;
            }
            RunnableC0029a runnableC0029a = new RunnableC0029a(fileA);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                try {
                    com.umeng.crash.internal.a.a().execute(runnableC0029a);
                    return;
                } catch (Throwable th) {
                    if (com.umeng.crash.internal.d.a) {
                        Log.e("UCrash.Executor", "execute", th);
                        return;
                    }
                    return;
                }
            }
            runnableC0029a.run();
        }
    }
}
