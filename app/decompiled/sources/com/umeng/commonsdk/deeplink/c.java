package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.ab;
import com.umeng.commonsdk.statistics.SdkVersion;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class c {
    private c() {
    }

    public static boolean a(JSONObject jSONObject, String str, Context context, boolean z) {
        if (jSONObject != null && context != null && !TextUtils.isEmpty(str)) {
            try {
                String strC = ab.c();
                boolean z2 = z && !TextUtils.isEmpty(strC);
                if (!z2) {
                    strC = ab.a().d(context);
                }
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject.put(str, strC);
                }
                if (z2) {
                    jSONObject.put(com.umeng.analytics.pro.g.f215ap, SdkVersion.MINI_VERSION);
                }
                return z2;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
