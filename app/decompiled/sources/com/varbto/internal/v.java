package com.varbto.internal;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class v implements Runnable {
    public final /* synthetic */ r a;

    public v(r rVar) {
        this.a = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0013, B:12:0x0025, B:13:0x0029, B:15:0x003f, B:17:0x004a, B:19:0x0050, B:21:0x0053, B:23:0x0062, B:25:0x0069, B:29:0x008d, B:31:0x00a4, B:22:0x005d), top: B:36:0x0003 }] */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        File[] fileArrListFiles;
        try {
            String absolutePath = this.a.b;
            if (TextUtils.isEmpty(absolutePath)) {
                Context context = this.a.a;
                File file = context != null ? new File(context.getCacheDir(), "tktp_anr") : null;
                if (file != null) {
                    absolutePath = file.getAbsolutePath();
                }
            }
            m.a("w", "handleStackFiles() >>> stackCacheDir: %s, stackValidTime: %s", absolutePath, 604800000L);
            if (TextUtils.isEmpty(absolutePath)) {
                arrayList = new ArrayList();
            } else {
                File file2 = new File(absolutePath);
                if (!file2.isDirectory() || (fileArrListFiles = file2.listFiles()) == null || fileArrListFiles.length <= 0) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(Arrays.asList(fileArrListFiles));
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                File file3 = (File) obj;
                String str = file3.getName().split("\\.")[0];
                boolean z = System.currentTimeMillis() - Long.parseLong(str) >= 604800000;
                m.a("w", "handleStackFiles() >>> file name: %s, isExpired: %s, currentTimeStamp: %s", str, Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    file3.delete();
                }
            }
        } catch (Throwable th) {
            m.a("w", "handleStackFiles() >>> ", th, new Object[0]);
        }
    }
}
