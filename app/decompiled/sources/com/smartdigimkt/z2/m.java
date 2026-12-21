package com.smartdigimkt.z2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class m extends b {
    public static m b;

    public m(d dVar) {
        super(dVar);
    }

    public static m a(d dVar) {
        if (b == null) {
            synchronized (m.class) {
                try {
                    if (b == null) {
                        b = new m(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final synchronized void b(com.smartdigimkt.h0.e eVar) {
        if (b() == null || eVar == null) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", eVar.a);
            contentValues.put("req_type", Integer.valueOf(eVar.b));
            contentValues.put("req_url", eVar.d);
            contentValues.put("req_head", eVar.c);
            contentValues.put("first_fail_time", Long.valueOf(eVar.e));
            contentValues.put("offer_out_date_time", Long.valueOf(eVar.f));
            contentValues.put("retry_count", Integer.valueOf(eVar.g));
            if (a(eVar.a)) {
                b().update("notice_url_fail_info", contentValues, "id = ? ", new String[]{eVar.a});
            } else {
                b().insert("notice_url_fail_info", null, contentValues);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00eb A[Catch: all -> 0x00d4, PHI: r2
      0x00eb: PHI (r2v6 android.database.Cursor) = 
      (r2v3 android.database.Cursor)
      (r2v4 android.database.Cursor)
      (r2v5 android.database.Cursor)
      (r2v7 android.database.Cursor)
     binds: [B:29:0x00d9, B:32:0x00df, B:38:0x00e9, B:27:0x00d6] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:22:0x00cf, B:39:0x00eb, B:36:0x00e5, B:37:0x00e8, B:31:0x00dc), top: B:44:0x0001, inners: #0 }] */
    public final synchronized l c() {
        l lVar = new l();
        List listSynchronizedList = Collections.synchronizedList(new ArrayList(8));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        lVar.a = listSynchronizedList;
        lVar.b = concurrentHashMap;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = a().query("notice_url_fail_info", null, null, null, null, null, "first_fail_time");
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    ArrayList arrayList = new ArrayList(4);
                    while (cursorQuery.moveToNext()) {
                        com.smartdigimkt.h0.e eVar = new com.smartdigimkt.h0.e();
                        eVar.a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        eVar.b = cursorQuery.getInt(cursorQuery.getColumnIndex("req_type"));
                        eVar.d = cursorQuery.getString(cursorQuery.getColumnIndex("req_url"));
                        eVar.c = cursorQuery.getString(cursorQuery.getColumnIndex("req_head"));
                        eVar.e = cursorQuery.getLong(cursorQuery.getColumnIndex("first_fail_time"));
                        eVar.f = cursorQuery.getLong(cursorQuery.getColumnIndex("offer_out_date_time"));
                        eVar.g = cursorQuery.getInt(cursorQuery.getColumnIndex("retry_count"));
                        if (System.currentTimeMillis() < eVar.f) {
                            listSynchronizedList.add(eVar);
                            concurrentHashMap.put(eVar.a, eVar);
                        } else {
                            arrayList.add(eVar);
                        }
                    }
                    cursorQuery.close();
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            com.smartdigimkt.h0.e eVar2 = (com.smartdigimkt.h0.e) obj;
                            eVar2.getClass();
                            a(eVar2);
                        }
                    }
                    cursorQuery.close();
                    return lVar;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable unused3) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return lVar;
    }

    public final boolean a(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseA;
        try {
            synchronized (this) {
                sQLiteDatabaseA = this.a.a();
            }
            cursorQuery = sQLiteDatabaseA.query("notice_url_fail_info", new String[]{"id"}, "id=?", new String[]{str}, "id", null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.close();
                        cursorQuery.close();
                        return true;
                    }
                } catch (Throwable unused) {
                    if (cursorQuery == null) {
                        return false;
                    }
                }
            }
            if (cursorQuery == null) {
                return false;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return false;
    }

    public final synchronized void a(com.smartdigimkt.h0.e eVar) {
        if (b() == null || eVar == null) {
            return;
        }
        try {
            b().delete("notice_url_fail_info", "id=?", new String[]{eVar.a});
        } catch (Throwable unused) {
        }
    }
}
