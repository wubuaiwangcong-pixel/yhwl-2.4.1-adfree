package com.smartdigimkt.t2;

import android.content.ContentValues;
import android.text.TextUtils;
import com.smartdigimkt.sdk.core.SDKContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class a implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ com.smartdigimkt.d3.c b;
    public final /* synthetic */ e c;

    public a(e eVar, String str, com.smartdigimkt.d3.c cVar) {
        this.c = eVar;
        this.a = str;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.c;
        if (eVar.a == null) {
            eVar.a = com.smartdigimkt.z2.q.a(com.smartdigimkt.z2.d.a(SDKContext.getInstance().d()));
        }
        com.smartdigimkt.z2.q qVar = this.c.a;
        String str = this.a;
        com.smartdigimkt.d3.c cVar = this.b;
        synchronized (qVar) {
            try {
                if (qVar.b() != null && cVar != null) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("placement_id", str);
                        contentValues.put("adsource_id", ((com.smartdigimkt.d3.b) cVar).A);
                        contentValues.put("network_firm_id", Integer.valueOf(((com.smartdigimkt.d3.b) cVar).p));
                        contentValues.put("bid_id", ((com.smartdigimkt.d3.a) cVar).e);
                        contentValues.put("bid_result", cVar.a());
                        contentValues.put("out_date_timestamp", Long.valueOf(((com.smartdigimkt.d3.b) cVar).r));
                        if (!TextUtils.isEmpty(((com.smartdigimkt.d3.b) cVar).y)) {
                            contentValues.put("offer_data", ((com.smartdigimkt.d3.b) cVar).y);
                        }
                        if (qVar.a(((com.smartdigimkt.d3.a) cVar).e)) {
                            qVar.b().update("offer_data_cache", contentValues, "bid_id = ? ", new String[]{((com.smartdigimkt.d3.a) cVar).e});
                        } else {
                            qVar.b().insert("offer_data_cache", null, contentValues);
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.b.remove(this.a);
        e eVar2 = this.c;
        com.smartdigimkt.d3.c cVar2 = this.b;
        eVar2.getClass();
        if (cVar2 == null || TextUtils.isEmpty(((com.smartdigimkt.d3.b) cVar2).y)) {
            return;
        }
        try {
            if (((com.smartdigimkt.d3.b) cVar2).p == 67) {
                JSONObject jSONObject = ((com.smartdigimkt.d3.b) cVar2).R;
                if (jSONObject == null) {
                    jSONObject = new JSONObject(((com.smartdigimkt.d3.b) cVar2).y);
                }
                com.smartdigimkt.b3.b bVarA = k.a(((com.smartdigimkt.d3.a) cVar2).e, jSONObject, ((com.smartdigimkt.d3.b) cVar2).y, ((com.smartdigimkt.d3.b) cVar2).p, true);
                if (bVarA == null) {
                    return;
                }
                com.smartdigimkt.u2.c.a(SDKContext.getInstance().d()).a(((com.smartdigimkt.b3.c) bVarA).a, ((com.smartdigimkt.d3.b) cVar2).r);
                com.smartdigimkt.u2.b.a(SDKContext.getInstance().d()).a(((com.smartdigimkt.b3.c) bVarA).b, ((com.smartdigimkt.d3.b) cVar2).r);
            }
        } catch (Throwable unused2) {
        }
    }
}
