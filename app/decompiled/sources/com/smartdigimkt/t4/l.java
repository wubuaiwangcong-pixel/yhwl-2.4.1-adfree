package com.smartdigimkt.t4;

import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo;
import com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class l implements SDMAd {
    public final com.smartdigimkt.e1.d a;

    public l(com.smartdigimkt.e1.d dVar) {
        this.a = dVar;
    }

    public final SDMAdEcpmInfo getEcpmInfo() {
        return new j(this.a);
    }

    public final Map getExtraInfo() {
        com.smartdigimkt.e1.d dVar = this.a;
        if (dVar == null) {
            return null;
        }
        HashMap mapA = com.smartdigimkt.z.f.a(dVar.e);
        if (mapA == null) {
            mapA = new HashMap();
        }
        com.smartdigimkt.b3.b bVar = dVar.e;
        if (bVar != null && !((com.smartdigimkt.b3.l) bVar).h0.isEmpty()) {
            mapA.putAll(((com.smartdigimkt.b3.l) bVar).h0);
        }
        return mapA;
    }

    public final SDMAdPlaceInfo getPlaceInfo() {
        return new k(this.a);
    }
}
