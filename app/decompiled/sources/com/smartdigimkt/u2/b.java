package com.smartdigimkt.u2;

import android.content.Context;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b extends a {
    public static volatile b f;

    public b(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.u2.a
    public final int a() {
        return 2;
    }

    public static a a(Context context) {
        if (f == null) {
            synchronized (a.class) {
                try {
                    if (f == null) {
                        f = new b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }
}
