package com.smartdigimkt.x4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.core.SDKContext;
import com.smartdigimkt.sdk.core.net.entity.HttpUrlType;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b extends com.smartdigimkt.v4.c {
    public static void f(com.smartdigimkt.v4.a aVar) {
        com.smartdigimkt.h3.b bVar = aVar.x;
        if (bVar == null || bVar.a("offer")) {
            return;
        }
        bVar.a("resource");
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0389 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x038b  */
    /* JADX WARN: Code duplicated, block: B:160:0x038f  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:164:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:168:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:177:0x03f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:182:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:184:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:186:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:187:0x0400  */
    /* JADX WARN: Code duplicated, block: B:188:0x0408  */
    /* JADX WARN: Code duplicated, block: B:189:0x0410  */
    /* JADX WARN: Code duplicated, block: B:190:0x0418  */
    /* JADX WARN: Code duplicated, block: B:191:0x0420  */
    /* JADX WARN: Code duplicated, block: B:193:0x0429 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x042b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0430  */
    /* JADX WARN: Code duplicated, block: B:197:0x0433  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f9 A[Catch: all -> 0x04f7, TRY_LEAVE, TryCatch #0 {all -> 0x04f7, blocks: (B:210:0x0496, B:212:0x049a, B:214:0x04a2, B:217:0x04ad, B:220:0x04f9), top: B:231:0x0496 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x051a  */
    /* JADX WARN: Code duplicated, block: B:224:0x053a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0548  */
    /* JADX WARN: Code duplicated, block: B:227:0x054a  */
    /* JADX WARN: Instruction removed from duplicated block: B:223:0x051a, please report this as an issue */
    @Override // com.smartdigimkt.v4.c
    public final boolean b(com.smartdigimkt.v4.a aVar) {
        String str;
        Map map;
        com.smartdigimkt.h3.b bVar;
        String str2;
        com.smartdigimkt.e1.e eVar;
        boolean z;
        com.smartdigimkt.e1.d gVar;
        Map map2;
        com.smartdigimkt.e1.b bVar2;
        Map map3;
        com.smartdigimkt.a3.a aVar2;
        String strA;
        com.smartdigimkt.p4.a aVarA;
        HashMap map4;
        JSONArray jSONArrayA;
        int i;
        com.smartdigimkt.e1.e eVar2;
        int iJ;
        int iK;
        int adWidth;
        int adHeight;
        char c;
        Object obj;
        boolean z2;
        int iIntValue;
        com.smartdigimkt.h3.b bVar3 = aVar.x;
        if (bVar3 != null) {
            bVar3.d("offer");
        }
        com.smartdigimkt.r4.w.a(aVar.v, HttpUrlType.REQUEST, cl.r, "");
        SDMAdRequest sDMAdRequest = aVar.b;
        int i2 = aVar.c;
        com.smartdigimkt.a3.a aVar3 = aVar.p;
        com.smartdigimkt.d3.c cVar = aVar.r;
        if (cVar == null) {
            str = "bidding result is null";
        } else if (aVar.n == null) {
            str = "place strategy is null";
        } else if (aVar.o == null) {
            str = "unit group info is null";
        } else {
            str = aVar3 == null ? "ad request info is null" : "";
        }
        if (!TextUtils.isEmpty(str)) {
            aVar.a(com.smartdigimkt.z3.b.a("10010", "load fail:".concat(str)));
            f(aVar);
            return false;
        }
        if (cVar != null && !((com.smartdigimkt.d3.a) cVar).a) {
            aVar.a(com.smartdigimkt.z3.b.a("10008", "bidding fail:" + ((com.smartdigimkt.d3.a) cVar).f));
            f(aVar);
            return false;
        }
        com.smartdigimkt.t2.e eVarA = com.smartdigimkt.t2.e.a();
        String str3 = aVar.e;
        eVarA.getClass();
        com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.t2.a(eVarA, str3, cVar));
        com.smartdigimkt.r4.b0.a(aVar.v, aVar);
        com.smartdigimkt.n3.e.a(SDKContext.getInstance().d()).a(1, aVar.v, -1L);
        com.smartdigimkt.p4.g gVar2 = aVar.o;
        if (!TextUtils.equals(((com.smartdigimkt.d3.b) cVar).A, gVar2.r)) {
            aVar.a(com.smartdigimkt.z3.b.a("10008", "bidding fail:bid result adsource(" + ((com.smartdigimkt.d3.b) cVar).A + ") id not match unitgroup adsource(" + gVar2.r + ")"));
            f(aVar);
            return false;
        }
        if (aVar.a()) {
            map = gVar2.e;
            Map extraMap = sDMAdRequest != null ? sDMAdRequest.getExtraMap() : null;
            if (map == null || map.isEmpty()) {
                map = (extraMap == null || extraMap.isEmpty()) ? null : extraMap;
            } else if (extraMap != null && !extraMap.isEmpty()) {
                HashMap map5 = new HashMap(map);
                map5.putAll(extraMap);
                map = map5;
            }
        } else {
            map = gVar2.e;
        }
        Context context = aVar.a;
        int i3 = aVar.c;
        if (map != null && !map.isEmpty()) {
            str2 = "";
            if (i3 != 0) {
                bVar = bVar3;
                if (i3 == 1) {
                    int iIntValue2 = ((Integer) com.smartdigimkt.r4.k.a(map, "v_m", 0)).intValue();
                    int iIntValue3 = ((Integer) com.smartdigimkt.r4.k.a(map, "s_c_t", -1)).intValue();
                    eVar2 = new com.smartdigimkt.e1.e();
                    eVar2.a = iIntValue2;
                    eVar2.b = iIntValue3;
                    eVar2.c = 0;
                    eVar2.d = null;
                    eVar2.e = 0;
                    eVar2.f = 0;
                    eVar2.g = 0;
                    eVar2.i = 0;
                    eVar2.h = 0;
                    eVar2.j = null;
                    eVar2.k = false;
                    eVar2.l = 0;
                    eVar2.m = null;
                    eVar2.n = null;
                } else if (i3 == 2) {
                    String str4 = (String) com.smartdigimkt.r4.k.a(map, "size", "320x50");
                    int iIntValue4 = ((Integer) com.smartdigimkt.r4.k.a(map, "close_button", 0)).intValue();
                    if (sDMAdRequest != null) {
                        adWidth = sDMAdRequest.getAdWidth();
                        adHeight = sDMAdRequest.getAdHeight();
                    } else {
                        adWidth = 0;
                        adHeight = 0;
                    }
                    eVar2 = new com.smartdigimkt.e1.e();
                    eVar2.a = 0;
                    eVar2.b = 0;
                    eVar2.c = iIntValue4;
                    eVar2.d = str4;
                    eVar2.e = 0;
                    eVar2.f = 0;
                    eVar2.g = 0;
                    eVar2.i = adHeight;
                    eVar2.h = adWidth;
                    eVar2.j = null;
                    eVar2.k = false;
                    eVar2.l = 0;
                    eVar2.m = null;
                    eVar2.n = null;
                } else if (i3 == 3) {
                    int iIntValue5 = ((Integer) com.smartdigimkt.r4.k.a(map, "v_m", 0)).intValue();
                    int iIntValue6 = ((Integer) com.smartdigimkt.r4.k.a(map, "s_c_t", -1)).intValue();
                    String str5 = (String) com.smartdigimkt.r4.k.a(map, "inter_type", SdkVersion.MINI_VERSION);
                    if (aVar3 == null || aVar3.k != 67) {
                        c = 0;
                    } else {
                        c = (!(map == gVar2.e && (z2 = gVar2.g)) ? !(!map.containsKey("unit_type") || (obj = map.get("unit_type")) == null || Integer.parseInt(obj.toString()) == 0) : !(!z2 || gVar2.h == 0)) ? (char) 2 : (char) 1;
                    }
                    boolean z3 = c > 0 && c == 1;
                    eVar2 = new com.smartdigimkt.e1.e();
                    eVar2.a = iIntValue5;
                    eVar2.b = iIntValue6;
                    eVar2.c = 0;
                    eVar2.d = null;
                    eVar2.e = 0;
                    eVar2.f = 0;
                    eVar2.g = 0;
                    eVar2.i = 0;
                    eVar2.h = 0;
                    eVar2.j = str5;
                    eVar2.k = z3;
                    eVar2.l = 0;
                    eVar2.m = null;
                    eVar2.n = null;
                } else if (i3 == 4) {
                    int iIntValue7 = ((Integer) com.smartdigimkt.r4.k.a(map, "orientation", 1)).intValue();
                    int iIntValue8 = ((Integer) com.smartdigimkt.r4.k.a(map, "countdown", 5)).intValue();
                    int iIntValue9 = ((Integer) com.smartdigimkt.r4.k.a(map, "end_cls", 1)).intValue();
                    int i4 = (map.containsKey("allows_skip") && (iIntValue = ((Integer) com.smartdigimkt.r4.k.a(map, "allows_skip", 0)).intValue()) != 0 && iIntValue == 1) ? 0 : 1;
                    eVar2 = new com.smartdigimkt.e1.e();
                    eVar2.a = 0;
                    eVar2.b = 0;
                    eVar2.c = 0;
                    eVar2.d = null;
                    eVar2.e = iIntValue7;
                    eVar2.f = iIntValue8 * 1000;
                    eVar2.g = i4;
                    eVar2.i = 0;
                    eVar2.h = 0;
                    eVar2.j = null;
                    eVar2.k = false;
                    eVar2.l = iIntValue9;
                    eVar2.m = null;
                    eVar2.n = null;
                }
            } else {
                bVar = bVar3;
                int iIntValue10 = ((Integer) com.smartdigimkt.r4.k.a(map, "close_button", 0)).intValue();
                int iIntValue11 = ((Integer) com.smartdigimkt.r4.k.a(map, "v_m", 0)).intValue();
                String nativeVideoAutoPlay = (String) com.smartdigimkt.r4.k.a(map, "video_autoplay", SdkVersion.MINI_VERSION);
                String strA2 = (map != gVar2.e || TextUtils.isEmpty(gVar2.i)) ? str2 : gVar2.i;
                if (TextUtils.isEmpty(strA2)) {
                    strA2 = com.smartdigimkt.r4.k.a("layout_type", map);
                }
                boolean zEquals = TextUtils.equals(SdkVersion.MINI_VERSION, strA2);
                if (zEquals) {
                    com.smartdigimkt.x.j.a().getClass();
                    jSONArrayA = com.smartdigimkt.x.j.a(map);
                } else {
                    jSONArrayA = null;
                }
                if (!zEquals) {
                    if (sDMAdRequest != null && !TextUtils.isEmpty(sDMAdRequest.getNativeVideoAutoPlay())) {
                        nativeVideoAutoPlay = sDMAdRequest.getNativeVideoAutoPlay();
                    }
                    iIntValue11 = 0;
                }
                int adHeight2 = -2;
                if (sDMAdRequest != null) {
                    int adWidth2 = sDMAdRequest.getAdWidth() != 0 ? sDMAdRequest.getAdWidth() : -1;
                    adHeight2 = sDMAdRequest.getAdHeight() != 0 ? sDMAdRequest.getAdHeight() : -2;
                    i = adWidth2;
                } else {
                    i = -1;
                }
                if (i > 0 && i > (iK = com.smartdigimkt.r4.h.k(context))) {
                    i = iK;
                }
                if (adHeight2 > 0 && adHeight2 > (iJ = com.smartdigimkt.r4.h.j(context))) {
                    adHeight2 = iJ;
                }
                com.smartdigimkt.e1.e eVar3 = new com.smartdigimkt.e1.e();
                eVar3.a = iIntValue11;
                eVar3.b = 0;
                eVar3.c = iIntValue10;
                eVar3.d = null;
                eVar3.e = 0;
                eVar3.f = 0;
                eVar3.g = 0;
                eVar3.i = adHeight2;
                eVar3.h = i;
                eVar3.j = null;
                eVar3.k = false;
                eVar3.l = 0;
                eVar3.m = jSONArrayA;
                eVar3.n = nativeVideoAutoPlay;
                eVar2 = eVar3;
            }
            eVar = eVar2;
            aVar.q = eVar;
            if (aVar3 != null) {
                if (i2 != 0) {
                    if (map == gVar2.e || TextUtils.isEmpty(gVar2.i)) {
                        strA = str2;
                    } else {
                        strA = gVar2.i;
                    }
                    if (TextUtils.isEmpty(strA)) {
                        strA = com.smartdigimkt.r4.k.a("layout_type", map);
                    }
                    aVar3.w = TextUtils.equals(SdkVersion.MINI_VERSION, strA);
                    aVarA = com.smartdigimkt.o4.e.c().a();
                    if (aVarA != null) {
                        aVar3.v = aVarA.L;
                    }
                } else if (i2 == 4) {
                    Integer num = (Integer) com.smartdigimkt.r4.k.a(map, "orientation", 1);
                    num.getClass();
                    map4 = new HashMap();
                    map4.put("orientation", num);
                    if (sDMAdRequest != null) {
                        map4.put("key_width", Integer.valueOf(sDMAdRequest.getAdWidth()));
                        map4.put("key_height", Integer.valueOf(sDMAdRequest.getAdHeight()));
                    }
                    aVar3.u = map4;
                }
            }
            if (aVar3 != null) {
                StringBuilder sb = new StringBuilder("loadContext is not valid param1:true,param2:");
                if (aVar3 != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                aVar.a(com.smartdigimkt.z3.b.a("10010", sb.toString()));
                f(aVar);
                return false;
            }
            if (i2 != 0) {
                gVar = new com.smartdigimkt.e1.g(aVar.a, aVar3, gVar2);
            } else if (i2 != 1) {
                gVar = new com.smartdigimkt.e1.h(aVar.a, aVar3, gVar2);
            } else if (i2 != 2) {
                gVar = new com.smartdigimkt.e1.a(aVar.a, aVar3, gVar2);
            } else if (i2 != 3) {
                gVar = new com.smartdigimkt.e1.f(aVar.a, aVar3, gVar2);
            } else if (i2 != 4) {
                gVar = null;
            } else {
                gVar = new com.smartdigimkt.e1.j(aVar.a, aVar3, gVar2);
            }
            if (gVar != null) {
                aVar.a(com.smartdigimkt.z3.b.a("10010", "not support format:" + aVar3.c));
                f(aVar);
                return false;
            }
            if (sDMAdRequest != null) {
                map2 = sDMAdRequest.getCustomEventMap();
            } else {
                map2 = null;
            }
            if (map2 == null) {
                map2 = new HashMap();
            }
            gVar.h = map2;
            gVar.a(aVar.q);
            gVar.l = aVar.v;
            bVar2 = new com.smartdigimkt.e1.b(gVar, new a(this, bVar, aVar, gVar));
            map3 = gVar.h;
            if (map3 == null && !map3.isEmpty() && ((Integer) com.smartdigimkt.r4.k.a(gVar.h, "sdm_e_l_params", 0)).intValue() == 1) {
                boolean zA = gVar.a(gVar.b());
                com.smartdigimkt.i1.a.a(gVar.c, gVar.e, gVar.d);
                if (zA) {
                    bVar2.b();
                    return false;
                }
                bVar2.a(new com.smartdigimkt.h0.g("30003", "Cached offer is not ready."));
                return false;
            }
            try {
                aVar2 = gVar.c;
                if (aVar2 != null || TextUtils.isEmpty(aVar2.b) || TextUtils.isEmpty(gVar.c.j)) {
                    bVar2.a(new com.smartdigimkt.h0.g("30001", "bidid、placementid can not be null!"));
                } else {
                    gVar.m = null;
                    gVar.n = -1;
                    com.smartdigimkt.n3.b bVarA = com.smartdigimkt.n3.b.a();
                    com.smartdigimkt.a3.a aVar4 = gVar.c;
                    bVarA.getClass();
                    String str6 = aVar4.g + "_ " + aVar4.f;
                    com.smartdigimkt.n3.b.a().a(str6).a = System.currentTimeMillis();
                    com.smartdigimkt.f1.d.a(gVar.b).a(gVar.c, gVar.k, gVar.d, new com.smartdigimkt.e1.c(gVar, str6, bVar2));
                }
                return false;
            } catch (Throwable th) {
                th.printStackTrace();
                bVar2.a(new com.smartdigimkt.h0.g("-9999", th.getMessage()));
                return false;
            }
        }
        bVar = bVar3;
        str2 = "";
        eVar = null;
        aVar.q = eVar;
        if (aVar3 != null) {
            if (i2 != 0) {
                if (map == gVar2.e) {
                    strA = str2;
                } else {
                    strA = str2;
                }
                if (TextUtils.isEmpty(strA)) {
                    strA = com.smartdigimkt.r4.k.a("layout_type", map);
                }
                aVar3.w = TextUtils.equals(SdkVersion.MINI_VERSION, strA);
                aVarA = com.smartdigimkt.o4.e.c().a();
                if (aVarA != null) {
                    aVar3.v = aVarA.L;
                }
            } else if (i2 == 4) {
                Integer num2 = (Integer) com.smartdigimkt.r4.k.a(map, "orientation", 1);
                num2.getClass();
                map4 = new HashMap();
                map4.put("orientation", num2);
                if (sDMAdRequest != null) {
                    map4.put("key_width", Integer.valueOf(sDMAdRequest.getAdWidth()));
                    map4.put("key_height", Integer.valueOf(sDMAdRequest.getAdHeight()));
                }
                aVar3.u = map4;
            }
        }
        if (aVar3 != null) {
            StringBuilder sb2 = new StringBuilder("loadContext is not valid param1:true,param2:");
            if (aVar3 != null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            aVar.a(com.smartdigimkt.z3.b.a("10010", sb2.toString()));
            f(aVar);
            return false;
        }
        if (i2 != 0) {
            gVar = new com.smartdigimkt.e1.g(aVar.a, aVar3, gVar2);
        } else if (i2 != 1) {
            gVar = new com.smartdigimkt.e1.h(aVar.a, aVar3, gVar2);
        } else if (i2 != 2) {
            gVar = new com.smartdigimkt.e1.a(aVar.a, aVar3, gVar2);
        } else if (i2 != 3) {
            gVar = new com.smartdigimkt.e1.f(aVar.a, aVar3, gVar2);
        } else if (i2 != 4) {
            gVar = null;
        } else {
            gVar = new com.smartdigimkt.e1.j(aVar.a, aVar3, gVar2);
        }
        if (gVar != null) {
            aVar.a(com.smartdigimkt.z3.b.a("10010", "not support format:" + aVar3.c));
            f(aVar);
            return false;
        }
        if (sDMAdRequest != null) {
            map2 = sDMAdRequest.getCustomEventMap();
        } else {
            map2 = null;
        }
        if (map2 == null) {
            map2 = new HashMap();
        }
        gVar.h = map2;
        gVar.a(aVar.q);
        gVar.l = aVar.v;
        bVar2 = new com.smartdigimkt.e1.b(gVar, new a(this, bVar, aVar, gVar));
        map3 = gVar.h;
        if (map3 == null) {
        }
        aVar2 = gVar.c;
        if (aVar2 != null) {
            bVar2.a(new com.smartdigimkt.h0.g("30001", "bidid、placementid can not be null!"));
        } else {
            bVar2.a(new com.smartdigimkt.h0.g("30001", "bidid、placementid can not be null!"));
        }
        return false;
    }
}
