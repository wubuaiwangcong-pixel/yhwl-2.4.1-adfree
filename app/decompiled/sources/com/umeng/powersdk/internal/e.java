package com.umeng.powersdk.internal;

import android.os.Handler;
import android.os.SystemClock;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.powersdk.PowerManager;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Handler c;
    public final /* synthetic */ int d;
    public final /* synthetic */ d e;

    public e(d dVar, long j, int i, Handler handler, int i2) {
        this.e = dVar;
        this.a = j;
        this.b = i;
        this.c = handler;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e.d) {
            if (SystemClock.elapsedRealtime() - this.a > this.b * 1000) {
                Handler handler = this.c;
                this.e.getClass();
                handler.sendEmptyMessage(1);
                return;
            } else {
                try {
                    EfsJSONLog efsJSONLog = new EfsJSONLog("powerperf");
                    efsJSONLog.put("power", d.a(this.e));
                    EfsReporter reporter = PowerManager.getReporter();
                    if (reporter != null) {
                        reporter.send(efsJSONLog);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        this.c.postDelayed(this, this.d * 1000);
    }
}
