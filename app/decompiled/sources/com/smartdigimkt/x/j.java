package com.smartdigimkt.x;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import com.smartdigimkt.i3.n;
import com.smartdigimkt.n1.i0;
import com.smartdigimkt.r4.q;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import com.smartdigimkt.sdk.core.SDKContext;
import com.smartdigimkt.t2.o;
import com.smartdigimkt.t2.w;
import com.smartdigimkt.t2.z;
import com.smartdigimkt.v2.p;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.blueconnect.BleProtocol;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j {
    public static volatile j u;
    public ArrayList f;
    public Context g;
    public volatile boolean h;
    public long i;
    public com.smartdigimkt.a0.h j;
    public com.smartdigimkt.a0.j k;
    public volatile Boolean n;
    public volatile Boolean o;
    public volatile boolean p;
    public WeakReference q;
    public final String a = j.class.getSimpleName();
    public volatile boolean c = false;
    public final Object e = new Object();
    public boolean l = false;
    public boolean m = false;
    public final Object r = new Object();
    public boolean b = false;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final CopyOnWriteArrayList s = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList t = new CopyOnWriteArrayList();

    public j() {
        if (SDKContext.getInstance().j()) {
            com.smartdigimkt.r4.j.a();
        }
    }

    public static j a() {
        if (u == null) {
            synchronized (j.class) {
                try {
                    if (u == null) {
                        u = new j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return u;
    }

    public final void b(boolean z) {
        if (!this.p) {
            this.p = true;
        }
        this.h = z;
        if (z) {
            com.smartdigimkt.a0.h hVar = this.j;
            if (hVar != null) {
                long j = this.i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.smartdigimkt.a0.k kVar = hVar.a;
                com.smartdigimkt.a3.a aVar = ((com.smartdigimkt.a0.b) kVar).d;
                int i = aVar.c;
                com.smartdigimkt.b3.b bVar = ((com.smartdigimkt.a0.b) kVar).c;
                com.smartdigimkt.f3.c cVar = new com.smartdigimkt.f3.c(String.valueOf(i), (String) null);
                cVar.a = "1004721";
                cVar.a(aVar);
                cVar.l = String.valueOf(j);
                cVar.m = String.valueOf(jCurrentTimeMillis);
                if (bVar != null) {
                    if (!TextUtils.isEmpty(((com.smartdigimkt.b3.c) bVar).K)) {
                        cVar.n = ((com.smartdigimkt.b3.c) bVar).K;
                    }
                    cVar.o = ((com.smartdigimkt.b3.c) bVar).k;
                    cVar.p = ((com.smartdigimkt.b3.c) bVar).a;
                    if (bVar instanceof com.smartdigimkt.b3.b) {
                        cVar.q = ((com.smartdigimkt.b3.l) bVar).c0;
                    }
                }
                cVar.r = String.valueOf(i);
                com.smartdigimkt.n3.k.a(cVar);
                this.j = null;
            }
        } else {
            this.i = System.currentTimeMillis();
        }
        if (!this.s.isEmpty()) {
            for (i0 i0Var : this.s) {
                if (z) {
                    i0Var.a.a(129);
                } else {
                    i0Var.a.a(BleProtocol.FunctionCode.SEND_TIME_RESP);
                }
            }
        }
        if (this.t.isEmpty()) {
            return;
        }
        Iterator it = this.t.iterator();
        if (it.hasNext()) {
            throw d.a(it);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018c A[Catch: all -> 0x000c, TryCatch #8 {all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:12:0x0018, B:14:0x001c, B:35:0x005c, B:43:0x006d, B:47:0x0073, B:53:0x0086, B:57:0x00b4, B:88:0x013a, B:99:0x0188, B:101:0x018c, B:102:0x0198, B:87:0x0137, B:56:0x00a6, B:52:0x0083, B:20:0x002b, B:22:0x002f, B:49:0x0079, B:59:0x00bc, B:73:0x00f8, B:75:0x0108, B:78:0x010e, B:80:0x0118, B:82:0x011e, B:62:0x00cf), top: B:130:0x0001, inners: #0, #7 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0108 A[Catch: all -> 0x010c, TryCatch #7 {all -> 0x010c, blocks: (B:59:0x00bc, B:73:0x00f8, B:75:0x0108, B:78:0x010e, B:80:0x0118, B:82:0x011e, B:62:0x00cf), top: B:128:0x00bc, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0118 A[Catch: all -> 0x010c, LOOP:1: B:80:0x0118->B:86:0x0134, LOOP_START, PHI: r0
      0x0118: PHI (r0v6 int) = (r0v1 int), (r0v7 int) binds: [B:79:0x0116, B:86:0x0134] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x010c, blocks: (B:59:0x00bc, B:73:0x00f8, B:75:0x0108, B:78:0x010e, B:80:0x0118, B:82:0x011e, B:62:0x00cf), top: B:128:0x00bc, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x011e A[Catch: all -> 0x010c, TRY_LEAVE, TryCatch #7 {all -> 0x010c, blocks: (B:59:0x00bc, B:73:0x00f8, B:75:0x0108, B:78:0x010e, B:80:0x0118, B:82:0x011e, B:62:0x00cf), top: B:128:0x00bc, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0154 A[Catch: all -> 0x0188, TRY_ENTER, TryCatch #2 {all -> 0x0188, blocks: (B:90:0x0154, B:94:0x0164, B:97:0x016b, B:91:0x0159), top: B:117:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0159 A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:90:0x0154, B:94:0x0164, B:97:0x016b, B:91:0x0159), top: B:117:0x0152 }] */
    public final synchronized void a(Context context, boolean z) {
        File file;
        Application application;
        com.smartdigimkt.m1.d dVarA;
        Context contextD;
        Context contextD2;
        File filesDir;
        long jA;
        File[] fileArrListFiles;
        ArrayList arrayList;
        long jCurrentTimeMillis;
        File file2;
        Context baseContext;
        try {
            if (context instanceof Activity) {
                a((Activity) context);
            }
            Context context2 = context;
            int i = 0;
            while (true) {
                file = null;
                if (i < 5 && context2 != null) {
                    if (context2 instanceof Application) {
                        application = (Application) context2;
                        break;
                    }
                    try {
                        Context applicationContext = context2.getApplicationContext();
                        if (applicationContext instanceof Application) {
                            application = (Application) applicationContext;
                            break;
                        } else if ((context2 instanceof ContextWrapper) && (baseContext = ((ContextWrapper) context2).getBaseContext()) != context2) {
                            i++;
                            context2 = baseContext;
                        }
                    } catch (Throwable unused) {
                    }
                }
                application = null;
                break;
            }
            if (application == null) {
                try {
                    Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
                    application = objInvoke instanceof Application ? (Application) objInvoke : null;
                } catch (Throwable unused2) {
                }
            }
            Context applicationContext2 = application != null ? application.getApplicationContext() : null;
            if (applicationContext2 == null && context != null) {
                try {
                    applicationContext2 = context.getApplicationContext();
                } catch (Throwable unused3) {
                }
            }
            if (applicationContext2 != null) {
                context = applicationContext2;
            }
            this.g = context;
            if (context == null) {
                return;
            }
            this.h = z;
            this.p = false;
            if (application != null) {
                try {
                    application.registerActivityLifecycleCallbacks(new com.smartdigimkt.z.e());
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            z zVarA = z.a();
            zVarA.getClass();
            n.a().getClass();
            zVarA.e = n.a(4);
            z zVarA2 = z.a();
            if (!zVarA2.d) {
                com.smartdigimkt.q3.f.a().a(new w(zVarA2), 0L, 13);
            }
            n.a().getClass();
            try {
                try {
                    long jA2 = n.a(1);
                    String strB = n.a().b(1);
                    if (!TextUtils.isEmpty(strB)) {
                        File file3 = new File(strB);
                        if (file3.exists()) {
                            try {
                                if (file3.isDirectory()) {
                                    jA = q.b(file3);
                                } else {
                                    jA = q.a(file3);
                                }
                            } catch (Throwable unused4) {
                                jA = 0;
                            }
                        }
                        if (jA > 0 && jA > jA2 * 1.5d) {
                            fileArrListFiles = new File(strB).listFiles();
                            arrayList = new ArrayList();
                            if (fileArrListFiles != null) {
                                Collections.addAll(arrayList, fileArrListFiles);
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (arrayList.size() > 0) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    file2 = (File) arrayList.get(i2);
                                    if (jCurrentTimeMillis - file2.lastModified() > 172800000) {
                                        try {
                                            file2.delete();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                }
                            }
                        }
                        o.b().getClass();
                        dVarA = com.smartdigimkt.m1.d.a();
                        contextD = SDKContext.getInstance().d();
                        dVarA.getClass();
                        if (contextD != null) {
                            contextD2 = contextD.getApplicationContext();
                        } else {
                            contextD2 = SDKContext.getInstance().d();
                        }
                        if (contextD2 != null && (filesDir = contextD2.getFilesDir()) != null) {
                            file = new File(filesDir.getAbsoluteFile().getAbsolutePath() + "/sdm_optres/");
                        }
                        dVarA.d = file;
                        if (file != null) {
                            com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.m1.a(dVarA, contextD));
                        }
                        com.smartdigimkt.t2.e eVarA = com.smartdigimkt.t2.e.a();
                        eVarA.getClass();
                        com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.t2.d(eVarA));
                    }
                    jA = 0;
                    if (jA > 0) {
                        fileArrListFiles = new File(strB).listFiles();
                        arrayList = new ArrayList();
                        if (fileArrListFiles != null) {
                            Collections.addAll(arrayList, fileArrListFiles);
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (arrayList.size() > 0) {
                            while (i2 < arrayList.size()) {
                                file2 = (File) arrayList.get(i2);
                                if (jCurrentTimeMillis - file2.lastModified() > 172800000) {
                                    file2.delete();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (contextD != null) {
                    contextD2 = contextD.getApplicationContext();
                } else {
                    contextD2 = SDKContext.getInstance().d();
                }
                if (contextD2 != null) {
                    file = new File(filesDir.getAbsoluteFile().getAbsolutePath() + "/sdm_optres/");
                }
            } catch (Throwable unused6) {
            }
            o.b().getClass();
            dVarA = com.smartdigimkt.m1.d.a();
            contextD = SDKContext.getInstance().d();
            dVarA.getClass();
            dVarA.d = file;
            if (file != null) {
                com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.m1.a(dVarA, contextD));
            }
            com.smartdigimkt.t2.e eVarA2 = com.smartdigimkt.t2.e.a();
            eVarA2.getClass();
            com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.t2.d(eVarA2));
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final boolean b() {
        if (this.o != null && !this.o.booleanValue()) {
            return true;
        }
        com.smartdigimkt.p4.a aVarA = com.smartdigimkt.o4.e.c().a();
        if (aVarA.g) {
            return true;
        }
        this.o = Boolean.valueOf(aVarA.O == 1);
        if (!this.o.booleanValue()) {
            return true;
        }
        if (this.n == null) {
            if (this.o == null) {
                com.smartdigimkt.p4.a aVarA2 = com.smartdigimkt.o4.e.c().a();
                if (!aVarA2.g) {
                    this.o = Boolean.valueOf(aVarA2.O == 1);
                }
            }
            if (this.o != null && this.o.booleanValue()) {
                com.smartdigimkt.q3.f.a().a(new h(this));
            }
        }
        if (this.n != null) {
            return this.n.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:49:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(i iVar) {
        Context context;
        if (this.b) {
            if (iVar != null) {
                ((com.smartdigimkt.s3.l) iVar).a();
                return;
            }
            return;
        }
        synchronized (this.e) {
            try {
                if (this.d.get()) {
                    if (iVar != null) {
                        this.f.add(iVar);
                    }
                    return;
                }
                if (this.f == null) {
                    this.f = new ArrayList();
                }
                this.d.set(true);
                if (iVar != null) {
                    this.f.add(iVar);
                }
                if (!this.c) {
                    this.c = true;
                }
                Context context2 = this.g;
                if (context2 != null) {
                    try {
                        Boolean bool = (Boolean) com.smartdigimkt.k4.c.a().a(context2, "sdm_adx_rp_sdk").b(Boolean.TRUE, "adx_first_init");
                        if (bool != null && !bool.booleanValue()) {
                            a(true);
                        } else {
                            context = this.g;
                            if (context != null) {
                                com.smartdigimkt.k4.c.a().a(context, "sdm_adx_rp_sdk").a(Boolean.FALSE, "adx_first_init");
                            }
                            p.c().i();
                            a(true);
                        }
                    } catch (Throwable unused) {
                    }
                } else {
                    context = this.g;
                    if (context != null) {
                        try {
                            com.smartdigimkt.k4.c.a().a(context, "sdm_adx_rp_sdk").a(Boolean.FALSE, "adx_first_init");
                        } catch (Throwable unused2) {
                        }
                    }
                    p.c().i();
                    a(true);
                }
                com.smartdigimkt.q3.f.a().c(new g(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(boolean z) {
        synchronized (this.e) {
            if (z) {
                try {
                    this.b = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.f.size();
            for (int i = 0; i < size; i++) {
                com.smartdigimkt.s3.l lVar = (i) this.f.get(i);
                if (lVar != null) {
                    if (z) {
                        lVar.a();
                    } else {
                        ISDMAdManager.BidTokenCallBack bidTokenCallBack = lVar.a;
                        if (bidTokenCallBack != null) {
                            bidTokenCallBack.onComplete((JSONObject) null);
                        }
                    }
                }
            }
            this.f.clear();
            this.d.set(false);
        }
    }

    public final void a(Activity activity) {
        synchronized (this.r) {
            this.q = new WeakReference(activity);
        }
    }

    public static JSONArray a(Map map) {
        String str = (String) com.smartdigimkt.r4.k.a(map, "nv_tmpl_id", "[\"1\",\"2\",\"3\",\"4\",\"5\"]");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    return jSONArray;
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(SdkVersion.MINI_VERSION);
        jSONArray2.put("2");
        jSONArray2.put("3");
        jSONArray2.put("4");
        jSONArray2.put("5");
        return jSONArray2;
    }
}
