package com.smartdigimkt.t4;

import com.smartdigimkt.sdk.api.format.SDMAdPlaceInfo;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k implements SDMAdPlaceInfo {
    public final com.smartdigimkt.a3.a a;

    public k(com.smartdigimkt.e1.d dVar) {
        this.a = dVar != null ? dVar.c : null;
    }

    public final int getFormat() {
        com.smartdigimkt.a3.a aVar = this.a;
        if (aVar != null) {
            return aVar.c;
        }
        return 0;
    }

    public final String getPlacementId() {
        com.smartdigimkt.a3.a aVar = this.a;
        return aVar != null ? aVar.b : "";
    }

    public final String getRequestId() {
        com.smartdigimkt.a3.a aVar = this.a;
        return aVar != null ? aVar.g : "";
    }

    public final String toString() {
        return "SDMAdPlaceInfo{placementId=" + getPlacementId() + ", requestId=" + getRequestId() + ", format=" + getFormat() + '}';
    }
}
