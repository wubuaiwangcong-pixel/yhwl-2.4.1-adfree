package com.umeng.crash.internal;

import android.os.Build;
import android.util.Log;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.varbto.utils.api.UtilConst;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h {
    public static final byte[] a = "\n--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes();

    public static void a() {
        File[] fileArrListFiles;
        String str = b.n.c;
        if (str == null || (fileArrListFiles = new File(str).listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.lastModified() < System.currentTimeMillis() - TimeUnit.DAYS.toMillis(7L)) {
                file.delete();
                String str2 = "delete old file over one week:" + file.getName();
                if (d.a) {
                    Log.i("UCrash.Tombstone", str2);
                }
            }
        }
    }

    public static String a(long j, String str) {
        b bVar = b.n;
        return String.format(Locale.US, "%s_%s_%s_%s_%d_%d_%d%s", bVar.b, bVar.e.replace(":", "_"), bVar.f, (ControllerCenter.getGlobalEnvStruct().getCustomController() == null || ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseDeviceModel()) ? Build.MODEL.replaceAll(" ", "") : UtilConst.CRASH_CAT_UNKNOWN, Integer.valueOf((ControllerCenter.getGlobalEnvStruct().getCustomController() == null || ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseSystemVersion()) ? Build.VERSION.SDK_INT : 0), Long.valueOf(bVar.j), Long.valueOf(j), str);
    }

    public static void a(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes("UTF-8"));
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
