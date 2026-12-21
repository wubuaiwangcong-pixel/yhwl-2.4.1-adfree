package com.umeng.powersdk.internal;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.umeng.powersdk.PowerManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d {
    public WeakReference<Activity> c;
    public int e;
    public boolean f;
    public int a = 0;
    public int b = 0;
    public boolean d = true;

    public class a extends Handler {
        public final /* synthetic */ HandlerThread a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, HandlerThread handlerThread) {
            super(looper);
            this.a = handlerThread;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            d.this.getClass();
            if (i == 1) {
                try {
                    this.a.quit();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Handler a;

        public b(a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                d dVar = d.this;
                Handler handler = this.a;
                int i = dVar.a;
                handler.post(new e(dVar, SystemClock.elapsedRealtime(), dVar.b, handler, i));
            } catch (Throwable unused) {
                Handler handler2 = this.a;
                d.this.getClass();
                handler2.sendEmptyMessage(1);
            }
        }
    }

    public static class c {
        public static final d a = new d();
    }

    public final void a() {
        try {
            if (PowerManager.getPowerConfigManager() == null || !PowerManager.getPowerConfigManager().enableTracer()) {
                return;
            }
            SharedPreferences sharedPreferences = PowerManager.getApplicationContext().getSharedPreferences("efs_power", 0);
            if (sharedPreferences != null) {
                this.a = sharedPreferences.getInt("apm_powerperf_collect_interval", 5);
                this.b = sharedPreferences.getInt("apm_powerperf_collect_max_period_sec", 100);
            }
            HandlerThread handlerThread = new HandlerThread("power-info");
            handlerThread.start();
            a aVar = new a(handlerThread.getLooper(), handlerThread);
            aVar.post(new b(aVar));
        } catch (Throwable unused) {
        }
    }

    public final void a(Activity activity) {
        try {
            if (PowerManager.getPowerConfigManager() != null && PowerManager.getPowerConfigManager().enableTracer() && activity != null) {
                if (activity.isChangingConfigurations()) {
                    this.f = true;
                    return;
                }
                int i = this.e - 1;
                this.e = i;
                if (i == 0) {
                    this.d = false;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject a(d dVar) {
        dVar.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            BatteryManager batteryManager = (BatteryManager) PowerManager.getApplicationContext().getSystemService("batterymanager");
            if (batteryManager != null) {
                float longProperty = batteryManager.getLongProperty(2);
                if (longProperty >= 10000.0f || longProperty <= -10000.0f) {
                    longProperty /= 1000.0f;
                }
                jSONObject.put("ci", Math.abs(longProperty));
            }
        } catch (Throwable unused) {
        }
        try {
            Context applicationContext = PowerManager.getApplicationContext();
            if (com.umeng.powersdk.internal.b.a == null && applicationContext != null) {
                com.umeng.powersdk.internal.b.a = applicationContext.getApplicationContext();
            }
            com.umeng.powersdk.internal.a aVarA = com.umeng.powersdk.internal.b.a.a.a();
            jSONObject.put("le", aVarA.a);
            jSONObject.put("vo", aVarA.b);
            jSONObject.put("te", aVarA.c);
            jSONObject.put("st", aVarA.d);
            jSONObject.put("ch", aVarA.e);
            jSONObject.put("ts", aVarA.f);
            try {
                long jLongValue = ((Long) GlobalInfoManager.getInstance().getGlobalInfo().getGlobalInfoMap().get("stime")).longValue();
                if (jLongValue > 0) {
                    jSONObject.put("ptime", System.currentTimeMillis() - jLongValue);
                }
            } catch (Throwable unused2) {
            }
            WeakReference<Activity> weakReference = dVar.c;
            if (weakReference != null) {
                jSONObject.put("c_act", weakReference.get().getClass().getName());
            }
        } catch (Throwable unused3) {
        }
        return jSONObject;
    }
}
