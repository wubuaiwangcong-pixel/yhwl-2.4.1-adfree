package com.tencent.mm.opensdk.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.opensdk.utils.Log;
import com.umeng.analytics.pro.bv;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    final /* synthetic */ String f176an;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    final /* synthetic */ Context f177au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    final /* synthetic */ String f178av;

    public l(Context context, String str, String str2) {
        this.f177au = context;
        this.f176an = str;
        this.f178av = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            SharedPreferences sharedPreferences = this.f177au.getSharedPreferences("wx_pay_report_pending", 0);
            JSONObject jSONObjectA = i.a(sharedPreferences);
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(this.f176an);
            if (jSONObjectOptJSONObject == null || !this.f178av.equals(jSONObjectOptJSONObject.optString(bv.aI, null))) {
                return;
            }
            jSONObjectA.remove(this.f176an);
            sharedPreferences.edit().putString("pending_map", jSONObjectA.toString()).commit();
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "store remove ex: " + th.getMessage());
        }
    }
}
