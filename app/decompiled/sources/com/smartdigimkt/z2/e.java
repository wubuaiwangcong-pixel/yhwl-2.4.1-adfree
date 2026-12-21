package com.smartdigimkt.z2;

import android.database.Cursor;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e extends b {
    public static volatile e b;

    public e(d dVar) {
        super(dVar);
    }

    public static e a(d dVar) {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new e(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x0022, PHI: r10
      0x003c: PHI (r10v7 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v6 android.database.Cursor), (r10v8 android.database.Cursor) binds: [B:14:0x0028, B:18:0x002f, B:25:0x003a] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:7:0x001e, B:26:0x003c, B:22:0x0035, B:23:0x0038, B:17:0x002c), top: B:36:0x0002, inners: #0 }] */
    public final synchronized ArrayList b(String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = a().query("sdkconfig", null, "key = ? and type = ?", new String[]{str, "AP_SY"}, null, null, null);
            try {
                ArrayList arrayListA = a(cursorQuery);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayListA;
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            } catch (OutOfMemoryError unused2) {
                try {
                    System.gc();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
    }

    public final synchronized boolean a(String str) {
        Cursor cursorQuery = a().query("sdkconfig", new String[]{"key"}, "key=? AND type=?", new String[]{str, "AP_SY"}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }

    public final synchronized ArrayList a(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0) {
                    ArrayList arrayList = new ArrayList();
                    while (cursor.moveToNext()) {
                        com.smartdigimkt.a3.c cVar = new com.smartdigimkt.a3.c();
                        cursor.getString(cursor.getColumnIndex("key"));
                        cursor.getString(cursor.getColumnIndex(com.umeng.analytics.pro.g.y));
                        cVar.a = cursor.getString(cursor.getColumnIndex("value"));
                        cVar.b = cursor.getString(cursor.getColumnIndex("lastupdatetime"));
                        arrayList.add(cVar);
                    }
                    cursor.close();
                    return arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }
}
