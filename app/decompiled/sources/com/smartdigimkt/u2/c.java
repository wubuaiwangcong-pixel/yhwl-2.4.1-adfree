package com.smartdigimkt.u2;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c extends a {
    public static volatile c f;

    public c(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.u2.a
    public final int a() {
        return 1;
    }

    public static c a(Context context) {
        if (f == null) {
            synchronized (c.class) {
                try {
                    if (f == null) {
                        f = new c(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }
}
