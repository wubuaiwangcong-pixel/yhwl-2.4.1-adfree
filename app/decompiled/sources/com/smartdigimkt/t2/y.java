package com.smartdigimkt.t2;

import android.content.ContentValues;
import android.text.TextUtils;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class y implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ z f;

    public y(z zVar, String str, String str2, long j, long j2, int i) {
        this.f = zVar;
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.smartdigimkt.z2.r rVar = this.f.b;
        String str = this.a;
        String str2 = this.b;
        long j = this.c;
        long j2 = this.d;
        int i = this.e;
        synchronized (rVar) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("video_url", str);
                contentValues.put("file_path", str2);
                contentValues.put("ready_rate", Integer.valueOf(i));
                contentValues.put("download_size", Long.valueOf(j2));
                contentValues.put("total_size", Long.valueOf(j));
                contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                if (rVar.b(str)) {
                    rVar.b().update("video_res_cache_info", contentValues, "video_url = ? ", new String[]{str});
                } else {
                    rVar.b().insert("video_res_cache_info", null, contentValues);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
