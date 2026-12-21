package com.tencent.mm.opensdk.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.utils.Log;
import com.umeng.analytics.pro.cl;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class g {
    private static volatile boolean ac = true;
    private static volatile com.tencent.mm.opensdk.a.a ad;
    private static volatile String af;
    private static volatile String ag;
    private static volatile int ah;
    private static volatile String ai;
    private static final Object ae = new Object();
    private static final ThreadLocal<a> aj = new ThreadLocal<>();

    public static final class a {
        String J;
        String Q;
        String appId;

        /* JADX INFO: renamed from: aq, reason: collision with root package name */
        long f161aq;

        /* JADX INFO: renamed from: ar, reason: collision with root package name */
        long f162ar;

        /* JADX INFO: renamed from: as, reason: collision with root package name */
        boolean f163as;
        String partnerId;
        String prepayId;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    private static long a(a aVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aVar.f162ar;
        if (jElapsedRealtime >= 0) {
            return jElapsedRealtime;
        }
        return 0L;
    }

    private static f b(a aVar) {
        f fVar = new f();
        fVar.H = "android";
        fVar.I = "opensdk";
        fVar.J = aVar.J;
        fVar.appId = aVar.appId;
        fVar.prepayId = aVar.prepayId;
        fVar.partnerId = aVar.partnerId;
        fVar.Q = aVar.Q;
        fVar.P = System.currentTimeMillis();
        fVar.K = e();
        fVar.L = ai;
        fVar.M = f();
        fVar.N = g();
        return fVar;
    }

    private static com.tencent.mm.opensdk.a.a c() {
        com.tencent.mm.opensdk.a.a aVar;
        if (!ac) {
            return null;
        }
        com.tencent.mm.opensdk.a.a aVar2 = ad;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (ae) {
            try {
                if (ad == null) {
                    ad = new b();
                }
                aVar = ad;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static void clear() {
        aj.remove();
    }

    private static void d() {
        com.tencent.mm.opensdk.a.a aVarC = c();
        if (aVarC == null) {
            return;
        }
        try {
            aVarC.flush();
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "flush ex: " + th.getMessage());
        }
    }

    private static String e() {
        String str = af;
        if (str != null) {
            return str;
        }
        af = Build.SDK_VERSION_NAME;
        return Build.SDK_VERSION_NAME;
    }

    private static String f() {
        String str = ag;
        if (str == null) {
            try {
                str = android.os.Build.VERSION.RELEASE;
            } catch (Throwable unused) {
                str = "";
            }
            ag = str;
        }
        return str;
    }

    private static int g() {
        int i = ah;
        if (i == 0) {
            try {
                i = android.os.Build.VERSION.SDK_INT;
            } catch (Throwable unused) {
                i = -1;
            }
            ah = i;
        }
        return i;
    }

    private static f a(String str, String str2, String str3, String str4) {
        f fVar = new f();
        fVar.H = "android";
        fVar.I = "opensdk";
        fVar.J = str4;
        fVar.appId = str;
        fVar.prepayId = str3;
        fVar.Q = str2;
        fVar.P = System.currentTimeMillis();
        fVar.K = e();
        fVar.L = ai;
        fVar.M = f();
        fVar.N = g();
        return fVar;
    }

    private static void b(Context context) {
        PackageInfo packageInfo;
        String str;
        if (ai != null || context == null) {
            return;
        }
        String str2 = "";
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo("com.tencent.mm", 0)) != null && (str = packageInfo.versionName) != null) {
                str2 = str;
            }
        } catch (Throwable unused) {
        }
        ai = str2;
    }

    public static void d(String str) {
        a(str, "pass", (JSONObject) null);
    }

    private static String e(String str) {
        if ("fail".equals(str)) {
            return "fail";
        }
        return "degrade".equals(str) ? "degrade" : "info";
    }

    public static void a(Context context) {
        try {
            a aVar = aj.get();
            if (aVar == null) {
                return;
            }
            String str = aVar.prepayId;
            if (str != null && str.length() > 0) {
                i.a(context, aVar.prepayId, aVar.J, aVar.f161aq, aVar.partnerId);
            }
            d();
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "onBeforePayLaunch ex: " + th.getMessage());
        }
    }

    private static void b(List<f> list, boolean z) {
        com.tencent.mm.opensdk.a.a aVarC = c();
        if (aVarC == null || list.isEmpty()) {
            return;
        }
        try {
            aVarC.a(list, z);
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "emit ex: " + th.getMessage());
        }
    }

    public static void a(Context context, String str, BaseReq baseReq) {
        String str2;
        try {
            if (ac && baseReq != null) {
                int type = baseReq.getType();
                if (type == 5) {
                    str2 = "pay";
                } else {
                    str2 = type == 27 ? "jointpay" : null;
                }
                if (str2 == null) {
                    aj.remove();
                    return;
                }
                b(context);
                a aVar = new a((byte) 0);
                aVar.J = UUID.randomUUID().toString();
                aVar.appId = str;
                aVar.Q = str2;
                aVar.f161aq = System.currentTimeMillis();
                aVar.f162ar = SystemClock.elapsedRealtime();
                if (baseReq instanceof PayReq) {
                    PayReq payReq = (PayReq) baseReq;
                    aVar.prepayId = payReq.prepayId;
                    aVar.partnerId = payReq.partnerId;
                }
                aj.set(aVar);
                f fVarB = b(aVar);
                fVarB.R = "pay_start";
                fVarB.S = cl.r;
                fVarB.T = cl.r;
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(fVarB);
                b(arrayList, true);
            }
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "onSendReqEnter ex: " + th.getMessage());
        }
    }

    public static void a(Context context, String str, String str2, String str3, int i, String str4) {
        try {
            if (ac) {
                i.a(context, str3, new h(context, str, str2, str3, i, str4));
            }
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "onPayResp ex: " + th.getMessage());
        }
    }

    public static /* synthetic */ void a(Context context, String str, String str2, String str3, int i, String str4, i.b bVar) {
        try {
            b(context);
            String string = bVar != null ? bVar.J : null;
            long j = bVar != null ? bVar.f170aq : 0L;
            if (string == 0 || string.length() <= 0) {
                string = UUID.randomUUID().toString();
            }
            f fVarA = a(str, str2, str3, string);
            fVarA.partnerId = bVar != null ? bVar.partnerId : null;
            fVarA.R = "pay_resp";
            fVarA.S = cl.r;
            fVarA.T = cl.r;
            f fVarA2 = a(str, str2, str3, string);
            fVarA2.partnerId = bVar != null ? bVar.partnerId : null;
            fVarA2.R = "pay_resp";
            fVarA2.S = "resp_received";
            fVarA2.Z = Integer.valueOf(i);
            if (i == 0) {
                fVarA2.T = "success";
                fVarA2.result = "success";
            } else if (i == -2) {
                fVarA2.T = "cancel";
                fVarA2.result = "cancel";
                fVarA2.V = "user_cancel";
            } else {
                fVarA2.T = "fail";
                fVarA2.result = "fail";
                fVarA2.V = "resp_fail";
                fVarA2.U = "callback_rejected";
            }
            if (j > 0) {
                long j2 = fVarA2.P - j;
                if (j2 >= 0) {
                    fVarA2.W = Long.valueOf(j2);
                    fVarA2.X = "e2e";
                }
            }
            if (str4 != null && str4.length() > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("err_str", str4.length() > 128 ? str4.substring(0, 128) : str4);
                fVarA2.ab = jSONObject;
            }
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(fVarA);
            arrayList.add(fVarA2);
            b(arrayList, false);
            d();
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "buildAndEmitPayResp ex: " + th.getMessage());
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4) {
        a(context, str, str2, str3, str4, true);
    }

    private static void a(Context context, String str, String str2, String str3, String str4, boolean z) {
        String str5;
        try {
            ThreadLocal<a> threadLocal = aj;
            a aVar = threadLocal.get();
            if (aVar == null) {
                threadLocal.remove();
                return;
            }
            f fVarB = b(aVar);
            fVarB.R = "pay_launch";
            fVarB.S = str;
            fVarB.T = "fail";
            fVarB.Y = str2;
            fVarB.V = str3;
            fVarB.U = str4;
            fVarB.W = Long.valueOf(a(aVar));
            fVarB.X = "launch";
            a(aVar, fVarB);
            d();
            if (z && (str5 = aVar.prepayId) != null && str5.length() > 0) {
                i.a(context, aVar.prepayId, aVar.J);
            }
            threadLocal.remove();
        } catch (Throwable th) {
            try {
                Log.w("MicroMsg.SDK.PayReport", "onLaunchFail ex: " + th.getMessage());
            } finally {
                aj.remove();
            }
        }
    }

    private static void a(a aVar, f fVar) {
        ArrayList arrayList = new ArrayList(2);
        if (!aVar.f163as) {
            aVar.f163as = true;
            f fVarB = b(aVar);
            fVarB.R = "pay_launch";
            fVarB.S = cl.r;
            fVarB.T = cl.r;
            arrayList.add(fVarB);
        }
        arrayList.add(fVar);
        b(arrayList, false);
    }

    public static void a(String str, String str2) {
        try {
            ThreadLocal<a> threadLocal = aj;
            a aVar = threadLocal.get();
            if (aVar == null) {
                threadLocal.remove();
                return;
            }
            f fVarB = b(aVar);
            fVarB.R = "pay_launch";
            fVarB.S = str;
            fVarB.T = "success";
            fVarB.Y = str2;
            fVarB.W = Long.valueOf(a(aVar));
            fVarB.X = "launch";
            a(aVar, fVarB);
            d();
            threadLocal.remove();
        } catch (Throwable th) {
            try {
                Log.w("MicroMsg.SDK.PayReport", "onLaunchSuccess ex: " + th.getMessage());
            } finally {
                aj.remove();
            }
        }
    }

    public static void a(String str, String str2, String str3) {
        a((Context) null, str, (String) null, str2, str3, false);
    }

    public static void a(String str, String str2, JSONObject jSONObject) {
        try {
            a aVar = aj.get();
            if (aVar == null) {
                return;
            }
            f fVarB = b(aVar);
            fVarB.R = "pay_launch";
            fVarB.S = str;
            fVarB.T = e(str2);
            if (jSONObject != null) {
                fVarB.ab = jSONObject;
            }
            a(aVar, fVarB);
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "onStep ex: " + th.getMessage());
        }
    }
}
