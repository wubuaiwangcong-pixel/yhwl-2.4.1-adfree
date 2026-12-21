package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class h {
    private h() {
    }

    public static JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            try {
                a(jSONObject, bv.g, UMUtils.getUMId(applicationContext));
                a(jSONObject, "appkey", UMUtils.getAppkey(applicationContext));
                a(jSONObject, bv.af, UMUtils.getZid(applicationContext));
                a(jSONObject, "oaid", DeviceConfig.getOaid(applicationContext));
                jSONObject.put(bv.x, "android");
                a(jSONObject, "sdkVersion", "10.0.1");
                a(jSONObject, "osVersion", Build.VERSION.RELEASE);
                a(jSONObject, "brand", Build.BRAND);
                a(jSONObject, "deviceModel", Build.MODEL);
                String[] localeInfo = DeviceConfig.getLocaleInfo(applicationContext);
                if (localeInfo != null && localeInfo.length >= 2) {
                    a(jSONObject, bv.N, localeInfo[1]);
                }
                int[] resolutionArray = DeviceConfig.getResolutionArray(applicationContext);
                if (resolutionArray != null && resolutionArray.length >= 2) {
                    jSONObject.put("resolutionWidth", String.valueOf(resolutionArray[0]));
                    jSONObject.put("resolutionHeight", String.valueOf(resolutionArray[1]));
                }
                c.a(jSONObject, "sessionId", applicationContext, true);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] DDL request body: " + jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Throwable unused) {
        }
    }
}
