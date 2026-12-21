package com.smartdigimkt.z2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.smartdigimkt.t2.v;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class r extends b {
    public static volatile r b;

    public r(d dVar) {
        super(dVar);
    }

    public final v a(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseA;
        try {
            synchronized (this) {
                sQLiteDatabaseA = this.a.a();
            }
            cursorQuery = sQLiteDatabaseA.query("video_res_cache_info", null, "video_url=?", new String[]{str}, null, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    v vVar = new v();
                    vVar.a = str;
                    vVar.b = cursorQuery.getString(cursorQuery.getColumnIndex("file_path"));
                    vVar.c = cursorQuery.getInt(cursorQuery.getColumnIndex("ready_rate"));
                    vVar.e = cursorQuery.getLong(cursorQuery.getColumnIndex("download_size"));
                    vVar.d = cursorQuery.getLong(cursorQuery.getColumnIndex("total_size"));
                    cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                    cursorQuery.close();
                    cursorQuery.close();
                    return vVar;
                }
            } catch (Throwable unused) {
                if (cursorQuery != null) {
                }
                return null;
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        cursorQuery.close();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f A[PHI: r11
      0x003f: PHI (r11v3 android.database.Cursor) = (r11v2 android.database.Cursor), (r11v5 android.database.Cursor) binds: [B:22:0x003d, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean b(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseA;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            synchronized (this) {
                sQLiteDatabaseA = this.a.a();
            }
            cursorQuery = sQLiteDatabaseA.query("video_res_cache_info", new String[]{"video_url"}, "video_url=?", new String[]{str}, null, null, null);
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
    }

    public final void c(String str) {
        SQLiteDatabase sQLiteDatabaseB;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            sQLiteDatabaseB = this.a.b();
        }
        if (sQLiteDatabaseB == null) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabaseB.update("video_res_cache_info", contentValues, "video_url = ? ", new String[]{str});
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ab, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ac, code lost:
    
        r0.getMessage();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList d() {
        SQLiteDatabase sQLiteDatabaseA;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            synchronized (this) {
                sQLiteDatabaseA = this.a.a();
            }
            cursorQuery = sQLiteDatabaseA.query("video_res_cache_info", null, null, null, null, null, "update_time DESC");
            if (cursorQuery.getCount() > 0 && cursorQuery.moveToPosition(((int) Math.round(((((double) cursorQuery.getCount()) * 1.0d) + 1.0d) / 2.0d)) - 1)) {
                long j = cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                do {
                    v vVar = new v();
                    vVar.a = cursorQuery.getString(cursorQuery.getColumnIndex("video_url"));
                    vVar.b = cursorQuery.getString(cursorQuery.getColumnIndex("file_path"));
                    vVar.c = cursorQuery.getInt(cursorQuery.getColumnIndex("ready_rate"));
                    vVar.e = cursorQuery.getLong(cursorQuery.getColumnIndex("download_size"));
                    vVar.d = cursorQuery.getLong(cursorQuery.getColumnIndex("total_size"));
                    cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"));
                    arrayList.add(vVar);
                } while (cursorQuery.moveToNext());
                b().delete("video_res_cache_info", "update_time<=?", new String[]{String.valueOf(j)});
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                return arrayList;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }

    public final long c() {
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursorQuery = null;
        try {
            synchronized (this) {
                sQLiteDatabaseA = this.a.a();
            }
            cursorQuery = sQLiteDatabaseA.query("video_res_cache_info", new String[]{"sum(download_size)"}, null, null, null, null, null);
            if (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(0);
                cursorQuery.close();
                cursorQuery.close();
                return j;
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
                if (cursorQuery == null) {
                    return 0L;
                }
            } finally {
                if (0 != 0) {
                    cursorQuery.close();
                }
            }
        }
        return 0L;
    }
}
