package com.umeng.pagesdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.cl;
import com.umeng.pagesdk.PageManger;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    public static Context c;
    public c a;
    public final a b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            try {
                if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                    int intExtra = intent.getIntExtra("level", 0);
                    intent.getIntExtra("voltage", 0);
                    int intExtra2 = intent.getIntExtra("temperature", 0);
                    intent.getIntExtra(cl.i, 0);
                    intent.getIntExtra("plugged", 0);
                    System.currentTimeMillis();
                    c cVar = b.this.a;
                    if (cVar != null) {
                        e eVar = (e) cVar;
                        try {
                            eVar.a.put("te", intExtra2);
                            eVar.a.put("le", intExtra);
                            EfsJSONLog efsJSONLog = new EfsJSONLog("pageperf");
                            efsJSONLog.put("page", eVar.a);
                            EfsReporter reporter = PageManger.getReporter();
                            if (reporter != null) {
                                reporter.send(efsJSONLog);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    b bVar = b.this;
                    synchronized (bVar) {
                        try {
                            b.c.unregisterReceiver(bVar.b);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.pagesdk.internal.b$b, reason: collision with other inner class name */
    public static class C0031b {
        public static final b a = new b();
    }

    public interface c {
    }

    public final synchronized com.umeng.pagesdk.internal.a a() {
        com.umeng.pagesdk.internal.a aVar;
        aVar = null;
        try {
            Intent intentRegisterReceiver = c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i = 0;
            int intExtra = intentRegisterReceiver.getIntExtra("level", 0);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", 0);
            int intExtra4 = intentRegisterReceiver.getIntExtra(cl.i, 0);
            int i2 = -1;
            if (intExtra4 != 1) {
                if (intExtra4 == 2) {
                    i2 = 1;
                } else if (intExtra4 == 4) {
                    i2 = 0;
                } else if (intExtra4 == 5) {
                    i2 = 2;
                }
            }
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", 0);
            if (intExtra5 == 1) {
                i = 1;
            } else if (intExtra5 == 2) {
                i = 2;
            }
            com.umeng.pagesdk.internal.a aVar2 = new com.umeng.pagesdk.internal.a();
            try {
                aVar2.a = intExtra;
                aVar2.b = intExtra2;
                aVar2.d = i2;
                aVar2.c = intExtra3;
                aVar2.e = i;
                aVar2.f = System.currentTimeMillis();
            } catch (Throwable unused) {
            }
            aVar = aVar2;
        } catch (Throwable unused2) {
        }
        return aVar;
    }
}
