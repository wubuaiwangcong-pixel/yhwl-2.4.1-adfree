package com.smartdigimkt.v3;

import android.content.Context;
import android.content.Intent;
import com.umeng.analytics.pro.bv;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ f c;

    public d(f fVar, Context context, String str) {
        this.c = fVar;
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Intent intentA = f.a(this.c, this.a);
            intentA.putExtra(bv.f193av, 3);
            intentA.putExtra("d", this.b);
            com.smartdigimkt.w2.a.a(this.a).a(intentA);
        } catch (Throwable unused) {
        }
    }
}
