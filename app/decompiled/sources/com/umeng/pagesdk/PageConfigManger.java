package com.umeng.pagesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.umeng.pagesdk.internal.c;
import java.util.Random;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class PageConfigManger {
    public static final String APM_FPSPERF_COLLECT_INTERVAL = "apm_pageperf_collect_interval";
    public static final String APM_FPSPERF_COLLECT_INTERVAL_TOGETHER = "apm_pageperf_collect_interval_together";
    public static final String APM_FPSPERF_COLLECT_MAX_PERIOD_SEC = "apm_pageperf_collect_max_period_sec";
    public final Context a;
    public final EfsReporter b;
    public int c = 100;
    public int d;
    public final boolean e;

    public PageConfigManger(Context context, EfsReporter efsReporter) {
        this.e = false;
        this.a = context.getApplicationContext();
        this.b = efsReporter;
        b();
        this.e = a();
        c();
    }

    public final boolean a() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        if (SamplingWhiteListUtil.isHitWL()) {
            return true;
        }
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("efs_page", 0);
        long j = sharedPreferences != null ? sharedPreferences.getLong("03f870871950c148387b251894ed3e88", 0L) : 0L;
        boolean z = sharedPreferences != null ? sharedPreferences.getBoolean("8f2f54c08600aa25915617fa1371441b", false) : false;
        int i = this.c;
        if (i != 0) {
            return a(i != this.d, Long.valueOf(j), z, this.c);
        }
        if (z && sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
            editorEdit2.putBoolean("8f2f54c08600aa25915617fa1371441b", false);
            editorEdit2.commit();
        }
        if (j != 0 && sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putLong("03f870871950c148387b251894ed3e88", 0L);
            editorEdit.commit();
        }
        return false;
    }

    public final void b() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("efs_page", 0);
        if (sharedPreferences != null) {
            this.d = sharedPreferences.getInt("apm_pageperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences2 = this.a.getSharedPreferences("efs_page", 0);
        int i = sharedPreferences2 != null ? sharedPreferences2.getInt("apm_pageperf_sampling_rate", -1) : -1;
        this.b.getAllSdkConfig(new String[]{"apm_pageperf_sampling_rate", APM_FPSPERF_COLLECT_INTERVAL, APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, APM_FPSPERF_COLLECT_MAX_PERIOD_SEC}, new c(this));
        if (i == -1) {
            return;
        }
        this.c = i;
    }

    public final void c() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("efs_page", 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putInt("apm_pageperf_sampling_rate_last", this.c);
        editorEdit.commit();
    }

    public boolean enableTracer() {
        return this.e;
    }

    public final boolean a(boolean z, Long l, boolean z2, int i) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = jCurrentTimeMillis - l.longValue();
        boolean z3 = true;
        if (z2 && jLongValue < 86400000 && !z) {
            if (PageManger.isDebug) {
                Log.d("PageConfigManager", "check in page rate. check in allready.");
            }
            return true;
        }
        if (jLongValue < 86400000 && !z) {
            if (PageManger.isDebug) {
                Log.d("PageConfigManager", "check in page rate. un repeat check in 24 hour!");
            }
            return false;
        }
        if (i == 0 || (i != 100 && new Random().nextInt(100) > i)) {
            if (PageManger.isDebug) {
                Log.d("PageConfigManager", "check in page rate. random not check in!");
            }
            z3 = false;
        } else if (PageManger.isDebug) {
            Log.d("PageConfigManager", "check in page rate. random check in");
        }
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("efs_page", 0);
        if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
            editorEdit2.putBoolean("8f2f54c08600aa25915617fa1371441b", z3);
            editorEdit2.commit();
        }
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putLong("03f870871950c148387b251894ed3e88", jCurrentTimeMillis);
            editorEdit.commit();
        }
        return z3;
    }
}
