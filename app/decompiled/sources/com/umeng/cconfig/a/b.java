package com.umeng.cconfig.a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.h;
import com.umeng.cconfig.b.d;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    private static SQLiteOpenHelper c;
    private static Context d;
    public SQLiteDatabase a;
    private AtomicInteger b;

    public static class a {
        private static final b a = new b(0);
    }

    private b() {
        this.b = new AtomicInteger();
    }

    public final synchronized SQLiteDatabase a() {
        try {
            if (this.b.incrementAndGet() == 1) {
                this.a = c.getWritableDatabase();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    public final synchronized void b() {
        try {
            if (this.b.decrementAndGet() == 0) {
                this.a.close();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #2 {all -> 0x00c9, blocks: (B:36:0x00bf, B:37:0x00c2, B:39:0x00c6), top: B:46:0x00bf }] */
    public final d c() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        d dVar = new d();
        Cursor cursor = null;
        try {
            try {
                try {
                    a();
                    this.a.beginTransaction();
                    Cursor cursorRawQuery = this.a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
                    if (cursorRawQuery == null || !cursorRawQuery.moveToNext()) {
                        this.a.setTransactionSuccessful();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        sQLiteDatabase2 = this.a;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.endTransaction();
                        }
                        return dVar;
                    }
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ts"));
                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(h.d.a.d));
                    String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__a"));
                    ULog.i("jessie", "[DbManager] selectRecentActiveOne".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"))) + UMCustomLogInfoBuilder.LINE_SEP)));
                    d dVar2 = new d();
                    dVar2.a = string;
                    dVar2.b = string2;
                    dVar2.c = string3;
                    try {
                        cursorRawQuery.close();
                        SQLiteDatabase sQLiteDatabase3 = this.a;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    b();
                    return dVar2;
                } catch (Throwable unused2) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    sQLiteDatabase2 = this.a;
                    if (sQLiteDatabase2 != null) {
                    }
                }
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    if (0 != 0) {
                        cursor.close();
                    }
                    sQLiteDatabase2 = this.a;
                    if (sQLiteDatabase2 != null) {
                    }
                } finally {
                    if (0 != 0) {
                        try {
                            cursor.close();
                            sQLiteDatabase = this.a;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable unused3) {
                            b();
                        }
                    } else {
                        sQLiteDatabase = this.a;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.endTransaction();
                        }
                    }
                    b();
                }
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[Catch: all -> 0x00de, TRY_LEAVE, TryCatch #4 {all -> 0x00de, blocks: (B:41:0x00d4, B:42:0x00d7, B:44:0x00db), top: B:54:0x00d4 }] */
    public final boolean d() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        StringBuilder sb;
        String str;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                try {
                    a();
                    this.a.beginTransaction();
                    cursorRawQuery = this.a.rawQuery("select *  from __cc where __a=\"0\" order by __ts asc", null);
                    if (cursorRawQuery != null) {
                        while (cursorRawQuery.moveToNext()) {
                            arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ts")));
                        }
                    }
                    int size = arrayList.size();
                    int i = size - 5;
                    String string = "";
                    if (i > 0) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (i2 != size - 6) {
                                sb = new StringBuilder();
                                sb.append(string);
                                sb.append("__ts=\"");
                                sb.append((String) arrayList.get(i2));
                                str = "\" or ";
                            } else {
                                sb = new StringBuilder();
                                sb.append(string);
                                sb.append("__ts=\"");
                                sb.append((String) arrayList.get(i2));
                                str = "\"";
                            }
                            sb.append(str);
                            string = sb.toString();
                        }
                        String str2 = "delete from __cc where " + string;
                        ULog.i("jessie", "[DbManager] deleteExtraCloudConfigInfo: ".concat(String.valueOf(str2)));
                        this.a.execSQL(str2);
                        this.a.setTransactionSuccessful();
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    sQLiteDatabase2 = this.a;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable unused) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    sQLiteDatabase2 = this.a;
                    if (sQLiteDatabase2 != null) {
                    }
                }
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    sQLiteDatabase2 = this.a;
                    if (sQLiteDatabase2 != null) {
                    }
                } finally {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            sQLiteDatabase = this.a;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable unused2) {
                            b();
                        }
                    } else {
                        sQLiteDatabase = this.a;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.endTransaction();
                        }
                    }
                    b();
                }
            }
        } catch (Throwable unused3) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #1 {all -> 0x00c6, blocks: (B:37:0x00bc, B:38:0x00bf, B:40:0x00c3), top: B:46:0x00bc }] */
    public final d e() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        d dVar = new d();
        Cursor cursorRawQuery = null;
        try {
            try {
                a();
                this.a.beginTransaction();
                cursorRawQuery = this.a.rawQuery("select *  from __cc order by __ts desc", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ts"));
                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(h.d.a.d));
                        String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__a"));
                        ULog.i("jessie", "[DbManager] getLastestConfigInfo".concat(String.valueOf(String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"))) + UMCustomLogInfoBuilder.LINE_SEP)));
                        dVar.a = string;
                        dVar.b = string2;
                        dVar.c = string3;
                        if (string != null) {
                            try {
                                cursorRawQuery.close();
                                SQLiteDatabase sQLiteDatabase3 = this.a;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.endTransaction();
                                }
                            } catch (Throwable unused) {
                            }
                            b();
                            return dVar;
                        }
                    }
                }
                this.a.setTransactionSuccessful();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sQLiteDatabase = this.a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    sQLiteDatabase = this.a;
                    if (sQLiteDatabase != null) {
                    }
                } finally {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            sQLiteDatabase2 = this.a;
                            if (sQLiteDatabase2 != null) {
                                sQLiteDatabase2.endTransaction();
                            }
                        } catch (Throwable unused2) {
                            b();
                        }
                    } else {
                        sQLiteDatabase2 = this.a;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.endTransaction();
                        }
                    }
                    b();
                }
            } catch (Throwable unused3) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sQLiteDatabase = this.a;
                if (sQLiteDatabase != null) {
                }
            }
        } catch (Throwable unused4) {
        }
        return dVar;
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static b a(Context context) {
        if (d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            d = applicationContext;
            c = com.umeng.cconfig.a.a.a(applicationContext);
        }
        return a.a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0109 A[Catch: all -> 0x010c, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {all -> 0x010c, blocks: (B:38:0x0102, B:39:0x0105, B:41:0x0109), top: B:57:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011a A[Catch: all -> 0x011d, FINALLY_INSNS, TRY_LEAVE, TryCatch #4 {all -> 0x011d, blocks: (B:46:0x0113, B:47:0x0116, B:49:0x011a), top: B:59:0x0113 }] */
    public final boolean b(String str) {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        StringBuilder sb;
        String str2;
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                a();
                this.a.beginTransaction();
                cursorRawQuery = this.a.rawQuery("select *  from __cc where __a=\"1\" group by __ts", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ts"));
                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(h.d.a.d));
                        String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__a"));
                        String.format("timeStamp = %s, content = %s, active = %s, id = %s", string, string2, string3, cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id")));
                        d dVar = new d();
                        dVar.a = string;
                        dVar.b = string2;
                        dVar.c = string3;
                        if (!TextUtils.isEmpty(string) && !str.equals(string)) {
                            arrayList.add(dVar);
                        }
                    }
                }
                int size = arrayList.size();
                String string4 = "";
                for (int i = 0; i < size; i++) {
                    d dVar2 = (d) arrayList.get(i);
                    if (i != size - 1) {
                        sb = new StringBuilder();
                        sb.append(string4);
                        sb.append("__ts=\"");
                        sb.append(dVar2.a);
                        str2 = "\" or ";
                    } else {
                        sb = new StringBuilder();
                        sb.append(string4);
                        sb.append("__ts=\"");
                        sb.append(dVar2.a);
                        str2 = "\"";
                    }
                    sb.append(str2);
                    string4 = sb.toString();
                    String str3 = "update  __cc set __a=\"0\" where " + string4;
                    ULog.i("jessie", "[DbManager] updateOtherCloudConfigInfo : ".concat(String.valueOf(str3)));
                    this.a.execSQL(str3);
                    this.a.setTransactionSuccessful();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sQLiteDatabase = this.a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        try {
                        } catch (Throwable unused) {
                            return false;
                        }
                    }
                    return false;
                } finally {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            sQLiteDatabase2 = this.a;
                            if (sQLiteDatabase2 != null) {
                                sQLiteDatabase2.endTransaction();
                            }
                        } catch (Throwable unused2) {
                            b();
                        }
                    } else {
                        sQLiteDatabase2 = this.a;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.endTransaction();
                        }
                    }
                    b();
                }
            } catch (Throwable unused3) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sQLiteDatabase = this.a;
                if (sQLiteDatabase != null) {
                }
            }
        } catch (Throwable unused4) {
        }
        b();
        return true;
    }

    public final boolean a(String str) {
        SQLiteDatabase sQLiteDatabase;
        try {
            try {
                a();
                this.a.beginTransaction();
                String str2 = "update  __cc set __a=\"1\" where __ts=\"" + str + "\"";
                ULog.i("jessie", "[DbManager] updateCloudConfigByTimestamp：".concat(String.valueOf(str2)));
                this.a.execSQL(str2);
                this.a.setTransactionSuccessful();
                sQLiteDatabase = this.a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (SQLiteDatabaseCorruptException e) {
                try {
                    e.printStackTrace();
                    return false;
                } finally {
                    try {
                        if (this.a != null) {
                            this.a.endTransaction();
                        }
                    } catch (Throwable unused) {
                    }
                    b();
                }
            } catch (Throwable unused2) {
                sQLiteDatabase = this.a;
                if (sQLiteDatabase != null) {
                }
            }
        } catch (Throwable unused3) {
        }
        b();
        return true;
    }
}
