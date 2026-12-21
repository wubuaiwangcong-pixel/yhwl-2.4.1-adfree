package com.umeng.cconfig.a;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c {
    public static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences("cconfig_sharedpreference", 0);
        } catch (Exception unused) {
            return null;
        }
    }
}
