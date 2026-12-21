package com.smartdigimkt.t2;

import com.smartdigimkt.sdk.core.SDKContext;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e {
    public static volatile e c;
    public com.smartdigimkt.z2.q a;
    public final ConcurrentHashMap b;

    public e() {
        if (SDKContext.getInstance().d() != null) {
            this.a = com.smartdigimkt.z2.q.a(com.smartdigimkt.z2.d.a(SDKContext.getInstance().d()));
        }
        this.b = new ConcurrentHashMap(3);
    }

    public static e a() {
        if (c == null) {
            synchronized (e.class) {
                try {
                    if (c == null) {
                        c = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }
}
