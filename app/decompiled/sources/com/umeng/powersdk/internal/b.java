package com.umeng.powersdk.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.analytics.pro.cl;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    public static Context a;

    public static class a {
        public static final b a = new b();
    }

    public final synchronized com.umeng.powersdk.internal.a a() {
        com.umeng.powersdk.internal.a aVar;
        aVar = null;
        try {
            Intent intentRegisterReceiver = a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i = 0;
            int intExtra = intentRegisterReceiver.getIntExtra("level", 0);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", 0);
            int intExtra4 = intentRegisterReceiver.getIntExtra(cl.i, 0);
            int i2 = -1;
            if (intExtra4 != 1) {
                if (intExtra4 == 2) {
                    i2 = 1;
                } else if (intExtra4 == 3 || intExtra4 == 4) {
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
            com.umeng.powersdk.internal.a aVar2 = new com.umeng.powersdk.internal.a();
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
