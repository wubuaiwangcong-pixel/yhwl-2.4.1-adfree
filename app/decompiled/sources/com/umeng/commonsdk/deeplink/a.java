package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class a {
    private static volatile a a;
    private volatile OnAttributionListener b;
    private volatile Context c;
    private final Handler d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.umeng.commonsdk.deeplink.a$a, reason: collision with other inner class name */
    public static final class C0020a {
        final int a;
        final int b;

        public C0020a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private a() {
    }

    private long b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
        if (sharedPreferences == null) {
            return System.currentTimeMillis();
        }
        long j = sharedPreferences.getLong("um_attribution_first_launch_time", 0L);
        if (j > 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        sharedPreferences.edit().putLong("um_attribution_first_launch_time", jCurrentTimeMillis).commit();
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] firstLaunchTime created: " + jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    private String c(Context context) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return null;
            }
            return sharedPreferences.getString("um_attribution_result_cache", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt(cl.i, 0);
            if (iOptInt == 1) {
                a(jSONObject.optJSONObject(cl.b));
            } else if (iOptInt == -1) {
                a(-1);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, OnAttributionListener onAttributionListener) {
        Context applicationContext;
        this.b = onAttributionListener;
        StringBuilder sb = new StringBuilder();
        sb.append("--->>> [attribution] setListener: ");
        sb.append(onAttributionListener != null ? "registered" : "null");
        UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
        if (onAttributionListener == null) {
            return;
        }
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = this.c != null ? this.c : null;
        }
        if (applicationContext == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] setListener: context is null, will handle in triggerQuery");
            return;
        }
        String strC = c(applicationContext);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] setListener: cache hit, dispatch immediately");
        b(strC);
    }

    public void a(Context context) {
        if (this.b == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: no listener, skip");
            return;
        }
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (!UMUtils.isMainProgress(applicationContext)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: not main process, skip");
            return;
        }
        this.c = applicationContext;
        String strC = c(applicationContext);
        if (!TextUtils.isEmpty(strC)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: cache hit, dispatch cached result");
            b(strC);
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] triggerQuery: dispatch query message");
            UMWorkDispatch.sendEvent(applicationContext, com.umeng.commonsdk.internal.a.K, com.umeng.commonsdk.internal.b.a(applicationContext).a(), null);
        }
    }

    public void a(Context context, Object obj) {
        final int i;
        final int i2;
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        if (obj instanceof C0020a) {
            C0020a c0020a = (C0020a) obj;
            i = c0020a.a;
            i2 = c0020a.b;
        } else {
            i = 0;
            i2 = 0;
        }
        try {
            long jB = b(applicationContext);
            String appkey = UMUtils.getAppkey(applicationContext);
            String uMId = UMUtils.getUMId(applicationContext);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] executeQuery: appkey=" + appkey + ", umid=" + uMId + ", firstLaunchTime=" + jB + ", umidRetry=" + i + ", networkRetry=" + i2);
            if (!TextUtils.isEmpty(appkey) && !TextUtils.isEmpty(UMConfigure.sAppkey)) {
                if (!TextUtils.isEmpty(uMId)) {
                    b.a(applicationContext, appkey, uMId, jB, new b.a() { // from class: com.umeng.commonsdk.deeplink.a.1
                        @Override // com.umeng.commonsdk.deeplink.b.a
                        public void a(int i3, JSONObject jSONObject) {
                            a.this.a(applicationContext, i3, jSONObject, i, i2);
                        }

                        @Override // com.umeng.commonsdk.deeplink.b.a
                        public void a(Throwable th) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("--->>> [attribution] network error: ");
                            sb.append(th != null ? th.getMessage() : "unknown");
                            UMRTLog.e(UMRTLog.RTLOG_TAG, sb.toString());
                            int i3 = i2;
                            if (i3 >= 10) {
                                a.this.a("network retry budget exhausted");
                            } else {
                                a.this.a(applicationContext, i, i3 + 1);
                            }
                        }
                    });
                    return;
                } else if (i < 10) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] umid is empty, retry in 1s");
                    a(applicationContext, i + 1, i2);
                    return;
                } else {
                    a("umid retry budget exhausted");
                    return;
                }
            }
            a("appkey not ready");
        } catch (Throwable th) {
            UMCrashManager.reportCrash(applicationContext, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i, JSONObject jSONObject, int i2, int i3) {
        if (i == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("--->>> [attribution] success: ");
            sb.append(jSONObject != null ? jSONObject.toString() : "null");
            UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
            a(context, jSONObject, 1);
            a(jSONObject);
            return;
        }
        if (i == -1) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] failed: status=-1");
            a(context, (JSONObject) null, -1);
            a(-1);
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] pending: status=0, retry in 1s");
            a(context, i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i, int i2) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] scheduleRetry: delay 1000ms, umidRetry=" + i + ", networkRetry=" + i2);
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.K, com.umeng.commonsdk.internal.b.a(context).a(), new C0020a(i, i2), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] give up: " + str + ", callback fail(-1), no cache written");
        a(-1);
    }

    private void a(Context context, JSONObject jSONObject, int i) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(cl.i, i);
            if (jSONObject != null) {
                jSONObject2.put(cl.b, jSONObject);
            }
            sharedPreferences.edit().putString("um_attribution_result_cache", jSONObject2.toString()).commit();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [attribution] cache saved: status=" + i);
        } catch (Throwable unused) {
        }
    }

    private void a(final JSONObject jSONObject) {
        final OnAttributionListener onAttributionListener = this.b;
        if (onAttributionListener == null) {
            return;
        }
        this.d.post(new Runnable() { // from class: com.umeng.commonsdk.deeplink.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    onAttributionListener.onAttributionSuccess(jSONObject);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void a(final int i) {
        final OnAttributionListener onAttributionListener = this.b;
        if (onAttributionListener == null) {
            return;
        }
        this.d.post(new Runnable() { // from class: com.umeng.commonsdk.deeplink.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    onAttributionListener.onAttributionFail(i);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
