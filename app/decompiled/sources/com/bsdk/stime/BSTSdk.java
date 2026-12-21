package com.bsdk.stime;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BSTSdk {
    private static boolean isInit;

    public static void init(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (!a.b(applicationContext) || isInit) {
            return;
        }
        c.a(applicationContext);
        d.a(applicationContext);
        isInit = true;
    }
}
