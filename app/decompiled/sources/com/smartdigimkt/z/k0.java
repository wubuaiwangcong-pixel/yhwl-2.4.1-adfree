package com.smartdigimkt.z;

import com.smartdigimkt.sdk.core.SDKContext;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k0 {
    public static volatile k0 c;
    public final com.smartdigimkt.p3.i a;
    public final com.smartdigimkt.p3.l b;

    public k0() {
        SDKContext.getInstance().d();
        this.a = new com.smartdigimkt.p3.i(1, 50);
        this.b = new com.smartdigimkt.p3.l(1);
    }

    public static k0 a() {
        if (c == null) {
            synchronized (g0.class) {
                try {
                    if (c == null) {
                        c = new k0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }
}
