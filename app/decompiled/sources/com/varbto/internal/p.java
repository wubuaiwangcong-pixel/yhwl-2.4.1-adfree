package com.varbto.internal;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class p implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "Verbanr");
    }
}
