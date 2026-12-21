package com.umeng.crash.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    public static final b n = new b();
    public Application a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public long j;
    public int k;
    public int l;
    public final LinkedHashMap m = new LinkedHashMap();

    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        public a(Context context, b bVar) {
            this.a = context;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string = "";
            Context context = this.a;
            String str = this.b.e;
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
                String str2 = bv.f207bo;
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split(":");
                    if (strArrSplit.length > 1) {
                        str2 = "k_ver_" + strArrSplit[1];
                    }
                }
                string = sharedPreferences.getString(str2, "");
            } catch (Exception unused) {
            }
            if (!TextUtils.equals(string, this.b.f)) {
                Context context2 = this.a;
                b bVar = this.b;
                e.a(context2, bVar.e, bVar.f);
            }
            this.b.d = string;
        }
    }

    public static void a(Context context) {
        String str;
        b bVar = n;
        bVar.j = System.currentTimeMillis();
        TextUtils.isEmpty(context.getPackageName());
        bVar.a = (Application) context;
        bVar.b = UMUtils.getAppkey(context);
        bVar.f = DeviceConfig.getAppVersionName(context);
        bVar.g = DeviceConfig.getAppVersionCode(context);
        bVar.e = UMFrUtils.getCurrentProcessName(context);
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            str = obj instanceof String ? (String) obj : "";
        } catch (Throwable th) {
            if (d.a) {
                Log.e("UCrash.Utils", "get primary cpu abi failed", th);
            }
        }
        bVar.h = str;
        bVar.i = context.getApplicationInfo().nativeLibraryDir;
        byte[] bArr = h.a;
        File file = new File(context.getFilesDir().getParent(), "crashsdk/ucrash");
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        bVar.c = file.getPath();
        try {
            com.umeng.crash.internal.a.a().execute(new a(context, bVar));
        } catch (Throwable th2) {
            if (d.a) {
                Log.e("UCrash.Executor", "execute", th2);
            }
        }
    }
}
