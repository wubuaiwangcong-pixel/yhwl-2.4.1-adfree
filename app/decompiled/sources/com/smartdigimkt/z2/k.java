package com.smartdigimkt.z2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k extends b {
    public static volatile k b;

    public k(d dVar) {
        super(dVar);
    }

    public static k a(d dVar) {
        if (b == null) {
            synchronized (k.class) {
                try {
                    if (b == null) {
                        b = new k(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: all -> 0x004e, PHI: r0 r1
      0x0053: PHI (r0v7 android.database.Cursor) = 
      (r0v1 android.database.Cursor)
      (r0v4 android.database.Cursor)
      (r0v5 android.database.Cursor)
      (r0v13 android.database.Cursor)
     binds: [B:13:0x003a, B:17:0x0042, B:25:0x0051, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r1v7 long) = (r1v1 long), (r1v5 long), (r1v6 long), (r1v13 long) binds: [B:13:0x003a, B:17:0x0042, B:25:0x0051, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x004e, blocks: (B:27:0x0056, B:26:0x0053, B:21:0x004a, B:24:0x0050, B:15:0x003d, B:4:0x0004, B:6:0x001d, B:8:0x0023), top: B:45:0x0004, inners: #2, #6, #5 }] */
    public final synchronized void c() {
        Cursor cursorQuery = null;
        long j = -1;
        try {
            try {
                cursorQuery = a().query("inspect_info", null, null, null, null, null, "update_time DESC", String.valueOf(500));
                if (cursorQuery != null && cursorQuery.getCount() >= 500) {
                    cursorQuery.moveToLast();
                    j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                    cursorQuery.close();
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (OutOfMemoryError unused2) {
                long j2 = j;
                Cursor cursor = cursorQuery;
                try {
                    System.gc();
                    if (cursor != null) {
                        cursorQuery = cursor;
                        j = j2;
                        cursorQuery.close();
                    } else {
                        j = j2;
                    }
                } catch (Throwable th) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable unused3) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (-1627869184));
            if (j == 0 || j > jCurrentTimeMillis) {
                j = jCurrentTimeMillis;
            }
            if (j > 0) {
                try {
                    b().delete("inspect_info", "update_time<?", new String[]{String.valueOf(j)});
                } catch (Throwable unused4) {
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[Catch: all -> 0x006e, PHI: r1
      0x0088: PHI (r1v6 android.database.Cursor) = 
      (r1v3 android.database.Cursor)
      (r1v4 android.database.Cursor)
      (r1v5 android.database.Cursor)
      (r1v8 android.database.Cursor)
     binds: [B:25:0x0074, B:29:0x007b, B:36:0x0086, B:22:0x0070] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {, blocks: (B:17:0x0069, B:37:0x0088, B:33:0x0081, B:34:0x0084, B:28:0x0078), top: B:50:0x0002, inners: #7 }] */
    public final synchronized ArrayList d() {
        Cursor cursorQuery;
        try {
            cursorQuery = a().query("inspect_info", null, null, null, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            com.smartdigimkt.a3.b bVar = new com.smartdigimkt.a3.b();
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("inspect_id"));
                            if (!TextUtils.isEmpty(string)) {
                                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("inspect_result"));
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("inspect_name"));
                                long j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                                bVar.a = string;
                                bVar.c = i;
                                bVar.b = string2;
                                bVar.d = j;
                                arrayList.add(bVar);
                            }
                        }
                        cursorQuery.close();
                        cursorQuery.close();
                        return arrayList;
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (OutOfMemoryError unused2) {
                    try {
                        System.gc();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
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
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
        return null;
    }

    public final synchronized void a(List list) {
        if (list != null) {
            if (!list.isEmpty()) {
                SQLiteDatabase sQLiteDatabaseB = b();
                if (sQLiteDatabaseB == null) {
                    return;
                }
                try {
                    sQLiteDatabaseB.beginTransaction();
                    for (int i = 0; i < list.size(); i++) {
                        com.smartdigimkt.a3.b bVar = (com.smartdigimkt.a3.b) list.get(i);
                        if (bVar != null && !TextUtils.isEmpty(bVar.a)) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("inspect_id", bVar.a);
                            contentValues.put("inspect_name", bVar.b);
                            contentValues.put("inspect_result", Integer.valueOf(bVar.c));
                            contentValues.put("update_time", Long.valueOf(bVar.d));
                            int iUpdate = sQLiteDatabaseB.update("inspect_info", contentValues, "inspect_id = ? ", new String[]{bVar.a});
                            if (iUpdate <= 0 && iUpdate == 0) {
                                sQLiteDatabaseB.insert("inspect_info", null, contentValues);
                            }
                        }
                    }
                    sQLiteDatabaseB.setTransactionSuccessful();
                    if (sQLiteDatabaseB.inTransaction()) {
                        sQLiteDatabaseB.endTransaction();
                    }
                } catch (Throwable unused) {
                    if (sQLiteDatabaseB.inTransaction()) {
                        sQLiteDatabaseB.endTransaction();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039 A[Catch: all -> 0x0030, PHI: r10
      0x0039: PHI (r10v4 android.database.Cursor) = (r10v3 android.database.Cursor), (r10v5 android.database.Cursor) binds: [B:21:0x0037, B:18:0x0033] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0030, blocks: (B:12:0x002a, B:22:0x0039), top: B:28:0x0002 }] */
    public final synchronized boolean a(String str) {
        Cursor cursorQuery;
        try {
            if (str == null) {
                return false;
            }
            try {
                cursorQuery = a().query("inspect_info", new String[]{"inspect_id"}, "inspect_id=?", new String[]{str}, null, null, null);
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
