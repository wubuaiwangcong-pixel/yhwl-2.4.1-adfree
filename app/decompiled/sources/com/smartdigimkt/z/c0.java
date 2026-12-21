package com.smartdigimkt.z;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.core.SDKContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class c0 {
    public static int a(Context context, int i) {
        return (i == 1 || i == 4) ? com.smartdigimkt.r4.k.a(context, "myoffer_shake_full_title_download_type", "string") : com.smartdigimkt.r4.k.a(context, "myoffer_shake_full_title", "string");
    }

    public static boolean b(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        return (c(cVar, aVar) && 1 == ((com.smartdigimkt.b3.l) cVar).U) || (c(cVar, aVar) && 3 == ((com.smartdigimkt.b3.l) cVar).U);
    }

    public static boolean c(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        if (cVar == null || aVar == null || aVar.s == null || !"4".equals(String.valueOf(aVar.c)) || !(cVar instanceof com.smartdigimkt.b3.l) || aVar.k == 67) {
            return false;
        }
        return com.smartdigimkt.b3.h.a(2, aVar.s.R1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c1, code lost:
    
        if (r12.a() == false) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(com.smartdigimkt.a3.a aVar) {
        com.smartdigimkt.b3.e eVar;
        long j;
        if (aVar == null || (eVar = aVar.s) == null || aVar.t) {
            return false;
        }
        if (eVar.P1) {
            com.smartdigimkt.b3.u uVar = eVar.O1;
            if (uVar == null) {
                uVar = com.smartdigimkt.b3.u.i;
            }
            if (!uVar.a()) {
                return false;
            }
        }
        if (!SDKContext.getInstance().a("sensor_deny") && o.a().b != null) {
            int i = eVar.Q1;
            if (!eVar.P1) {
                return eVar.K == 1;
            }
            if (i == 1) {
                Boolean bool = eVar.I1;
                if (bool != null) {
                    return bool.booleanValue();
                }
                com.smartdigimkt.o4.l lVarB = com.smartdigimkt.o4.l.b();
                lVarB.getClass();
                try {
                    String strA = com.smartdigimkt.o4.l.a(System.currentTimeMillis());
                    String str = lVarB.l;
                    if (str == null || !TextUtils.equals(str, strA)) {
                        lVarB.c();
                    }
                    com.smartdigimkt.o4.i iVar = (com.smartdigimkt.o4.i) lVarB.b.get(1);
                    if (iVar == null) {
                        if (!lVarB.a()) {
                            eVar.I1 = Boolean.FALSE;
                        }
                        eVar.I1 = Boolean.TRUE;
                        return true;
                    }
                    int i2 = iVar.b;
                    try {
                        if (lVarB.k || (i2 > 0 && ((int) (Math.random() * 100.0d)) + 1 <= i2)) {
                            if (!lVarB.k) {
                                lVarB.k = true;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                j = lVarB.e;
                            } catch (Throwable unused) {
                                j = 0;
                            }
                            if (jCurrentTimeMillis - j >= iVar.c * 1000) {
                                if (lVarB.a(1) < iVar.d) {
                                }
                            }
                        } else if (!lVarB.k) {
                            lVarB.k = true;
                        }
                    } catch (Throwable unused2) {
                    }
                    eVar.I1 = Boolean.FALSE;
                } catch (Throwable unused3) {
                }
            }
        }
        return false;
    }

    public static boolean e(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        if (cVar == null || aVar == null || aVar.s == null || !"4".equals(String.valueOf(aVar.c)) || !(cVar instanceof com.smartdigimkt.b3.l) || aVar.k == 67) {
            return false;
        }
        return com.smartdigimkt.b3.h.a(1, aVar.s.R1);
    }

    public static boolean f(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        com.smartdigimkt.b3.e eVar;
        if (aVar != null && (eVar = aVar.s) != null) {
            String strValueOf = String.valueOf(eVar.a);
            strValueOf.getClass();
            byte b = -1;
            switch (strValueOf.hashCode()) {
                case 48:
                    if (strValueOf.equals("0")) {
                        b = 0;
                    }
                    break;
                case 50:
                    if (strValueOf.equals("2")) {
                        b = 1;
                    }
                    break;
                case 52:
                    if (strValueOf.equals("4")) {
                        b = 2;
                    }
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                case 2:
                    if (cVar != null && cVar.h()) {
                        return true;
                    }
                    break;
                default:
                    return false;
            }
        }
        return false;
    }

    public static boolean g(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        if (cVar != null && aVar != null) {
            String strValueOf = String.valueOf(aVar.c);
            strValueOf.getClass();
            if (strValueOf.equals("4") && aVar.s.B0 > 0 && (!TextUtils.isEmpty(cVar.f) || !TextUtils.isEmpty(cVar.e))) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        if (cVar != null && aVar != null) {
            String strValueOf = String.valueOf(aVar.c);
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    if (cVar.h() && com.smartdigimkt.d0.s.a(cVar, aVar.s)) {
                        return true;
                    }
                    break;
                case "1":
                    return true;
                case "3":
                    return cVar.n == 1 && cVar.h();
                default:
                    return false;
            }
        }
        return false;
    }

    public static boolean i(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        return (cVar == null || aVar == null || aVar.s == null || ((!e(cVar, aVar) || 1 != ((com.smartdigimkt.b3.l) cVar).U) && (!e(cVar, aVar) || 3 != ((com.smartdigimkt.b3.l) cVar).U))) ? false : true;
    }

    public static int j(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        com.smartdigimkt.b3.e eVar;
        int i;
        boolean z = false;
        if (aVar != null && (eVar = aVar.s) != null && cVar != null) {
            int i2 = aVar.c;
            int i3 = 4;
            if ((i2 != 3 && i2 != 4) || eVar.A0 != 1) {
                String str = cVar.l;
                if (eVar.q1 == 1) {
                    boolean zIsEmpty = TextUtils.isEmpty(str);
                    int i4 = zIsEmpty ? 2 : 1;
                    boolean z2 = !zIsEmpty;
                    if (!zIsEmpty && !str.startsWith("http")) {
                        z2 = false;
                        i4 = 3;
                    }
                    if (!z2 || (i = cVar.o) == 2 || i == 3) {
                        i3 = i4;
                        z = z2;
                    }
                    if (z && TextUtils.isEmpty(cVar.k)) {
                        return 5;
                    }
                    return i3;
                }
            }
        }
        return 0;
    }

    public static boolean a(com.smartdigimkt.b3.c cVar) {
        return (TextUtils.isEmpty(cVar.e) && TextUtils.isEmpty(cVar.c) && TextUtils.isEmpty(cVar.d)) ? false : true;
    }

    public static boolean b(com.smartdigimkt.a3.a aVar) {
        com.smartdigimkt.b3.e eVar;
        com.smartdigimkt.b3.d dVar;
        if (aVar == null || (eVar = aVar.s) == null || (dVar = eVar.R1) == null || !com.smartdigimkt.b3.h.a(2, dVar)) {
            return false;
        }
        String strA = dVar.a();
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        try {
            return a(new JSONObject(strA.trim())) == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean c(com.smartdigimkt.a3.a aVar) {
        com.smartdigimkt.b3.e eVar;
        com.smartdigimkt.b3.d dVar;
        if (aVar == null || (eVar = aVar.s) == null || (dVar = eVar.R1) == null || !com.smartdigimkt.b3.h.a(2, dVar)) {
            return false;
        }
        String strA = dVar.a();
        return strA == null || strA.trim().isEmpty();
    }

    public static int a(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        if (cVar != null && aVar != null) {
            boolean zH = cVar.h();
            boolean z = (TextUtils.isEmpty(cVar.f) && TextUtils.isEmpty(cVar.a(cVar.w))) ? false : true;
            if (cVar.d() == 3) {
                return zH ? 7 : 8;
            }
            if (zH && z) {
                return 3;
            }
            if (zH) {
                return 2;
            }
            if (z) {
                return 1;
            }
        }
        return 0;
    }

    public static int a(com.smartdigimkt.a3.a aVar, Context context) {
        if (aVar == null) {
            return 1;
        }
        com.smartdigimkt.b3.e eVar = aVar.s;
        if (eVar != null && aVar.c == 4) {
            return eVar.m;
        }
        return com.smartdigimkt.r4.h.y(context);
    }

    public static int a(Context context, com.smartdigimkt.b3.c cVar) {
        int i = cVar.o;
        if (i != 1 && i != 4) {
            return com.smartdigimkt.r4.k.a(context, "myoffer_cta_learn_more", "string");
        }
        return com.smartdigimkt.r4.k.a(context, "myoffer_cta_install_now", "string");
    }

    public static String a(com.smartdigimkt.a3.a aVar) {
        com.smartdigimkt.b3.e eVar;
        com.smartdigimkt.b3.d dVar;
        if (aVar != null && (eVar = aVar.s) != null && (dVar = eVar.R1) != null && com.smartdigimkt.b3.h.a(2, dVar)) {
            String strA = dVar.a();
            if (!TextUtils.isEmpty(strA)) {
                try {
                    return new JSONObject(strA.trim()).optString("ic_u", "");
                } catch (Throwable unused) {
                }
            }
        }
        return "";
    }

    public static int a(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject.has("v_m") && (objOpt = jSONObject.opt("v_m")) != null && !JSONObject.NULL.equals(objOpt)) {
            if (objOpt instanceof Number) {
                return ((Number) objOpt).intValue();
            }
            if (objOpt instanceof String) {
                String strTrim = ((String) objOpt).trim();
                if (!strTrim.isEmpty()) {
                    try {
                        return Integer.parseInt(strTrim);
                    } catch (NumberFormatException unused) {
                        return 0;
                    }
                }
            } else if (objOpt instanceof Boolean) {
                return ((Boolean) objOpt).booleanValue() ? 1 : 0;
            }
        }
        return 0;
    }

    public static boolean d(com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar) {
        if (cVar == null || aVar == null) {
            return false;
        }
        String strValueOf = String.valueOf(aVar.c);
        strValueOf.getClass();
        if (strValueOf.equals("3")) {
            return !h(cVar, aVar);
        }
        return false;
    }

    public static boolean a(com.smartdigimkt.b3.c cVar, com.smartdigimkt.b3.e eVar, com.smartdigimkt.h0.m mVar, int i) {
        com.smartdigimkt.h0.a aVar;
        int i2;
        if (cVar != null && eVar != null && mVar != null && (aVar = mVar.g) != null) {
            int i3 = cVar.o;
            if (eVar.h == 1 && i == i3) {
                int i4 = i == 4 ? eVar.i : 0;
                if (i == 1) {
                    i4 = eVar.j;
                }
                if (i4 == 1 ? aVar.s == 2 : !(i4 != 2 && (i4 != 3 || (aVar.s == 0 && ((i2 = aVar.t) == 1 || i2 == 5 || i2 == 6 || i2 == 24 || i2 == 25 || i2 == 40 || i2 == 41))))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean a(com.smartdigimkt.b3.e eVar) {
        if (eVar == null || eVar.k0 != 1) {
            return false;
        }
        return !(TextUtils.equals(String.valueOf(eVar.a), "4") || TextUtils.equals(String.valueOf(eVar.a), "3") || TextUtils.equals(String.valueOf(eVar.a), SdkVersion.MINI_VERSION)) || eVar.I0 == 1;
    }
}
