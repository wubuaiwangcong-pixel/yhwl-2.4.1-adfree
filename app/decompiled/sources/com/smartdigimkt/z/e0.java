package com.smartdigimkt.z;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.core.SDKContext;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e0 {
    public static volatile e0 a;

    public static e0 a() {
        if (a == null) {
            synchronized (e0.class) {
                try {
                    if (a == null) {
                        a = new e0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static void a(String str, boolean z, com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar, com.smartdigimkt.d0.p pVar) {
        boolean z2;
        int iMin;
        ArrayList arrayList;
        String str2;
        com.smartdigimkt.d0.q qVar = new com.smartdigimkt.d0.q(str, z, cVar, aVar);
        com.smartdigimkt.b3.c cVar2 = qVar.f;
        if (cVar2 != null && qVar.i != null) {
            qVar.c = cVar2.a;
            qVar.e = pVar;
            com.smartdigimkt.m3.g.a().a.a(qVar.u, qVar.b);
            int i = 0;
            boolean z3 = (!String.valueOf(qVar.h.c).equals("0") || qVar.h.w || TextUtils.isEmpty(qVar.f.f)) ? false : true;
            qVar.w = z3;
            int i2 = z3 ? 2 : 1;
            if (qVar.f.h() && String.valueOf(qVar.h.c).equals("0") && !qVar.h.w) {
                com.smartdigimkt.d0.s.a(qVar.f, qVar.g);
                z2 = true;
            } else {
                z2 = false;
            }
            qVar.x = z2;
            if (z2) {
                i2++;
            }
            int iD = qVar.f.d();
            int i3 = qVar.h.c;
            if (iD == 3 && (i3 == 1 || i3 == 3 || i3 == 4)) {
                com.smartdigimkt.b3.e eVar = qVar.g;
                if (eVar == null || eVar.V != 1) {
                    i2++;
                }
                com.smartdigimkt.b3.e eVar2 = qVar.f.w;
                if (eVar2 != null) {
                    str2 = eVar2.t1;
                } else {
                    str2 = "";
                }
                if (TextUtils.isEmpty(str2)) {
                    qVar.a(5);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = qVar.g.z1;
                    Context contextD = SDKContext.getInstance().d();
                    if (com.smartdigimkt.j3.f.e == null) {
                        synchronized (com.smartdigimkt.j3.f.class) {
                            try {
                                if (com.smartdigimkt.j3.f.e == null) {
                                    com.smartdigimkt.j3.f.e = new com.smartdigimkt.j3.f(contextD);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    com.smartdigimkt.j3.f.e.a(str2, qVar.y, new com.smartdigimkt.d0.n(qVar, j, jCurrentTimeMillis));
                }
            }
            qVar.i.b.set(i2);
            qVar.c();
            com.smartdigimkt.a3.a aVar2 = qVar.h;
            if (aVar2 != null && aVar2.s != null) {
                Context contextD2 = SDKContext.getInstance().d();
                try {
                    iMin = Math.min(contextD2.getResources().getDisplayMetrics().widthPixels, contextD2.getResources().getDisplayMetrics().heightPixels) / 2;
                } catch (Throwable unused) {
                    iMin = 0;
                }
                if (String.valueOf(qVar.h.c).equals(SdkVersion.MINI_VERSION) && !qVar.f.h() && qVar.h.s.i0 != 1) {
                    com.smartdigimkt.p4.a aVarA = com.smartdigimkt.o4.e.c().a();
                    int i4 = qVar.h.s.j0;
                    if (i4 == 2) {
                        arrayList = aVarA.V;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                    } else if (i4 == 3) {
                        arrayList = aVarA.W;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                    } else if (i4 != 5) {
                        arrayList = null;
                    } else {
                        arrayList = aVarA.X;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                    }
                    if (arrayList != null && arrayList.size() > 0) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            String str3 = (String) obj;
                            if (!TextUtils.isEmpty(str3) && !com.smartdigimkt.d0.s.a(3, str3)) {
                                com.smartdigimkt.i3.m.a(contextD2).a(new com.smartdigimkt.i3.o(3, str3), iMin, iMin, (com.smartdigimkt.i3.l) null);
                            }
                        }
                    }
                }
                com.smartdigimkt.b3.e eVar3 = qVar.h.s;
                if (eVar3.K == 1 && !TextUtils.isEmpty(eVar3.s0)) {
                    com.smartdigimkt.i3.m.a(contextD2).a(new com.smartdigimkt.i3.o(3, qVar.h.s.s0), iMin, iMin, new com.smartdigimkt.d0.h(qVar, System.currentTimeMillis()));
                }
                com.smartdigimkt.b3.e eVar4 = qVar.h.s;
                if (eVar4.K0 == 4 && !TextUtils.isEmpty(eVar4.V0)) {
                    com.smartdigimkt.i3.n nVarA = com.smartdigimkt.i3.n.a();
                    String strB = com.smartdigimkt.r4.i.b(qVar.h.s.V0);
                    nVarA.getClass();
                    if (TextUtils.isEmpty(strB) || !new File(nVarA.b(3, strB)).exists()) {
                        com.smartdigimkt.d0.a aVar3 = new com.smartdigimkt.d0.a(qVar.h.s.V0);
                        ((com.smartdigimkt.k3.d) aVar3).i = qVar.y;
                        ((com.smartdigimkt.k3.d) aVar3).j = UMModuleRegister.INNER;
                        aVar3.c();
                    }
                }
                if (String.valueOf(qVar.h.c).equals("4")) {
                    com.smartdigimkt.a3.a aVar4 = qVar.h;
                    if (aVar4.k != 67 && (qVar.f instanceof com.smartdigimkt.b3.b) && com.smartdigimkt.b3.h.a(1, aVar4.s.R1)) {
                        String str4 = qVar.f.e;
                        if (!TextUtils.isEmpty(str4) && !com.smartdigimkt.d0.s.a(1, str4)) {
                            int iMax = Math.max(iMin, 1);
                            com.smartdigimkt.i3.m.a(contextD2).a(new com.smartdigimkt.i3.o(1, str4), iMax, iMax, new com.smartdigimkt.d0.i());
                        }
                    }
                }
            }
            com.smartdigimkt.b3.l lVar = qVar.f;
            com.smartdigimkt.e3.b bVar = qVar.g;
            boolean z4 = qVar.h.w;
            lVar.getClass();
            HashSet hashSet = new HashSet();
            if (((com.smartdigimkt.b3.e) bVar).n0 == 1) {
                com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
            }
            if (((com.smartdigimkt.b3.e) bVar).a == 1) {
                if (((com.smartdigimkt.b3.e) bVar).K0 == 3) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "ec_rp_top");
                }
                if (((com.smartdigimkt.b3.e) bVar).K0 == 2) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
                }
                if (((com.smartdigimkt.b3.e) bVar).K0 == 4) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "ec_sec_poster");
                }
                if (((com.smartdigimkt.b3.e) bVar).n0 == 1) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_chop");
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_gift_icon");
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_ribbon_bg");
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon_v2");
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_lucky_bag");
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_lucky_bag_v2");
                }
                if (TextUtils.isEmpty(((com.smartdigimkt.b3.c) lVar).i) && ((com.smartdigimkt.b3.e) bVar).j0 == 2) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
                }
                if (((com.smartdigimkt.b3.e) bVar).Q == 1) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
                }
                if (((com.smartdigimkt.b3.e) bVar).f1 == 3) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon_v2");
                }
                if (((com.smartdigimkt.b3.e) bVar).f1 == 2) {
                    if (com.smartdigimkt.r4.k.a()) {
                        com.smartdigimkt.m1.d.a().a(hashSet, "rv_task_complete_cn");
                    } else {
                        com.smartdigimkt.m1.d.a().a(hashSet, "rv_task_complete");
                    }
                }
            }
            if (((com.smartdigimkt.b3.e) bVar).a == 3) {
                if (((com.smartdigimkt.b3.e) bVar).K0 == 3) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "ec_rp_top");
                }
                if (((com.smartdigimkt.b3.e) bVar).K0 == 2) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
                }
                if (((com.smartdigimkt.b3.e) bVar).K0 == 4) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "ec_sec_poster");
                }
                if (((com.smartdigimkt.b3.e) bVar).j1 == 2) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "am_bubble");
                }
                if (((com.smartdigimkt.b3.e) bVar).m0 == 1) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "letter_bg");
                    com.smartdigimkt.m1.d.a().a(hashSet, "letter_icon");
                }
                if (((com.smartdigimkt.b3.e) bVar).Q == 1) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
                }
            }
            if (((com.smartdigimkt.b3.e) bVar).a == 4) {
                if (((com.smartdigimkt.b3.e) bVar).j1 == 2) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "am_bubble");
                }
                if (((com.smartdigimkt.b3.e) bVar).j1 == 3) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "am_wrapper_top");
                    com.smartdigimkt.m1.d.a().a(hashSet, "am_wrapper_right");
                    com.smartdigimkt.m1.d.a().a(hashSet, "am_wrapper_left");
                }
                if (((com.smartdigimkt.b3.e) bVar).B0 > 0) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "sp_ec_top_bg");
                }
                if (((com.smartdigimkt.b3.e) bVar).Q == 1) {
                    com.smartdigimkt.m1.d.a().a(hashSet, "g2c_finger_icon");
                }
                boolean z5 = (lVar.e() == 1 && (bVar instanceof com.smartdigimkt.e3.b) && 2 != bVar.X1) ? false : true;
                if ((lVar.e() == 2 || lVar.e() == 4) && (lVar instanceof com.smartdigimkt.b3.l) ? 1 != lVar.U : !z5) {
                    if (((com.smartdigimkt.b3.e) bVar).k1 == 2) {
                        com.smartdigimkt.m1.d.a().a(hashSet, "sp_am_bg_and");
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(hashSet);
            if (arrayList2.isEmpty()) {
                return;
            }
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                String str5 = (String) obj2;
                if (!TextUtils.isEmpty(str5)) {
                    com.smartdigimkt.d0.s.a(3, str5);
                    if (!com.smartdigimkt.d0.s.a(3, str5)) {
                        d0.a().a(new com.smartdigimkt.i3.o(3, str5), -1, -1, new com.smartdigimkt.d0.j(qVar, System.currentTimeMillis()));
                    }
                }
            }
            return;
        }
        qVar.a(new com.smartdigimkt.h0.g("-9999", "offerid、placementid can not be null!"));
    }

    public static String a(int i, String str) {
        return com.smartdigimkt.i3.n.a().b(i, com.smartdigimkt.r4.i.b(str));
    }
}
