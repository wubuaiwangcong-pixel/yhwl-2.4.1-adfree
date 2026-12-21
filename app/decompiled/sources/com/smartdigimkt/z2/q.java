package com.smartdigimkt.z2;

import android.database.Cursor;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class q extends b {
    public static volatile q b;

    public q(d dVar) {
        super(dVar);
    }

    public static q a(d dVar) {
        if (b == null) {
            synchronized (q.class) {
                try {
                    if (b == null) {
                        b = new q(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[Catch: all -> 0x002b, PHI: r9
      0x0034: PHI (r9v4 android.database.Cursor) = (r9v3 android.database.Cursor), (r9v6 android.database.Cursor) binds: [B:17:0x0032, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x002b, blocks: (B:8:0x0025, B:18:0x0034), top: B:29:0x0001 }] */
    public final synchronized boolean a(String str) {
        Cursor cursorQuery;
        try {
            try {
                cursorQuery = a().query("offer_data_cache", new String[]{"placement_id"}, "bid_id=?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.close();
                            cursorQuery.close();
                            return true;
                        }
                    } catch (Throwable unused) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
