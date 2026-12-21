package com.tencent.mm.opensdk.a;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class j implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "wx-pay-report-store");
        thread.setDaemon(true);
        thread.setPriority(1);
        return thread;
    }
}
