package com.smartdigimkt.t4;

import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.format.SDMAdEcpmInfo;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j implements SDMAdEcpmInfo {
    public final com.smartdigimkt.d3.c a;

    public j(com.smartdigimkt.e1.d dVar) {
        this.a = dVar != null ? dVar.k : null;
    }

    public final double getEcpm(SDMAdConst.CURRENCY currency) {
        com.smartdigimkt.d3.c cVar;
        if (currency == null || (cVar = this.a) == null) {
            return 0.0d;
        }
        return com.smartdigimkt.r4.n.a(((com.smartdigimkt.d3.a) cVar).c, SDMAdConst.CURRENCY.USD, currency);
    }

    public final String getEncEcpmInfo(SDMAdConst.CURRENCY currency) {
        String str;
        com.smartdigimkt.d3.c cVar = this.a;
        if (cVar == null) {
            str = "";
        } else if (currency == SDMAdConst.CURRENCY.USD) {
            str = ((com.smartdigimkt.d3.b) cVar).I;
        } else if (currency == SDMAdConst.CURRENCY.RMB) {
            str = ((com.smartdigimkt.d3.b) cVar).K;
        } else {
            str = "The currency(" + currency + ") is not supported.";
        }
        return str != null ? str : "";
    }

    public final int getSecretId() {
        com.smartdigimkt.d3.c cVar = this.a;
        if (cVar != null) {
            return ((com.smartdigimkt.d3.b) cVar).J;
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SDMAdEcpmInfo{ecpm(USD)=");
        SDMAdConst.CURRENCY currency = SDMAdConst.CURRENCY.USD;
        sb.append(getEcpm(currency));
        sb.append(", ecpmEncInfo(USD)=");
        sb.append(getEncEcpmInfo(currency));
        sb.append(", ecpm(RMB)=");
        SDMAdConst.CURRENCY currency2 = SDMAdConst.CURRENCY.RMB;
        sb.append(getEcpm(currency2));
        sb.append(", ecpmEncInfo(RMB)=");
        sb.append(getEncEcpmInfo(currency2));
        sb.append(", secretId=");
        sb.append(getSecretId());
        sb.append('}');
        return sb.toString();
    }
}
