package com.smartdigimkt.z;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d {
    public static volatile d b;
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public static d a() {
        if (b == null) {
            synchronized (d.class) {
                try {
                    if (b == null) {
                        b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }
}
