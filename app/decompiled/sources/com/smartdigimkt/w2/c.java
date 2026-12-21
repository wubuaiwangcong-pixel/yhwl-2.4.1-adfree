package com.smartdigimkt.w2;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c {
    public static volatile c a;

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                try {
                    if (a == null) {
                        a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
