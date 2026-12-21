package com.bsdk.stime;

import android.content.Context;

/* JADX INFO: compiled from: STimeReportManager.java */
/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class d {
    public static String a() {
        return c.a(c.c, "bb_def_uid");
    }

    public static String b() {
        return c.a(c.b, "bb_def_ver");
    }

    public static void a(String str) {
        c.b(c.c, str);
    }

    public static void b(String str) {
        c.b(c.b, str);
    }

    public static void a(Context context) {
        try {
            if (a().equals("bb_def_uid")) {
                String strA = b.a();
                STimeReportUtil.getInstance();
                STimeReportUtil.report(strA, context.getPackageName(), "null");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
