package com.smartdigimkt.t2;

import android.text.TextUtils;
import com.smartdigimkt.sdk.core.SDKContext;
import com.umeng.analytics.pro.cl;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class k {
    public static com.smartdigimkt.b3.b a(String str, JSONObject jSONObject, String str2, int i, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(cl.b);
            if (jSONObjectOptJSONObject != null) {
                jSONObject = jSONObjectOptJSONObject;
            } else if (!jSONObject.has("seatbid")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONArray("seatbid").optJSONObject(0);
            if (jSONObjectOptJSONObject2 == null) {
                return null;
            }
            com.smartdigimkt.b3.b bVar = new com.smartdigimkt.b3.b();
            if (TextUtils.isEmpty(str2)) {
                ((com.smartdigimkt.b3.c) bVar).Q = jSONObject.toString();
            } else {
                ((com.smartdigimkt.b3.c) bVar).Q = str2;
            }
            ((com.smartdigimkt.b3.c) bVar).a = jSONObjectOptJSONObject2.optString("oid");
            ((com.smartdigimkt.b3.c) bVar).b = jSONObjectOptJSONObject2.optString("c_id");
            ((com.smartdigimkt.b3.c) bVar).m = jSONObjectOptJSONObject2.optString("pkg");
            ((com.smartdigimkt.b3.c) bVar).c = jSONObjectOptJSONObject2.optString("title");
            ((com.smartdigimkt.b3.c) bVar).d = jSONObjectOptJSONObject2.optString("desc");
            jSONObjectOptJSONObject2.optInt("rating");
            ((com.smartdigimkt.b3.c) bVar).e = jSONObjectOptJSONObject2.optString("icon_u");
            ((com.smartdigimkt.b3.c) bVar).f = jSONObjectOptJSONObject2.optString("full_u");
            ((com.smartdigimkt.b3.c) bVar).n = jSONObjectOptJSONObject2.optInt("unit_type");
            ((com.smartdigimkt.b3.c) bVar).g = jSONObjectOptJSONObject2.optString("tp_logo_u");
            ((com.smartdigimkt.b3.c) bVar).h = jSONObjectOptJSONObject2.optString("cta");
            ((com.smartdigimkt.b3.c) bVar).i = jSONObjectOptJSONObject2.optString("video_u");
            ((com.smartdigimkt.b3.l) bVar).S = jSONObjectOptJSONObject2.optInt("video_l");
            jSONObjectOptJSONObject2.optString("video_r");
            ((com.smartdigimkt.b3.l) bVar).T = jSONObjectOptJSONObject2.optString("ec_u");
            ((com.smartdigimkt.b3.c) bVar).j = jSONObjectOptJSONObject2.optString("store_u");
            ((com.smartdigimkt.b3.c) bVar).o = jSONObjectOptJSONObject2.optInt("link_type");
            ((com.smartdigimkt.b3.c) bVar).l = jSONObjectOptJSONObject2.optString("click_u");
            ((com.smartdigimkt.b3.c) bVar).k = jSONObjectOptJSONObject2.optString("deeplink");
            ((com.smartdigimkt.b3.l) bVar).U = jSONObjectOptJSONObject2.optInt("crt_type", 1);
            ((com.smartdigimkt.b3.l) bVar).V = jSONObjectOptJSONObject2.optString("img_list");
            jSONObjectOptJSONObject2.optString("banner_xhtml");
            ((com.smartdigimkt.b3.c) bVar).p = jSONObjectOptJSONObject2.optInt("offer_firm_id");
            ((com.smartdigimkt.b3.c) bVar).q = jSONObjectOptJSONObject2.optString("jump_url");
            String strOptString = jSONObjectOptJSONObject2.optString("sdk_resp");
            if (!TextUtils.isEmpty(strOptString)) {
                bVar.l0 = strOptString;
            }
            ((com.smartdigimkt.b3.l) bVar).X = jSONObjectOptJSONObject2.optString("app_name");
            ((com.smartdigimkt.b3.c) bVar).r = jSONObjectOptJSONObject2.optString("publisher");
            ((com.smartdigimkt.b3.c) bVar).s = jSONObjectOptJSONObject2.optString("app_version");
            ((com.smartdigimkt.b3.c) bVar).t = jSONObjectOptJSONObject2.optString("privacy");
            ((com.smartdigimkt.b3.c) bVar).u = jSONObjectOptJSONObject2.optString("permission");
            ((com.smartdigimkt.b3.c) bVar).v = jSONObjectOptJSONObject2.optString("app_desc");
            ((com.smartdigimkt.b3.l) bVar).Y = jSONObjectOptJSONObject2.optInt("o_im_cap_sw", 2);
            ((com.smartdigimkt.b3.l) bVar).Z = jSONObjectOptJSONObject2.optInt("o_cl_cap_sw", 2);
            ((com.smartdigimkt.b3.l) bVar).a0 = jSONObjectOptJSONObject2.optInt("c_im_cap_sw", 2);
            ((com.smartdigimkt.b3.l) bVar).b0 = jSONObjectOptJSONObject2.optInt("c_cl_cap_sw", 2);
            if (i == 67) {
                bVar.j0 = 2;
            } else {
                bVar.j0 = 1;
            }
            ((com.smartdigimkt.b3.c) bVar).w = com.smartdigimkt.b3.m.a(jSONObjectOptJSONObject2.optJSONObject("ctrl"));
            ((com.smartdigimkt.b3.l) bVar).W = com.smartdigimkt.b3.n.a(jSONObjectOptJSONObject2.optJSONObject("tk"));
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("nw_info");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject3.optString("app_id");
                    jSONObjectOptJSONObject3.optString("app_key");
                    jSONObjectOptJSONObject3.optString("unit_id");
                }
            } catch (Throwable unused) {
            }
            ((com.smartdigimkt.b3.l) bVar).c0 = jSONObjectOptJSONObject2.optString("dsp_id", "");
            ((com.smartdigimkt.b3.l) bVar).d0 = jSONObjectOptJSONObject2.optString("dsp_oid", "");
            ((com.smartdigimkt.b3.l) bVar).e0 = jSONObjectOptJSONObject2.optInt("fca", -1);
            ((com.smartdigimkt.b3.l) bVar).f0 = jSONObjectOptJSONObject2.optInt(com.smartdigimkt.r4.o.d, -1);
            ((com.smartdigimkt.b3.c) bVar).y = jSONObjectOptJSONObject2.optString("wv_ctrl");
            ((com.smartdigimkt.b3.c) bVar).z = jSONObjectOptJSONObject2.optInt("adp_type");
            ((com.smartdigimkt.b3.c) bVar).A = jSONObjectOptJSONObject2.optString("wx_username");
            ((com.smartdigimkt.b3.c) bVar).B = jSONObjectOptJSONObject2.optString("wx_path");
            jSONObjectOptJSONObject2.optInt("o_w");
            jSONObjectOptJSONObject2.optInt("o_h");
            if (z) {
                jSONObjectOptJSONObject2.put("return_flag", 1);
            }
            bVar.k0 = jSONObjectOptJSONObject2.optInt("return_flag");
            if (i == 66 && !TextUtils.isEmpty(((com.smartdigimkt.b3.c) bVar).k)) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("dp_package", "");
                ((com.smartdigimkt.b3.c) bVar).K = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    ((com.smartdigimkt.b3.c) bVar).J = 3;
                } else {
                    ((com.smartdigimkt.b3.c) bVar).J = com.smartdigimkt.r4.k.c(SDKContext.getInstance().d(), strOptString2) ? 1 : 2;
                }
            }
            jSONObjectOptJSONObject2.optInt("cr_m", 1);
            int iOptInt = jSONObjectOptJSONObject2.optInt("img_w", 0);
            synchronized (bVar) {
                ((com.smartdigimkt.b3.c) bVar).E = iOptInt;
            }
            bVar.a(jSONObjectOptJSONObject2.optInt("img_h", 0));
            ((com.smartdigimkt.b3.c) bVar).G = jSONObjectOptJSONObject2.optInt("video_w", 0);
            ((com.smartdigimkt.b3.c) bVar).H = jSONObjectOptJSONObject2.optInt("video_h", 0);
            ((com.smartdigimkt.b3.c) bVar).O = jSONObjectOptJSONObject2.optString("fast_u", "");
            ((com.smartdigimkt.b3.c) bVar).N = jSONObjectOptJSONObject2.optString("market_u", "");
            ((com.smartdigimkt.b3.c) bVar).P = jSONObjectOptJSONObject2.optString("d_c_u", "");
            ((com.smartdigimkt.b3.c) bVar).R = jSONObjectOptJSONObject2.optString("p_pkg", "");
            if (TextUtils.isEmpty(((com.smartdigimkt.b3.c) bVar).m)) {
                String strB = com.smartdigimkt.z.k.b(((com.smartdigimkt.b3.c) bVar).k);
                if (TextUtils.isEmpty(strB)) {
                    strB = com.smartdigimkt.z.k.b(((com.smartdigimkt.b3.c) bVar).N);
                }
                if (!TextUtils.isEmpty(strB)) {
                    ((com.smartdigimkt.b3.c) bVar).m = strB;
                }
            }
            return bVar;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
