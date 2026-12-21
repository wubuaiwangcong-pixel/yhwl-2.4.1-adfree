package com.tencent.mm.opensdk.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.opensdk.utils.Log;
import com.umeng.analytics.pro.bv;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    final /* synthetic */ String f179an;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    final /* synthetic */ Context f180au;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    final /* synthetic */ i.a f181ay;

    public m(Context context, String str, i.a aVar) {
        this.f180au = context;
        this.f179an = str;
        this.f181ay = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        i.b bVar = new i.b();
        try {
            if (this.f180au != null && (str = this.f179an) != null && str.length() > 0) {
                SharedPreferences sharedPreferences = this.f180au.getSharedPreferences("wx_pay_report_pending", 0);
                JSONObject jSONObjectA = i.a(sharedPreferences);
                boolean zA = i.a(jSONObjectA, System.currentTimeMillis());
                JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(this.f179an);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(bv.aI, null);
                    if (strOptString != null && strOptString.length() > 0) {
                        bVar.J = strOptString;
                        bVar.f170aq = jSONObjectOptJSONObject.optLong(bv.aB, 0L);
                        bVar.partnerId = jSONObjectOptJSONObject.optString(bv.f195ax, null);
                    }
                    jSONObjectA.remove(this.f179an);
                    zA = true;
                }
                if (zA) {
                    sharedPreferences.edit().putString("pending_map", jSONObjectA.toString()).commit();
                }
            }
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "store resolve ex: " + th.getMessage());
        }
        try {
            this.f181ay.a(bVar);
        } catch (Throwable unused) {
        }
    }
}
