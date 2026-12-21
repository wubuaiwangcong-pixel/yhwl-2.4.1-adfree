package com.tencent.mm.opensdk.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.opensdk.utils.Log;
import com.umeng.analytics.pro.bv;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    final /* synthetic */ String f171an;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    final /* synthetic */ Context f172au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    final /* synthetic */ String f173av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    final /* synthetic */ long f174aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    final /* synthetic */ String f175ax;

    public k(Context context, String str, long j, String str2, String str3) {
        this.f172au = context;
        this.f173av = str;
        this.f174aw = j;
        this.f175ax = str2;
        this.f171an = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            SharedPreferences sharedPreferences = this.f172au.getSharedPreferences("wx_pay_report_pending", 0);
            JSONObject jSONObjectA = i.a(sharedPreferences);
            long jCurrentTimeMillis = System.currentTimeMillis();
            i.a(jSONObjectA, jCurrentTimeMillis);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(bv.aI, this.f173av);
            jSONObject.put(bv.aB, this.f174aw);
            jSONObject.putOpt(bv.f195ax, this.f175ax);
            jSONObject.put("w", jCurrentTimeMillis);
            jSONObjectA.put(this.f171an, jSONObject);
            i.a(jSONObjectA);
            sharedPreferences.edit().putString("pending_map", jSONObjectA.toString()).commit();
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "store save ex: " + th.getMessage());
        }
    }
}
