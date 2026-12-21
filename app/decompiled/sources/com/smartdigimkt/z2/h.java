package com.smartdigimkt.z2;

import android.database.Cursor;
import com.smartdigimkt.t2.s;
import com.umeng.analytics.pro.bv;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h extends b {
    public static volatile h b;

    public h(d dVar) {
        super(dVar);
    }

    public static h a(d dVar) {
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        b = new h(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0043 A[Catch: all -> 0x0027, PHI: r0
      0x0043: PHI (r0v7 android.database.Cursor) = 
      (r0v1 android.database.Cursor)
      (r0v4 android.database.Cursor)
      (r0v5 android.database.Cursor)
      (r0v8 android.database.Cursor)
     binds: [B:18:0x002f, B:22:0x0037, B:28:0x0041, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:9:0x0021, B:29:0x0043, B:26:0x003d, B:27:0x0040, B:20:0x0032, B:4:0x0002, B:6:0x0018, B:8:0x001e), top: B:35:0x0002, inners: #2, #5, #4 }] */
    public final synchronized boolean a(String str, String str2) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = a().query("dsp_offer_install_record", null, "dsp_id = ?  AND dsp_offer_id = ? ", new String[]{str, str2}, null, null, null);
            if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            cursorQuery.close();
            cursorQuery.close();
            return true;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (OutOfMemoryError unused2) {
            Cursor cursor = cursorQuery;
            try {
                System.gc();
                if (cursor != null) {
                    cursorQuery = cursor;
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                    throw th;
                }
                throw th;
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public final synchronized ArrayList a(Cursor cursor) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                try {
                    s sVar = new s();
                    sVar.a = cursor.getString(cursor.getColumnIndex("dsp_id"));
                    sVar.b = cursor.getString(cursor.getColumnIndex("dsp_offer_id"));
                    cursor.getString(cursor.getColumnIndex(bv.o));
                    arrayList.add(sVar);
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }
}
