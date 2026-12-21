package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class d {
    private d() {
    }

    public static void a(Context context, String str, String str2, String str3, String str4) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "url";
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (UMUtils.isMainProgress(applicationContext)) {
                boolean zEquals = "pb_url".equals(str3);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str3, str);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("_umlnk_refid", str2);
                }
                boolean zA = c.a(jSONObject, "session_id", applicationContext, zEquals);
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject.put("pb_exp", str4);
                }
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("dp", jSONObject);
                StringBuilder sb = new StringBuilder();
                sb.append("--->>> [deeplink] attribution report: session_id from ");
                sb.append(zA ? "atm session(memory)" : "current session");
                sb.append(", body: ");
                sb.append(jSONObject3.toString());
                UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
                JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(applicationContext, jSONObject2, jSONObject3, "um_attribution_dp_log", "dl", "10.0.1");
                if (jSONObjectBuildEnvelopeWithExtHeader == null || !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] attribution report success");
                    return;
                }
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] attribution report failed: " + jSONObjectBuildEnvelopeWithExtHeader.optString("exception"));
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }
}
