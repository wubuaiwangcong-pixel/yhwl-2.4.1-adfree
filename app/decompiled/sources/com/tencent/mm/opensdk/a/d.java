package com.tencent.mm.opensdk.a;

import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class d implements Runnable {
    final /* synthetic */ b F;
    final /* synthetic */ List G;

    public d(b bVar, List list) {
        this.F = bVar;
        this.G = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        b.a((List<f>) this.G);
    }
}
