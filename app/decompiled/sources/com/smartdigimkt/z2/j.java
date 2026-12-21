package com.smartdigimkt.z2;

import android.database.Cursor;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j extends b {
    public static j b;

    public j(d dVar) {
        super(dVar);
    }

    public static j a(d dVar) {
        if (b == null) {
            synchronized (j.class) {
                try {
                    if (b == null) {
                        b = new j(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final synchronized void c() {
        try {
            if (b() == null) {
            } else {
                b().delete("request_info", null, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00af A[Catch: all -> 0x0091, PHI: r1
      0x00af: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:23:0x009b, B:27:0x00a2, B:34:0x00ad] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:13:0x008c, B:19:0x0095, B:35:0x00af, B:31:0x00a8, B:32:0x00ab, B:26:0x009f), top: B:43:0x0002, inners: #3 }] */
    public final synchronized ArrayList d() {
        Cursor cursorQuery;
        try {
            cursorQuery = a().query("request_info", null, null, null, null, null, DeepLinkPresetEvent.UMEventParamTime, String.valueOf(10));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            com.smartdigimkt.f3.d dVar = new com.smartdigimkt.f3.d();
                            dVar.a = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            dVar.b = cursorQuery.getInt(cursorQuery.getColumnIndex("req_type"));
                            dVar.d = cursorQuery.getString(cursorQuery.getColumnIndex("req_url"));
                            dVar.c = cursorQuery.getString(cursorQuery.getColumnIndex("req_head"));
                            dVar.e = cursorQuery.getString(cursorQuery.getColumnIndex("req_content"));
                            dVar.f = cursorQuery.getLong(cursorQuery.getColumnIndex(DeepLinkPresetEvent.UMEventParamTime));
                            dVar.g = cursorQuery.getString(cursorQuery.getColumnIndex("extra"));
                            arrayList.add(dVar);
                        }
                        cursorQuery.close();
                        cursorQuery.close();
                        return arrayList;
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

    public final synchronized void a(com.smartdigimkt.f3.d dVar) {
        if (b() == null || dVar == null) {
            return;
        }
        try {
            b().delete("request_info", "id=?", new String[]{dVar.a});
        } catch (Throwable unused) {
        }
    }
}
