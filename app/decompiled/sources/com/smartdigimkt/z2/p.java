package com.smartdigimkt.z2;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class p extends b {
    public static p c;
    public final String b;

    public p(d dVar) {
        super(dVar);
        this.b = p.class.getName();
    }

    public static p a(d dVar) {
        if (c == null) {
            synchronized (p.class) {
                try {
                    if (c == null) {
                        c = new p(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public final synchronized void b(int i, String str, String str2) {
        com.smartdigimkt.q3.f.a().c(new n(this, str, i, str2));
    }

    public final synchronized com.smartdigimkt.b3.i a(int i, com.smartdigimkt.b3.i iVar, String str, int i2, int i3) {
        if (iVar == null) {
            try {
                iVar = a(i, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.e += i2;
            iVar.d += i3;
            a(iVar);
        }
        return iVar;
    }

    public final synchronized com.smartdigimkt.b3.i a(int i, com.smartdigimkt.b3.i iVar, String str, long j) {
        if (iVar == null) {
            try {
                iVar = a(i, str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.c = j;
            a(iVar);
        }
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007e A[Catch: all -> 0x0078, PHI: r1
      0x007e: PHI (r1v5 android.database.Cursor) = 
      (r1v2 android.database.Cursor)
      (r1v3 android.database.Cursor)
      (r1v4 android.database.Cursor)
      (r1v6 android.database.Cursor)
     binds: [B:15:0x0067, B:18:0x006d, B:27:0x007c, B:13:0x0064] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {all -> 0x0078, blocks: (B:3:0x0001, B:28:0x007e, B:23:0x0074, B:26:0x007b, B:17:0x006a), top: B:33:0x0001, inners: #0 }] */
    public final synchronized ArrayList a(int i) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = a().query("offer_action_record", null, "type = ?", new String[]{String.valueOf(i)}, null, null, null);
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        while (cursorQuery.moveToNext()) {
                            com.smartdigimkt.b3.i iVar = new com.smartdigimkt.b3.i(i, cursorQuery.getString(cursorQuery.getColumnIndex("unit_id")));
                            iVar.e = cursorQuery.getInt(cursorQuery.getColumnIndex("click_count"));
                            iVar.d = cursorQuery.getInt(cursorQuery.getColumnIndex("show_count"));
                            iVar.c = cursorQuery.getLong(cursorQuery.getColumnIndex("expire_time"));
                            arrayList.add(iVar);
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                        throw th;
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
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized void a(com.smartdigimkt.b3.i iVar) {
        if (b() != null) {
            com.smartdigimkt.q3.f.a().c(new o(this, iVar));
        }
    }

    public final synchronized void a(int i, String str, String str2) {
        try {
            if (b() == null) {
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("adsource_id", str);
                contentValues.put(com.umeng.analytics.pro.g.y, Integer.valueOf(i));
                contentValues.put("unit_id", str2);
                com.smartdigimkt.b3.i iVarA = a(i, str2);
                if (iVarA != null) {
                    contentValues.put("click_count", Integer.valueOf(iVarA.e));
                    contentValues.put("show_count", Integer.valueOf(iVarA.d));
                    contentValues.put("expire_time", Long.valueOf(iVarA.c));
                } else {
                    contentValues.put("click_count", (Integer) 0);
                    contentValues.put("show_count", (Integer) 0);
                    contentValues.put("expire_time", (Integer) (-1));
                }
                b().insert("offer_action_record", null, contentValues);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0076 A[Catch: all -> 0x0056, PHI: r1
      0x0076: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:19:0x0061, B:23:0x0068, B:31:0x0074] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {, blocks: (B:9:0x0051, B:15:0x005b, B:32:0x0076, B:28:0x006f, B:29:0x0072, B:22:0x0065), top: B:40:0x0002, inners: #5 }] */
    public final synchronized com.smartdigimkt.b3.i a(int i, String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = a().query("offer_action_record", null, "type=? and unit_id = ?", new String[]{String.valueOf(i), str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        cursorQuery.moveToNext();
                        com.smartdigimkt.b3.i iVar = new com.smartdigimkt.b3.i(i, str);
                        iVar.e = cursorQuery.getInt(cursorQuery.getColumnIndex("click_count"));
                        iVar.d = cursorQuery.getInt(cursorQuery.getColumnIndex("show_count"));
                        iVar.c = cursorQuery.getLong(cursorQuery.getColumnIndex("expire_time"));
                        cursorQuery.close();
                        cursorQuery.close();
                        return iVar;
                    }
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
                            throw th;
                        }
                        throw th;
                    }
                } catch (Throwable unused3) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Exception unused4) {
            cursorQuery = null;
        } catch (OutOfMemoryError unused5) {
            cursorQuery = null;
        } catch (Throwable unused6) {
            cursorQuery = null;
        }
    }
}
