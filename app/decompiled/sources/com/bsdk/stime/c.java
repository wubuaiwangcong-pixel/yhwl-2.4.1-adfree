package com.bsdk.stime;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: STSPUtils.java */
/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class c {
    private static final String a = "STIME_REPORT";
    public static final String b = "ST_VERSION";
    public static final String c = "ST_UUID";
    private static SharedPreferences d;
    private static SharedPreferences.Editor e;

    public static void a(Context context) {
        if (d == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(a, 0);
            d = sharedPreferences;
            e = sharedPreferences.edit();
        }
    }

    public static void b(String str, String str2) {
        e.putString(str, str2).apply();
    }

    public static void b(String str, int i) {
        e.putInt(str, i).apply();
    }

    public static void b(String str, boolean z) {
        e.putBoolean(str, z).apply();
    }

    public static String a(String str, String str2) {
        return d.getString(str, str2);
    }

    public static void b(String str, float f) {
        e.putFloat(str, f).apply();
    }

    public static int a(String str, int i) {
        return d.getInt(str, i);
    }

    public static void b(String str, long j) {
        e.putLong(str, j).apply();
    }

    public static boolean a(String str, boolean z) {
        return d.getBoolean(str, z);
    }

    public static float a(String str, float f) {
        return d.getFloat(str, f);
    }

    public static long a(String str, long j) {
        return d.getLong(str, j);
    }
}
