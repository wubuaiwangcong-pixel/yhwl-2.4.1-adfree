package com.smartdigimkt.z;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class f {
    public static HashMap a(com.smartdigimkt.b3.c cVar) {
        if (cVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("offer_id", cVar.a);
        map.put("creative_id", cVar.b);
        map.put("is_deeplink", Integer.valueOf((TextUtils.isEmpty(cVar.q) && TextUtils.isEmpty(cVar.k)) ? 0 : 1));
        if (cVar instanceof com.smartdigimkt.b3.l) {
            com.smartdigimkt.b3.l lVar = (com.smartdigimkt.b3.l) cVar;
            map.put("dsp_id", lVar.c0);
            com.smartdigimkt.b3.m mVar = ((com.smartdigimkt.b3.c) lVar).w;
            if (mVar instanceof com.smartdigimkt.b3.m) {
                map.put("ws_imp_switch", Integer.valueOf(mVar.Z1));
            }
            if (cVar instanceof com.smartdigimkt.b3.b) {
                if (!cVar.h()) {
                    com.smartdigimkt.b3.e eVar = ((com.smartdigimkt.b3.c) lVar).w;
                    if (eVar.i0 == 1) {
                        map.put("rv_anim_type", "6");
                    } else if (eVar.j0 > 0) {
                        map.put("rv_anim_type", "" + ((com.smartdigimkt.b3.c) lVar).w.j0);
                    }
                }
                com.smartdigimkt.b3.b bVar = (com.smartdigimkt.b3.b) cVar;
                map.put("app_name", ((com.smartdigimkt.b3.l) bVar).X);
                map.put("app_publisher", ((com.smartdigimkt.b3.c) bVar).r);
                map.put("app_version", ((com.smartdigimkt.b3.c) bVar).s);
                map.put("app_privacy", ((com.smartdigimkt.b3.c) bVar).t);
                map.put("app_permission", ((com.smartdigimkt.b3.c) bVar).u);
                map.put("app_desc", ((com.smartdigimkt.b3.c) bVar).v);
                map.put("app_url", ((com.smartdigimkt.b3.c) bVar).l);
            }
        }
        return map;
    }
}
